package com.facebook.react.uimanager;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import defpackage.a62;
import defpackage.bq1;
import defpackage.dg;
import defpackage.e0;
import defpackage.el1;
import defpackage.ev1;
import defpackage.f00;
import defpackage.fv1;
import defpackage.gy2;
import defpackage.is1;
import defpackage.jo0;
import defpackage.nd0;
import defpackage.nd1;
import defpackage.qa2;
import defpackage.s72;
import defpackage.sj;
import defpackage.st2;
import defpackage.tc3;
import defpackage.tj1;
import defpackage.tx2;
import defpackage.v23;
import defpackage.w82;
import defpackage.wg0;
import defpackage.x52;
import defpackage.xi;
import defpackage.y52;
import defpackage.ya;
import defpackage.zc0;
import defpackage.zx1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class BaseViewManager<T extends View, C extends nd1> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final el1 sMatrixDecompositionContext;
    private static final double[] sTransformDecompositionArray;

    static {
        el1 el1Var = new el1();
        el1Var.a = new double[4];
        el1Var.b = new double[3];
        el1Var.c = new double[3];
        el1Var.d = new double[3];
        el1Var.e = new double[3];
        sMatrixDecompositionContext = el1Var;
        sTransformDecompositionArray = new double[16];
    }

    public BaseViewManager() {
        super(null);
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private static <T extends View> void clearSkewAnimationMatrixIfActive(T t) {
        if (Build.VERSION.SDK_INT >= 29 && t.getTag(R.id.skew_animation_matrix) != null) {
            t.setAnimationMatrix(null);
            t.setTag(R.id.skew_animation_matrix, null);
        }
    }

    private void logUnsupportedPropertyWarning(String str) {
        wg0.v("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static void resetDisabledFromAccessibilityState(View view) {
        if (Boolean.TRUE.equals(view.getTag(R.id.accessibility_state_disabled))) {
            view.setEnabled(true);
        }
        view.setTag(R.id.accessibility_state_disabled, null);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    private static void setPointerEventsFlag(View view, zx1 zx1Var, boolean z) {
        Integer num = (Integer) view.getTag(R.id.pointer_events);
        int intValue = num != null ? num.intValue() : 0;
        int ordinal = 1 << zx1Var.ordinal();
        view.setTag(R.id.pointer_events, Integer.valueOf(z ? ordinal | intValue : (~ordinal) & intValue));
    }

    private void updateViewContentDescription(T t) {
        Dynamic dynamic;
        String str = (String) t.getTag(R.id.accessibility_label);
        ReadableMap readableMap = (ReadableMap) t.getTag(R.id.accessibility_state);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t.getTag(R.id.accessibility_value);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(nextKey);
                if (nextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t.getContext().getString(R.string.state_mixed_description));
                } else if (nextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t.getContext().getString(R.string.state_busy_description));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 v23Var, T t) {
        super.addEventEmitters(v23Var, t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        dg dgVar = new dg();
        dgVar.a = onFocusChangeListener;
        t.setOnFocusChangeListener(dgVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        xi xiVar = new xi();
        xiVar.d("topPointerCancel", tx2.M("phasedRegistrationNames", tx2.N("onPointerCancel", "onPointerCancelCapture")));
        xiVar.d("topPointerDown", tx2.M("phasedRegistrationNames", tx2.N("onPointerDown", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        xiVar.d("topPointerEnter", tx2.M("phasedRegistrationNames", tj1.m0(new Pair("bubbled", "onPointerEnter"), new Pair("captured", "onPointerEnterCapture"), new Pair("skipBubbling", bool))));
        xiVar.d("topPointerLeave", tx2.M("phasedRegistrationNames", tj1.m0(new Pair("bubbled", "onPointerLeave"), new Pair("captured", "onPointerLeaveCapture"), new Pair("skipBubbling", bool))));
        xiVar.d("topPointerMove", tx2.M("phasedRegistrationNames", tx2.N("onPointerMove", "onPointerMoveCapture")));
        xiVar.d("topPointerUp", tx2.M("phasedRegistrationNames", tx2.N("onPointerUp", "onPointerUpCapture")));
        xiVar.d("topPointerOut", tx2.M("phasedRegistrationNames", tx2.N("onPointerOut", "onPointerOutCapture")));
        xiVar.d("topPointerOver", tx2.M("phasedRegistrationNames", tx2.N("onPointerOver", "onPointerOverCapture")));
        xiVar.d("topClick", tx2.M("phasedRegistrationNames", tx2.N("onClick", "onClickCapture")));
        xiVar.d("topBlur", tx2.M("phasedRegistrationNames", tx2.N("onBlur", "onBlurCapture")));
        xiVar.d("topFocus", tx2.M("phasedRegistrationNames", tx2.N("onFocus", "onFocusCapture")));
        xiVar.d("topKeyDown", tx2.M("phasedRegistrationNames", tx2.N("onKeyDown", "onKeyDownCapture")));
        xiVar.d("topKeyUp", tx2.M("phasedRegistrationNames", tx2.N("onKeyUp", "onKeyUpCapture")));
        if (!xiVar.i) {
            w82.r("Underlying map has already been built");
            return null;
        }
        xiVar.i = false;
        exportedCustomDirectEventTypeConstants.putAll((HashMap) xiVar.j);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("topAccessibilityAction", tx2.M("registrationName", "onAccessibilityAction"));
        exportedCustomDirectEventTypeConstants.putAll(hashMap);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(T t) {
        super.onAfterUpdateTransaction(t);
        updateViewAccessibility(t);
        Boolean bool = (Boolean) t.getTag(R.id.invalidate_transform);
        if (bool != null && bool.booleanValue()) {
            t.addOnLayoutChangeListener(this);
            setTransformProperty(t, (ReadableArray) t.getTag(R.id.transform), (ReadableArray) t.getTag(R.id.transform_origin));
            t.setTag(R.id.invalidate_transform, Boolean.FALSE);
        }
        jo0.c(t, (ReadableArray) t.getTag(R.id.filter), (Boolean) t.getTag(R.id.use_hardware_layer));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T t) {
        super.onDropViewInstance(t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof dg) {
            t.setOnFocusChangeListener(((dg) onFocusChangeListener).a);
        }
        if (t instanceof ViewGroup) {
            ((ViewGroup) t).setOnHierarchyChangeListener(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i7 - i5;
        int i10 = i3 - i;
        if (i4 - i2 == i8 - i6 && i10 == i9) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.transform_origin);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(R.id.transform);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public T prepareToRecycleView(v23 v23Var, T t) {
        t.setTag(null);
        t.setTag(R.id.pointer_events, null);
        t.setTag(R.id.important_for_interaction, null);
        t.setTag(R.id.react_test_id, null);
        t.setTag(R.id.view_tag_native_id, null);
        t.setTag(R.id.labelled_by, null);
        t.setTag(R.id.accessibility_label, null);
        t.setTag(R.id.accessibility_hint, null);
        t.setTag(R.id.accessibility_role, null);
        t.setTag(R.id.accessibility_state, null);
        t.setTag(R.id.accessibility_actions, null);
        t.setTag(R.id.accessibility_value, null);
        t.setTag(R.id.accessibility_state_expanded, null);
        t.setTag(R.id.accessibility_state_disabled, null);
        t.setEnabled(true);
        t.setTag(R.id.view_clipped, null);
        setTransformProperty(t, null, null);
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return null;
        }
        t.resetPivot();
        t.setTop(0);
        t.setBottom(0);
        t.setLeft(0);
        t.setRight(0);
        t.setElevation(CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        if (i >= 29) {
            t.setAnimationMatrix(null);
        }
        t.setTag(R.id.transform, null);
        t.setTag(R.id.transform_origin, null);
        t.setTag(R.id.invalidate_transform, null);
        t.removeOnLayoutChangeListener(this);
        t.setTag(R.id.use_hardware_layer, null);
        t.setTag(R.id.filter, null);
        t.setTag(R.id.mix_blend_mode, null);
        jo0.c(t, null, null);
        if (i >= 28) {
            t.setOutlineAmbientShadowColor(-16777216);
            t.setOutlineSpotShadowColor(-16777216);
        }
        t.setNextFocusDownId(-1);
        t.setNextFocusForwardId(-1);
        t.setNextFocusRightId(-1);
        t.setNextFocusUpId(-1);
        t.setOnClickListener(null);
        t.setClickable(false);
        t.setFocusable(false);
        t.setFocusableInTouchMode(false);
        t.setElevation(CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        t.setAlpha(1.0f);
        setPadding(t, 0, 0, 0, 0);
        t.setForeground(null);
        return t;
    }

    @qa2(name = "accessibilityActions")
    public void setAccessibilityActions(T t, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t.setTag(R.id.accessibility_actions, readableArray);
    }

    @qa2(name = "accessibilityCollection")
    public void setAccessibilityCollection(T t, ReadableMap readableMap) {
        t.setTag(R.id.accessibility_collection, readableMap);
    }

    @qa2(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(T t, ReadableMap readableMap) {
        t.setTag(R.id.accessibility_collection_item, readableMap);
    }

    @qa2(name = "accessibilityHint")
    public void setAccessibilityHint(T t, String str) {
        t.setTag(R.id.accessibility_hint, str);
        updateViewContentDescription(t);
    }

    @qa2(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t, String str) {
        t.setTag(R.id.accessibility_label, str);
        updateViewContentDescription(t);
    }

    @qa2(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(T t, Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            t.setTag(R.id.labelled_by, null);
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t.setTag(R.id.labelled_by, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            ReadableArray asArray = dynamic.asArray();
            t.setTag(R.id.labelled_by, asArray.size() > 0 ? asArray.getString(0) : null);
        }
    }

    @qa2(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t, String str) {
        if (str == null || str.equals("none")) {
            WeakHashMap weakHashMap = tc3.a;
            t.setAccessibilityLiveRegion(0);
        } else if (str.equals("polite")) {
            WeakHashMap weakHashMap2 = tc3.a;
            t.setAccessibilityLiveRegion(1);
        } else if (str.equals("assertive")) {
            WeakHashMap weakHashMap3 = tc3.a;
            t.setAccessibilityLiveRegion(2);
        }
    }

    @qa2(name = "accessibilityRole")
    public void setAccessibilityRole(T t, String str) {
        if (str == null) {
            t.setTag(R.id.accessibility_role, null);
        } else {
            x52.h.getClass();
            t.setTag(R.id.accessibility_role, is1.k(str));
        }
    }

    @qa2(name = "accessibilityValue")
    public void setAccessibilityValue(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            t.setTag(R.id.accessibility_value, null);
            t.setContentDescription(null);
        } else {
            t.setTag(R.id.accessibility_value, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t);
            }
        }
    }

    @qa2(customType = "Color", defaultInt = 0, name = "backgroundColor")
    public void setBackgroundColor(T t, int i) {
        f00.a0(t, Integer.valueOf(i));
    }

    public void setBorderBottomLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderBottomLeftRadius");
    }

    public void setBorderBottomRightRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderBottomRightRadius");
    }

    public void setBorderRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderRadius");
    }

    public void setBorderTopLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderTopLeftRadius");
    }

    public void setBorderTopRightRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderTopRightRadius");
    }

    @qa2(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t, ReadableArray readableArray) {
        t.getClass();
        if (readableArray == null) {
            f00.f0(t, zc0.h);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            Context context = t.getContext();
            context.getClass();
            sj K = bq1.K(context, map);
            if (K == null) {
                w82.r("Required value was null.");
                return;
            }
            arrayList.add(K);
        }
        f00.f0(t, arrayList);
    }

    @qa2(name = "onClick")
    public void setClick(T t, boolean z) {
        setPointerEventsFlag(t, zx1.j, z);
    }

    @qa2(name = "onClickCapture")
    public void setClickCapture(T t, boolean z) {
        setPointerEventsFlag(t, zx1.k, z);
    }

    @qa2(name = "elevation")
    public void setElevation(T t, float f) {
        float c0 = jo0.c0(f);
        WeakHashMap weakHashMap = tc3.a;
        t.setElevation(c0);
    }

    @qa2(customType = "Filter", name = "filter")
    public void setFilter(T t, ReadableArray readableArray) {
        t.setTag(R.id.filter, readableArray);
    }

    @qa2(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t, String str) {
        if (str == null || str.equals("auto")) {
            t.setImportantForAccessibility(0);
            return;
        }
        if (str.equals("yes")) {
            t.setImportantForAccessibility(1);
        } else if (str.equals("no")) {
            t.setImportantForAccessibility(2);
        } else if (str.equals("no-hide-descendants")) {
            t.setImportantForAccessibility(4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
    
        if (r4.equals("normal") != false) goto L63;
     */
    @defpackage.qa2(name = "mixBlendMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setMixBlendMode(T r3, java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.BaseViewManager.setMixBlendMode(android.view.View, java.lang.String):void");
    }

    @qa2(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t, boolean z) {
    }

    @qa2(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t, boolean z) {
    }

    @qa2(name = "nativeID")
    public void setNativeId(T t, String str) {
        t.setTag(R.id.view_tag_native_id, str);
        ArrayList arrayList = s72.a;
        Object tag = t.getTag(R.id.view_tag_native_id);
        String str2 = tag instanceof String ? (String) tag : null;
        if (str2 == null) {
            return;
        }
        Iterator it = s72.a.iterator();
        if (it.hasNext()) {
            throw st2.d(it);
        }
        for (Map.Entry entry : s72.b.entrySet()) {
            if (entry.getKey() != null) {
                ya.a();
                return;
            } else if (((Set) entry.getValue()).contains(str2)) {
                throw null;
            }
        }
    }

    @qa2(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t, float f) {
        t.setAlpha(f);
    }

    @qa2(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t, Integer num) {
        int intValue;
        t.getClass();
        ev1 y = f00.y(t);
        if (num == null || (intValue = num.intValue()) == y.f) {
            return;
        }
        y.f = intValue;
        y.h.setColor(intValue);
        y.invalidateSelf();
    }

    @qa2(name = "outlineOffset")
    public void setOutlineOffset(T t, float f) {
        t.getClass();
        ev1 y = f00.y(t);
        float c0 = jo0.c0(f);
        if (c0 == y.d) {
            return;
        }
        y.d = c0;
        y.invalidateSelf();
    }

    @qa2(name = "outlineStyle")
    public void setOutlineStyle(T t, String str) {
        fv1 fv1Var = null;
        if (str != null) {
            fv1.h.getClass();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            int hashCode = lowerCase.hashCode();
            if (hashCode != -1338941519) {
                if (hashCode != -1325970902) {
                    if (hashCode == 109618859 && lowerCase.equals("solid")) {
                        fv1Var = fv1.i;
                    }
                } else if (lowerCase.equals("dotted")) {
                    fv1Var = fv1.k;
                }
            } else if (lowerCase.equals("dashed")) {
                fv1Var = fv1.j;
            }
        }
        t.getClass();
        ev1 y = f00.y(t);
        if (fv1Var == null || fv1Var == y.e) {
            return;
        }
        y.e = fv1Var;
        y.h.setPathEffect(ev1.b(fv1Var, y.g));
        y.invalidateSelf();
    }

    @qa2(name = "outlineWidth")
    public void setOutlineWidth(T t, float f) {
        t.getClass();
        ev1 y = f00.y(t);
        float c0 = jo0.c0(f);
        Paint paint = y.h;
        if (c0 == y.g) {
            return;
        }
        y.g = c0;
        paint.setStrokeWidth(c0);
        paint.setPathEffect(ev1.b(y.e, c0));
        y.invalidateSelf();
    }

    @qa2(name = "onPointerEnter")
    public void setPointerEnter(T t, boolean z) {
        setPointerEventsFlag(t, zx1.n, z);
    }

    @qa2(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(T t, boolean z) {
        setPointerEventsFlag(t, zx1.o, z);
    }

    @qa2(name = "onPointerLeave")
    public void setPointerLeave(T t, boolean z) {
        setPointerEventsFlag(t, zx1.p, z);
    }

    @qa2(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(T t, boolean z) {
        setPointerEventsFlag(t, zx1.q, z);
    }

    @qa2(name = "onPointerMove")
    public void setPointerMove(T t, boolean z) {
        setPointerEventsFlag(t, zx1.r, z);
    }

    @qa2(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(T t, boolean z) {
        setPointerEventsFlag(t, zx1.s, z);
    }

    @qa2(name = "onPointerOut")
    public void setPointerOut(T t, boolean z) {
        setPointerEventsFlag(t, zx1.v, z);
    }

    @qa2(name = "onPointerOutCapture")
    public void setPointerOutCapture(T t, boolean z) {
        setPointerEventsFlag(t, zx1.w, z);
    }

    @qa2(name = "onPointerOver")
    public void setPointerOver(T t, boolean z) {
        setPointerEventsFlag(t, zx1.x, z);
    }

    @qa2(name = "onPointerOverCapture")
    public void setPointerOverCapture(T t, boolean z) {
        setPointerEventsFlag(t, zx1.y, z);
    }

    @qa2(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t, boolean z) {
        t.setTag(R.id.use_hardware_layer, Boolean.valueOf(z));
    }

    @qa2(name = "onResponderEnd")
    public void setResponderEnd(T t, boolean z) {
    }

    @qa2(name = "onResponderGrant")
    public void setResponderGrant(T t, boolean z) {
    }

    @qa2(name = "onResponderMove")
    public void setResponderMove(T t, boolean z) {
    }

    @qa2(name = "onResponderReject")
    public void setResponderReject(T t, boolean z) {
    }

    @qa2(name = "onResponderRelease")
    public void setResponderRelease(T t, boolean z) {
    }

    @qa2(name = "onResponderStart")
    public void setResponderStart(T t, boolean z) {
    }

    @qa2(name = "onResponderTerminate")
    public void setResponderTerminate(T t, boolean z) {
    }

    @qa2(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t, boolean z) {
    }

    @qa2(name = "role")
    public void setRole(T t, String str) {
        y52 y52Var = null;
        if (str == null) {
            t.setTag(R.id.role, null);
            return;
        }
        y52.h.getClass();
        nd0 nd0Var = y52.k;
        nd0Var.getClass();
        e0 e0Var = new e0(0, nd0Var);
        while (true) {
            if (!e0Var.hasNext()) {
                break;
            }
            y52 y52Var2 = (y52) e0Var.next();
            if (gy2.x0(y52Var2.name(), str)) {
                y52Var = y52Var2;
                break;
            }
        }
        t.setTag(R.id.role, y52Var);
    }

    @qa2(name = "rotation")
    @Deprecated
    public void setRotation(T t, float f) {
        t.setRotation(f);
    }

    @qa2(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T t, float f) {
        t.setScaleX(f);
    }

    @qa2(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T t, float f) {
        t.setScaleY(f);
    }

    @qa2(name = "screenReaderFocusable")
    public void setScreenReaderFocusable(T t, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            t.setScreenReaderFocusable(z);
        }
    }

    @qa2(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            t.setOutlineAmbientShadowColor(i);
            t.setOutlineSpotShadowColor(i);
        }
    }

    @qa2(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t, boolean z) {
    }

    @qa2(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t, boolean z) {
    }

    @qa2(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t, boolean z) {
    }

    @qa2(name = "testID")
    public void setTestId(T t, String str) {
        t.setTag(R.id.react_test_id, str);
        t.setTag(str);
    }

    @qa2(name = "onTouchCancel")
    public void setTouchCancel(T t, boolean z) {
    }

    @qa2(name = "onTouchEnd")
    public void setTouchEnd(T t, boolean z) {
    }

    @qa2(name = "onTouchMove")
    public void setTouchMove(T t, boolean z) {
    }

    @qa2(name = "onTouchStart")
    public void setTouchStart(T t, boolean z) {
    }

    @qa2(name = "transform")
    public void setTransform(T t, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(R.id.transform), readableArray)) {
            return;
        }
        t.setTag(R.id.transform, readableArray);
        t.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    @qa2(name = "transformOrigin")
    public void setTransformOrigin(T t, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(R.id.transform_origin), readableArray)) {
            return;
        }
        t.setTag(R.id.transform_origin, readableArray);
        t.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x00e0, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x025d, code lost:
    
        if (r4.equals("rotate") == false) goto L70;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:171:0x0081. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTransformProperty(T r126, com.facebook.react.bridge.ReadableArray r127, com.facebook.react.bridge.ReadableArray r128) {
        /*
            Method dump skipped, instructions count: 2290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.BaseViewManager.setTransformProperty(android.view.View, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableArray):void");
    }

    @qa2(defaultFloat = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER, name = "translateX")
    @Deprecated
    public void setTranslateX(T t, float f) {
        t.setTranslationX(jo0.c0(f));
    }

    @qa2(defaultFloat = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER, name = "translateY")
    @Deprecated
    public void setTranslateY(T t, float f) {
        t.setTranslationY(jo0.c0(f));
    }

    @qa2(name = "accessibilityState")
    public void setViewState(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            resetDisabledFromAccessibilityState(t);
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t.setTag(R.id.accessibility_state_expanded, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean isSelected = t.isSelected();
            boolean z = readableMap.getBoolean("selected");
            t.setSelected(z);
            if (t.isAccessibilityFocused() && isSelected && !z) {
                t.announceForAccessibility(t.getContext().getString(R.string.state_unselected_description));
            }
        } else {
            t.setSelected(false);
        }
        t.setTag(R.id.accessibility_state, readableMap);
        if (!readableMap.hasKey("disabled") || readableMap.isNull("disabled")) {
            resetDisabledFromAccessibilityState(t);
        } else {
            boolean z2 = readableMap.getBoolean("disabled");
            t.setEnabled(!z2);
            t.setTag(R.id.accessibility_state_disabled, Boolean.valueOf(z2));
        }
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            if (nextKey.equals(STATE_BUSY) || nextKey.equals(STATE_EXPANDED) || (nextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t);
                return;
            } else if (t.isAccessibilityFocused()) {
                t.sendAccessibilityEvent(1);
            }
        }
    }

    @qa2(name = "zIndex")
    public void setZIndex(T t, float f) {
    }

    public void updateViewAccessibility(T t) {
        boolean isFocusable = t.isFocusable();
        int importantForAccessibility = t.getImportantForAccessibility();
        Map map = a62.u;
        if (tc3.f(t) != null) {
            return;
        }
        if (t.getTag(R.id.accessibility_role) == null && t.getTag(R.id.accessibility_state) == null && t.getTag(R.id.accessibility_actions) == null && t.getTag(R.id.react_test_id) == null && t.getTag(R.id.accessibility_collection_item) == null && t.getTag(R.id.accessibility_links) == null && t.getTag(R.id.role) == null) {
            return;
        }
        tc3.p(t, new a62(importantForAccessibility, t, isFocusable));
    }
}
