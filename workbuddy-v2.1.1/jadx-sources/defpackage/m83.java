package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.jni.ArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.records.Record;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class m83 {
    public static final int[] a = {0, 0, 0, 0, 0, StringScratchKt.MAX_RETAINED_STRING_UNITS, 9216, 21504, 35840, 44032, 53248, 63488, 74752, 87040, 93696, 100864, 104704, 106752, 108928, 113536, 115968, 118528, 119872, 121280, 122016};
    public static final int[] b = {0, 0, 0, 0, 10, 10, 11, 11, 10, 10, 10, 10, 10, 9, 9, 8, 7, 7, 8, 7, 7, 6, 6, 5, 5};
    public static final String[] c = {"POST", "PUT", "PATCH"};
    public static final tz d = new tz(2);
    public static ScheduledExecutorService e;

    public static final Type A(ja1 ja1Var) {
        la1 la1Var = ja1Var.a;
        if (la1Var == null) {
            return lg3.j;
        }
        da1 da1Var = ja1Var.b;
        da1Var.getClass();
        int ordinal = la1Var.ordinal();
        if (ordinal == 0) {
            return k(da1Var, true);
        }
        if (ordinal == 1) {
            return new lg3(null, k(da1Var, true));
        }
        if (ordinal == 2) {
            return new lg3(k(da1Var, true), null);
        }
        ka1.a();
        return null;
    }

    public static es2 G(Exception exc) {
        es2 es2Var = new es2();
        exc.getClass();
        es2Var.i(exc, null);
        return es2Var;
    }

    public static boolean H(int i) {
        return (i & 32768) != 0;
    }

    public static boolean K(int i) {
        if (i == 15 || i == 255) {
            return true;
        }
        if (i == 32768) {
            return Build.VERSION.SDK_INT >= 30;
        }
        if (i != 32783) {
            return i == 33023 || i == 0;
        }
        int i2 = Build.VERSION.SDK_INT;
        return i2 < 28 || i2 > 29;
    }

    public static final boolean M(float f) {
        return Float.compare(f, Float.NaN) == 0;
    }

    public static final void N(Context context, String str, Function1 function1) {
        Uri q;
        String scheme;
        context.getClass();
        str.getClass();
        try {
            q = Uri.parse(str);
            if (q.getScheme() == null) {
                q = f00.q(context, str);
            }
        } catch (Exception unused) {
            q = f00.q(context, str);
        }
        boolean z = false;
        if (q != null && (scheme = q.getScheme()) != null) {
            z = gy2.D0(scheme, "res", false);
        }
        if (z) {
            q.getClass();
            String uri = q.toString();
            uri.getClass();
            q = Uri.parse(gy2.B0(uri, "res:/", "android.resource://" + context.getPackageName() + "/"));
        }
        if (q == null) {
            new Handler(Looper.getMainLooper()).post(new x4(26, function1));
            return;
        }
        q qVar = new q(5, function1);
        xy0 a2 = yy0.d(q).a();
        uy0 uy0Var = uy0.q;
        aq1.o("ImagePipelineFactory was not initialized!", uy0Var);
        uy0Var.c().a(a2, context, null, null, null).l(new ly0(qVar, context, q), ln.h);
    }

    public static final ks2 O(ed1 ed1Var) {
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        if (m0 instanceof wl0) {
            return ((wl0) m0).i;
        }
        if (m0 instanceof ks2) {
            return (ks2) m0;
        }
        ka1.a();
        return null;
    }

    public static i9 P(String str) {
        int i;
        String str2;
        boolean D0 = gy2.D0(str, "HTTP/1.", false);
        k32 k32Var = k32.HTTP_1_0;
        if (D0) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                k32Var = k32.HTTP_1_1;
            }
        } else {
            if (!gy2.D0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int parseInt = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                str2 = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                str2 = str.substring(i + 4);
            }
            return new i9(k32Var, parseInt, str2);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final int Q(String str) {
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1039745817:
                return !str.equals("normal") ? -1 : 400;
            case 48625:
                return !str.equals("100") ? -1 : 100;
            case 49586:
                if (str.equals("200")) {
                    return WorkletsWebSocket.HTTP_OK;
                }
                return -1;
            case 50547:
                return !str.equals("300") ? -1 : 300;
            case 51508:
                return !str.equals("400") ? -1 : 400;
            case 52469:
                return !str.equals("500") ? -1 : 500;
            case 53430:
                return !str.equals("600") ? -1 : 600;
            case 54391:
                return !str.equals("700") ? -1 : 700;
            case 55352:
                return !str.equals("800") ? -1 : 800;
            case 56313:
                return !str.equals("900") ? -1 : 900;
            case 3029637:
                return !str.equals("bold") ? -1 : 700;
            default:
                return -1;
        }
    }

    public static long R(Context context, Uri uri, String str, long j) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(uri, new String[]{str}, null, null, null);
                if (!cursor.moveToFirst() || cursor.isNull(0)) {
                    i(cursor);
                    return j;
                }
                long j2 = cursor.getLong(0);
                i(cursor);
                return j2;
            } catch (Exception e2) {
                Log.w("DocumentFile", "Failed query: " + e2);
                i(cursor);
                return j;
            }
        } catch (Throwable th) {
            i(cursor);
            throw th;
        }
    }

    public static String S(Context context, Uri uri, String str) {
        Cursor cursor;
        Throwable th;
        Exception exc;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst() || cursor.isNull(0)) {
                        i(cursor);
                        return null;
                    }
                    String string = cursor.getString(0);
                    i(cursor);
                    return string;
                } catch (Exception e2) {
                    exc = e2;
                    Log.w("DocumentFile", "Failed query: " + exc);
                    i(cursor);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                i(cursor);
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
            cursor = null;
        } catch (Throwable th3) {
            cursor = null;
            th = th3;
            i(cursor);
            throw th;
        }
    }

    public static final void T(jj1 jj1Var, hs1 hs1Var, zv1 zv1Var, gp1 gp1Var) {
        jj1Var.getClass();
        hs1Var.getClass();
        zv1Var.getClass();
        gp1Var.getClass();
        String str = ((aw1) zv1Var).l.a.a;
        gp1Var.b().getClass();
        str.getClass();
    }

    public static final ks2 U(ks2 ks2Var, List list, f63 f63Var) {
        ks2Var.getClass();
        list.getClass();
        f63Var.getClass();
        if (list.isEmpty() && f63Var == ks2Var.e0()) {
            return ks2Var;
        }
        if (list.isEmpty()) {
            return ks2Var.p0(f63Var);
        }
        if (!(ks2Var instanceof ee0)) {
            return c0(f63Var, ks2Var.h0(), list, ks2Var.k0());
        }
        ee0 ee0Var = (ee0) ks2Var;
        k63 k63Var = ee0Var.i;
        ce0 ce0Var = ee0Var.j;
        ge0 ge0Var = ee0Var.k;
        boolean z = ee0Var.m;
        String[] strArr = ee0Var.n;
        return new ee0(k63Var, ce0Var, ge0Var, list, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static ed1 V(ed1 ed1Var, List list, w6 w6Var, int i) {
        if ((i & 2) != 0) {
            w6Var = ed1Var.getAnnotations();
        }
        ed1Var.getClass();
        if ((list.isEmpty() || list == ed1Var.d0()) && w6Var == ed1Var.getAnnotations()) {
            return ed1Var;
        }
        f63 e0 = ed1Var.e0();
        if ((w6Var instanceof xk0) && ((xk0) w6Var).isEmpty()) {
            w6Var = js1.j;
        }
        f63 u0 = ir0.u0(e0, w6Var);
        ea3 m0 = ed1Var.m0();
        if (m0 instanceof wl0) {
            wl0 wl0Var = (wl0) m0;
            return r(U(wl0Var.i, list, u0), U(wl0Var.j, list, u0));
        }
        if (m0 instanceof ks2) {
            return U((ks2) m0, list, u0);
        }
        ka1.a();
        return null;
    }

    public static /* synthetic */ ks2 W(ks2 ks2Var, List list, f63 f63Var, int i) {
        if ((i & 1) != 0) {
            list = ks2Var.d0();
        }
        if ((i & 2) != 0) {
            f63Var = ks2Var.e0();
        }
        return U(ks2Var, list, f63Var);
    }

    public static Float X(df1 df1Var, float f) {
        if (df1Var == null) {
            return null;
        }
        int ordinal = df1Var.b.ordinal();
        if (ordinal == 0) {
            return Float.valueOf(jo0.c0(df1Var.a(0.0f)) / f);
        }
        if (ordinal == 1) {
            return Float.valueOf(df1Var.a(1.0f));
        }
        ka1.a();
        return null;
    }

    public static final Collection Y(Collection collection, Function1 function1) {
        collection.getClass();
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        int i = ft2.j;
        ft2 f = jo0.f();
        while (!linkedList.isEmpty()) {
            Object i0 = us.i0(linkedList);
            int i2 = ft2.j;
            ft2 f2 = jo0.f();
            ArrayList g = lv1.g(i0, linkedList, function1, new j(24, f2));
            if (g.size() == 1 && f2.isEmpty()) {
                Object w0 = us.w0(g);
                w0.getClass();
                f.add(w0);
            } else {
                Object s = lv1.s(g, function1);
                mm mmVar = (mm) function1.invoke(s);
                Iterator it = g.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    if (!lv1.k(mmVar, (mm) function1.invoke(next))) {
                        f2.add(next);
                    }
                }
                if (!f2.isEmpty()) {
                    f.addAll(f2);
                }
                f.add(s);
            }
        }
        return f;
    }

    public static void Z(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            d43.a(view, charSequence);
            return;
        }
        f43 f43Var = f43.r;
        if (f43Var != null && f43Var.h == view) {
            f43.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new f43(view, charSequence);
            return;
        }
        f43 f43Var2 = f43.s;
        if (f43Var2 != null && f43Var2.h == view) {
            f43Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final String a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        zp2 S = bq2.S(type, l83.h);
        StringBuilder sb = new StringBuilder();
        Iterator it = S.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb.append(((Class) next).getName());
        sb.append(gy2.z0(bq2.O(S), "[]"));
        return sb.toString();
    }

    public static final Typeface b(Typeface typeface, int i) {
        int weight;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31 || i == 0 || i == Integer.MAX_VALUE) {
            return typeface;
        }
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        weight = typeface.getWeight();
        create = Typeface.create(typeface, Math.min(Math.max(weight + i, 1), WorkletsWebSocket.CLOSE_NORMAL), (typeface.getStyle() & 2) != 0);
        return create;
    }

    public static final ks2 b0(f63 f63Var, rn1 rn1Var, List list) {
        f63Var.getClass();
        rn1Var.getClass();
        list.getClass();
        k63 s = rn1Var.s();
        s.getClass();
        return c0(f63Var, s, list, false);
    }

    public static final Typeface c(Typeface typeface, int i, int i2, String str, AssetManager assetManager) {
        Typeface create;
        assetManager.getClass();
        u72 u72Var = new u72(i, i2);
        if (str != null) {
            return v72.e.a(str, u72Var, assetManager);
        }
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        int i3 = Build.VERSION.SDK_INT;
        boolean z = u72Var.a;
        int i4 = u72Var.b;
        if (i3 < 28) {
            Typeface create2 = Typeface.create(typeface, i4 < 700 ? z ? 2 : 0 : z ? 3 : 1);
            create2.getClass();
            return create2;
        }
        create = Typeface.create(typeface, i4, z);
        create.getClass();
        return create;
    }

    public static ks2 c0(f63 f63Var, k63 k63Var, List list, boolean z) {
        sl1 e2;
        rn1 rn1Var;
        sl1 d0;
        sl1 sl1Var;
        sl1 n0;
        f63Var.getClass();
        k63Var.getClass();
        list.getClass();
        if (f63Var.isEmpty() && list.isEmpty() && !z && k63Var.c() != null) {
            cr c2 = k63Var.c();
            c2.getClass();
            ks2 J = c2.J();
            J.getClass();
            return J;
        }
        cr c3 = k63Var.c();
        if (c3 instanceof h73) {
            e2 = ((h73) c3).J().c0();
        } else if (c3 instanceof rn1) {
            int i = t40.a;
            vn1 d2 = r40.d(c3);
            d2.getClass();
            t40.h(d2);
            boolean isEmpty = list.isEmpty();
            kd1 kd1Var = kd1.a;
            if (isEmpty) {
                rn1 rn1Var2 = (rn1) c3;
                rn1Var = rn1Var2 instanceof rn1 ? rn1Var2 : null;
                if (rn1Var != null && (n0 = rn1Var.n0(kd1Var)) != null) {
                    sl1Var = n0;
                    return e0(f63Var, k63Var, list, z, sl1Var, new hd1(f63Var, k63Var, list, z));
                }
                e2 = rn1Var2.m0();
                e2.getClass();
            } else {
                rn1 rn1Var3 = (rn1) c3;
                p73 a2 = m63.b.a(k63Var, list);
                rn1Var = rn1Var3 instanceof rn1 ? rn1Var3 : null;
                if (rn1Var != null && (d0 = rn1Var.d0(a2, kd1Var)) != null) {
                    sl1Var = d0;
                    return e0(f63Var, k63Var, list, z, sl1Var, new hd1(f63Var, k63Var, list, z));
                }
                e2 = rn1Var3.L(a2);
                e2.getClass();
            }
        } else if (c3 instanceof u50) {
            e2 = he0.a(de0.SCOPE_FOR_ABBREVIATION_TYPE, true, ((u50) c3).getName().h);
        } else {
            if (!(k63Var instanceof w11)) {
                throw new IllegalStateException("Unsupported classifier: " + c3 + " for constructor: " + k63Var);
            }
            e2 = zk2.e("member scope for intersection type", ((w11) k63Var).b);
        }
        sl1Var = e2;
        return e0(f63Var, k63Var, list, z, sl1Var, new hd1(f63Var, k63Var, list, z));
    }

    public static final ks2 d(ed1 ed1Var) {
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        ks2 ks2Var = m0 instanceof ks2 ? (ks2) m0 : null;
        if (ks2Var != null) {
            return ks2Var;
        }
        ya.w("This is should be simple type: ", ed1Var);
        return null;
    }

    public static final ks2 d0(sl1 sl1Var, f63 f63Var, k63 k63Var, List list, boolean z) {
        f63Var.getClass();
        k63Var.getClass();
        list.getClass();
        sl1Var.getClass();
        ls2 ls2Var = new ls2(k63Var, list, z, sl1Var, new hd1(sl1Var, f63Var, k63Var, list, z));
        return f63Var.isEmpty() ? ls2Var : new ns2(ls2Var, f63Var);
    }

    public static final Bundle e(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.h;
            Object obj = pair.i;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        ya.d(34, componentType.getCanonicalName(), " for key \"", str, "Illegal value array type ");
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    ya.d(34, obj.getClass().getCanonicalName(), " for key \"", str, "Illegal value type ");
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final ks2 e0(f63 f63Var, k63 k63Var, List list, boolean z, sl1 sl1Var, Function1 function1) {
        f63Var.getClass();
        k63Var.getClass();
        list.getClass();
        sl1Var.getClass();
        ls2 ls2Var = new ls2(k63Var, list, z, sl1Var, function1);
        return f63Var.isEmpty() ? ls2Var : new ns2(ls2Var, f63Var);
    }

    public static boolean h(ReactApplicationContext reactApplicationContext, Uri uri) {
        if (reactApplicationContext.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String S = S(reactApplicationContext, uri, "mime_type");
        int R = (int) R(reactApplicationContext, uri, "flags", 0L);
        if (TextUtils.isEmpty(S)) {
            return false;
        }
        if ((R & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(S) || (R & 8) == 0) {
            return (TextUtils.isEmpty(S) || (R & 2) == 0) ? false : true;
        }
        return true;
    }

    public static final ks2 h0(ed1 ed1Var) {
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        if (m0 instanceof wl0) {
            return ((wl0) m0).j;
        }
        if (m0 instanceof ks2) {
            return (ks2) m0;
        }
        ka1.a();
        return null;
    }

    public static void i(Cursor cursor) {
        if (cursor != null) {
            try {
                st2.t(cursor);
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean i0(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }

    public static final id1 j(id1 id1Var, HashSet hashSet) {
        ks2 ks2Var;
        id1 j;
        h10 h10Var = h10.s;
        k63 R = h10Var.R(id1Var);
        if (hashSet.add(R)) {
            h73 G = ir0.G(R);
            if (G != null) {
                id1 v = ij.v(G);
                id1 j2 = j(v, hashSet);
                if (j2 != null) {
                    return ((j2 instanceof ms2) && ir0.X((ms2) j2) && ir0.W(id1Var) && (ir0.R(h10Var.R(v)) || ((v instanceof ms2) && ir0.X((ms2) v)))) ? h10Var.M0(v) : (ir0.W(j2) || !ir0.U(id1Var)) ? j2 : h10Var.M0(j2);
                }
            } else {
                if (!ir0.R(R)) {
                    return id1Var;
                }
                id1Var.getClass();
                if (id1Var instanceof ed1) {
                    ks2Var = d01.g((ed1) id1Var);
                } else {
                    StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb.append(id1Var);
                    sb.append(", ");
                    ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
                    ks2Var = null;
                }
                if (ks2Var != null && (j = j(ks2Var, hashSet)) != null) {
                    return !ir0.W(id1Var) ? j : ir0.W(j) ? id1Var : ((j instanceof ms2) && ir0.X((ms2) j)) ? id1Var : h10Var.M0(j);
                }
            }
        }
        return null;
    }

    public static final Type k(da1 da1Var, boolean z) {
        b81 i = da1Var.i();
        if (i instanceof ga1) {
            return new v73((ga1) i);
        }
        if (!(i instanceof p71)) {
            w82.s("Unsupported type classifier: ", da1Var);
            return null;
        }
        p71 p71Var = (p71) i;
        Class G = z ? pa3.G(p71Var) : pa3.F(p71Var);
        List g = da1Var.g();
        if (g.isEmpty()) {
            return G;
        }
        if (!G.isArray()) {
            return o(G, g);
        }
        if (G.getComponentType().isPrimitive()) {
            return G;
        }
        ja1 ja1Var = (ja1) us.z0(g);
        if (ja1Var == null) {
            w82.o("kotlin.Array must have exactly one type argument: ", da1Var);
            return null;
        }
        la1 la1Var = ja1Var.a;
        da1 da1Var2 = ja1Var.b;
        int i2 = la1Var == null ? -1 : k83.a[la1Var.ordinal()];
        if (i2 == -1 || i2 == 1) {
            return G;
        }
        if (i2 != 2 && i2 != 3) {
            ka1.a();
            return null;
        }
        da1Var2.getClass();
        Type k = k(da1Var2, false);
        return k instanceof Class ? G : new lt0(k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        if ((r5 instanceof defpackage.u02) == false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String l(defpackage.ms0 r5, int r6) {
        /*
            r0 = r6 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r6 = r6 & 2
            if (r6 == 0) goto Le
            r1 = r2
        Le:
            r5.getClass()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            if (r1 == 0) goto L30
            boolean r1 = r5 instanceof defpackage.wv
            if (r1 == 0) goto L1f
            java.lang.String r1 = "<init>"
            goto L2d
        L1f:
            r1 = r5
            l00 r1 = (defpackage.l00) r1
            gp1 r1 = r1.getName()
            java.lang.String r1 = r1.b()
            r1.getClass()
        L2d:
            r6.append(r1)
        L30:
            java.lang.String r1 = "("
            r6.append(r1)
            pd1 r1 = r5.z()
            zs0 r2 = defpackage.zs0.i
            if (r1 == 0) goto L4f
            ed1 r1 = r1.getType()
            r1.getClass()
            g73 r3 = defpackage.g73.k
            java.lang.Object r1 = defpackage.f00.U(r1, r3, r2)
            g71 r1 = (defpackage.g71) r1
            r6.append(r1)
        L4f:
            java.util.List r1 = r5.f0()
            java.util.Iterator r1 = r1.iterator()
        L57:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L76
            java.lang.Object r3 = r1.next()
            eb3 r3 = (defpackage.eb3) r3
            ed1 r3 = r3.getType()
            r3.getClass()
            g73 r4 = defpackage.g73.k
            java.lang.Object r3 = defpackage.f00.U(r3, r4, r2)
            g71 r3 = (defpackage.g71) r3
            r6.append(r3)
            goto L57
        L76:
            java.lang.String r1 = ")"
            r6.append(r1)
            if (r0 == 0) goto Lbc
            boolean r0 = r5 instanceof defpackage.wv
            if (r0 == 0) goto L82
            goto La4
        L82:
            ed1 r0 = r5.getReturnType()
            r0.getClass()
            gp1 r1 = defpackage.vc1.e
            yo0 r1 = defpackage.zw2.d
            boolean r0 = defpackage.vc1.D(r0, r1)
            if (r0 == 0) goto Laa
            ed1 r0 = r5.getReturnType()
            r0.getClass()
            boolean r0 = defpackage.u73.e(r0)
            if (r0 != 0) goto Laa
            boolean r0 = r5 instanceof defpackage.u02
            if (r0 != 0) goto Laa
        La4:
            java.lang.String r5 = "V"
            r6.append(r5)
            goto Lbc
        Laa:
            ed1 r5 = r5.getReturnType()
            r5.getClass()
            g73 r0 = defpackage.g73.k
            java.lang.Object r5 = defpackage.f00.U(r5, r0, r2)
            g71 r5 = (defpackage.g71) r5
            r6.append(r5)
        Lbc:
            java.lang.String r5 = r6.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.l(ms0, int):java.lang.String");
    }

    public static final String m(mm mmVar) {
        mmVar.getClass();
        if (!r40.n(mmVar)) {
            k00 i = mmVar.i();
            rn1 rn1Var = i instanceof rn1 ? (rn1) i : null;
            if (rn1Var != null && !rn1Var.getName().i) {
                mm a2 = mmVar.a();
                gs2 gs2Var = a2 instanceof gs2 ? (gs2) a2 : null;
                if (gs2Var != null) {
                    String l = l(gs2Var, 3);
                    String str = g41.a;
                    lq g = g41.g(t40.g(rn1Var).a);
                    return (g != null ? v51.e(g) : f00.p(rn1Var, ls1.r)) + '.' + l;
                }
            }
        }
        return null;
    }

    public static sl1 n(List list, String str) {
        rl1 rl1Var;
        dt2 dt2Var = new dt2();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            rl1Var = rl1.b;
            if (!hasNext) {
                break;
            }
            sl1 sl1Var = (sl1) it.next();
            if (sl1Var != rl1Var) {
                if (sl1Var instanceof ro) {
                    at.V(dt2Var, ((ro) sl1Var).c);
                } else {
                    dt2Var.add(sl1Var);
                }
            }
        }
        int i = dt2Var.h;
        return i != 0 ? i != 1 ? new ro(str, (sl1[]) dt2Var.toArray(new sl1[0])) : (sl1) dt2Var.get(0) : rl1Var;
    }

    public static final qw1 o(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(ws.T(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(A((ja1) it.next()));
            }
            return new qw1(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(ws.T(list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(A((ja1) it2.next()));
            }
            return new qw1(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        qw1 o = o(declaringClass, list.subList(length, list.size()));
        List subList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(ws.T(subList));
        Iterator it3 = subList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(A((ja1) it3.next()));
        }
        return new qw1(cls, o, arrayList3);
    }

    public static boolean p(ReactApplicationContext reactApplicationContext, Uri uri) {
        Cursor cursor = null;
        try {
            try {
                cursor = reactApplicationContext.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
                boolean z = cursor.getCount() > 0;
                i(cursor);
                return z;
            } catch (Exception e2) {
                Log.w("DocumentFile", "Failed query: " + e2);
                i(cursor);
                return false;
            }
        } catch (Throwable th) {
            i(cursor);
            throw th;
        }
    }

    public static jg3 q(tv tvVar, int i, ArrayList arrayList, jg3 jg3Var) {
        int i2;
        int i3 = i == 0 ? tvVar.m0 : tvVar.n0;
        if (i3 != -1 && (jg3Var == null || i3 != jg3Var.b)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                jg3 jg3Var2 = (jg3) arrayList.get(i4);
                if (jg3Var2.b == i3) {
                    if (jg3Var != null) {
                        jg3Var.c(i, jg3Var2);
                        arrayList.remove(jg3Var);
                    }
                    jg3Var = jg3Var2;
                } else {
                    i4++;
                }
            }
        } else if (i3 != -1) {
            return jg3Var;
        }
        if (jg3Var == null) {
            if (tvVar instanceof dv0) {
                dv0 dv0Var = (dv0) tvVar;
                int i5 = 0;
                while (true) {
                    if (i5 >= dv0Var.q0) {
                        i2 = -1;
                        break;
                    }
                    tv tvVar2 = dv0Var.p0[i5];
                    if ((i == 0 && (i2 = tvVar2.m0) != -1) || (i == 1 && (i2 = tvVar2.n0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        jg3 jg3Var3 = (jg3) arrayList.get(i6);
                        if (jg3Var3.b == i2) {
                            jg3Var = jg3Var3;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (jg3Var == null) {
                jg3Var = new jg3();
                jg3Var.a = new ArrayList();
                jg3Var.d = null;
                jg3Var.e = -1;
                int i7 = jg3.f;
                jg3.f = i7 + 1;
                jg3Var.b = i7;
                jg3Var.c = i;
            }
            arrayList.add(jg3Var);
        }
        ArrayList arrayList2 = jg3Var.a;
        if (arrayList2.contains(tvVar)) {
            return jg3Var;
        }
        arrayList2.add(tvVar);
        if (tvVar instanceof ju0) {
            ju0 ju0Var = (ju0) tvVar;
            ju0Var.s0.c(ju0Var.t0 == 0 ? 1 : 0, jg3Var, arrayList);
        }
        int i8 = jg3Var.b;
        if (i == 0) {
            tvVar.m0 = i8;
            tvVar.H.c(i, jg3Var, arrayList);
            tvVar.J.c(i, jg3Var, arrayList);
        } else {
            tvVar.n0 = i8;
            tvVar.I.c(i, jg3Var, arrayList);
            tvVar.L.c(i, jg3Var, arrayList);
            tvVar.K.c(i, jg3Var, arrayList);
        }
        tvVar.O.c(i, jg3Var, arrayList);
        return jg3Var;
    }

    public static final ea3 r(ks2 ks2Var, ks2 ks2Var2) {
        ks2Var.getClass();
        ks2Var2.getClass();
        return ks2Var.equals(ks2Var2) ? ks2Var : new yl0(ks2Var, ks2Var2);
    }

    public static k32 s(String str) {
        if (str.equals("http/1.0")) {
            return k32.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return k32.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return k32.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return k32.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return k32.SPDY_3;
        }
        if (str.equals("quic")) {
            return k32.QUIC;
        }
        ya.t("Unexpected protocol: ".concat(str));
        return null;
    }

    public static final a31 u(Class cls) {
        if (cls.equals(Unit.class)) {
            return ks1.o;
        }
        if (cls.equals(Bundle.class)) {
            return ls1.m;
        }
        if (cls.equals(int[].class)) {
            return ms1.n;
        }
        if (cls.equals(float[].class)) {
            return ks1.n;
        }
        if (cls.equals(double[].class)) {
            return nb0.m;
        }
        if (cls.equals(boolean[].class)) {
            return ks1.m;
        }
        if (cls.equals(byte[].class)) {
            return ms1.m;
        }
        if (cls.equals(URI.class)) {
            return h10.o;
        }
        if (cls.equals(URL.class)) {
            return nb0.o;
        }
        if (cls.equals(Uri.class)) {
            return nb0.l;
        }
        if (cls.equals(File.class)) {
            return js1.n;
        }
        if (cls.equals(Pair.class)) {
            return js1.o;
        }
        if (cls.equals(Long.TYPE)) {
            return nb0.n;
        }
        if (cls.equals(ab0.class)) {
            return jj1.l;
        }
        if (cls.equals(JavaScriptArrayBuffer.class)) {
            return h10.n;
        }
        if (cls.equals(ArrayBuffer.class)) {
            return is1.n;
        }
        if (cls.equals(NativeArrayBuffer.class)) {
            return is1.p;
        }
        if (cls.equals(Object.class)) {
            return jj1.k;
        }
        return null;
    }

    public static ArrayList w(ArrayList arrayList, float f) {
        int i;
        int i2;
        int i3;
        nz1[] nz1VarArr;
        int i4;
        int size = arrayList.size();
        nz1[] nz1VarArr2 = new nz1[size];
        for (int i5 = 0; i5 < size; i5++) {
            nz1VarArr2[i5] = new nz1(null, null);
        }
        Float X = X(((lt) arrayList.get(0)).b, f);
        float f2 = 0.0f;
        float floatValue = X != null ? X.floatValue() : 0.0f;
        int size2 = arrayList.size();
        int i6 = 0;
        boolean z = false;
        while (true) {
            i = 1;
            if (i6 >= size2) {
                break;
            }
            lt ltVar = (lt) arrayList.get(i6);
            Float X2 = X(ltVar.b, f);
            if (X2 == null) {
                X2 = i6 == 0 ? Float.valueOf(0.0f) : i6 == arrayList.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (X2 != null) {
                floatValue = Math.max(X2.floatValue(), floatValue);
                nz1VarArr2[i6] = new nz1(ltVar.a, Float.valueOf(floatValue));
            } else {
                z = true;
            }
            i6++;
        }
        if (z) {
            int i7 = 0;
            for (int i8 = 1; i8 < size; i8++) {
                Float f3 = nz1VarArr2[i8].b;
                Float f4 = nz1VarArr2[i7].b;
                int i9 = i8 - i7;
                int i10 = i9 - 1;
                if (f3 != null && f4 != null && i10 > 0) {
                    float floatValue2 = (f3.floatValue() - f4.floatValue()) / i9;
                    if (1 <= i10) {
                        int i11 = 1;
                        while (true) {
                            int i12 = i7 + i11;
                            nz1VarArr2[i12] = new nz1(((lt) arrayList.get(i12)).a, Float.valueOf((i11 * floatValue2) + f4.floatValue()));
                            if (i11 == i10) {
                                break;
                            }
                            i11++;
                        }
                    }
                } else if (f3 == null) {
                }
                i7 = i8;
            }
        }
        ArrayList D0 = mc.D0(nz1VarArr2);
        int i13 = size - 1;
        int i14 = 1;
        int i15 = 0;
        while (i14 < i13) {
            if (nz1VarArr2[i14].a == null && (i4 = i14 + i15) >= i) {
                int i16 = i4 - 1;
                Float f5 = ((nz1) D0.get(i16)).b;
                int i17 = i4 + 1;
                Float f6 = ((nz1) D0.get(i17)).b;
                Float f7 = ((nz1) D0.get(i4)).b;
                if (f5 != null && f6 != null && f7 != null) {
                    float floatValue3 = f7.floatValue() - f5.floatValue();
                    float floatValue4 = f6.floatValue() - f7.floatValue();
                    float floatValue5 = f6.floatValue() - f5.floatValue();
                    Integer num = ((nz1) D0.get(i16)).a;
                    Integer num2 = ((nz1) D0.get(i17)).a;
                    if (ij.n(floatValue3, floatValue4)) {
                        D0.remove(i4);
                        i15--;
                    } else if (ij.n(floatValue3, f2)) {
                        ((nz1) D0.get(i4)).a = num2;
                    } else if (ij.n(floatValue4, f2)) {
                        ((nz1) D0.get(i4)).a = num;
                    } else {
                        ArrayList arrayList2 = new ArrayList(9);
                        if (floatValue3 > floatValue4) {
                            int i18 = 0;
                            for (int i19 = 7; i18 < i19; i19 = 7) {
                                arrayList2.add(new nz1(null, Float.valueOf((((i18 + 7.0f) / 13.0f) * floatValue3) + f5.floatValue())));
                                i18++;
                                i14 = i14;
                                i13 = i13;
                            }
                            i2 = i14;
                            i3 = i13;
                            arrayList2.add(new nz1(null, Float.valueOf((0.33333334f * floatValue4) + f7.floatValue())));
                            arrayList2.add(new nz1(null, Float.valueOf((floatValue4 * 0.6666667f) + f7.floatValue())));
                        } else {
                            i2 = i14;
                            i3 = i13;
                            arrayList2.add(new nz1(null, Float.valueOf((0.33333334f * floatValue3) + f5.floatValue())));
                            arrayList2.add(new nz1(null, Float.valueOf((0.6666667f * floatValue3) + f5.floatValue())));
                            for (int i20 = 0; i20 < 7; i20++) {
                                arrayList2.add(new nz1(null, Float.valueOf(((i20 / 13.0f) * floatValue4) + f7.floatValue())));
                            }
                        }
                        double log = Math.log(0.5d) / ((float) Math.log(floatValue3 / floatValue5));
                        Iterator it = arrayList2.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            nz1 nz1Var = (nz1) next;
                            if (nz1Var.b != null) {
                                nz1[] nz1VarArr3 = nz1VarArr2;
                                float pow = (float) Math.pow((r11.floatValue() - f5.floatValue()) / floatValue5, log);
                                if (Math.abs(pow) <= Float.MAX_VALUE && !Float.isNaN(pow) && num != null) {
                                    int intValue = num.intValue();
                                    if (num2 != null) {
                                        nz1Var.a = Integer.valueOf(ot.b(intValue, num2.intValue(), pow));
                                    }
                                }
                                nz1VarArr2 = nz1VarArr3;
                            }
                        }
                        nz1VarArr = nz1VarArr2;
                        D0.remove(i4);
                        D0.addAll(i4, arrayList2);
                        i15 += 8;
                        i14 = i2 + 1;
                        nz1VarArr2 = nz1VarArr;
                        i13 = i3;
                        f2 = 0.0f;
                        i = 1;
                    }
                }
            }
            i2 = i14;
            i3 = i13;
            nz1VarArr = nz1VarArr2;
            i14 = i2 + 1;
            nz1VarArr2 = nz1VarArr;
            i13 = i3;
            f2 = 0.0f;
            i = 1;
        }
        return D0;
    }

    public static final int x(Context context) {
        int i;
        context.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return 0;
        }
        i = context.getResources().getConfiguration().fontWeightAdjustment;
        return i;
    }

    public static final a31 z(Class cls, mv1 mv1Var) {
        return Map.class.isAssignableFrom(cls) ? jj1.m : Enum.class.isAssignableFrom(cls) ? is1.o : Record.class.isAssignableFrom(cls) ? mv1Var != null ? new oc0(mv1Var) : ms1.o : jo0.class.isAssignableFrom(cls) ? ls1.n : v52.class.isAssignableFrom(cls) ? ls1.o : Object[].class.isAssignableFrom(cls) ? js1.m : Collection.class.isAssignableFrom(cls) ? h10.m : ks1.o;
    }

    public abstract int B();

    public abstract int C();

    public abstract int D(View view);

    public abstract int E(CoordinatorLayout coordinatorLayout);

    public abstract int F();

    public abstract boolean I(float f);

    public abstract boolean J(View view);

    public abstract boolean L(float f, float f2);

    public abstract boolean a0(View view, float f);

    public abstract int f(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract void f0(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract float g(int i);

    public abstract void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    public abstract int t(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int v();

    public abstract int y();
}
