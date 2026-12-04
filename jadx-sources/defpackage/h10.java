package defpackage;

import android.app.Activity;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.exception.CodedException;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h10 implements pj, a31, sx1, br, j30, ri2, oz, JavaScriptExecutorFactory {
    public static h10 i;
    public static final h10 j = new h10(1);
    public static final h10 k = new h10(2);
    public static final h10 l = new h10(3);
    public static final h10 m = new h10(5);
    public static final h10 n = new h10(6);
    public static final h10 o = new h10(7);
    public static final h10 p = new h10(8);
    public static final h10 q = new h10(9);
    public static final h10 r = new h10(10);
    public static final h10 s = new h10(11);
    public static final h10 t = new h10(12);
    public final /* synthetic */ int h;

    public /* synthetic */ h10(int i2) {
        this.h = i2;
    }

    public h10(vt1 vt1Var) {
        this.h = 14;
        vt1Var.getClass();
    }

    public static List A0(i63 i63Var, qj2 qj2Var, l63 l63Var) {
        aq1 s0;
        h63 h63Var = h63.w;
        br brVar = i63Var.c;
        brVar.q0(qj2Var, l63Var);
        if (brVar.C(l63Var) || !brVar.G(qj2Var)) {
            if (!brVar.i0(l63Var)) {
                dt2 dt2Var = new dt2();
                i63Var.b();
                ArrayDeque arrayDeque = i63Var.g;
                arrayDeque.getClass();
                ft2 ft2Var = i63Var.h;
                ft2Var.getClass();
                arrayDeque.push(qj2Var);
                while (!arrayDeque.isEmpty()) {
                    qj2 qj2Var2 = (qj2) arrayDeque.pop();
                    qj2Var2.getClass();
                    if (ft2Var.add(qj2Var2)) {
                        ks2 Z = brVar.Z(qj2Var2);
                        if (Z == null) {
                            Z = qj2Var2;
                        }
                        if (brVar.D(brVar.V(Z), l63Var)) {
                            dt2Var.add(Z);
                            s0 = h63Var;
                        } else {
                            s0 = brVar.h(Z) == 0 ? h63.v : brVar.s0(Z);
                        }
                        if (s0.equals(h63Var)) {
                            s0 = null;
                        }
                        if (s0 != null) {
                            Iterator it = brVar.S(brVar.V(qj2Var2)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(s0.z0(i63Var, (id1) it.next()));
                            }
                        }
                    }
                }
                i63Var.a();
                return dt2Var;
            }
            if (brVar.D(brVar.V(qj2Var), l63Var)) {
                ks2 Z2 = brVar.Z(qj2Var);
                if (Z2 != null) {
                    qj2Var = Z2;
                }
                return zk2.w(qj2Var);
            }
        }
        return zc0.h;
    }

    public static List B0(i63 i63Var, qj2 qj2Var, l63 l63Var) {
        int i2;
        List A0 = A0(i63Var, qj2Var, l63Var);
        br brVar = i63Var.c;
        if (A0.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : A0) {
                e63 r0 = brVar.r0((qj2) obj);
                int l2 = brVar.l(r0);
                while (true) {
                    if (i2 >= l2) {
                        arrayList.add(obj);
                        break;
                    }
                    ea3 d = brVar.d(brVar.h0(r0, i2));
                    i2 = (d != null ? brVar.O(d) : null) == null ? i2 + 1 : 0;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return A0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x0241, code lost:
    
        r6 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x023f, code lost:
    
        if (z0(r1, r16, r3, r2, true) != false) goto L150;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean C0(defpackage.i63 r16, defpackage.id1 r17, defpackage.id1 r18) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h10.C0(i63, id1, id1):boolean");
    }

    public static boolean D0(i63 i63Var, id1 id1Var, id1 id1Var2) {
        id1Var.getClass();
        id1Var2.getClass();
        br brVar = i63Var.c;
        if (id1Var == id1Var2) {
            return true;
        }
        if (I0(brVar, id1Var) && I0(brVar, id1Var2)) {
            ea3 c = i63Var.c(i63Var.d(id1Var));
            ea3 c2 = i63Var.c(i63Var.d(id1Var2));
            ks2 P = brVar.P(c);
            if (!brVar.D(brVar.R(c), brVar.R(c2))) {
                return false;
            }
            if (brVar.h(P) == 0) {
                return brVar.H(c) || brVar.H(c2) || brVar.p0(P) == brVar.p0(brVar.P(c2));
            }
        }
        h10 h10Var = j;
        return K0(h10Var, i63Var, id1Var, id1Var2) && K0(h10Var, i63Var, id1Var2, id1Var);
    }

    public static th E0(xy0 xy0Var) {
        xy0Var.getClass();
        return new th(xy0Var.b.toString(), xy0Var.h, xy0Var.i, xy0Var.g, null, null);
    }

    public static ds2 F0(xy0 xy0Var, Uri uri) {
        xy0Var.getClass();
        return new ds2(uri.toString());
    }

    public static th G0(xy0 xy0Var) {
        gm gmVar;
        String str;
        py1 py1Var = xy0Var.p;
        if (py1Var != null) {
            gm b = py1Var.b();
            str = py1Var.getClass().getName();
            gmVar = b;
        } else {
            gmVar = null;
            str = null;
        }
        return new th(xy0Var.b.toString(), xy0Var.h, xy0Var.i, xy0Var.g, gmVar, str);
    }

    public static h73 H0(br brVar, id1 id1Var, id1 id1Var2) {
        ea3 d;
        int h = brVar.h(id1Var);
        int i2 = 0;
        while (true) {
            if (i2 >= h) {
                return null;
            }
            m73 k0 = brVar.k0(id1Var, i2);
            m73 m73Var = brVar.M(k0) ? null : k0;
            if (m73Var != null && (d = brVar.d(m73Var)) != null) {
                boolean z = brVar.F(brVar.P(d)) && brVar.F(brVar.P(id1Var2));
                if (d.equals(id1Var2) || (z && a21.h(brVar.R(d), brVar.R(id1Var2)))) {
                    break;
                }
                h73 H0 = H0(brVar, d, id1Var2);
                if (H0 != null) {
                    return H0;
                }
            }
            i2++;
        }
        return brVar.A(brVar.R(id1Var), i2);
    }

    public static boolean I0(br brVar, id1 id1Var) {
        if (!brVar.T(brVar.R(id1Var))) {
            return false;
        }
        brVar.q(id1Var);
        return (brVar.X(id1Var) || brVar.J(id1Var) || brVar.n0(id1Var)) ? false : true;
    }

    public static boolean J0(i63 i63Var, e63 e63Var, qj2 qj2Var) {
        boolean K0;
        e63Var.getClass();
        br brVar = i63Var.c;
        k63 V = brVar.V(qj2Var);
        int l2 = brVar.l(e63Var);
        int f = brVar.f(V);
        if (l2 == f && l2 == brVar.h(qj2Var)) {
            for (int i2 = 0; i2 < f; i2++) {
                m73 k0 = brVar.k0(qj2Var, i2);
                ea3 d = brVar.d(k0);
                if (d != null) {
                    m73 h0 = brVar.h0(e63Var, i2);
                    brVar.j0(h0);
                    ea3 d2 = brVar.d(h0);
                    d2.getClass();
                    w73 x = brVar.x(brVar.A(V, i2));
                    w73 j0 = brVar.j0(k0);
                    w73 w73Var = w73.INV;
                    if (x == w73Var) {
                        x = j0;
                    } else if (j0 != w73Var && x != j0) {
                        x = null;
                    }
                    if (x == null) {
                        return i63Var.a;
                    }
                    if (x == w73Var) {
                        L0(brVar, d2, d);
                        L0(brVar, d, d2);
                    }
                    int i3 = i63Var.f;
                    if (i3 > 100) {
                        ya.w("Arguments depth is too high. Some related argument: ", d2);
                        return false;
                    }
                    i63Var.f = i3 + 1;
                    int ordinal = x.ordinal();
                    h10 h10Var = j;
                    if (ordinal == 0) {
                        K0 = K0(h10Var, i63Var, d, d2);
                    } else if (ordinal == 1) {
                        K0 = K0(h10Var, i63Var, d2, d);
                    } else {
                        if (ordinal != 2) {
                            ka1.a();
                            return false;
                        }
                        K0 = D0(i63Var, d2, d);
                    }
                    i63Var.f--;
                    if (!K0) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean K0(h10 h10Var, i63 i63Var, id1 id1Var, id1 id1Var2) {
        id1Var.getClass();
        id1Var2.getClass();
        if (id1Var == id1Var2) {
            return true;
        }
        return C0(i63Var, id1Var, id1Var2);
    }

    public static void L0(br brVar, id1 id1Var, id1 id1Var2) {
        d6 a0 = brVar.a0(id1Var);
        if (a0 instanceof eo) {
            eo eoVar = (eo) a0;
            if (!brVar.i(eoVar) && brVar.M(brVar.B(brVar.t(eoVar))) && brVar.W(eoVar) == xn.h) {
                brVar.R(id1Var2);
            }
        }
    }

    public static fn0 P0(String str, String str2, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        str2.getClass();
        if (gy2.D0(str, "asset://", false)) {
            return new dn0(reactApplicationContext, str.substring(9));
        }
        String path = Uri.parse(str).getPath();
        if (path == null) {
            throw new bs(jv1.g("File '", str, "' doesn't exist"), (Throwable) null);
        }
        File file = new File(path);
        if (file.length() != 0) {
            return new en0(file);
        }
        throw new CodedException(jv1.g("Font file for ", str2, " is empty. Make sure the local file path is correctly populated."), null);
    }

    public static final void v0(TextPaint textPaint, int i2, int i3, String str, String str2, String str3, AssetManager assetManager, int i4) {
        String fontVariationSettings;
        int i5 = gz.o;
        Typeface b = m83.b(m83.c(textPaint.getTypeface(), i2, i3, str3, assetManager), i4);
        textPaint.setFontFeatureSettings(str);
        textPaint.setTypeface(b);
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                fontVariationSettings = textPaint.getFontVariationSettings();
                if (fontVariationSettings != null && str2 != null) {
                    textPaint.setFontVariationSettings(null);
                }
                textPaint.setFontVariationSettings(str2);
            } catch (IllegalArgumentException e) {
                textPaint.setFontVariationSettings(null);
                wg0.u("ReactNative", "Invalid fontVariationSettings: " + str2, e);
            }
        }
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(true);
    }

    public static final boolean x0(View view, Boolean bool) {
        qz2 qz2Var = uq1.Z;
        Method method = (Method) uq1.Z.getValue();
        if (method == null || !method.getDeclaringClass().isInstance(view)) {
            return false;
        }
        try {
            method.invoke(view, bool);
            return true;
        } catch (ReflectiveOperationException unused) {
            return false;
        }
    }

    public static final boolean y0(br brVar, qj2 qj2Var) {
        ea3 d;
        return brVar.m0(qj2Var) || ((qj2Var instanceof eo) && (d = brVar.d(brVar.B(brVar.t((eo) qj2Var)))) != null && brVar.m0(brVar.j(d)));
    }

    public static final boolean z0(br brVar, i63 i63Var, qj2 qj2Var, qj2 qj2Var2, boolean z) {
        Set<id1> w0 = brVar.w0(qj2Var);
        if (w0 != null && w0.isEmpty()) {
            return false;
        }
        for (id1 id1Var : w0) {
            if (a21.h(brVar.R(id1Var), brVar.V(qj2Var2))) {
                return true;
            }
            if (z && K0(j, i63Var, qj2Var2, id1Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.br
    public h73 A(l63 l63Var, int i2) {
        return ir0.A(l63Var, i2);
    }

    @Override // defpackage.br
    public m73 B(ao aoVar) {
        return ir0.s0(aoVar);
    }

    @Override // defpackage.br
    public boolean C(l63 l63Var) {
        return ir0.N(l63Var);
    }

    @Override // defpackage.br
    public boolean D(l63 l63Var, l63 l63Var2) {
        return ir0.f(l63Var, l63Var2);
    }

    @Override // defpackage.br
    public boolean E(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.V(R(qj2Var)) && !ir0.W(qj2Var);
    }

    @Override // defpackage.br
    public boolean F(qj2 qj2Var) {
        qj2Var.getClass();
        ks2 l2 = ir0.l(qj2Var);
        return (l2 != null ? ir0.i(this, O0(l2)) : null) != null;
    }

    @Override // defpackage.br
    public boolean G(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.N(ir0.E0(qj2Var));
    }

    @Override // defpackage.br
    public boolean H(ea3 ea3Var) {
        ea3Var.getClass();
        return ir0.U(P(ea3Var)) != ir0.U(j(ea3Var));
    }

    @Override // defpackage.br
    public m73 I(qj2 qj2Var, int i2) {
        qj2Var.getClass();
        if (i2 < 0 || i2 >= ir0.g(qj2Var)) {
            return null;
        }
        return ir0.v(qj2Var, i2);
    }

    @Override // defpackage.br
    public boolean J(id1 id1Var) {
        id1Var.getClass();
        return id1Var instanceof zs1;
    }

    @Override // defpackage.br
    public ks2 K(wl0 wl0Var) {
        return ir0.g0(wl0Var);
    }

    @Override // defpackage.br
    public void L(qj2 qj2Var) {
        ir0.c0(qj2Var);
    }

    @Override // defpackage.br
    public boolean M(m73 m73Var) {
        return ir0.a0(m73Var);
    }

    public id1 M0(id1 id1Var) {
        ks2 L0;
        id1Var.getClass();
        ks2 l2 = ir0.l(id1Var);
        return (l2 == null || (L0 = ir0.L0(l2, true)) == null) ? id1Var : L0;
    }

    @Override // defpackage.br
    public ks2 N(wl0 wl0Var) {
        return ir0.F0(wl0Var);
    }

    public i63 N0() {
        return fr0.g(false, this, null, 24);
    }

    @Override // defpackage.br
    public wl0 O(id1 id1Var) {
        return ir0.k(id1Var);
    }

    public ms2 O0(qj2 qj2Var) {
        ks2 ks2Var;
        qj2Var.getClass();
        m30 j2 = ir0.j(qj2Var);
        return (j2 == null || (ks2Var = j2.i) == null) ? (ms2) qj2Var : ks2Var;
    }

    @Override // defpackage.br
    public ks2 P(id1 id1Var) {
        ks2 g0;
        id1Var.getClass();
        wl0 k2 = ir0.k(id1Var);
        if (k2 != null && (g0 = ir0.g0(k2)) != null) {
            return g0;
        }
        ks2 l2 = ir0.l(id1Var);
        l2.getClass();
        return l2;
    }

    @Override // defpackage.br
    public ea3 Q(eo eoVar) {
        return ir0.h0(eoVar);
    }

    @Override // defpackage.br
    public k63 R(id1 id1Var) {
        id1Var.getClass();
        ks2 l2 = ir0.l(id1Var);
        if (l2 == null) {
            l2 = P(id1Var);
        }
        return ir0.E0(l2);
    }

    @Override // defpackage.br
    public Collection S(l63 l63Var) {
        return ir0.z0(l63Var);
    }

    @Override // defpackage.br
    public boolean T(l63 l63Var) {
        return ir0.P(l63Var);
    }

    @Override // defpackage.br
    public ks2 U(wl0 wl0Var) {
        return ir0.g0(wl0Var);
    }

    @Override // defpackage.br
    public k63 V(qj2 qj2Var) {
        return ir0.E0(qj2Var);
    }

    @Override // defpackage.br
    public xn W(eo eoVar) {
        return ir0.o(eoVar);
    }

    @Override // defpackage.br
    public boolean X(id1 id1Var) {
        id1Var.getClass();
        ks2 l2 = ir0.l(id1Var);
        return (l2 != null ? ir0.j(l2) : null) != null;
    }

    @Override // defpackage.br
    public boolean Y(l63 l63Var) {
        return ir0.S(l63Var);
    }

    @Override // defpackage.br
    public ks2 Z(qj2 qj2Var) {
        return ir0.n(qj2Var);
    }

    @Override // defpackage.ri2
    public void a(Object obj) {
        Closeable closeable = (Closeable) obj;
        try {
            Logger logger = ks.a;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    ks.a.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e);
                }
            }
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.br
    public ks2 a0(id1 id1Var) {
        return ir0.l(id1Var);
    }

    @Override // defpackage.j30
    public boolean b(SSLSocket sSLSocket) {
        return gy2.D0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.br
    public eo b0(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.i(this, O0(qj2Var));
    }

    @Override // defpackage.br
    public ea3 c(id1 id1Var) {
        return ir0.i0(id1Var);
    }

    @Override // defpackage.br
    public boolean c0(l63 l63Var) {
        return ir0.M(l63Var);
    }

    @Override // com.facebook.react.bridge.JavaScriptExecutorFactory
    public JavaScriptExecutor create() {
        HybridData initHybridDefaultConfig;
        ev0 ev0Var = HermesExecutor.a;
        initHybridDefaultConfig = HermesExecutor.a.initHybridDefaultConfig(true, "");
        return new HermesExecutor(initHybridDefaultConfig);
    }

    @Override // defpackage.br
    public ea3 d(m73 m73Var) {
        return ir0.F(this, m73Var);
    }

    @Override // defpackage.br
    public ks2 d0(ed1 ed1Var) {
        return ir0.l(ed1Var);
    }

    @Override // defpackage.br
    public void e(qj2 qj2Var) {
        ir0.b0(qj2Var);
    }

    @Override // defpackage.br
    public boolean e0(eo eoVar) {
        return ir0.Y(eoVar);
    }

    @Override // defpackage.br
    public int f(l63 l63Var) {
        return ir0.q0(l63Var);
    }

    @Override // defpackage.br
    public boolean f0(l63 l63Var) {
        return ir0.V(l63Var);
    }

    @Override // defpackage.br
    public boolean g(h73 h73Var, l63 l63Var) {
        return ir0.K(h73Var, l63Var);
    }

    @Override // defpackage.br
    public boolean g0(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.j(qj2Var) != null;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.COLLECTION;
            case BinaryTag.LIST /* 6 */:
                return gj2.JS_ARRAY_BUFFER;
            default:
                return gj2.STRING;
        }
    }

    @Override // defpackage.br
    public int h(id1 id1Var) {
        return ir0.g(id1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.br
    public m73 h0(e63 e63Var, int i2) {
        e63Var.getClass();
        if (e63Var instanceof ms2) {
            return ir0.v((id1) e63Var, i2);
        }
        if (e63Var instanceof ub) {
            E e = ((ub) e63Var).get(i2);
            e.getClass();
            return (m73) e;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(e63Var);
        ka1.f(sb, ah2.a.b(e63Var.getClass()));
        return null;
    }

    @Override // defpackage.br
    public boolean i(eo eoVar) {
        return eoVar instanceof yn;
    }

    @Override // defpackage.br
    public boolean i0(l63 l63Var) {
        return ir0.O(l63Var);
    }

    @Override // defpackage.br
    public ks2 j(id1 id1Var) {
        ks2 F0;
        id1Var.getClass();
        wl0 k2 = ir0.k(id1Var);
        if (k2 != null && (F0 = ir0.F0(k2)) != null) {
            return F0;
        }
        ks2 l2 = ir0.l(id1Var);
        l2.getClass();
        return l2;
    }

    @Override // defpackage.br
    public w73 j0(m73 m73Var) {
        return ir0.H(m73Var);
    }

    @Override // defpackage.br
    public boolean k(qj2 qj2Var) {
        return ir0.Q(qj2Var);
    }

    @Override // defpackage.br
    public m73 k0(id1 id1Var, int i2) {
        return ir0.v(id1Var, i2);
    }

    @Override // defpackage.br
    public int l(e63 e63Var) {
        e63Var.getClass();
        if (e63Var instanceof qj2) {
            return ir0.g((id1) e63Var);
        }
        if (e63Var instanceof ub) {
            return ((ub) e63Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(e63Var);
        ka1.f(sb, ah2.a.b(e63Var.getClass()));
        return 0;
    }

    @Override // defpackage.sx1
    public boolean l0(rn1 rn1Var, t50 t50Var) {
        rn1Var.getClass();
        return true;
    }

    @Override // defpackage.j30
    public nt2 m(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError(jv1.f("No OpenSSLSocketImpl superclass of socket of type ", cls));
            }
        }
        return new w4(cls2);
    }

    @Override // defpackage.br
    public boolean m0(qj2 qj2Var) {
        return ir0.S(ir0.E0(qj2Var));
    }

    @Override // defpackage.br
    public ks2 n(qj2 qj2Var) {
        return ir0.L0(qj2Var, false);
    }

    @Override // defpackage.br
    public boolean n0(id1 id1Var) {
        id1Var.getClass();
        return !a21.h(ir0.E0(P(id1Var)), ir0.E0(j(id1Var)));
    }

    @Override // defpackage.br
    public ks2 o(qj2 qj2Var) {
        return ir0.L0(qj2Var, true);
    }

    @Override // defpackage.br
    public eo o0(ks2 ks2Var) {
        return ir0.i(this, ks2Var);
    }

    @Override // defpackage.oz
    public Iterable p(Object obj) {
        Collection j2;
        om omVar = (om) obj;
        return (omVar == null || (j2 = omVar.j()) == null) ? zc0.h : j2;
    }

    @Override // defpackage.br
    public boolean p0(id1 id1Var) {
        return ir0.U(id1Var);
    }

    @Override // defpackage.br
    public void q(id1 id1Var) {
        id1Var.getClass();
        ir0.k(id1Var);
    }

    @Override // defpackage.br
    public void q0(qj2 qj2Var, l63 l63Var) {
    }

    @Override // defpackage.br
    public boolean r(l63 l63Var) {
        return ir0.T(l63Var);
    }

    @Override // defpackage.br
    public e63 r0(qj2 qj2Var) {
        return ir0.h(qj2Var);
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        switch (this.h) {
            case BinaryTag.DOUBLE /* 5 */:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    return aq1.w0(collection);
                }
                return null;
            case BinaryTag.LIST /* 6 */:
                return obj;
            default:
                URI uri = (URI) obj;
                if (uri == null) {
                    return null;
                }
                String uri2 = uri.toString();
                uri2.getClass();
                return uri2;
        }
    }

    @Override // defpackage.br
    public ar s0(qj2 qj2Var) {
        return ir0.y0(this, qj2Var);
    }

    @Override // com.facebook.react.bridge.JavaScriptExecutorFactory
    public void startSamplingProfiler() {
        HermesSamplingProfiler.enable();
    }

    @Override // com.facebook.react.bridge.JavaScriptExecutorFactory
    public void stopSamplingProfiler(String str) {
        str.getClass();
        HermesSamplingProfiler.dumpSampledTraceToFile(str);
        HermesSamplingProfiler.disable();
    }

    @Override // defpackage.br
    public cs1 t(eo eoVar) {
        return ir0.D0(eoVar);
    }

    @Override // defpackage.br
    public ea3 t0(ms2 ms2Var, ms2 ms2Var2) {
        return ir0.r(this, ms2Var, ms2Var2);
    }

    public String toString() {
        switch (this.h) {
            case 20:
                return "JSIExecutor+HermesRuntime";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.br
    public ea3 u(ArrayList arrayList) {
        ks2 ks2Var;
        int size = arrayList.size();
        if (size == 0) {
            w82.r("Expected some types");
            return null;
        }
        if (size == 1) {
            return (ea3) us.w0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            ea3 ea3Var = (ea3) it.next();
            z = z || pa3.S(ea3Var);
            if (ea3Var instanceof ks2) {
                ks2Var = (ks2) ea3Var;
            } else {
                if (!(ea3Var instanceof wl0)) {
                    ka1.a();
                    return null;
                }
                ks2Var = ((wl0) ea3Var).i;
                z2 = true;
            }
            arrayList2.add(ks2Var);
        }
        if (z) {
            return he0.c(ge0.E, arrayList.toString());
        }
        e73 e73Var = e73.a;
        if (!z2) {
            return e73Var.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(ws.T(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(m83.h0((ea3) it2.next()));
        }
        return m83.r(e73Var.b(arrayList2), e73Var.b(arrayList3));
    }

    @Override // defpackage.br
    public id1 u0(id1 id1Var) {
        return ir0.K0(this, id1Var);
    }

    @Override // defpackage.br
    public cx2 v(id1 id1Var) {
        return ir0.m(id1Var);
    }

    @Override // defpackage.br
    public ks2 w(wl0 wl0Var) {
        return ir0.F0(wl0Var);
    }

    @Override // defpackage.br
    public Set w0(qj2 qj2Var) {
        return ir0.r0(this, qj2Var);
    }

    @Override // defpackage.br
    public w73 x(h73 h73Var) {
        h73Var.getClass();
        ib3 R = h73Var.R();
        R.getClass();
        return pa3.l(R);
    }

    @Override // defpackage.br
    public boolean y(qj2 qj2Var, qj2 qj2Var2) {
        return ir0.L(qj2Var, qj2Var2);
    }

    @Override // defpackage.pj
    public Rect z(Activity activity) {
        int safeInsetLeft;
        int safeInsetRight;
        int safeInsetTop;
        int safeInsetBottom;
        int safeInsetBottom2;
        int safeInsetRight2;
        oj ojVar = pj.a;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                invoke.getClass();
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                invoke2.getClass();
                rect.set((Rect) invoke2);
            }
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            ojVar.getClass();
            Log.w(oj.b, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i2 = rect.bottom + dimensionPixelSize;
            if (i2 == point.y) {
                rect.bottom = i2;
            } else {
                int i3 = rect.right + dimensionPixelSize;
                if (i3 == point.x) {
                    rect.right = i3;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object newInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, newInstance);
                Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(newInstance);
                if (p1.t(obj2)) {
                    displayCutout = p1.h(obj2);
                }
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                    throw e2;
                }
                ojVar.getClass();
                Log.w(oj.b, e2);
            }
            if (displayCutout != null) {
                int i4 = rect.left;
                safeInsetLeft = displayCutout.getSafeInsetLeft();
                if (i4 == safeInsetLeft) {
                    rect.left = 0;
                }
                int i5 = point.x - rect.right;
                safeInsetRight = displayCutout.getSafeInsetRight();
                if (i5 == safeInsetRight) {
                    int i6 = rect.right;
                    safeInsetRight2 = displayCutout.getSafeInsetRight();
                    rect.right = safeInsetRight2 + i6;
                }
                int i7 = rect.top;
                safeInsetTop = displayCutout.getSafeInsetTop();
                if (i7 == safeInsetTop) {
                    rect.top = 0;
                }
                int i8 = point.y - rect.bottom;
                safeInsetBottom = displayCutout.getSafeInsetBottom();
                if (i8 == safeInsetBottom) {
                    int i9 = rect.bottom;
                    safeInsetBottom2 = displayCutout.getSafeInsetBottom();
                    rect.bottom = safeInsetBottom2 + i9;
                }
            }
        }
        return rect;
    }
}
