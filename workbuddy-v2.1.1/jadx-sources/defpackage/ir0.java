package defpackage;

import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Dynamic;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Proxy;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ir0 implements gm2, ie3 {
    public static volatile ks1 a;
    public static final kc0 b = new kc0("RESUME_TOKEN", 2);
    public static final float[] c = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static final v92 d = new v92();
    public static final byte[] e = new byte[0];

    public static h73 A(l63 l63Var, int i) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            Object obj = ((k63) l63Var).getParameters().get(i);
            obj.getClass();
            return (h73) obj;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return null;
    }

    public static final xo0 A0(xo0 xo0Var, xo0 xo0Var2) {
        xo0Var.getClass();
        yo0 yo0Var = xo0Var.a;
        xo0Var2.getClass();
        yo0 yo0Var2 = xo0Var2.a;
        if (!xo0Var.equals(xo0Var2) && !yo0Var2.c()) {
            String str = yo0Var.a;
            String str2 = yo0Var2.a;
            if (!gy2.D0(str, str2, false) || str.charAt(str2.length()) != '.') {
                return xo0Var;
            }
        }
        return yo0Var2.c() ? xo0Var : xo0Var.equals(xo0Var2) ? xo0.c : new xo0(yo0Var.a.substring(yo0Var2.a.length() + 1));
    }

    public static List B(l63 l63Var) {
        if (l63Var instanceof k63) {
            List parameters = ((k63) l63Var).getParameters();
            parameters.getClass();
            return parameters;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return null;
    }

    public static final String B0(String str) {
        str.getClass();
        int i = -1;
        int i2 = 0;
        if (!yx2.F0(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                ascii.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = ascii.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt = lowerCase.charAt(i3);
                    if (a21.o(charAt, 31) <= 0 || a21.o(charAt, 127) >= 0 || yx2.J0(" #%/:?@[\\]", charAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress t = (gy2.D0(str, "[", false) && str.endsWith("]")) ? t(1, str.length() - 1, str) : t(0, str.length(), str);
        if (t == null) {
            return null;
        }
        byte[] address = t.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return t.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        ik ikVar = new ik();
        while (i2 < address.length) {
            if (i2 == i) {
                ikVar.O(58);
                i2 += i5;
                if (i2 == 16) {
                    ikVar.O(58);
                }
            } else {
                if (i2 > 0) {
                    ikVar.O(58);
                }
                byte b2 = address[i2];
                byte[] bArr = ka3.a;
                ikVar.Q(((b2 & 255) << 8) | (address[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return ikVar.K();
    }

    public static final ArrayList C(gm gmVar) {
        gmVar.getClass();
        try {
            if (!(gmVar instanceof oo1)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(gmVar.a() ? gmVar.c() : x0(gmVar));
                return arrayList;
            }
            ArrayList arrayList2 = ((oo1) gmVar).a;
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList2.get(i);
                obj.getClass();
                arrayList3.add(x0((gm) obj));
            }
            return arrayList3;
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static final f63 C0(w6 w6Var) {
        w6Var.getClass();
        if (w6Var.isEmpty()) {
            f63.i.getClass();
            return f63.j;
        }
        qs2 qs2Var = f63.i;
        List w = zk2.w(new z6(w6Var));
        qs2Var.getClass();
        return qs2.c(w);
    }

    public static final cr D(k00 k00Var) {
        k00 i = k00Var.i();
        if (i == null || (k00Var instanceof zv1)) {
            return null;
        }
        if (!(i.i() instanceof zv1)) {
            return D(i);
        }
        if (i instanceof cr) {
            return (cr) i;
        }
        return null;
    }

    public static cs1 D0(eo eoVar) {
        if (eoVar instanceof bs1) {
            return ((bs1) eoVar).j;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(eoVar);
        sb.append(", ");
        ya.f(st2.f(ah2.a, eoVar.getClass(), sb));
        return null;
    }

    public static k63 E0(qj2 qj2Var) {
        qj2Var.getClass();
        if (qj2Var instanceof ks2) {
            return ((ks2) qj2Var).h0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
        return null;
    }

    public static ea3 F(br brVar, m73 m73Var) {
        m73Var.getClass();
        if (brVar.M(m73Var)) {
            return null;
        }
        if (m73Var instanceof m73) {
            return m73Var.b().m0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(m73Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, m73Var.getClass(), sb));
        return null;
    }

    public static ks2 F0(wl0 wl0Var) {
        if (wl0Var instanceof wl0) {
            return wl0Var.j;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(wl0Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, wl0Var.getClass(), sb));
        return null;
    }

    public static h73 G(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            cr c2 = ((k63) l63Var).c();
            if (c2 instanceof h73) {
                return (h73) c2;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return null;
    }

    public static void G0(double[] dArr, double[] dArr2, double d2) {
        dArr[0] = (dArr2[0] * d2) + (dArr[0] * 1.0d);
        dArr[1] = (dArr2[1] * d2) + (dArr[1] * 1.0d);
        dArr[2] = (d2 * dArr2[2]) + (1.0d * dArr[2]);
    }

    public static w73 H(m73 m73Var) {
        m73Var.getClass();
        if (m73Var instanceof m73) {
            ib3 a2 = m73Var.a();
            a2.getClass();
            return pa3.l(a2);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(m73Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, m73Var.getClass(), sb));
        return null;
    }

    public static final double H0(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    public static boolean I(id1 id1Var, xo0 xo0Var) {
        id1Var.getClass();
        xo0Var.getClass();
        if (id1Var instanceof ed1) {
            return ((ed1) id1Var).getAnnotations().b(xo0Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return false;
    }

    public static final double I0(double[] dArr) {
        dArr.getClass();
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = (d3 * d3) + (d2 * d2);
        double d5 = dArr[2];
        return Math.sqrt((d5 * d5) + d4);
    }

    public static final boolean J(rn1 rn1Var, om omVar) {
        rn1Var.getClass();
        omVar.getClass();
        k00 i = omVar.i();
        i.getClass();
        ks2 J = ((rn1) i).J();
        J.getClass();
        for (rn1 j = r40.j(rn1Var); j != null; j = r40.j(j)) {
            if (!(j instanceof ud1)) {
                ks2 J2 = j.J();
                if (J2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                ea3 ea3Var = null;
                arrayDeque.add(new ny2(J2, null));
                k63 h0 = J.h0();
                while (true) {
                    if (arrayDeque.isEmpty()) {
                        break;
                    }
                    ny2 ny2Var = (ny2) arrayDeque.poll();
                    ed1 ed1Var = ny2Var.a;
                    k63 h02 = ed1Var.h0();
                    if (h02 == null) {
                        a21.b(3);
                        throw null;
                    }
                    if (h0 == null) {
                        a21.b(4);
                        throw null;
                    }
                    if (h02.equals(h0)) {
                        boolean k0 = ed1Var.k0();
                        for (ny2 ny2Var2 = ny2Var.b; ny2Var2 != null; ny2Var2 = ny2Var2.b) {
                            ed1 ed1Var2 = ny2Var2.a;
                            List d0 = ed1Var2.d0();
                            ib3 ib3Var = ib3.j;
                            m13 m13Var = m63.b;
                            if (d0 == null || !d0.isEmpty()) {
                                Iterator it = d0.iterator();
                                while (it.hasNext()) {
                                    if (((m73) it.next()).a() != ib3Var) {
                                        ed1Var = (ed1) wa2.c(new r73(zk2.N(m13Var.a(ed1Var2.h0(), ed1Var2.d0()))).f(ed1Var, ib3Var)).b;
                                        break;
                                    }
                                }
                            }
                            ed1Var = new r73(m13Var.a(ed1Var2.h0(), ed1Var2.d0())).f(ed1Var, ib3Var);
                            k0 = k0 || ed1Var2.k0();
                        }
                        k63 h03 = ed1Var.h0();
                        if (h03 == null) {
                            a21.b(3);
                            throw null;
                        }
                        if (!h03.equals(h0)) {
                            throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + f73.s(h03) + ", \n\nsupertype: " + f73.s(h0) + " \n" + h03.equals(h0));
                        }
                        ea3Var = u73.g(ed1Var, k0);
                    } else {
                        for (ed1 ed1Var3 : h02.d()) {
                            ed1Var3.getClass();
                            arrayDeque.add(new ny2(ed1Var3, ny2Var));
                        }
                    }
                }
                if (ea3Var != null) {
                    return !vc1.z(j);
                }
            }
        }
        return false;
    }

    public static void J0(double d2, double[] dArr) {
        double d3 = 1.0d / d2;
        dArr[0] = dArr[0] * d3;
        dArr[1] = dArr[1] * d3;
        dArr[2] = dArr[2] * d3;
    }

    public static boolean K(h73 h73Var, l63 l63Var) {
        if (l63Var == null ? true : l63Var instanceof k63) {
            return ij.x(h73Var, (k63) l63Var, null);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(h73Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, h73Var.getClass(), sb));
        return false;
    }

    public static id1 K0(br brVar, id1 id1Var) {
        if (id1Var instanceof qj2) {
            return brVar.o((qj2) id1Var);
        }
        if (id1Var instanceof wl0) {
            wl0 wl0Var = (wl0) id1Var;
            return brVar.t0(brVar.o(brVar.U(wl0Var)), brVar.o(brVar.N(wl0Var)));
        }
        w82.r("sealed");
        return null;
    }

    public static boolean L(qj2 qj2Var, qj2 qj2Var2) {
        qj2Var.getClass();
        qj2Var2.getClass();
        if (!(qj2Var instanceof ks2)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(qj2Var);
            sb.append(", ");
            ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
            return false;
        }
        if (qj2Var2 instanceof ks2) {
            return ((ks2) qj2Var).d0() == ((ks2) qj2Var2).d0();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(qj2Var2);
        sb2.append(", ");
        ya.f(st2.f(ah2.a, qj2Var2.getClass(), sb2));
        return false;
    }

    public static ks2 L0(qj2 qj2Var, boolean z) {
        qj2Var.getClass();
        if (qj2Var instanceof ks2) {
            return ((ks2) qj2Var).n0(z);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
        return null;
    }

    public static boolean M(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return vc1.H((k63) l63Var, zw2.a);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean N(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return ((k63) l63Var).c() instanceof rn1;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean O(l63 l63Var) {
        if (l63Var instanceof k63) {
            cr c2 = ((k63) l63Var).c();
            rn1 rn1Var = c2 instanceof rn1 ? (rn1) c2 : null;
            return (rn1Var == null || rn1Var.t() != pn1.i || rn1Var.m() == nq.j || rn1Var.m() == nq.k || rn1Var.m() == nq.l) ? false : true;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean P(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return ((k63) l63Var).a();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean Q(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            return pa3.S((ed1) id1Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return false;
    }

    public static boolean R(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            cr c2 = ((k63) l63Var).c();
            rn1 rn1Var = c2 instanceof rn1 ? (rn1) c2 : null;
            return (rn1Var != null ? rn1Var.p0() : null) instanceof c01;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean S(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return l63Var instanceof c11;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean T(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return l63Var instanceof w11;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean U(id1 id1Var) {
        id1Var.getClass();
        return (id1Var instanceof ks2) && ((ks2) id1Var).k0();
    }

    public static boolean V(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return vc1.H((k63) l63Var, zw2.b);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return false;
    }

    public static boolean W(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            return u73.e((ed1) id1Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean X(ms2 ms2Var) {
        if (ms2Var instanceof ed1) {
            return vc1.F((ed1) ms2Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ms2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, ms2Var.getClass(), sb));
        return false;
    }

    public static boolean Y(eo eoVar) {
        if (eoVar instanceof bs1) {
            return ((bs1) eoVar).n;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(eoVar);
        sb.append(", ");
        ya.f(st2.f(ah2.a, eoVar.getClass(), sb));
        return false;
    }

    public static boolean Z(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            return id1Var instanceof u52;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return false;
    }

    public static boolean a0(m73 m73Var) {
        m73Var.getClass();
        if (m73Var instanceof m73) {
            return m73Var.c();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(m73Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, m73Var.getClass(), sb));
        return false;
    }

    public static void b0(qj2 qj2Var) {
        qj2Var.getClass();
        if (qj2Var instanceof ks2) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
    }

    public static void c0(qj2 qj2Var) {
        qj2Var.getClass();
        if (qj2Var instanceof ks2) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
    }

    public static final void d0() {
        if (a == null) {
            synchronized (ir0.class) {
                if (a == null) {
                    a = new ks1(16);
                }
            }
        }
    }

    public static final ArrayList e(Object obj, xa xaVar, List list, List list2) {
        l30 l30Var;
        Object obj2;
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ExpectedType expectedType = (ExpectedType) pair.h;
            n63 n63Var = (n63) pair.i;
            SingleType[] a2 = expectedType.getA();
            int length = a2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    l30Var = lz0.a;
                    break;
                }
                SingleType singleType = a2[i];
                if (z) {
                    l30Var = new i93(obj, n63Var, xaVar);
                    break;
                }
                if (singleType.a.h.j(obj) || (obj instanceof Dynamic)) {
                    try {
                        obj2 = (!n63Var.c() || (obj instanceof Dynamic)) ? n63Var.a(obj, xaVar, true) : obj;
                    } catch (Throwable unused) {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        l30Var = new uw(obj2);
                        break;
                    }
                }
                i++;
            }
            if (l30Var instanceof uw) {
                z = true;
            }
            arrayList.add(l30Var);
        }
        if (z) {
            return arrayList;
        }
        throw new g63("Cannot cast '" + obj + "' to 'Either<" + us.o0(list2, ", ", null, null, new xp(2), 30) + ">'");
    }

    public static boolean e0(int i, String str) {
        int i2;
        int i3;
        if (i < str.length() && (i2 = i + 1) >= 3 && i2 <= 8) {
            for (0; i3 <= i; i3 + 1) {
                char charAt = str.charAt(i3);
                i3 = ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z') || (charAt >= '0' && charAt <= '9')) ? i3 + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static boolean f(l63 l63Var, l63 l63Var2) {
        l63Var.getClass();
        l63Var2.getClass();
        if (!(l63Var instanceof k63)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(l63Var);
            sb.append(", ");
            ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
            return false;
        }
        if (l63Var2 instanceof k63) {
            return l63Var.equals(l63Var2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(l63Var2);
        sb2.append(", ");
        ya.f(st2.f(ah2.a, l63Var2.getClass(), sb2));
        return false;
    }

    public static boolean f0(double d2) {
        return d2 > -1.0E-5d && d2 < 1.0E-5d;
    }

    public static int g(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            return ((ed1) id1Var).d0().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return 0;
    }

    public static ks2 g0(wl0 wl0Var) {
        if (wl0Var instanceof wl0) {
            return wl0Var.i;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(wl0Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, wl0Var.getClass(), sb));
        return null;
    }

    public static e63 h(qj2 qj2Var) {
        qj2Var.getClass();
        if (qj2Var instanceof ks2) {
            return (e63) qj2Var;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
        return null;
    }

    public static ea3 h0(eo eoVar) {
        if (eoVar instanceof bs1) {
            return ((bs1) eoVar).k;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(eoVar);
        sb.append(", ");
        ya.f(st2.f(ah2.a, eoVar.getClass(), sb));
        return null;
    }

    public static eo i(br brVar, ms2 ms2Var) {
        ms2Var.getClass();
        if (ms2Var instanceof ks2) {
            if (ms2Var instanceof os2) {
                return brVar.o0(((os2) ms2Var).i);
            }
            if (ms2Var instanceof bs1) {
                return (bs1) ms2Var;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ms2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, ms2Var.getClass(), sb));
        return null;
    }

    public static ea3 i0(id1 id1Var) {
        if (id1Var instanceof ea3) {
            return a21.O((ea3) id1Var, false);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return null;
    }

    public static m30 j(qj2 qj2Var) {
        qj2Var.getClass();
        if (qj2Var instanceof ks2) {
            if (qj2Var instanceof m30) {
                return (m30) qj2Var;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
        return null;
    }

    public static Typeface j0(Configuration configuration, Typeface typeface) {
        int i;
        int i2;
        int weight;
        int i3;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i = configuration.fontWeightAdjustment;
        if (i == Integer.MAX_VALUE) {
            return null;
        }
        i2 = configuration.fontWeightAdjustment;
        if (i2 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i3 = configuration.fontWeightAdjustment;
        create = Typeface.create(typeface, fr0.c(i3 + weight, 1, WorkletsWebSocket.CLOSE_NORMAL), typeface.isItalic());
        return create;
    }

    public static wl0 k(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            ea3 m0 = ((ed1) id1Var).m0();
            if (m0 instanceof wl0) {
                return (wl0) m0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return null;
    }

    public static final void k0(double[] dArr, double[] dArr2, double[] dArr3) {
        dArr.getClass();
        dArr2.getClass();
        double d2 = dArr2[0];
        double d3 = dArr2[1];
        double d4 = dArr2[2];
        double d5 = dArr2[3];
        double d6 = dArr2[4];
        double d7 = dArr2[5];
        double d8 = dArr2[6];
        double d9 = dArr2[7];
        double d10 = dArr2[8];
        double d11 = dArr2[9];
        double d12 = dArr2[10];
        double d13 = dArr2[11];
        double d14 = dArr2[12];
        double d15 = dArr2[13];
        double d16 = dArr2[14];
        double d17 = dArr2[15];
        double d18 = dArr3[0];
        double d19 = dArr3[1];
        double d20 = dArr3[2];
        double d21 = dArr3[3];
        dArr[0] = (d21 * d14) + (d20 * d10) + (d19 * d6) + (d18 * d2);
        dArr[1] = (d21 * d15) + (d20 * d11) + (d19 * d7) + (d18 * d3);
        dArr[2] = (d21 * d16) + (d20 * d12) + (d19 * d8) + (d18 * d4);
        double d22 = d20 * d13;
        double d23 = d21 * d17;
        dArr[3] = d23 + d22 + (d19 * d9) + (d18 * d5);
        double d24 = dArr3[4];
        double d25 = dArr3[5];
        double d26 = dArr3[6];
        double d27 = dArr3[7];
        dArr[4] = (d27 * d14) + (d26 * d10) + (d25 * d6) + (d24 * d2);
        dArr[5] = (d27 * d15) + (d26 * d11) + (d25 * d7) + (d24 * d3);
        dArr[6] = (d27 * d16) + (d26 * d12) + (d25 * d8) + (d24 * d4);
        double d28 = d26 * d13;
        double d29 = d27 * d17;
        dArr[7] = d29 + d28 + (d25 * d9) + (d24 * d5);
        double d30 = dArr3[8];
        double d31 = dArr3[9];
        double d32 = dArr3[10];
        double d33 = dArr3[11];
        dArr[8] = (d33 * d14) + (d32 * d10) + (d31 * d6) + (d30 * d2);
        dArr[9] = (d33 * d15) + (d32 * d11) + (d31 * d7) + (d30 * d3);
        dArr[10] = (d33 * d16) + (d32 * d12) + (d31 * d8) + (d30 * d4);
        double d34 = d32 * d13;
        double d35 = d33 * d17;
        dArr[11] = d35 + d34 + (d31 * d9) + (d30 * d5);
        double d36 = dArr3[12];
        double d37 = dArr3[13];
        double d38 = dArr3[14];
        double d39 = dArr3[15];
        double d40 = d10 * d38;
        double d41 = d14 * d39;
        dArr[12] = d41 + d40 + (d6 * d37) + (d2 * d36);
        double d42 = d11 * d38;
        double d43 = d15 * d39;
        dArr[13] = d43 + d42 + (d7 * d37) + (d3 * d36);
        double d44 = d12 * d38;
        double d45 = d16 * d39;
        dArr[14] = d45 + d44 + (d8 * d37) + (d4 * d36);
        double d46 = d38 * d13;
        double d47 = d39 * d17;
        dArr[15] = d47 + d46 + (d37 * d9) + (d36 * d5);
    }

    public static ks2 l(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            ea3 m0 = ((ed1) id1Var).m0();
            if (m0 instanceof ks2) {
                return (ks2) m0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l0(ViewGroup viewGroup, MotionEvent motionEvent) {
        tj2 tj2Var;
        View view = viewGroup;
        while (true) {
            if (view instanceof tj2) {
                tj2Var = (tj2) view;
                break;
            }
            Object parent = view.getParent();
            if (parent == null) {
                tj2Var = null;
                break;
            } else {
                f73.g(parent instanceof View);
                view = (View) parent;
            }
        }
        if (tj2Var != null) {
            tj2Var.a(viewGroup, motionEvent);
        }
    }

    public static cx2 m(id1 id1Var) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            return new cx2((ed1) id1Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m0(ViewGroup viewGroup, MotionEvent motionEvent) {
        tj2 tj2Var;
        View view = viewGroup;
        while (true) {
            if (view instanceof tj2) {
                tj2Var = (tj2) view;
                break;
            }
            Object parent = view.getParent();
            if (parent == null) {
                tj2Var = null;
                break;
            } else {
                f73.g(parent instanceof View);
                view = (View) parent;
            }
        }
        if (tj2Var != null) {
            tj2Var.b(viewGroup, motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0161 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ks2 n(defpackage.qj2 r15) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir0.n(qj2):ks2");
    }

    public static yx1 n0(String str, int i, xx1 xx1Var, MotionEvent motionEvent, ArrayList arrayList) {
        yx1 yx1Var = (yx1) yx1.l.b();
        if (yx1Var == null) {
            yx1Var = new yx1();
        }
        f73.i(motionEvent);
        int i2 = xx1Var.d;
        long eventTime = motionEvent.getEventTime();
        yx1Var.a = i2;
        yx1Var.b = i;
        yx1Var.c = eventTime;
        yx1Var.f = str;
        yx1Var.e = MotionEvent.obtain(motionEvent);
        yx1Var.g = (short) 0;
        yx1Var.i = xx1Var;
        yx1Var.j = arrayList;
        return yx1Var;
    }

    public static xn o(eo eoVar) {
        if (eoVar instanceof bs1) {
            return ((bs1) eoVar).i;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(eoVar);
        sb.append(", ");
        ya.f(st2.f(ah2.a, eoVar.getClass(), sb));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b7, code lost:
    
        if (r2 != defpackage.wc1.p) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bb, code lost:
    
        if (r0.k != null) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.wg2 p(java.lang.Class r15) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir0.p(java.lang.Class):wg2");
    }

    public static final Object q(Class cls, Map map, List list) {
        cls.getClass();
        list.getClass();
        qz2 qz2Var = new qz2(new y0(3, map));
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new j6(cls, map, new qz2(new d1(cls, map, 1, false)), qz2Var, list));
        newProxyInstance.getClass();
        return newProxyInstance;
    }

    public static int q0(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            return ((k63) l63Var).getParameters().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return 0;
    }

    public static ea3 r(br brVar, qj2 qj2Var, qj2 qj2Var2) {
        qj2Var.getClass();
        qj2Var2.getClass();
        if (!(qj2Var instanceof ks2)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(brVar);
            sb.append(", ");
            ya.f(st2.f(ah2.a, brVar.getClass(), sb));
            return null;
        }
        if (qj2Var2 instanceof ks2) {
            return m83.r((ks2) qj2Var, (ks2) qj2Var2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(brVar);
        sb2.append(", ");
        ya.f(st2.f(ah2.a, brVar.getClass(), sb2));
        return null;
    }

    public static Set r0(br brVar, qj2 qj2Var) {
        k63 V = brVar.V(qj2Var);
        if (V instanceof c11) {
            return ((c11) V).a;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
        return null;
    }

    public static final fa1 s(b81 b81Var, List list, boolean z, List list2) {
        cr f;
        f63 f63Var;
        cx2 cx2Var;
        b81Var.getClass();
        list.getClass();
        list2.getClass();
        c81 c81Var = b81Var instanceof c81 ? (c81) b81Var : null;
        if (c81Var == null || (f = c81Var.f()) == null) {
            StringBuilder sb = new StringBuilder("Cannot create type for an unsupported classifier: ");
            sb.append(b81Var);
            Class<?> cls = b81Var.getClass();
            sb.append(" (");
            sb.append(cls);
            sb.append(')');
            throw new iy(sb.toString());
        }
        k63 s = f.s();
        s.getClass();
        List parameters = s.getParameters();
        parameters.getClass();
        if (parameters.size() != list.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + list.size() + " were provided.");
        }
        if (list2.isEmpty()) {
            f63.i.getClass();
            f63Var = f63.j;
        } else {
            f63.i.getClass();
            f63Var = f63.j;
        }
        List parameters2 = s.getParameters();
        parameters2.getClass();
        ArrayList arrayList = new ArrayList(ws.T(list));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw null;
            }
            ja1 ja1Var = (ja1) obj;
            fa1 fa1Var = (fa1) ja1Var.b;
            ed1 ed1Var = fa1Var != null ? fa1Var.h : null;
            la1 la1Var = ja1Var.a;
            int i3 = la1Var == null ? -1 : d81.a[la1Var.ordinal()];
            if (i3 == -1) {
                Object obj2 = parameters2.get(i);
                obj2.getClass();
                cx2Var = new cx2((h73) obj2);
            } else if (i3 == 1) {
                ed1Var.getClass();
                cx2Var = new cx2(ed1Var, ib3.j);
            } else if (i3 == 2) {
                ed1Var.getClass();
                cx2Var = new cx2(ed1Var, ib3.k);
            } else {
                if (i3 != 3) {
                    ka1.a();
                    return null;
                }
                ed1Var.getClass();
                cx2Var = new cx2(ed1Var, ib3.l);
            }
            arrayList.add(cx2Var);
            i = i2;
        }
        return new fa1(m83.c0(f63Var, s, arrayList, z), null);
    }

    public static m73 s0(ao aoVar) {
        aoVar.getClass();
        if (aoVar instanceof cs1) {
            return ((cs1) aoVar).a;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(aoVar);
        sb.append(", ");
        ya.f(st2.f(ah2.a, aoVar.getClass(), sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.net.InetAddress t(int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir0.t(int, int, java.lang.String):java.net.InetAddress");
    }

    public static final String t0(InputStream inputStream, EncodingType encodingType, ReadingOptions readingOptions) {
        byte[] H;
        if (readingOptions.getLength() == null || readingOptions.getPosition() == null) {
            H = ij.H(inputStream);
        } else {
            long intValue = readingOptions.getPosition().intValue();
            while (intValue > 0) {
                long skip = inputStream.skip(intValue);
                if (skip > 0) {
                    intValue -= skip;
                } else {
                    if (inputStream.read() == -1) {
                        break;
                    }
                    intValue--;
                }
            }
            int intValue2 = readingOptions.getLength().intValue();
            byte[] bArr = new byte[intValue2];
            int i = 0;
            while (i < intValue2) {
                int read = inputStream.read(bArr, i, intValue2 - i);
                if (read <= 0) {
                    break;
                }
                i += read;
            }
            H = Arrays.copyOf(bArr, i);
        }
        if (encodingType != EncodingType.BASE64) {
            return new String(H, zo.a);
        }
        String encodeToString = Base64.encodeToString(H, 2);
        encodeToString.getClass();
        return encodeToString;
    }

    public static final double u(double[] dArr) {
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = dArr[2];
        double d5 = dArr[3];
        double d6 = dArr[4];
        double d7 = dArr[5];
        double d8 = dArr[6];
        double d9 = dArr[7];
        double d10 = dArr[8];
        double d11 = dArr[9];
        double d12 = dArr[10];
        double d13 = dArr[11];
        double d14 = dArr[12];
        double d15 = dArr[13];
        double d16 = dArr[14];
        double d17 = dArr[15];
        double d18 = d5 * d8;
        double d19 = d4 * d9;
        double d20 = d5 * d7;
        double d21 = d3 * d9;
        double d22 = (d21 * d12 * d14) + ((((d18 * d11) * d14) - ((d19 * d11) * d14)) - ((d20 * d12) * d14));
        double d23 = d4 * d7;
        double d24 = (d23 * d13 * d14) + d22;
        double d25 = d3 * d8;
        double d26 = d5 * d6;
        double d27 = d9 * d2;
        double d28 = d4 * d6;
        double d29 = ((((d26 * d12) * d15) + (((d19 * d10) * d15) + ((d24 - ((d25 * d13) * d14)) - ((d18 * d10) * d15)))) - ((d27 * d12) * d15)) - ((d28 * d13) * d15);
        double d30 = d8 * d2;
        double d31 = d27 * d11 * d16;
        double d32 = d3 * d6;
        double d33 = d2 * d7;
        double d34 = d25 * d10 * d17;
        double d35 = d28 * d11 * d17;
        return (d33 * d12 * d17) + (((d35 + (d34 + (((((d32 * d13) * d16) + (d31 + (((((d20 * d10) * d16) + (((d30 * d13) * d15) + d29)) - ((d21 * d10) * d16)) - ((d26 * d11) * d16)))) - ((d13 * d33) * d16)) - ((d23 * d10) * d17)))) - ((d30 * d11) * d17)) - ((d32 * d12) * d17));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.f63 u0(defpackage.f63 r5, defpackage.w6 r6) {
        /*
            r5.getClass()
            w6 r0 = defpackage.a7.a(r5)
            if (r0 != r6) goto La
            return r5
        La:
            il0 r0 = defpackage.a7.b
            v91[] r1 = defpackage.a7.a
            r2 = 0
            r1 = r1[r2]
            r0.getClass()
            r1.getClass()
            ec r1 = r5.h
            int r0 = r0.h
            java.lang.Object r0 = r1.get(r0)
            z6 r0 = (defpackage.z6) r0
            if (r0 == 0) goto L67
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L2a
            goto L58
        L2a:
            ec r1 = r5.h
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L35:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r1.next()
            r4 = r3
            z6 r4 = (defpackage.z6) r4
            boolean r4 = defpackage.a21.h(r4, r0)
            if (r4 != 0) goto L35
            r2.add(r3)
            goto L35
        L4c:
            int r0 = r2.size()
            ec r1 = r5.h
            int r1 = r1.c()
            if (r0 != r1) goto L5a
        L58:
            r0 = r5
            goto L63
        L5a:
            qs2 r0 = defpackage.f63.i
            r0.getClass()
            f63 r0 = defpackage.qs2.c(r2)
        L63:
            if (r0 != 0) goto L66
            goto L67
        L66:
            r5 = r0
        L67:
            java.util.Iterator r0 = r6.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L78
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L78
            goto L9d
        L78:
            z6 r0 = new z6
            r0.<init>(r6)
            qs2 r6 = defpackage.f63.i
            java.lang.Class<z6> r1 = defpackage.z6.class
            bh2 r2 = defpackage.ah2.a
            p71 r1 = r2.b(r1)
            r6.getClass()
            java.lang.String r1 = r1.c()
            r1.getClass()
            int r6 = r6.k(r1)
            ec r1 = r5.h
            java.lang.Object r6 = r1.get(r6)
            if (r6 == 0) goto L9e
        L9d:
            return r5
        L9e:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto Lae
            f63 r5 = new f63
            java.util.List r6 = defpackage.zk2.w(r0)
            r5.<init>(r6)
            return r5
        Lae:
            java.util.List r5 = defpackage.us.G0(r5)
            java.util.ArrayList r5 = defpackage.us.v0(r5, r0)
            f63 r5 = defpackage.qs2.c(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir0.u0(f63, w6):f63");
    }

    public static m73 v(id1 id1Var, int i) {
        id1Var.getClass();
        if (id1Var instanceof ed1) {
            return (m73) ((ed1) id1Var).d0().get(i);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(id1Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, id1Var.getClass(), sb));
        return null;
    }

    public static final void v0(double[] dArr) {
        dArr.getClass();
        dArr[14] = 0.0d;
        dArr[13] = 0.0d;
        dArr[12] = 0.0d;
        dArr[11] = 0.0d;
        dArr[9] = 0.0d;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[15] = 1.0d;
        dArr[10] = 1.0d;
        dArr[5] = 1.0d;
        dArr[0] = 1.0d;
    }

    public static final rn1 w0(vn1 vn1Var, xo0 xo0Var) {
        sl1 l0;
        vn1Var.getClass();
        xo0Var.getClass();
        yo0 yo0Var = xo0Var.a;
        if (!yo0Var.c()) {
            se1 se1Var = vn1Var.Q(xo0Var.b()).n;
            gp1 f = yo0Var.f();
            hs1 hs1Var = hs1.h;
            cr a2 = se1Var.a(f, hs1Var);
            rn1 rn1Var = a2 instanceof rn1 ? (rn1) a2 : null;
            if (rn1Var != null) {
                return rn1Var;
            }
            rn1 w0 = w0(vn1Var, xo0Var.b());
            cr a3 = (w0 == null || (l0 = w0.l0()) == null) ? null : l0.a(yo0Var.f(), hs1Var);
            if (a3 instanceof rn1) {
                return (rn1) a3;
            }
        }
        return null;
    }

    public static final String x(ms0 ms0Var) {
        gp1 gp1Var;
        om y = vc1.z(ms0Var) ? y(ms0Var) : null;
        if (y != null) {
            om i = t40.i(y);
            if (i instanceof r02) {
                vc1.z(i);
                om b2 = t40.b(t40.i(i), k6.u);
                if (b2 != null && (gp1Var = (gp1) kl.a.get(t40.g(b2))) != null) {
                    return gp1Var.b();
                }
            } else if (i instanceof gs2) {
                int i2 = il.l;
                LinkedHashMap linkedHashMap = ju2.i;
                String m = m83.m((gs2) i);
                gp1 gp1Var2 = m == null ? null : (gp1) linkedHashMap.get(m);
                if (gp1Var2 != null) {
                    return gp1Var2.b();
                }
            }
        }
        return null;
    }

    public static String x0(gm gmVar) {
        String c2 = gmVar.c();
        c2.getClass();
        Charset forName = Charset.forName("UTF-8");
        forName.getClass();
        byte[] bytes = c2.getBytes(forName);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes, 0, bytes.length);
            String encodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            encodeToString.getClass();
            return encodeToString;
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static final om y(om omVar) {
        omVar.getClass();
        if (!ju2.j.contains(omVar.getName()) && !kl.d.contains(t40.i(omVar).getName())) {
            return null;
        }
        if ((omVar instanceof r02) || (omVar instanceof l02)) {
            return t40.b(omVar, cb1.J);
        }
        if (omVar instanceof gs2) {
            return t40.b(omVar, cb1.K);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ar y0(br brVar, qj2 qj2Var) {
        if (qj2Var instanceof ks2) {
            ed1 ed1Var = (ed1) qj2Var;
            return new ar(brVar, new r73(m63.b.a(ed1Var.h0(), ed1Var.d0())));
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(qj2Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, qj2Var.getClass(), sb));
        return null;
    }

    public static final om z(om omVar) {
        omVar.getClass();
        om y = y(omVar);
        if (y != null) {
            return y;
        }
        int i = jl.l;
        gp1 name = omVar.getName();
        name.getClass();
        if (ju2.e.contains(name)) {
            return t40.b(omVar, cb1.L);
        }
        return null;
    }

    public static Collection z0(l63 l63Var) {
        l63Var.getClass();
        if (l63Var instanceof k63) {
            Collection d2 = ((k63) l63Var).d();
            d2.getClass();
            return d2;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(l63Var);
        sb.append(", ");
        ya.f(st2.f(ah2.a, l63Var.getClass(), sb));
        return null;
    }

    public abstract void E(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4);

    public void b() {
    }

    @Override // defpackage.gm2
    public Matrix c(Matrix matrix, Rect rect, int i, int i2, float f, float f2) {
        E(matrix, rect, i, i2, f, f2, rect.width() / i, rect.height() / i2);
        return matrix;
    }

    public void d() {
    }

    public void o0(int i, CharSequence charSequence) {
    }

    public void p0(ih ihVar) {
    }

    public abstract void w(fr2 fr2Var, float f, float f2);
}
