package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tx2 {
    public static boolean a;
    public static fs d;
    public static Field g;
    public static boolean h;
    public static Class i;
    public static boolean j;
    public static Field k;
    public static boolean l;
    public static Field m;
    public static boolean n;
    public static kh2 b = kh2.h;
    public static final fs c = new fs(null, null, null);
    public static final zv2 e = zv2.l;
    public static final aw2 f = aw2.j;

    public static final rn1 A(vn1 vn1Var, lq lqVar) {
        vn1Var.getClass();
        lqVar.getClass();
        cr B = B(vn1Var, lqVar);
        if (B instanceof rn1) {
            return (rn1) B;
        }
        return null;
    }

    public static final cr B(vn1 vn1Var, lq lqVar) {
        vn1Var.getClass();
        lqVar.getClass();
        if (vn1Var.U(a21.c) != null) {
            ya.a();
            return null;
        }
        re1 Q = vn1Var.Q(lqVar.a);
        yo0 yo0Var = lqVar.b.a;
        yo0Var.getClass();
        List e2 = yo0.e(yo0Var);
        se1 se1Var = Q.n;
        gp1 gp1Var = (gp1) us.i0(e2);
        hs1 hs1Var = hs1.n;
        cr a2 = se1Var.a(gp1Var, hs1Var);
        if (a2 != null) {
            for (gp1 gp1Var2 : e2.subList(1, e2.size())) {
                if (a2 instanceof rn1) {
                    cr a3 = ((rn1) a2).l0().a(gp1Var2, hs1Var);
                    a2 = a3 instanceof rn1 ? (rn1) a3 : null;
                    if (a2 != null) {
                    }
                }
            }
            return a2;
        }
        return null;
    }

    public static final rn1 C(vn1 vn1Var, lq lqVar, l lVar) {
        vn1Var.getClass();
        lqVar.getClass();
        lVar.getClass();
        rn1 A = A(vn1Var, lqVar);
        return A != null ? A : lVar.r(lqVar, bq2.U(new d53(bq2.S(lqVar, cl0.i), k6.C)));
    }

    public static Context D(l5 l5Var) {
        Object cj2Var;
        ArrayList arrayList = l5Var.a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                l5 l5Var2 = (l5) it.next();
                if (!(l5Var2 instanceof y02)) {
                    return D(l5Var2);
                }
                y02 y02Var = (y02) l5Var2;
                try {
                    UIManager uIManager = y02Var.i;
                    cj2Var = uIManager != null ? uIManager.resolveView(y02Var.f) : null;
                } catch (Throwable th) {
                    cj2Var = new cj2(th);
                }
                if (cj2Var instanceof cj2) {
                    cj2Var = null;
                }
                View view = (View) cj2Var;
                if (view != null) {
                    return view.getContext();
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r3 = r3.getRoundedCorner(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.fk2 F(android.view.Display r3, int r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 < r1) goto L36
            android.view.RoundedCorner r3 = defpackage.eg.q(r3, r4)
            if (r3 == 0) goto L36
            fk2 r4 = new fk2
            int r0 = defpackage.eg.z(r3)
            if (r0 == 0) goto L29
            r1 = 1
            if (r0 == r1) goto L2a
            r1 = 2
            if (r0 == r1) goto L2a
            r1 = 3
            if (r0 != r1) goto L1f
            goto L2a
        L1f:
            java.lang.String r3 = "Invalid position: "
            java.lang.String r3 = defpackage.jv1.d(r0, r3)
            defpackage.ya.i(r3)
            return r2
        L29:
            r1 = 0
        L2a:
            int r0 = defpackage.ek2.b(r3)
            android.graphics.Point r3 = defpackage.ek2.c(r3)
            r4.<init>(r1, r0, r3)
            return r4
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx2.F(android.view.Display, int):fk2");
    }

    public static final boolean H(int i2, byte[] bArr, byte[] bArr2) {
        int nextInt;
        bArr.getClass();
        bArr2.getClass();
        if (bArr2.length + i2 <= bArr.length) {
            Iterable z01Var = new z01(0, bArr2.length - 1, 1);
            if (!(z01Var instanceof Collection) || !((Collection) z01Var).isEmpty()) {
                Iterator it = z01Var.iterator();
                do {
                    y01 y01Var = (y01) it;
                    if (y01Var.j) {
                        nextInt = y01Var.nextInt();
                    }
                } while (bArr[i2 + nextInt] == bArr2[nextInt]);
            }
            return true;
        }
        return false;
    }

    public static int I(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        if (i2 == 512) {
            return 9;
        }
        ya.i(jv1.d(i2, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static final boolean J(int i2, int i3, ki2 ki2Var) {
        return ki2Var == null ? ((float) ((int) (((float) i2) * 1.3333334f))) >= 2048.0f && ((int) (((float) i3) * 1.3333334f)) >= 2048 : ((int) (((float) i2) * 1.3333334f)) >= ki2Var.a && ((int) (((float) i3) * 1.3333334f)) >= ki2Var.b;
    }

    public static final boolean K(ed0 ed0Var, ki2 ki2Var) {
        if (ed0Var == null) {
            return false;
        }
        ed0Var.L();
        int i2 = ed0Var.j;
        if (i2 == 90 || i2 == 270) {
            ed0Var.L();
            int i3 = ed0Var.m;
            ed0Var.L();
            return J(i3, ed0Var.l, ki2Var);
        }
        ed0Var.L();
        int i4 = ed0Var.l;
        ed0Var.L();
        return J(i4, ed0Var.m, ki2Var);
    }

    public static final boolean L(Throwable th) {
        Class<?> cls = th.getClass();
        while (!a21.h(cls.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            cls = cls.getSuperclass();
            if (cls == null) {
                return false;
            }
        }
        return true;
    }

    public static final HashMap M(String str, Serializable serializable) {
        return tj1.m0(new Pair(str, serializable));
    }

    public static final HashMap N(String str, String str2) {
        return tj1.m0(new Pair("bubbled", str), new Pair("captured", str2));
    }

    public static in1 Q(MappedByteBuffer mappedByteBuffer) {
        long j2;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i2 = duplicate.getShort() & 65535;
        if (i2 > 100) {
            ya.t("Cannot read metadata.");
            return null;
        }
        duplicate.position(duplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j2 = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            duplicate.position(duplicate.position() + ((int) (j2 - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j3 = duplicate.getInt() & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = duplicate.getInt();
                long j4 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    duplicate.position((int) (j4 + j2));
                    in1 in1Var = new in1();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    in1Var.k = duplicate;
                    in1Var.h = position;
                    int i7 = position - duplicate.getInt(position);
                    in1Var.i = i7;
                    in1Var.j = ((ByteBuffer) in1Var.k).getShort(i7);
                    return in1Var;
                }
            }
        }
        ya.t("Cannot read metadata.");
        return null;
    }

    public static void R(cb2 cb2Var, FrameLayout frameLayout, int i2, ReadableArray readableArray) {
        if (frameLayout == null) {
            w82.r("Required value was null.");
            return;
        }
        if (i2 == 1) {
            if (readableArray != null) {
                U(cb2Var, frameLayout, readableArray);
                return;
            } else {
                w82.r("Required value was null.");
                return;
            }
        }
        if (i2 == 2) {
            if (readableArray != null) {
                cb2Var.scrollToEnd(frameLayout, new eb2(readableArray.getBoolean(0)));
                return;
            } else {
                w82.r("Required value was null.");
                return;
            }
        }
        if (i2 == 3) {
            cb2Var.flashScrollIndicators(frameLayout);
            return;
        }
        throw new IllegalArgumentException("Unsupported command " + i2 + " received by " + cb2Var.getClass().getSimpleName() + ".");
    }

    public static void S(cb2 cb2Var, FrameLayout frameLayout, String str, ReadableArray readableArray) {
        if (frameLayout == null) {
            w82.r("Required value was null.");
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != -402165208) {
            if (hashCode != 28425985) {
                if (hashCode == 2055114131 && str.equals("scrollToEnd")) {
                    if (readableArray != null) {
                        cb2Var.scrollToEnd(frameLayout, new eb2(readableArray.getBoolean(0)));
                        return;
                    } else {
                        w82.r("Required value was null.");
                        return;
                    }
                }
            } else if (str.equals("flashScrollIndicators")) {
                cb2Var.flashScrollIndicators(frameLayout);
                return;
            }
        } else if (str.equals("scrollTo")) {
            if (readableArray != null) {
                U(cb2Var, frameLayout, readableArray);
                return;
            } else {
                w82.r("Required value was null.");
                return;
            }
        }
        ya.i(st2.l("Unsupported command ", str, " received by ", cb2Var.getClass().getSimpleName(), "."));
    }

    public static void U(cb2 cb2Var, Object obj, ReadableArray readableArray) {
        cb2Var.scrollTo(obj, new db2(Math.round(jo0.c0((float) readableArray.getDouble(0))), Math.round(jo0.c0((float) readableArray.getDouble(1))), readableArray.getBoolean(2)));
    }

    public static Enum V(Class cls, Object obj) {
        if (obj instanceof v21) {
            return Enum.valueOf(cls, "UNDEFINED");
        }
        if (obj instanceof u21) {
            return null;
        }
        String str = (String) obj;
        if (str.equals("2-digit")) {
            return Enum.valueOf(cls, "DIGIT2");
        }
        for (Enum r3 : (Enum[]) cls.getEnumConstants()) {
            if (r3.name().compareToIgnoreCase(str) == 0) {
                return r3;
            }
        }
        return null;
    }

    public static final boolean W(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        return H(0, bArr, bArr2);
    }

    public static h41 X(s73 s73Var, boolean z, oe1 oe1Var, int i2) {
        boolean z2 = (i2 & 1) != 0 ? false : z;
        boolean z3 = (i2 & 2) == 0;
        if ((i2 & 4) != 0) {
            oe1Var = null;
        }
        return new h41(s73Var, z3, z2, oe1Var != null ? f73.W(oe1Var) : null, 34);
    }

    public static final u40 Y(ra3 ra3Var) {
        ra3Var.getClass();
        u40 u40Var = (u40) m31.d.get(ra3Var);
        return u40Var == null ? v40.f(ra3Var) : u40Var;
    }

    public static Object a(String str, Object obj, Object obj2, Double d2, Object obj3) {
        if (obj instanceof v21) {
            return obj3;
        }
        if (!(obj instanceof Double)) {
            throw new n70(str.concat(" value is invalid."), 4);
        }
        double doubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(doubleValue) || doubleValue > d2.doubleValue() || doubleValue < ((Double) obj2).doubleValue()) {
            throw new n70(str.concat(" value is invalid."), 4);
        }
        return obj;
    }

    public static Object b(Map map, String str, int i2, Object obj, Object obj2) {
        Object e2 = aq1.e(str, map);
        if (e2 instanceof v21) {
            return obj2;
        }
        if (e2 instanceof u21) {
            e2 = "";
        }
        if (i2 == 1 && !(e2 instanceof Boolean)) {
            throw new n70("Boolean option expected but not found", 4);
        }
        if (i2 == 2 && !(e2 instanceof String)) {
            throw new n70("String option expected but not found", 4);
        }
        if ((obj instanceof v21) || Arrays.asList((Object[]) obj).contains(e2)) {
            return e2;
        }
        throw new n70("String option expected but not found", 4);
    }

    public static final lq c(String str) {
        xo0 xo0Var = xw2.a;
        return new lq(xw2.h, gp1.e(str));
    }

    public static final lq d(String str) {
        xo0 xo0Var = xw2.a;
        return new lq(xw2.a, gp1.e(str));
    }

    public static final lq e(String str) {
        xo0 xo0Var = xw2.a;
        return new lq(xw2.c, gp1.e(str));
    }

    public static final void f(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> entrySet = linkedHashMap.entrySet();
        int j0 = uj1.j0(ws.T(entrySet));
        if (j0 < 16) {
            j0 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(j0);
        for (Map.Entry entry : entrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
    }

    public static final lq g(gp1 gp1Var) {
        xo0 xo0Var = xw2.a;
        lq lqVar = xw2.l;
        return new lq(lqVar.a, gp1.e(gp1Var.c().concat(lqVar.f().c())));
    }

    public static final lq h(String str) {
        xo0 xo0Var = xw2.a;
        return new lq(xw2.b, gp1.e(str));
    }

    public static final lq i(lq lqVar) {
        xo0 xo0Var = xw2.a;
        return new lq(xw2.a, gp1.e("U".concat(lqVar.f().c())));
    }

    public static final byte[] k(String str) {
        try {
            Charset forName = Charset.forName("ASCII");
            forName.getClass();
            byte[] bytes = str.getBytes(forName);
            bytes.getClass();
            return bytes;
        } catch (UnsupportedEncodingException e2) {
            w82.l("ASCII not found!", e2);
            return null;
        }
    }

    public static final rz m(ks2 ks2Var, dr drVar, int i2) {
        if (drVar == null || he0.f(drVar)) {
            return null;
        }
        int size = drVar.g0().size() + i2;
        if (drVar.P()) {
            List subList = ks2Var.d0().subList(i2, size);
            k00 i3 = drVar.i();
            return new rz(drVar, subList, m(ks2Var, i3 instanceof dr ? (dr) i3 : null, size));
        }
        if (size != ks2Var.d0().size()) {
            r40.n(drVar);
        }
        return new rz(drVar, ks2Var.d0().subList(i2, ks2Var.d0().size()), (rz) null);
    }

    public static final List r(dr drVar) {
        List list;
        Object obj;
        k63 s;
        List g0 = drVar.g0();
        g0.getClass();
        if (!drVar.P() && !(drVar.i() instanceof mm)) {
            return g0;
        }
        int i2 = t40.a;
        k6 k6Var = k6.A;
        List U = bq2.U(new qk0(new bl0(new ta0(bq2.P(bq2.S(drVar, k6Var), 1), y63.l), true, y63.m), y63.n, fq2.h));
        Iterator it = bq2.P(bq2.S(drVar, k6Var), 1).iterator();
        while (true) {
            list = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (obj instanceof rn1) {
                break;
            }
        }
        rn1 rn1Var = (rn1) obj;
        if (rn1Var != null && (s = rn1Var.s()) != null) {
            list = s.getParameters();
        }
        if (list == null) {
            list = zc0.h;
        }
        if (U.isEmpty() && list.isEmpty()) {
            List g02 = drVar.g0();
            g02.getClass();
            return g02;
        }
        ArrayList u0 = us.u0(U, list);
        ArrayList arrayList = new ArrayList(ws.T(u0));
        Iterator it2 = u0.iterator();
        while (it2.hasNext()) {
            h73 h73Var = (h73) it2.next();
            h73Var.getClass();
            arrayList.add(new fo(h73Var, drVar, g0.size()));
        }
        return us.u0(g0, arrayList);
    }

    public static final void s(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        w82.i("toIndex (", i2, ") is greater than size (", i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0022, code lost:
    
        if (r1 <= r2) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.fl t(defpackage.xo0 r7, defpackage.sh1 r8, defpackage.vn1 r9, java.io.InputStream r10) {
        /*
            r7.getClass()
            r9.getClass()
            al r0 = defpackage.al.f     // Catch: java.lang.Throwable -> L60
            al r6 = defpackage.zk2.C(r10)     // Catch: java.lang.Throwable -> L60
            al r0 = defpackage.al.f     // Catch: java.lang.Throwable -> L60
            int r1 = r6.c     // Catch: java.lang.Throwable -> L60
            r0.getClass()     // Catch: java.lang.Throwable -> L60
            int r2 = r0.c     // Catch: java.lang.Throwable -> L60
            int r3 = r6.b     // Catch: java.lang.Throwable -> L60
            int r4 = r0.b     // Catch: java.lang.Throwable -> L60
            if (r3 != 0) goto L20
            if (r4 != 0) goto L63
            if (r1 != r2) goto L63
            goto L24
        L20:
            if (r3 != r4) goto L63
            if (r1 > r2) goto L63
        L24:
            pg0 r1 = new pg0     // Catch: java.lang.Throwable -> L60
            r1.<init>()     // Catch: java.lang.Throwable -> L60
            defpackage.gl.a(r1)     // Catch: java.lang.Throwable -> L60
            q61 r2 = defpackage.e22.r     // Catch: java.lang.Throwable -> L60
            r2.getClass()     // Catch: java.lang.Throwable -> L60
            ls r3 = new ls     // Catch: java.lang.Throwable -> L60
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r2.b(r3, r1)     // Catch: java.lang.Throwable -> L60
            j0 r1 = (defpackage.j0) r1     // Catch: java.lang.Throwable -> L60
            r2 = 0
            r3.a(r2)     // Catch: defpackage.j21 -> L5b java.lang.Throwable -> L60
            boolean r2 = r1.b()     // Catch: java.lang.Throwable -> L60
            if (r2 == 0) goto L4a
            e22 r1 = (defpackage.e22) r1     // Catch: java.lang.Throwable -> L60
        L48:
            r5 = r1
            goto L65
        L4a:
            qf r7 = new qf     // Catch: java.lang.Throwable -> L60
            r7.<init>()     // Catch: java.lang.Throwable -> L60
            j21 r8 = new j21     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L60
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L60
            r8.h = r1     // Catch: java.lang.Throwable -> L60
            throw r8     // Catch: java.lang.Throwable -> L60
        L5b:
            r0 = move-exception
            r7 = r0
            r7.h = r1     // Catch: java.lang.Throwable -> L60
            throw r7     // Catch: java.lang.Throwable -> L60
        L60:
            r0 = move-exception
            r7 = r0
            goto L94
        L63:
            r1 = 0
            goto L48
        L65:
            r10.close()
            if (r5 == 0) goto L73
            fl r1 = new fl
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L73:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Kotlin built-in definition format version is not supported: expected "
            r8.<init>(r9)
            r8.append(r0)
            java.lang.String r9 = ", actual "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r9 = ". Please update Kotlin"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L94:
            throw r7     // Catch: java.lang.Throwable -> L95
        L95:
            r0 = move-exception
            r8 = r0
            defpackage.wu1.h(r10, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx2.t(xo0, sh1, vn1, java.io.InputStream):fl");
    }

    public static final u40 w(e32 e32Var) {
        switch (e32Var == null ? -1 : j32.b[e32Var.ordinal()]) {
            case 1:
                u40 u40Var = v40.d;
                u40Var.getClass();
                return u40Var;
            case 2:
                u40 u40Var2 = v40.a;
                u40Var2.getClass();
                return u40Var2;
            case 3:
                u40 u40Var3 = v40.b;
                u40Var3.getClass();
                return u40Var3;
            case 4:
                u40 u40Var4 = v40.c;
                u40Var4.getClass();
                return u40Var4;
            case BinaryTag.DOUBLE /* 5 */:
                u40 u40Var5 = v40.e;
                u40Var5.getClass();
                return u40Var5;
            case BinaryTag.LIST /* 6 */:
                u40 u40Var6 = v40.f;
                u40Var6.getClass();
                return u40Var6;
            default:
                u40 u40Var7 = v40.a;
                u40Var7.getClass();
                return u40Var7;
        }
    }

    public static final Map x(kb0 kb0Var) {
        return tj1.n0(new Pair("top", Float.valueOf(jo0.b0(kb0Var.a))), new Pair("right", Float.valueOf(jo0.b0(kb0Var.b))), new Pair("bottom", Float.valueOf(jo0.b0(kb0Var.c))), new Pair("left", Float.valueOf(jo0.b0(kb0Var.d))));
    }

    public static final WritableMap y(kb0 kb0Var) {
        kb0Var.getClass();
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("top", jo0.b0(kb0Var.a));
        createMap.putDouble("right", jo0.b0(kb0Var.b));
        createMap.putDouble("bottom", jo0.b0(kb0Var.c));
        createMap.putDouble("left", jo0.b0(kb0Var.d));
        return createMap;
    }

    public static final synchronized void z() {
        synchronized (tx2.class) {
            if (!a) {
                bq1.H("static-webp");
                a = true;
            }
        }
    }

    public abstract String E();

    public abstract Class G();

    public abstract void O(u0 u0Var, u0 u0Var2);

    public abstract void P(u0 u0Var, Thread thread);

    public abstract Object T();

    public void Z(ut0 ut0Var, ReadableMap readableMap) {
        ut0Var.getClass();
        readableMap.getClass();
        if (readableMap.hasKey("shouldCancelWhenOutside")) {
            ut0Var.E = readableMap.getBoolean("shouldCancelWhenOutside");
        }
        if (readableMap.hasKey("enabled")) {
            ut0Var.E(readableMap.getBoolean("enabled"));
        }
        if (readableMap.hasKey("hitSlop")) {
            if (readableMap.isNull("hitSlop")) {
                ut0Var.w = null;
            } else if (readableMap.getType("hitSlop") == ReadableType.Number) {
                float c0 = jo0.c0((float) readableMap.getDouble("hitSlop"));
                ut0Var.F(c0, c0, c0, c0, Float.NaN, Float.NaN);
            } else {
                ReadableArray array = readableMap.getArray("hitSlop");
                array.getClass();
                ut0Var.F(zk2.r(array, 0), zk2.r(array, 1), zk2.r(array, 2), zk2.r(array, 3), zk2.r(array, 4), zk2.r(array, 5));
            }
        }
        if (readableMap.hasKey("needsPointerData")) {
            ut0Var.s = readableMap.getBoolean("needsPointerData");
        }
        if (readableMap.hasKey("dispatchesAnimatedEvents")) {
            ut0Var.t = readableMap.getBoolean("dispatchesAnimatedEvents");
        }
        if (readableMap.hasKey("dispatchesReanimatedEvents")) {
            ut0Var.u = readableMap.getBoolean("dispatchesReanimatedEvents");
        }
        if (readableMap.hasKey("manualActivation")) {
            ut0Var.A = readableMap.getBoolean("manualActivation");
        }
        if (readableMap.hasKey("mouseButton")) {
            ut0Var.J = readableMap.getInt("mouseButton");
        }
        if (readableMap.hasKey("testID")) {
            ut0Var.e = readableMap.getString("testID");
        }
        if (readableMap.hasKey("cancelsJSResponder")) {
            ut0Var.v = readableMap.getBoolean("cancelsJSResponder");
        }
    }

    public void j(Object obj) {
    }

    public abstract boolean l(Object obj);

    public abstract boolean n(v0 v0Var, r0 r0Var);

    public abstract boolean o(v0 v0Var, Object obj, Object obj2);

    public abstract boolean p(v0 v0Var, u0 u0Var, u0 u0Var2);

    public abstract List q(List list, String str);

    public abstract ut0 u(ReactApplicationContext reactApplicationContext);

    public abstract vt0 v(ut0 ut0Var);
}
