package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.facebook.react.uimanager.ViewManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.clipboard.ClipboardFileProvider;
import expo.modules.kotlin.records.Record;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class aq1 {
    public static boolean h = false;
    public static final kc0 i = new kc0("CLOSED", 2);
    public static final v21 j = new v21();
    public static final u21 k = new u21();
    public static final Object l = new Object();
    public static Method m = null;
    public static boolean n = false;
    public static boolean o = false;
    public static boolean p = false;
    public static boolean q = false;
    public static boolean r = true;
    public static Field s;
    public static boolean t;

    public static String[] A() {
        ArrayList arrayList = new ArrayList();
        for (Locale locale : Locale.getAvailableLocales()) {
            arrayList.add(locale.toLanguageTag());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static void A0(pm2 pm2Var, Activity activity, ReactContext reactContext) {
        Integer screenOrientation;
        if (o && activity != null) {
            pm2 w = w(pm2Var, om2.h);
            activity.setRequestedOrientation((w == null || (screenOrientation = w.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
        }
        if (p) {
            n0(pm2Var, activity, reactContext);
            k0(pm2Var, activity);
        }
        if (q) {
            l0(pm2Var, activity);
        }
    }

    public static Set B() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final boolean B0(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(gy2.B0(str2, "?", ""))) {
            return true;
        }
        if (str2.endsWith("?") && str.concat("?").equals(str2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(str);
        sb.append(")?");
        return sb.toString().equals(str2);
    }

    public static final sn C(pw pwVar) {
        if (!(pwVar instanceof g80)) {
            return new sn(1, pwVar);
        }
        sn l2 = ((g80) pwVar).l();
        if (l2 != null) {
            if (!l2.C()) {
                l2 = null;
            }
            if (l2 != null) {
                return l2;
            }
        }
        return new sn(2, pwVar);
    }

    public static final void C0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, Float f, Integer num4, Boolean bool) {
        bottomSheetBehavior.J = false;
        bottomSheetBehavior.L(false);
        if (num != null) {
            bottomSheetBehavior.P(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.O(num2.intValue());
        }
        if (f != null) {
            bottomSheetBehavior.M(f.floatValue());
        }
        if (num4 != null) {
            bottomSheetBehavior.K(num4.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.l = num3.intValue();
        }
        if (bool != null) {
            bottomSheetBehavior.n = bool.booleanValue();
        }
    }

    public static lr D(Context context, String str) {
        lr lrVar;
        HashMap hashMap = ClipboardFileProvider.k;
        synchronized (hashMap) {
            try {
                lrVar = (lr) hashMap.get(str);
                if (lrVar == null) {
                    try {
                        try {
                            lrVar = a0(context, str);
                            hashMap.put(str, lrVar);
                        } catch (IOException e) {
                            throw new IllegalArgumentException("Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data", e);
                        }
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lrVar;
    }

    public static /* synthetic */ void D0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Float f, Integer num3, Boolean bool, int i2) {
        Integer num4 = (i2 & 1) != 0 ? null : 3;
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            f = null;
        }
        if ((i2 & 16) != 0) {
            num3 = null;
        }
        Boolean bool2 = (i2 & 32) != 0 ? null : bool;
        C0(bottomSheetBehavior, num4, num, num2, f, num3, bool2);
    }

    public static final BitmapDrawable E(MaterialToolbar materialToolbar, Drawable drawable) {
        Bitmap bitmap;
        drawable.getClass();
        int applyDimension = (int) TypedValue.applyDimension(1, 24.0f, materialToolbar.getResources().getDisplayMetrics());
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i2 = (intrinsicWidth <= 0 || intrinsicHeight <= 0) ? applyDimension : (int) (applyDimension * (intrinsicWidth / intrinsicHeight));
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null) {
                ya.i("bitmap is null");
                return null;
            }
            bitmap = (i2 == bitmapDrawable.getBitmap().getWidth() && applyDimension == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i2, applyDimension, true);
        } else {
            Rect bounds = drawable.getBounds();
            int i3 = bounds.left;
            int i4 = bounds.top;
            int i5 = bounds.right;
            int i6 = bounds.bottom;
            Bitmap createBitmap = Bitmap.createBitmap(i2, applyDimension, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, i2, applyDimension);
            drawable.draw(new Canvas(createBitmap));
            drawable.setBounds(i3, i4, i5, i6);
            bitmap = createBitmap;
        }
        bitmap.setDensity(materialToolbar.getResources().getDisplayMetrics().densityDpi);
        Resources resources = materialToolbar.getResources();
        resources.getClass();
        return new BitmapDrawable(resources, bitmap);
    }

    public static final void E0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, Boolean bool) {
        bottomSheetBehavior.J = false;
        bottomSheetBehavior.L(true);
        if (num != null) {
            bottomSheetBehavior.P(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.O(num2.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.l = num3.intValue();
        }
        if (bool != null) {
            bottomSheetBehavior.n = bool.booleanValue();
        }
    }

    public static CharSequence F(View view, b2 b2Var) {
        b2 b2Var2;
        CharSequence F;
        view.getClass();
        if (b2Var == null) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            b2Var2 = new b2(obtain);
            try {
                WeakHashMap weakHashMap = tc3.a;
                view.onInitializeAccessibilityNodeInfo(obtain);
            } catch (NullPointerException unused) {
                b2Var2 = null;
            }
        } else {
            b2Var2 = new b2(AccessibilityNodeInfo.obtain(b2Var.a));
        }
        if (b2Var2 != null) {
            CharSequence contentDescription = b2Var2.a.getContentDescription();
            CharSequence h2 = b2Var2.h();
            boolean z = h2 == null || h2.length() == 0;
            boolean z2 = view instanceof EditText;
            StringBuilder sb = new StringBuilder();
            if (contentDescription != null && contentDescription.length() != 0 && (!z2 || z)) {
                sb.append(contentDescription);
                return sb;
            }
            if (!z) {
                sb.append(h2);
                return sb;
            }
            if (view instanceof ViewGroup) {
                StringBuilder sb2 = new StringBuilder();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                    b2 b2Var3 = new b2(obtain2);
                    WeakHashMap weakHashMap2 = tc3.a;
                    childAt.onInitializeAccessibilityNodeInfo(obtain2);
                    if (M(childAt, b2Var3) && !L(childAt, b2Var3) && (F = F(childAt, null)) != null && F.length() != 0) {
                        sb2.append(((Object) F) + ", ");
                    }
                }
                int length = sb2.length();
                if (length > 0) {
                    sb2.delete(length - 2, length);
                }
                return sb2.toString();
            }
        }
        return null;
    }

    public static /* synthetic */ void F0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Boolean bool, int i2) {
        Integer num3 = (i2 & 1) != 0 ? null : 3;
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            bool = null;
        }
        E0(bottomSheetBehavior, num3, num, num2, bool);
    }

    public static final void H(vx vxVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = yx.a.iterator();
        while (it.hasNext()) {
            try {
                ((o4) it.next()).y(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    f73.b(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            f73.b(th, new q60(vxVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final LinkedHashMap I(nd3 nd3Var) {
        return tj1.p0(t83.c, tj1.n0(new Pair("ViewManagerNames", new ArrayList(((l) nd3Var).x())), new Pair("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    public static final LinkedHashMap J(List list, Map map, Map map2) {
        list.getClass();
        Map map3 = t83.c;
        map3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map3);
        Map map4 = t83.a;
        Map map5 = t83.b;
        if (map != null) {
            map.putAll(map4);
        }
        if (map2 != null) {
            map2.putAll(map5);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ViewManager viewManager = (ViewManager) it.next();
            String name = viewManager.getName();
            name.getClass();
            LinkedHashMap K = K(viewManager, map, map2);
            if (!K.isEmpty()) {
                linkedHashMap.put(name, K);
            }
        }
        linkedHashMap.put("genericBubblingEventTypes", map4);
        linkedHashMap.put("genericDirectEventTypes", map5);
        return linkedHashMap;
    }

    public static final LinkedHashMap K(ViewManager viewManager, Map map, Map map2) {
        v92 v92Var = ir0.d;
        viewManager.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (v92Var.useFabricInterop()) {
                exportedCustomBubblingEventTypeConstants = O(exportedCustomBubblingEventTypeConstants);
            }
            f0(map, exportedCustomBubblingEventTypeConstants);
            f0(exportedCustomBubblingEventTypeConstants, null);
            linkedHashMap.put("bubblingEventTypes", exportedCustomBubblingEventTypeConstants);
        }
        Map<String, Object> exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        viewManager.getName().getClass();
        if (exportedCustomDirectEventTypeConstants != null) {
            if (v92Var.useFabricInterop()) {
                exportedCustomDirectEventTypeConstants = O(exportedCustomDirectEventTypeConstants);
            }
            f0(map2, exportedCustomDirectEventTypeConstants);
            f0(exportedCustomDirectEventTypeConstants, null);
            linkedHashMap.put("directEventTypes", exportedCustomDirectEventTypeConstants);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    public static boolean L(View view, b2 b2Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
        if (!accessibilityNodeInfo.isVisibleToUser()) {
            return false;
        }
        if (!(Build.VERSION.SDK_INT >= 28 ? accessibilityNodeInfo.isScreenReaderFocusable() : b2Var.f(1)) && !accessibilityNodeInfo.isClickable() && !accessibilityNodeInfo.isLongClickable() && !accessibilityNodeInfo.isFocusable()) {
            ArrayList d = b2Var.d();
            if (d.isEmpty()) {
                return false;
            }
            Iterator it = d.iterator();
            while (it.hasNext()) {
                u1 u1Var = (u1) it.next();
                if (!a21.h(u1Var, u1.g) && !a21.h(u1Var, u1.h) && !a21.h(u1Var, u1.e)) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean M(View view, b2 b2Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
        WeakHashMap weakHashMap = tc3.a;
        int importantForAccessibility = view.getImportantForAccessibility();
        if (importantForAccessibility != 4 && (importantForAccessibility != 2 || accessibilityNodeInfo.getChildCount() > 0)) {
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if ((collectionInfo != null ? new a2(collectionInfo) : null) == null) {
                CharSequence h2 = b2Var.h();
                if (h2 != null && h2.length() != 0) {
                    return true;
                }
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (contentDescription != null && contentDescription.length() != 0) {
                    return true;
                }
                CharSequence hintText = Build.VERSION.SDK_INT >= 26 ? accessibilityNodeInfo.getHintText() : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY");
                if (hintText != null && hintText.length() != 0) {
                    return true;
                }
            }
            CharSequence b = Build.VERSION.SDK_INT >= 30 ? v1.b(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
            if ((b != null && b.length() != 0) || accessibilityNodeInfo.isCheckable()) {
                return true;
            }
            AccessibilityNodeInfo.RangeInfo rangeInfo = accessibilityNodeInfo.getRangeInfo();
            a2 a2Var = rangeInfo != null ? new a2(rangeInfo) : null;
            if (a2Var != null) {
                AccessibilityNodeInfo.RangeInfo rangeInfo2 = (AccessibilityNodeInfo.RangeInfo) a2Var.a;
                float max = rangeInfo2.getMax();
                float min = rangeInfo2.getMin();
                float current = rangeInfo2.getCurrent();
                if (max - min > 0.0f && current >= min && current <= max) {
                    return true;
                }
            }
            if (accessibilityNodeInfo.isCheckable()) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt != null) {
                        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
                        b2 b2Var2 = new b2(obtain);
                        WeakHashMap weakHashMap2 = tc3.a;
                        childAt.onInitializeAccessibilityNodeInfo(obtain);
                        if (obtain.isVisibleToUser() && !L(childAt, b2Var2) && M(childAt, b2Var2)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String[] N(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String[] A = A();
        for (String str : strArr) {
            jh1 l2 = bq1.l(str);
            l2.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(l2.a);
            builder.clearExtensions();
            String d = d(builder.build().toLanguageTag(), A);
            if (d != null && !d.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static Map O(Map map) {
        String concat;
        HashSet hashSet = new HashSet();
        for (String str : map.keySet()) {
            if (!gy2.D0(str, "top", false)) {
                hashSet.add(str);
            }
        }
        if (!(map instanceof HashMap)) {
            map = new HashMap(map);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Object obj = map.get(str2);
            if (obj == null) {
                w82.r("Required value was null.");
                return null;
            }
            if (gy2.D0(str2, "on", false)) {
                concat = str2.substring(2);
            } else {
                String substring = str2.substring(0, 1);
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = substring.toUpperCase(locale);
                upperCase.getClass();
                concat = upperCase.concat(str2.substring(1));
            }
            map.put("top".concat(concat), obj);
        }
        return map;
    }

    public static final LinkedHashMap P(xu0 xu0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = xu0Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String h2 = xu0Var.h(i2);
            if (linkedHashMap.containsKey(h2)) {
                linkedHashMap.put(h2, linkedHashMap.get(h2) + ", " + xu0Var.m(i2));
            } else {
                linkedHashMap.put(h2, xu0Var.m(i2));
            }
        }
        return linkedHashMap;
    }

    public static void Q(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final void R(ReactApplicationContext reactApplicationContext, int i2, String str, WritableMap writableMap, byte[] bArr) {
        writableMap.getClass();
        bArr.getClass();
        String encodeToString = Base64.encodeToString(bArr, 2);
        encodeToString.getClass();
        InspectorNetworkReporter.maybeStoreResponseBody(str, encodeToString, true);
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            createArray.pushInt(i2);
            createArray.pushMap(writableMap);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", createArray);
        }
    }

    public static final void S(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, String str3) {
        str3.getClass();
        InspectorNetworkReporter.maybeStoreResponseBody(str, str2 == null ? "" : str2, str3.equals("base64"));
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.add(str2);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", createArray);
        }
    }

    public static final void X(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, Throwable th) {
        str.getClass();
        InspectorNetworkReporter.reportRequestFailed(str, false);
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.add(str2);
            if (a21.h(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", createArray);
        }
    }

    public static final void Y(ReactApplicationContext reactApplicationContext, int i2, String str, long j2) {
        InspectorNetworkReporter.reportResponseEnd(str, j2);
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(i2);
            readableArrayBuilder.addNull();
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", createArray);
        }
    }

    public static final void Z(ReactApplicationContext reactApplicationContext, int i2, String str, String str2, int i3, Map map, long j2) {
        str.getClass();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        InspectorNetworkReporter.reportResponseStart(str, str2 == null ? "" : str2, i3, map, j2);
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            createArray.pushInt(i2);
            createArray.pushInt(i3);
            createArray.pushMap(Arguments.fromBundle(bundle));
            createArray.pushString(str2);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", createArray);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static lr a0(Context context, String str) {
        File file;
        lr lrVar = new lr(str);
        PackageManager packageManager = context.getPackageManager();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 128);
        if (resolveContentProvider == null) {
            ya.i("Couldn't find meta-data for provider with authority ".concat(str));
            return null;
        }
        XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(packageManager, "expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS");
        if (loadXmlMetaData == null) {
            ya.i("Missing expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data");
            return null;
        }
        while (true) {
            int next = loadXmlMetaData.next();
            if (next == 1) {
                return lrVar;
            }
            if (next == 2) {
                String name = loadXmlMetaData.getName();
                name.getClass();
                switch (name.hashCode()) {
                    case -1642807877:
                        if (name.equals("files-path")) {
                            file = context.getFilesDir();
                            break;
                        }
                        file = null;
                        break;
                    case -1360690478:
                        if (name.equals("external-cache-path")) {
                            File[] externalCacheDirs = context.getExternalCacheDirs();
                            externalCacheDirs.getClass();
                            if (externalCacheDirs.length == 0) {
                                externalCacheDirs = null;
                            }
                            if (externalCacheDirs != null) {
                                file = externalCacheDirs[0];
                                break;
                            }
                        }
                        file = null;
                        break;
                    case -913292752:
                        if (name.equals("root-path")) {
                            file = ClipboardFileProvider.j;
                            break;
                        }
                        file = null;
                        break;
                    case -50149145:
                        if (name.equals("external-path")) {
                            file = Environment.getExternalStorageDirectory();
                            break;
                        }
                        file = null;
                        break;
                    case -17221744:
                        if (name.equals("cache-path")) {
                            file = context.getCacheDir();
                            break;
                        }
                        file = null;
                        break;
                    case 1308690685:
                        if (name.equals("external-files-path")) {
                            File[] externalFilesDirs = context.getExternalFilesDirs(null);
                            externalFilesDirs.getClass();
                            if (externalFilesDirs.length == 0) {
                                externalFilesDirs = null;
                            }
                            if (externalFilesDirs != null) {
                                file = externalFilesDirs[0];
                                break;
                            }
                        }
                        file = null;
                        break;
                    default:
                        file = null;
                        break;
                }
                if (file != null) {
                    String attributeValue = loadXmlMetaData.getAttributeValue(null, "name");
                    String attributeValue2 = loadXmlMetaData.getAttributeValue(null, "path");
                    File file2 = ClipboardFileProvider.j;
                    String str2 = new String[]{attributeValue2}[0];
                    if (str2 != null) {
                        file = new File(file, str2);
                    }
                    if (attributeValue != null && !TextUtils.isEmpty(attributeValue)) {
                        try {
                            lrVar.b.put(attributeValue, file.getCanonicalFile());
                        } catch (IOException e) {
                            throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        ya.i("Name must not be empty");
        return null;
    }

    public static final boolean b0(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static final void c0(WritableArray writableArray, Object obj) {
        writableArray.getClass();
        if (obj == null || (obj instanceof Unit)) {
            writableArray.pushNull();
            return;
        }
        if (obj instanceof ReadableArray) {
            writableArray.pushArray((ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableArray.pushMap((ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableArray.pushString((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableArray.pushInt(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableArray.pushLong(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableArray.pushDouble(((Number) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            writableArray.pushBoolean(((Boolean) obj).booleanValue());
        } else {
            ya.s(obj.getClass(), "' to WritableArray", "Could not put '");
        }
    }

    public static String d(String str, String[] strArr) {
        while (Arrays.asList(strArr).indexOf(str) <= -1) {
            int lastIndexOf = str.lastIndexOf("-");
            if (lastIndexOf < 0) {
                return "";
            }
            if (lastIndexOf >= 2 && str.charAt(lastIndexOf - 2) == '-') {
                lastIndexOf -= 2;
            }
            str = str.substring(0, lastIndexOf);
        }
        return str;
    }

    public static final void d0(WritableMap writableMap, String str, Object obj) {
        writableMap.getClass();
        str.getClass();
        if (obj == null || (obj instanceof Unit)) {
            writableMap.putNull(str);
            return;
        }
        if (obj instanceof ReadableArray) {
            writableMap.putArray(str, (ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableMap.putMap(str, (ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableMap.putLong(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableMap.putDouble(str, ((Number) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
        } else {
            ya.s(obj.getClass(), "' to WritableMap", "Could not put '");
        }
    }

    public static Object e(String str, Object obj) {
        HashMap hashMap = (HashMap) obj;
        if (!hashMap.containsKey(str)) {
            return j;
        }
        Object obj2 = hashMap.get(str);
        return obj2 == null ? k : obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.um f(defpackage.x91 r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq1.f(x91, boolean):um");
    }

    public static void f0(Map map, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (obj != null && f73.L(value) && f73.L(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap hashMap = new HashMap((Map) obj);
                    map.replace(str, f73.e(hashMap));
                    obj = hashMap;
                }
                Map e = f73.e(obj);
                value.getClass();
                f0(e, f73.e(value));
            } else {
                map.put(str, value);
            }
        }
    }

    public static final String g0(gp1 gp1Var) {
        gp1Var.getClass();
        String b = gp1Var.b();
        b.getClass();
        if (!bb1.a.contains(b)) {
            int i2 = 0;
            while (true) {
                if (i2 < b.length()) {
                    char charAt = b.charAt(i2);
                    if (!Character.isLetterOrDigit(charAt) && charAt != '_') {
                        break;
                    }
                    i2++;
                } else if (b.length() != 0 && Character.isJavaIdentifierStart(b.codePointAt(0))) {
                    String b2 = gp1Var.b();
                    b2.getClass();
                    return b2;
                }
            }
        }
        String b3 = gp1Var.b();
        b3.getClass();
        return "`".concat(b3).concat("`");
    }

    public static final String h0(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gp1 gp1Var = (gp1) it.next();
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(g0(gp1Var));
        }
        return sb.toString();
    }

    public static final String i(ov1 ov1Var) {
        jp0 jp0Var;
        jp0[] jp0VarArr = ov1Var.b;
        String str = ov1Var.a;
        int length = jp0VarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                jp0Var = null;
                break;
            }
            jp0Var = jp0VarArr[i2];
            if (((Class) jp0Var.i).equals(expo.modules.kotlin.records.Field.class)) {
                break;
            }
            i2++;
        }
        if (jp0Var == null) {
            return null;
        }
        Object orDefault = ((Map) jp0Var.j).getOrDefault("key", str);
        orDefault.getClass();
        String str2 = (String) orDefault;
        return str2.length() == 0 ? str : str2;
    }

    public static final String i0(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str3.getClass();
        if (!gy2.D0(str, str2, false) || !gy2.D0(str3, str4, false)) {
            return null;
        }
        String substring = str.substring(str2.length());
        String substring2 = str3.substring(str4.length());
        String concat = str5.concat(substring);
        if (substring.equals(substring2)) {
            return concat;
        }
        if (B0(substring, substring2)) {
            return concat.concat("!");
        }
        return null;
    }

    public static jp0 j(String[] strArr) {
        jp0 jp0Var = new jp0(12);
        for (String str : strArr) {
            jh1 l2 = bq1.l(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            l2.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(l2.a);
            builder.clearExtensions();
            boolean[] zArr = new boolean[1];
            ULocale acceptLanguage = ULocale.acceptLanguage(new ULocale[]{builder.build()}, availableLocales, zArr);
            if (zArr[0] || acceptLanguage == null) {
                acceptLanguage = null;
            }
            if (acceptLanguage != null) {
                jp0Var.i = new jh1(acceptLanguage);
                jp0Var.j = l2.b();
                return jp0Var;
            }
        }
        jp0Var.i = new jh1(ULocale.getDefault(ULocale.Category.FORMAT));
        return jp0Var;
    }

    public static final int j0(qp2 qp2Var, int i2) {
        int i3;
        int[] iArr = qp2Var.m;
        int i4 = i2 + 1;
        int length = qp2Var.l.length;
        iArr.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int i7 = iArr[i3];
                if (i7 >= i4) {
                    if (i7 <= i4) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = (-i6) - 1;
                break;
            }
        }
        return i3 >= 0 ? i3 : ~i3;
    }

    public static String[] k(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            jh1 l2 = bq1.l(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            l2.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(l2.a);
            builder.clearExtensions();
            ULocale[] uLocaleArr = {builder.build()};
            boolean[] zArr = new boolean[1];
            ULocale acceptLanguage = ULocale.acceptLanguage(uLocaleArr, availableLocales, zArr);
            if (zArr[0] || acceptLanguage == null) {
                acceptLanguage = null;
            }
            if (acceptLanguage != null) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static void k0(pm2 pm2Var, Activity activity) {
        Boolean bool;
        if (activity == null) {
            return;
        }
        pm2 w = w(pm2Var, om2.j);
        boolean booleanValue = (w == null || (bool = w.N) == null) ? false : bool.booleanValue();
        Window window = activity.getWindow();
        UiThreadUtil.runOnUiThread(new b41(booleanValue, new uz1(window, window.getDecorView()), 3));
    }

    public static void l(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        w82.a();
    }

    public static void l0(pm2 pm2Var, Activity activity) {
        Boolean bool;
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        pm2 w = w(pm2Var, om2.k);
        if (!((w == null || (bool = w.O) == null) ? false : bool.booleanValue())) {
            uz1 uz1Var = new uz1(window.getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            (i2 >= 35 ? new ai3(window, uz1Var) : i2 >= 30 ? new zh3(window, uz1Var) : i2 >= 26 ? new yh3(window, uz1Var) : new xh3(window, uz1Var)).Y(2);
        } else {
            uz1 uz1Var2 = new uz1(window.getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            f73 ai3Var = i3 >= 35 ? new ai3(window, uz1Var2) : i3 >= 30 ? new zh3(window, uz1Var2) : i3 >= 26 ? new yh3(window, uz1Var2) : new xh3(window, uz1Var2);
            ai3Var.E(2);
            ai3Var.X();
        }
    }

    public static void m(String str, boolean z) {
        if (z) {
            return;
        }
        ya.i(str);
    }

    public static void m0(b2 b2Var, x52 x52Var, Context context) {
        x52.h.getClass();
        b2Var.k(is1.t(x52Var));
        int ordinal = x52Var.ordinal();
        if (ordinal == 1) {
            b2Var.l(true);
            return;
        }
        if (ordinal == 25) {
            b2Var.o(context.getString(R.string.rn_tab_description));
            return;
        }
        if (ordinal == 39) {
            b2Var.o(context.getString(R.string.toolbar_description));
            return;
        }
        if (ordinal == 3) {
            b2Var.l(true);
            b2Var.a.setCheckable(true);
            return;
        }
        if (ordinal == 4) {
            b2Var.o(context.getString(R.string.link_description));
            return;
        }
        if (ordinal == 6) {
            b2Var.o(context.getString(R.string.image_description));
            return;
        }
        if (ordinal == 7) {
            b2Var.o(context.getString(R.string.imagebutton_description));
            b2Var.l(true);
            return;
        }
        if (ordinal == 27) {
            b2Var.o(context.getString(R.string.tablist_description));
            return;
        }
        if (ordinal == 28) {
            b2Var.o(context.getString(R.string.timer_description));
            return;
        }
        switch (ordinal) {
            case 11:
                b2Var.o(context.getString(R.string.summary_description));
                break;
            case 12:
                b2Var.n(true);
                break;
            case 13:
                b2Var.o(context.getString(R.string.alert_description));
                break;
            default:
                switch (ordinal) {
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        b2Var.o(context.getString(R.string.combobox_description));
                        break;
                    case 16:
                        b2Var.o(context.getString(R.string.menu_description));
                        break;
                    case 17:
                        b2Var.o(context.getString(R.string.menubar_description));
                        break;
                    case 18:
                        b2Var.o(context.getString(R.string.menuitem_description));
                        break;
                    case 19:
                        b2Var.o(context.getString(R.string.progressbar_description));
                        break;
                    default:
                        switch (ordinal) {
                            case 21:
                                b2Var.o(context.getString(R.string.radiogroup_description));
                                break;
                            case 22:
                                b2Var.o(context.getString(R.string.scrollbar_description));
                                break;
                            case 23:
                                b2Var.o(context.getString(R.string.spinbutton_description));
                                break;
                        }
                }
        }
    }

    public static void n(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        ya.i(y(str, objArr));
    }

    public static void n0(pm2 pm2Var, Activity activity, ReactContext reactContext) {
        String str;
        if (activity == null || reactContext == null) {
            return;
        }
        pm2 w = w(pm2Var, om2.i);
        if (w == null || (str = w.getStatusBarStyle()) == null) {
            str = "light";
        }
        UiThreadUtil.runOnUiThread(new xn2(activity, str, 0));
    }

    public static void o(String str, Object obj) {
        if (obj != null) {
            return;
        }
        ya.v(str);
    }

    public static void p(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static final WritableArray p0(Collection collection, jj1 jj1Var) {
        collection.getClass();
        jj1Var.getClass();
        WritableArray createArray = Arguments.createArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c0(createArray, is1.v(it.next(), jj1Var));
        }
        return createArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean q(defpackage.pm2 r3, defpackage.om2 r4) {
        /*
            int r4 = r4.ordinal()
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L2d
            if (r4 == r1) goto L26
            r2 = 2
            if (r4 == r2) goto L21
            r2 = 3
            if (r4 == r2) goto L1c
            r2 = 4
            if (r4 != r2) goto L18
            java.lang.Boolean r3 = r3.O
            if (r3 == 0) goto L34
            goto L33
        L18:
            defpackage.ka1.a()
            return r0
        L1c:
            java.lang.Boolean r3 = r3.x
            if (r3 == 0) goto L34
            goto L33
        L21:
            java.lang.Boolean r3 = r3.N
            if (r3 == 0) goto L34
            goto L33
        L26:
            java.lang.String r3 = r3.getStatusBarStyle()
            if (r3 == 0) goto L34
            goto L33
        L2d:
            java.lang.Integer r3 = r3.getScreenOrientation()
            if (r3 == 0) goto L34
        L33:
            return r1
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq1.q(pm2, om2):boolean");
    }

    public static final WritableArray q0(Pair pair, jj1 jj1Var) {
        pair.getClass();
        jj1Var.getClass();
        WritableArray createArray = Arguments.createArray();
        Object v = is1.v(pair.h, jj1Var);
        Object v2 = is1.v(pair.i, jj1Var);
        c0(createArray, v);
        c0(createArray, v2);
        return createArray;
    }

    public static pm2 r(pm2 pm2Var, om2 om2Var) {
        en2 fragmentWrapper;
        if (pm2Var == null || (fragmentWrapper = pm2Var.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator it = ((ScreenFragment) fragmentWrapper).f0.iterator();
        while (it.hasNext()) {
            pm2 topScreen = ((tm2) it.next()).getTopScreen();
            pm2 r2 = r(topScreen, om2Var);
            if (r2 != null) {
                return r2;
            }
            if (topScreen != null && q(topScreen, om2Var)) {
                return topScreen;
            }
        }
        return null;
    }

    public static final WritableArray r0(Object[] objArr, jj1 jj1Var) {
        objArr.getClass();
        jj1Var.getClass();
        WritableArray createArray = Arguments.createArray();
        for (Object obj : objArr) {
            c0(createArray, is1.v(obj, jj1Var));
        }
        return createArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
    
        if (defpackage.c71.d(((defpackage.s50) r0).H) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
    
        if (defpackage.r40.m(r1, defpackage.nq.l) == false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.kn s(defpackage.x91 r5, boolean r6, java.lang.reflect.Field r7) {
        /*
            ca1 r0 = r5.w()
            r02 r0 = r0.r()
            k00 r1 = r0.i()
            r1.getClass()
            boolean r2 = defpackage.r40.l(r1)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L18
            goto L3b
        L18:
            k00 r1 = r1.i()
            nq r2 = defpackage.nq.i
            boolean r2 = defpackage.r40.m(r1, r2)
            if (r2 != 0) goto L2c
            nq r2 = defpackage.nq.l
            boolean r1 = defpackage.r40.m(r1, r2)
            if (r1 == 0) goto L45
        L2c:
            boolean r1 = r0 instanceof defpackage.s50
            if (r1 == 0) goto L3b
            s50 r0 = (defpackage.s50) r0
            g22 r0 = r0.H
            boolean r0 = defpackage.c71.d(r0)
            if (r0 == 0) goto L3b
            goto L45
        L3b:
            int r0 = r7.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 != 0) goto L89
        L45:
            if (r6 == 0) goto L64
            boolean r6 = r5.u()
            if (r6 == 0) goto L5b
            xm r6 = new xm
            ca1 r5 = r5.w()
            java.lang.Object r5 = r5.w()
            r6.<init>(r7, r5)
            return r6
        L5b:
            zm r5 = new zm
            r7.getClass()
            r5.<init>(r7, r3, r4)
            return r5
        L64:
            boolean r6 = r5.u()
            if (r6 == 0) goto L7c
            bn r6 = new bn
            boolean r0 = t(r5)
            ca1 r5 = r5.w()
            java.lang.Object r5 = r5.w()
            r6.<init>(r7, r0, r5)
            return r6
        L7c:
            dn r6 = new dn
            boolean r5 = t(r5)
            r7.getClass()
            r6.<init>(r7, r5, r3, r4)
            return r6
        L89:
            ca1 r0 = r5.w()
            r02 r0 = r0.r()
            w6 r0 = r0.getAnnotations()
            xo0 r1 = defpackage.ma3.a
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto Lcb
            if (r6 == 0) goto Lb1
            boolean r5 = r5.u()
            if (r5 == 0) goto Lab
            ym r5 = new ym
            r5.<init>(r7, r4)
            return r5
        Lab:
            zm r5 = new zm
            r5.<init>(r7, r3, r3)
            return r5
        Lb1:
            boolean r6 = r5.u()
            if (r6 == 0) goto Lc1
            cn r6 = new cn
            boolean r5 = t(r5)
            r6.<init>(r7, r5, r4)
            return r6
        Lc1:
            dn r6 = new dn
            boolean r5 = t(r5)
            r6.<init>(r7, r5, r3, r3)
            return r6
        Lcb:
            r0 = 2
            if (r6 == 0) goto Ld4
            zm r5 = new zm
            r5.<init>(r7, r4, r0)
            return r5
        Ld4:
            dn r6 = new dn
            boolean r5 = t(r5)
            r6.<init>(r7, r5, r4, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq1.s(x91, boolean, java.lang.reflect.Field):kn");
    }

    public static final WritableMap s0(Bundle bundle, jj1 jj1Var) {
        bundle.getClass();
        jj1Var.getClass();
        WritableMap createMap = Arguments.createMap();
        for (String str : bundle.keySet()) {
            Object v = is1.v(bundle.get(str), jj1Var);
            str.getClass();
            d0(createMap, str, v);
        }
        return createMap;
    }

    public static final boolean t(x91 x91Var) {
        return !u73.e(x91Var.w().r().getType());
    }

    public static final WritableMap t0(Map map, jj1 jj1Var) {
        map.getClass();
        jj1Var.getClass();
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            d0(createMap, String.valueOf(key), is1.v(entry.getValue(), jj1Var));
        }
        return createMap;
    }

    public static final boolean u(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public static final Object u0(Enum r11) {
        Object obj;
        int i2;
        Object obj2;
        r11.getClass();
        Iterator it = ((w71) ah2.a.b(r11.getClass())).d().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            k81 k81Var = (k81) obj;
            k81Var.getClass();
            if (((wv) ((m81) k81Var).r()).x()) {
                break;
            }
        }
        k81 k81Var2 = (k81) obj;
        if (k81Var2 == null) {
            ya.i("Cannot convert enum without the primary constructor to js value");
            return null;
        }
        if (k81Var2.getParameters().isEmpty()) {
            return r11.name();
        }
        if (k81Var2.getParameters().size() != 1) {
            w82.m(r11.getClass(), "' cannot be used as return type (incompatible with JS)", "Enum '");
            return null;
        }
        String name = ((h91) us.i0(k81Var2.getParameters())).getName();
        name.getClass();
        Collection a = ((t71) ((w71) ah2.a.b(r11.getClass())).j.getValue()).a();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            o71 o71Var = (o71) next;
            if ((o71Var.r().z() != null ? 1 : 0) == 0 && (o71Var instanceof o91)) {
                arrayList.add(next);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it3.next();
            if (a21.h(((o91) obj2).getName(), name)) {
                break;
            }
        }
        o91 o91Var = obj2 instanceof o91 ? (o91) obj2 : null;
        if (o91Var != null) {
            return o91Var.get(r11);
        }
        Class declaringClass = r11.getDeclaringClass();
        declaringClass.getClass();
        Field[] declaredFields = declaringClass.getDeclaredFields();
        declaredFields.getClass();
        ArrayList arrayList2 = new ArrayList();
        int length = declaredFields.length;
        while (i2 < length) {
            Field field = declaredFields[i2];
            if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                arrayList2.add(field);
            }
            i2++;
        }
        int size = arrayList2.size();
        if (size == 0) {
            return r11.name();
        }
        if (size != 1) {
            w82.m(r11.getClass(), "' cannot be used as return type (incompatible with JS)", "Enum '");
            return null;
        }
        Field field2 = (Field) us.i0(arrayList2);
        field2.setAccessible(true);
        return field2.get(r11);
    }

    public static synchronized void v() {
        synchronized (aq1.class) {
            if (!h) {
                bq1.H("native-imagetranscoder");
                h = true;
            }
        }
    }

    public static WritableMap v0(Record record, jj1 jj1Var) {
        mv1 mv1Var;
        Object obj;
        if (!(record instanceof nv1) || (mv1Var = ((nv1) record).getIntrospectionData()) == null) {
            mv1Var = null;
        }
        record.getClass();
        jj1Var.getClass();
        WritableMap createMap = Arguments.createMap();
        if (mv1Var == null) {
            Iterator it = fr0.q(ah2.a.b(record.getClass())).iterator();
            while (it.hasNext()) {
                o91 o91Var = (o91) it.next();
                Iterator it2 = o91Var.getAnnotations().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (((Annotation) obj) instanceof expo.modules.kotlin.records.Field) {
                        break;
                    }
                }
                expo.modules.kotlin.records.Field field = (expo.modules.kotlin.records.Field) obj;
                if (field != null) {
                    String key = field.key();
                    if (a21.h(key, "")) {
                        key = null;
                    }
                    if (key == null) {
                        key = o91Var.getName();
                    }
                    jo0.Y(o91Var);
                    d0(createMap, key, is1.v(o91Var.get(record), jj1Var));
                }
            }
        } else {
            for (ov1 ov1Var : mv1Var.a) {
                String i2 = i(ov1Var);
                if (i2 != null) {
                    d0(createMap, i2, is1.v(ov1Var.e.b(ov1Var.d, record), jj1Var));
                }
            }
        }
        return createMap;
    }

    public static pm2 w(pm2 pm2Var, om2 om2Var) {
        pm2 r2 = r(pm2Var, om2Var);
        if (r2 != null) {
            return r2;
        }
        if (q(pm2Var, om2Var)) {
            return pm2Var;
        }
        for (ViewParent container = pm2Var.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof pm2) {
                pm2 pm2Var2 = (pm2) container;
                if (q(pm2Var2, om2Var)) {
                    return pm2Var2;
                }
            }
        }
        return null;
    }

    public static final ArrayList w0(Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(ws.T(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(is1.f(2, it.next()));
        }
        return arrayList;
    }

    public static final Object x(yp2 yp2Var, long j2, Function2 function2) {
        while (true) {
            if (yp2Var.e >= j2 && !yp2Var.e()) {
                return yp2Var;
            }
            Object c = yp2Var.c();
            kc0 kc0Var = i;
            if (c == kc0Var) {
                return kc0Var;
            }
            op2 op2Var = (op2) ((ou) c);
            if (op2Var == null) {
                op2Var = (op2) function2.invoke(Long.valueOf(yp2Var.e + 1), yp2Var);
                if (yp2Var.g(op2Var)) {
                    if (yp2Var.e()) {
                        yp2Var.f();
                    }
                }
            }
            yp2Var = op2Var;
        }
    }

    public static final LinkedHashMap x0(Record record, mv1 mv1Var) {
        Object obj;
        record.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mv1Var == null) {
            Iterator it = fr0.q(ah2.a.b(record.getClass())).iterator();
            while (it.hasNext()) {
                o91 o91Var = (o91) it.next();
                Iterator it2 = o91Var.getAnnotations().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (((Annotation) obj) instanceof expo.modules.kotlin.records.Field) {
                        break;
                    }
                }
                expo.modules.kotlin.records.Field field = (expo.modules.kotlin.records.Field) obj;
                if (field != null) {
                    String key = field.key();
                    String str = a21.h(key, "") ? null : key;
                    if (str == null) {
                        str = o91Var.getName();
                    }
                    jo0.Y(o91Var);
                    linkedHashMap.put(str, is1.f(2, o91Var.get(record)));
                }
            }
        } else {
            for (ov1 ov1Var : mv1Var.a) {
                String i2 = i(ov1Var);
                if (i2 != null) {
                    linkedHashMap.put(i2, is1.f(2, ov1Var.e.b(ov1Var.d, record)));
                }
            }
        }
        return linkedHashMap;
    }

    public static String y(String str, Object... objArr) {
        int indexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i2 = 0;
        int i3 = 0;
        while (i2 < objArr.length && (indexOf = str.indexOf("%s", i3)) != -1) {
            sb.append(str.substring(i3, indexOf));
            sb.append(objArr[i2]);
            i3 = indexOf + 2;
            i2++;
        }
        sb.append(str.substring(i3));
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i4 = i2 + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final Map y0(Map map) {
        map.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair(String.valueOf(entry.getKey()), is1.f(2, entry.getValue())));
        }
        return tj1.s0(arrayList);
    }

    public static fl1 z(String str) {
        str.getClass();
        Matcher matcher = fl1.d.matcher(str);
        if (!matcher.lookingAt()) {
            ya.u("No subtype found for: \"", str);
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = group.toLowerCase(locale);
        lowerCase.getClass();
        String group2 = matcher.group(2);
        group2.getClass();
        group2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = fl1.e.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + '\"').toString());
            }
            String group3 = matcher2.group(1);
            if (group3 == null) {
                end = matcher2.end();
            } else {
                String group4 = matcher2.group(2);
                if (group4 == null) {
                    group4 = matcher2.group(3);
                } else if (gy2.D0(group4, "'", false) && group4.endsWith("'") && group4.length() > 2) {
                    group4 = group4.substring(1, group4.length() - 1);
                }
                arrayList.add(group3);
                arrayList.add(group4);
                end = matcher2.end();
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new fl1(str, lowerCase, (String[]) array);
        }
        ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        return null;
    }

    public float G(View view) {
        float transitionAlpha;
        if (r) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                r = false;
            }
        }
        return view.getAlpha();
    }

    public abstract View T(int i2);

    public abstract void U(int i2);

    public abstract void V(Typeface typeface, boolean z);

    public abstract boolean W();

    public abstract Object e0(n93 n93Var, rw rwVar);

    public void o0(View view, float f) {
        if (r) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                r = false;
            }
        }
        view.setAlpha(f);
    }

    public abstract qj2 z0(i63 i63Var, id1 id1Var);
}
