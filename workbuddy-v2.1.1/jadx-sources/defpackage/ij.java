package defpackage;

import android.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.view.WindowUtilKt;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ij {
    public static final kc0 b;
    public static final kc0 c;
    public static final kc0 f;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final jp0[] d = new jp0[0];
    public static final h10[] e = new h10[0];
    public static final pt g = new pt(16);
    public static final pt h = new pt(17);
    public static final pt i = new pt(18);

    static {
        int i2 = 2;
        b = new kc0("UNDEFINED", i2);
        c = new kc0("REUSABLE_CLAIMED", i2);
        f = new kc0("NO_THREAD_ELEMENTS", i2);
    }

    public static boolean A(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static int B(int i2, int i3, float f2) {
        return ot.c(ot.e(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static final ea3 C(ed1 ed1Var) {
        ed1Var.getClass();
        ea3 g2 = u73.g(ed1Var, true);
        g2.getClass();
        return g2;
    }

    public static final int D(int i2, int i3) {
        if (i3 == 255) {
            return i2;
        }
        if (i3 == 0) {
            return i2 & 16777215;
        }
        return (i2 & 16777215) | ((((i2 >>> 24) * (i3 + (i3 >> 7))) >> 8) << 24);
    }

    public static t42 E(ut0 ut0Var, int i2, vt0 vt0Var, se0 se0Var) {
        vt0Var.getClass();
        t42 t42Var = (t42) t42.i.b();
        if (t42Var == null) {
            t42Var = new t42();
            t42Var.g = 2;
        }
        View q = ut0Var.q();
        t42Var.j(a21.D(q), q.getId());
        t42Var.g = i2;
        t42Var.e = vt0Var;
        t42Var.h = se0Var;
        t42Var.f = ut0Var.x;
        return t42Var;
    }

    public static final Integer F(ReadableMap readableMap, Context context, String str) {
        readableMap.getClass();
        context.getClass();
        try {
            int i2 = md2.a[readableMap.getType(str).ordinal()];
            if (i2 == 1) {
                return ColorPropConverter.getColor(readableMap.getMap(str), context);
            }
            if (i2 != 2) {
                return null;
            }
            return Integer.valueOf(readableMap.getInt(str));
        } catch (Exception e2) {
            Log.w("ReadableMapExt", "[RNScreens] Could not parse color for key '" + str + "': " + e2.getMessage());
            return null;
        }
    }

    public static xe G(ReadableMap readableMap, String str) {
        String string;
        if (!readableMap.hasKey(str) || readableMap.getType(str) != ReadableType.String || (string = readableMap.getString(str)) == null) {
            return null;
        }
        switch (string.hashCode()) {
            case -934531685:
                if (string.equals("repeat")) {
                    return xe.h;
                }
                return null;
            case -724648153:
                if (string.equals("no-repeat")) {
                    return xe.k;
                }
                return null;
            case 108704142:
                if (string.equals("round")) {
                    return xe.j;
                }
                return null;
            case 109637894:
                if (string.equals("space")) {
                    return xe.i;
                }
                return null;
            default:
                return null;
        }
    }

    public static final byte[] H(InputStream inputStream) {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        g(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static final Integer I(ReadableMap readableMap, Context context, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return F(readableMap, context, str);
    }

    public static final String J(ReadableMap readableMap) {
        ReadableMap map;
        String string;
        if (!readableMap.hasKey("imageIconResource") || readableMap.getType("imageIconResource") != ReadableType.Map || (map = readableMap.getMap("imageIconResource")) == null || (string = map.getString("uri")) == null) {
            return null;
        }
        return string;
    }

    public static final Boolean K(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.Boolean) {
            return Boolean.valueOf(readableMap.getBoolean(str));
        }
        return null;
    }

    public static final Integer L(ReadableMap readableMap, Context context, String str) {
        readableMap.getClass();
        context.getClass();
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return F(readableMap, context, str);
    }

    public static final Float M(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.Number) {
            return Float.valueOf((float) readableMap.getDouble(str));
        }
        return null;
    }

    public static final String N(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.String) {
            return readableMap.getString(str);
        }
        return null;
    }

    public static final ed1 O(ed1 ed1Var, w6 w6Var) {
        return (ed1Var.getAnnotations().isEmpty() && w6Var.isEmpty()) ? ed1Var : ed1Var.m0().p0(ir0.u0(ed1Var.e0(), w6Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [ea3] */
    public static final ea3 P(ed1 ed1Var) {
        ks2 ks2Var;
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        if (m0 instanceof wl0) {
            wl0 wl0Var = (wl0) m0;
            ks2 ks2Var2 = wl0Var.i;
            if (!ks2Var2.h0().getParameters().isEmpty() && ks2Var2.h0().c() != null) {
                List parameters = ks2Var2.h0().getParameters();
                parameters.getClass();
                ArrayList arrayList = new ArrayList(ws.T(parameters));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new cx2((h73) it.next()));
                }
                ks2Var2 = m83.W(ks2Var2, arrayList, null, 2);
            }
            ks2 ks2Var3 = wl0Var.j;
            if (!ks2Var3.h0().getParameters().isEmpty() && ks2Var3.h0().c() != null) {
                List parameters2 = ks2Var3.h0().getParameters();
                parameters2.getClass();
                ArrayList arrayList2 = new ArrayList(ws.T(parameters2));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new cx2((h73) it2.next()));
                }
                ks2Var3 = m83.W(ks2Var3, arrayList2, null, 2);
            }
            ks2Var = m83.r(ks2Var2, ks2Var3);
        } else {
            if (!(m0 instanceof ks2)) {
                ka1.a();
                return null;
            }
            ks2 ks2Var4 = (ks2) m0;
            boolean isEmpty = ks2Var4.h0().getParameters().isEmpty();
            ks2Var = ks2Var4;
            if (!isEmpty) {
                cr c2 = ks2Var4.h0().c();
                ks2Var = ks2Var4;
                if (c2 != null) {
                    List parameters3 = ks2Var4.h0().getParameters();
                    parameters3.getClass();
                    ArrayList arrayList3 = new ArrayList(ws.T(parameters3));
                    Iterator it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new cx2((h73) it3.next()));
                    }
                    ks2Var = m83.W(ks2Var4, arrayList3, null, 2);
                }
            }
        }
        return f00.O(ks2Var, m0);
    }

    public static void Q(x7 x7Var, String[] strArr, int i2) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (TextUtils.isEmpty(strArr[i3])) {
                ya.i(st2.o(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < strArr.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr2[i4] = strArr[i5];
                    i4++;
                }
            }
        }
        x7Var.requestPermissions(strArr, i2);
    }

    public static final String R(ReadableMap readableMap, String str) {
        String string = readableMap.getString(str);
        if (string != null) {
            return string;
        }
        ya.f(jv1.g("[RNScreens] ", str, " property must not be null."));
        return null;
    }

    public static final sd1 T(l lVar, e31 e31Var) {
        lVar.getClass();
        e31Var.getClass();
        return new sd1(lVar, e31Var, false);
    }

    public static float U(ReadableArray readableArray, int i2, float f2, float f3) {
        double d2;
        String string;
        if (readableArray.size() > i2) {
            int i3 = ss2.a[readableArray.getType(i2).ordinal()];
            if (i3 == 1) {
                d2 = readableArray.getDouble(i2);
            } else if (i3 == 2 && (string = readableArray.getString(i2)) != null && string.endsWith("%")) {
                try {
                    d2 = (Double.parseDouble(yx2.G0(1, string)) * f2) / 100.0d;
                } catch (NumberFormatException unused) {
                }
            }
            return (float) d2;
        }
        return f3;
    }

    public static int V(Context context, int i2, int i3) {
        TypedValue j0 = pa3.j0(context, i2);
        return (j0 == null || j0.type != 16) ? i3 : j0.data;
    }

    public static TimeInterpolator W(Context context, int i2, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            ya.i("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String valueOf = String.valueOf(typedValue.string);
        if (!A(valueOf, "cubic-bezier") && !A(valueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (A(valueOf, "cubic-bezier")) {
            String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
            if (split.length == 4) {
                return new PathInterpolator(t(0, split), t(1, split), t(2, split), t(3, split));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
        }
        if (!A(valueOf, "path")) {
            ya.i("Invalid motion easing type: ".concat(valueOf));
            return null;
        }
        String substring = valueOf.substring(5, valueOf.length() - 1);
        Path path = new Path();
        try {
            uw1.b(i(substring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e2) {
            w82.l("Error in parsing ".concat(substring), e2);
            return null;
        }
    }

    public static final void X(vx vxVar, Object obj) {
        if (obj == f) {
            return;
        }
        if (!(obj instanceof a33)) {
            vxVar.fold(null, h).getClass();
            ya.a();
            return;
        }
        hx[] hxVarArr = ((a33) obj).b;
        int length = hxVarArr.length - 1;
        if (length < 0) {
            return;
        }
        hx hxVar = hxVarArr[length];
        throw null;
    }

    public static final void Y(Object obj, pw pwVar) {
        if (!(pwVar instanceof g80)) {
            pwVar.resumeWith(obj);
            return;
        }
        g80 g80Var = (g80) pwVar;
        xx xxVar = g80Var.k;
        pw pwVar2 = g80Var.l;
        Throwable a2 = dj2.a(obj);
        Object vtVar = a2 == null ? obj : new vt(a2, false);
        if (a0(xxVar, pwVar2.getContext())) {
            g80Var.m = vtVar;
            g80Var.j = 1;
            Z(xxVar, pwVar2.getContext(), g80Var);
            return;
        }
        ve0 a3 = y23.a();
        if (a3.h >= 4294967296L) {
            g80Var.m = vtVar;
            g80Var.j = 1;
            a3.D(g80Var);
            return;
        }
        a3.J(true);
        try {
            u41 u41Var = (u41) pwVar2.getContext().get(is1.q);
            if (u41Var == null || u41Var.b()) {
                Object obj2 = g80Var.n;
                vx context = pwVar2.getContext();
                Object d0 = d0(context, obj2);
                j93 e0 = d0 != f ? a21.e0(pwVar2, context, d0) : null;
                try {
                    pwVar2.resumeWith(obj);
                } finally {
                    if (e0 == null || e0.W()) {
                        X(context, d0);
                    }
                }
            } else {
                g80Var.resumeWith(f73.q(u41Var.n()));
            }
            while (a3.L()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final void Z(xx xxVar, vx vxVar, Runnable runnable) {
        try {
            xxVar.dispatch(vxVar, runnable);
        } catch (Throwable th) {
            throw new f80(th, xxVar, vxVar);
        }
    }

    public static final boolean a0(xx xxVar, vx vxVar) {
        try {
            return xxVar.isDispatchNeeded(vxVar);
        } catch (Throwable th) {
            throw new f80(th, xxVar, vxVar);
        }
    }

    public static Typeface b(ByteBuffer byteBuffer) {
        Font build;
        FontFamily buildVariableFamily;
        Typeface.CustomFallbackBuilder systemFallback;
        Typeface build2;
        FontFamily build3;
        Font.Builder fontVariationSettings;
        Font.Builder weight;
        Font build4;
        if (Build.VERSION.SDK_INT < 35) {
            buildVariableFamily = null;
        } else {
            build = sa2.j(byteBuffer).build();
            build.getClass();
            buildVariableFamily = sa2.z(build).buildVariableFamily();
        }
        if (buildVariableFamily == null) {
            z01 b2 = hn0.b(byteBuffer);
            if (b2 == null) {
                buildVariableFamily = null;
            } else {
                List c2 = hn0.c(b2);
                ArrayList arrayList = new ArrayList(ws.T(c2));
                Iterator it = c2.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    fontVariationSettings = sa2.j(byteBuffer).setFontVariationSettings("'wght' " + intValue);
                    weight = fontVariationSettings.setWeight(intValue);
                    build4 = weight.build();
                    arrayList.add(build4);
                }
                sa2.n();
                FontFamily.Builder l = sa2.l(n90.m(us.i0(arrayList)));
                Iterator it2 = us.e0(1, arrayList).iterator();
                while (it2.hasNext()) {
                    l.addFont(n90.m(it2.next()));
                }
                build3 = l.build();
                buildVariableFamily = build3;
            }
            if (buildVariableFamily == null) {
                return null;
            }
        }
        systemFallback = sa2.y(buildVariableFamily).setSystemFallback("sans-serif");
        build2 = systemFallback.build();
        build2.getClass();
        return build2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b0(Drawable drawable, Drawable.Callback callback, b53 b53Var) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        a53 a53Var = drawable instanceof a53 ? (a53) drawable : null;
        if (a53Var != null) {
            a53Var.p(b53Var);
        }
    }

    public static int c(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static void c0(iy1 iy1Var, long j) {
        aq1.l(Boolean.valueOf(j >= 0));
        while (j > 0) {
            long skip = iy1Var.skip(j);
            if (skip <= 0) {
                if (iy1Var.read() == -1) {
                    return;
                } else {
                    skip = 1;
                }
            }
            j -= skip;
        }
    }

    public static final boolean d(ed1 ed1Var, k63 k63Var, Set set) {
        boolean d2;
        if (a21.h(ed1Var.h0(), k63Var)) {
            return true;
        }
        cr c2 = ed1Var.h0().c();
        dr drVar = c2 instanceof dr ? (dr) c2 : null;
        List g0 = drVar != null ? drVar.g0() : null;
        Iterable L0 = us.L0(ed1Var.d0());
        if (!(L0 instanceof Collection) || !((Collection) L0).isEmpty()) {
            Iterator it = L0.iterator();
            do {
                pa0 pa0Var = (pa0) it;
                if (pa0Var.i.hasNext()) {
                    uz0 uz0Var = (uz0) pa0Var.next();
                    int i2 = uz0Var.a;
                    m73 m73Var = (m73) uz0Var.b;
                    h73 h73Var = g0 != null ? (h73) us.l0(i2, g0) : null;
                    if ((h73Var == null || set == null || !set.contains(h73Var)) && !m73Var.c()) {
                        ed1 b2 = m73Var.b();
                        b2.getClass();
                        d2 = d(b2, k63Var, set);
                    } else {
                        d2 = false;
                    }
                }
            } while (!d2);
            return true;
        }
        return false;
    }

    public static final Object d0(vx vxVar, Object obj) {
        if (obj == null) {
            obj = vxVar.fold(0, g);
            obj.getClass();
        }
        if (obj == 0) {
            return f;
        }
        if (obj instanceof Integer) {
            return vxVar.fold(new a33(vxVar, ((Number) obj).intValue()), i);
        }
        ya.a();
        return null;
    }

    public static float[] e(float[] fArr, int i2) {
        if (i2 < 0) {
            w82.a();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    public static final void f(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static final long g(InputStream inputStream, OutputStream outputStream, int i2) {
        inputStream.getClass();
        outputStream.getClass();
        byte[] bArr = new byte[i2];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    public static WritableMap h(vt0 vt0Var) {
        vt0Var.getClass();
        WritableMap createMap = Arguments.createMap();
        vt0Var.a(createMap);
        createMap.putInt("handlerTag", vt0Var.a);
        createMap.putInt("state", vt0Var.b);
        return createMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:35:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.uw1[] i(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.i(java.lang.String):uw1[]");
    }

    public static WritableMap[] j(i43 i43Var) {
        MotionEvent motionEvent = i43Var.e;
        f73.i(motionEvent);
        WritableMap[] writableMapArr = new WritableMap[motionEvent.getPointerCount()];
        float x = motionEvent.getX() - i43Var.h;
        float y = motionEvent.getY() - i43Var.i;
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            WritableMap createMap = Arguments.createMap();
            createMap.putDouble("pageX", jo0.b0(motionEvent.getX(i2)));
            createMap.putDouble("pageY", jo0.b0(motionEvent.getY(i2)));
            float x2 = motionEvent.getX(i2) - x;
            float y2 = motionEvent.getY(i2) - y;
            createMap.putDouble("locationX", jo0.b0(x2));
            createMap.putDouble("locationY", jo0.b0(y2));
            createMap.putInt("targetSurface", i43Var.a);
            createMap.putInt("target", i43Var.b);
            createMap.putDouble("timestamp", i43Var.c);
            createMap.putDouble("identifier", motionEvent.getPointerId(i2));
            writableMapArr[i2] = createMap;
        }
        return writableMapArr;
    }

    public static final cx2 k(ed1 ed1Var, ib3 ib3Var, h73 h73Var) {
        ed1Var.getClass();
        if ((h73Var != null ? h73Var.R() : null) == ib3Var) {
            ib3Var = ib3.j;
        }
        return new cx2(ed1Var, ib3Var);
    }

    public static final int l(int i2, Object obj) {
        return (i2 * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public static final void m(ed1 ed1Var, ks2 ks2Var, LinkedHashSet linkedHashSet, Set set) {
        cr c2 = ed1Var.h0().c();
        if (c2 instanceof h73) {
            if (!a21.h(ed1Var.h0(), ks2Var.h0())) {
                linkedHashSet.add(c2);
                return;
            }
            for (ed1 ed1Var2 : ((h73) c2).getUpperBounds()) {
                ed1Var2.getClass();
                m(ed1Var2, ks2Var, linkedHashSet, set);
            }
            return;
        }
        cr c3 = ed1Var.h0().c();
        dr drVar = c3 instanceof dr ? (dr) c3 : null;
        List g0 = drVar != null ? drVar.g0() : null;
        int i2 = 0;
        for (m73 m73Var : ed1Var.d0()) {
            int i3 = i2 + 1;
            h73 h73Var = g0 != null ? (h73) us.l0(i2, g0) : null;
            if ((h73Var == null || set == null || !set.contains(h73Var)) && !m73Var.c() && !us.d0(linkedHashSet, m73Var.b().h0().c()) && !a21.h(m73Var.b().h0(), ks2Var.h0())) {
                ed1 b2 = m73Var.b();
                b2.getClass();
                m(b2, ks2Var, linkedHashSet, set);
            }
            i2 = i3;
        }
    }

    public static final boolean n(float f2, float f3) {
        return (Float.isNaN(f2) || Float.isNaN(f3)) ? Float.isNaN(f2) && Float.isNaN(f3) : Math.abs(f3 - f2) < 1.0E-5f;
    }

    public static final vc1 o(ed1 ed1Var) {
        ed1Var.getClass();
        vc1 h2 = ed1Var.h0().h();
        h2.getClass();
        return h2;
    }

    public static int p(Context context, int i2, int i3) {
        Integer num;
        TypedValue j0 = pa3.j0(context, i2);
        if (j0 != null) {
            int i4 = j0.resourceId;
            num = Integer.valueOf(i4 != 0 ? context.getColor(i4) : j0.data);
        } else {
            num = null;
        }
        return num != null ? num.intValue() : i3;
    }

    public static int q(View view, int i2) {
        Context context = view.getContext();
        TypedValue n0 = pa3.n0(view.getContext(), i2, view.getClass().getCanonicalName());
        int i3 = n0.resourceId;
        return i3 != 0 ? context.getColor(i3) : n0.data;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList r(android.content.Context r8, int r9) {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            ti2 r1 = new ti2
            r1.<init>(r0, r8)
            java.lang.Object r2 = defpackage.ui2.c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = defpackage.ui2.b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            si2 r5 = (defpackage.si2) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb8
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal r2 = defpackage.ui2.a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L87
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = defpackage.kt.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7f
            goto L87
        L7f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r3, r5, r2)
        L87:
            if (r4 == 0) goto Lb3
            java.lang.Object r2 = defpackage.ui2.c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = defpackage.ui2.b     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto La1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L9f
            r3.<init>()     // Catch: java.lang.Throwable -> L9f
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r8 = move-exception
            goto Lb1
        La1:
            si2 r0 = new si2     // Catch: java.lang.Throwable -> L9f
            android.content.res.Resources r1 = r1.a     // Catch: java.lang.Throwable -> L9f
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L9f
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L9f
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            goto Lb7
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            throw r8
        Lb3:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r9, r8)
        Lb7:
            return r4
        Lb8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.r(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static final int s(Context context) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHighlight});
        obtainStyledAttributes.getClass();
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public static float t(int i2, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i2]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static List u() {
        return (List) dg0.b.getValue();
    }

    public static final ed1 v(h73 h73Var) {
        Object obj;
        List upperBounds = h73Var.getUpperBounds();
        upperBounds.getClass();
        upperBounds.isEmpty();
        List upperBounds2 = h73Var.getUpperBounds();
        upperBounds2.getClass();
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            cr c2 = ((ed1) next).h0().c();
            rn1 rn1Var = c2 instanceof rn1 ? (rn1) c2 : null;
            if (rn1Var != null && rn1Var.m() != nq.i && rn1Var.m() != nq.l) {
                obj = next;
                break;
            }
        }
        ed1 ed1Var = (ed1) obj;
        if (ed1Var != null) {
            return ed1Var;
        }
        List upperBounds3 = h73Var.getUpperBounds();
        upperBounds3.getClass();
        Object i0 = us.i0(upperBounds3);
        i0.getClass();
        return (ed1) i0;
    }

    public static final Point w(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
            WeakHashMap weakHashMap = tc3.a;
            wh3 a2 = mc3.a(view);
            if (a2 != null) {
                m01 h2 = a2.a.h(129);
                h2.getClass();
                iArr[0] = iArr[0] - h2.a;
                iArr[1] = iArr[1] - h2.b;
            }
        }
        return new Point(iArr[0], iArr[1]);
    }

    public static final boolean x(h73 h73Var, k63 k63Var, Set set) {
        h73Var.getClass();
        List<ed1> upperBounds = h73Var.getUpperBounds();
        upperBounds.getClass();
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (ed1 ed1Var : upperBounds) {
            ed1Var.getClass();
            if (d(ed1Var, h73Var.J().h0(), set) && (k63Var == null || a21.h(ed1Var.h0(), k63Var))) {
                return true;
            }
        }
        return false;
    }

    public static String y(ap apVar, r31 r31Var) {
        if (apVar.c(r31Var)) {
            return null;
        }
        return apVar.b();
    }

    public static boolean z(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = ot.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        if (dArr.length != 3) {
            ya.i("outXyz must have a length of 3.");
            return false;
        }
        double d2 = red / 255.0d;
        double pow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = green / 255.0d;
        double pow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = blue / 255.0d;
        double pow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
        double d5 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public abstract void S();

    public abstract String a();
}
