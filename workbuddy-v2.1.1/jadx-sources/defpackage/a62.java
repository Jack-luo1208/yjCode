package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class a62 extends pf0 {
    public static final Map u = tj1.n0(new Pair("activate", Integer.valueOf(u1.g.a())), new Pair("longpress", Integer.valueOf(u1.h.a())), new Pair("increment", Integer.valueOf(u1.i.a())), new Pair("decrement", Integer.valueOf(u1.j.a())), new Pair("expand", Integer.valueOf(u1.k.a())), new Pair("collapse", Integer.valueOf(u1.l.a())));
    public static int v = 1056964608;
    public static final HashMap w = new HashMap();
    public final View q;
    public final z52 r;
    public final HashMap s;
    public View t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a62(int i, View view, boolean z) {
        super(view);
        view.getClass();
        this.q = view;
        this.r = new z52();
        this.s = new HashMap();
        view.setFocusable(z);
        view.setImportantForAccessibility(i);
    }

    @Override // defpackage.pf0, defpackage.j1
    public tw2 b(View view) {
        view.getClass();
        return null;
    }

    @Override // defpackage.j1
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        view.getClass();
        accessibilityEvent.getClass();
        super.c(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int asInt = dynamic.asInt();
                int asInt2 = dynamic2.asInt();
                int asInt3 = dynamic3.asInt();
                if (asInt3 <= asInt || asInt2 < asInt || asInt3 < asInt2) {
                    return;
                }
                accessibilityEvent.setItemCount(asInt3 - asInt);
                accessibilityEvent.setCurrentItemIndex(asInt2);
            }
        }
    }

    @Override // defpackage.pf0, defpackage.j1
    public void d(View view, b2 b2Var) {
        String str;
        int intValue;
        view.getClass();
        AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
        super.d(view, b2Var);
        if (view.getTag(R.id.accessibility_state_expanded) != null) {
            Object tag = view.getTag(R.id.accessibility_state_expanded);
            tag.getClass();
            b2Var.a(((Boolean) tag).booleanValue() ? 524288 : 262144);
        }
        x52.h.getClass();
        x52 m = is1.m(view);
        String str2 = (String) view.getTag(R.id.accessibility_hint);
        if (m != null) {
            Context context = view.getContext();
            context.getClass();
            aq1.m0(b2Var, m, context);
        }
        if (str2 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityNodeInfo.setTooltipText(str2);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", str2);
            }
        }
        Object tag2 = view.getTag(R.id.labelled_by);
        if (tag2 != null) {
            View rootView = view.getRootView();
            rootView.getClass();
            View a = s72.a(rootView, (String) tag2);
            this.t = a;
            if (a != null) {
                accessibilityNodeInfo.setLabeledBy(a);
            }
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_state);
        if (readableMap != null) {
            ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                Dynamic dynamic = readableMap.getDynamic(nextKey);
                if (a21.h(nextKey, "selected") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setSelected(dynamic.asBoolean());
                } else if (a21.h(nextKey, "disabled") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setEnabled(!dynamic.asBoolean());
                } else if (a21.h(nextKey, "checked") && dynamic.getType() == ReadableType.Boolean) {
                    boolean asBoolean = dynamic.asBoolean();
                    accessibilityNodeInfo.setCheckable(true);
                    accessibilityNodeInfo.setChecked(asBoolean);
                }
            }
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.accessibility_actions);
        ReadableMap readableMap2 = (ReadableMap) view.getTag(R.id.accessibility_collection_item);
        if (readableMap2 != null) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        if (readableArray != null) {
            int size = readableArray.size();
            for (int i = 0; i < size; i++) {
                ReadableMap map = readableArray.getMap(i);
                if (map == null || !map.hasKey("name")) {
                    ya.i("Unknown accessibility action.");
                    return;
                }
                String string = map.getString("name");
                if (map.hasKey("label")) {
                    str = map.getString("label");
                    f73.i(str);
                } else {
                    str = "";
                }
                Integer num = (Integer) u.get(string);
                if (num != null) {
                    intValue = num.intValue();
                } else {
                    HashMap hashMap = w;
                    Object obj = hashMap.get(string);
                    if (obj == null) {
                        int i2 = v;
                        v = i2 + 1;
                        obj = Integer.valueOf(i2);
                        hashMap.put(string, obj);
                    }
                    intValue = ((Number) obj).intValue();
                }
                this.s.put(Integer.valueOf(intValue), string);
                b2Var.b(new u1(intValue, str));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey("max")) {
            Dynamic dynamic2 = readableMap3.getDynamic("min");
            Dynamic dynamic3 = readableMap3.getDynamic("now");
            Dynamic dynamic4 = readableMap3.getDynamic("max");
            ReadableType type = dynamic2.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic3.getType() == readableType && dynamic4.getType() == readableType) {
                int asInt = dynamic2.asInt();
                int asInt2 = dynamic3.asInt();
                int asInt3 = dynamic4.asInt();
                if (asInt3 > asInt && asInt2 >= asInt && asInt3 >= asInt2) {
                    accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, asInt, asInt3, asInt2));
                }
            }
        }
        String str3 = (String) view.getTag(R.id.react_test_id);
        if (str3 != null) {
            accessibilityNodeInfo.setViewIdResourceName(str3);
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        boolean z = contentDescription == null || contentDescription.length() == 0;
        CharSequence h = b2Var.h();
        boolean z2 = z && (h == null || h.length() == 0);
        boolean z3 = (readableArray == null && readableMap == null && tag2 == null && m == null) ? false : true;
        if (z2 && z3) {
            b2Var.m(aq1.F(view, b2Var));
        }
    }

    @Override // defpackage.j1
    public boolean g(View view, int i, Bundle bundle) {
        view.getClass();
        if (i == 524288) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.FALSE);
        }
        if (i == 262144) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.TRUE);
        }
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.s;
        if (!hashMap.containsKey(valueOf)) {
            return super.g(view, i, bundle);
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("actionName", (String) hashMap.get(Integer.valueOf(i)));
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        if (reactContext.hasActiveReactInstance()) {
            int id = view.getId();
            int C = a21.C(reactContext);
            UIManager E = a21.E(reactContext);
            if (E != null) {
                E.getEventDispatcher().a(new gc2(createMap, C, id));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        x52 x52Var = (x52) view.getTag(R.id.accessibility_role);
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (x52Var != x52.n || (i != u1.i.a() && i != u1.j.a())) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            z52 z52Var = this.r;
            if (z52Var.hasMessages(1, view)) {
                z52Var.removeMessages(1, view);
            }
            Message obtainMessage = z52Var.obtainMessage(1, view);
            obtainMessage.getClass();
            z52Var.sendMessageDelayed(obtainMessage, 200L);
        }
        return super.g(view, i, bundle);
    }

    @Override // defpackage.pf0
    public int n(float f, float f2) {
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.pf0
    public void o(ArrayList arrayList) {
    }

    @Override // defpackage.pf0
    public boolean s(int i, int i2) {
        return false;
    }

    @Override // defpackage.pf0
    public void u(int i, b2 b2Var) {
        b2Var.m("");
        b2Var.j(new Rect(0, 0, 1, 1));
    }

    public final of0 y(View view) {
        view.getClass();
        return (of0) super.b(view);
    }
}
