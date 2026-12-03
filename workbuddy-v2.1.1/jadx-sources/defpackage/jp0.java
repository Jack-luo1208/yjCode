package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import expo.modules.kotlin.services.Service;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jp0 implements vl1, dq, fu0, ri2, hp1, et1, br, rm {
    public final /* synthetic */ int h;
    public Object i;
    public Object j;

    public jp0(int i) {
        this.h = i;
        switch (i) {
            case 12:
                this.j = new HashMap();
                break;
            default:
                this.i = new SparseIntArray();
                this.j = new SparseIntArray();
                break;
        }
    }

    public jp0(int i, int i2) {
        this.h = 3;
        this.i = new int[]{i, i2};
        this.j = new float[]{0.0f, 1.0f};
    }

    public jp0(int i, int i2, int i3) {
        this.h = 3;
        this.i = new int[]{i, i2, i3};
        this.j = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ jp0(int i, boolean z) {
        this.h = i;
    }

    public jp0(gt0 gt0Var) {
        this.h = 2;
        sh0 sh0Var = gt0Var.h;
        sh0Var.getClass();
        Iterator it = ((zb) sh0Var.a.entrySet()).iterator();
        this.i = it;
        if (it.hasNext()) {
            this.j = (Map.Entry) it.next();
        }
    }

    public jp0(il0 il0Var) {
        this.h = 25;
        this.i = il0Var;
        this.j = LifecycleState.h;
    }

    public jp0(iz1 iz1Var) {
        this.h = 23;
        this.j = iz1Var;
    }

    public /* synthetic */ jp0(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    public /* synthetic */ jp0(Object obj, Object obj2, int i, boolean z) {
        this.h = i;
        this.j = obj;
        this.i = obj2;
    }

    public jp0(String str) {
        this.h = 10;
        str.getClass();
        this.i = str;
        this.j = new ArrayList(0);
        gn1.a.getClass();
        List a = fn1.a();
        new ArrayList();
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((gn1) it.next()).getClass();
        }
    }

    public jp0(String str, ArrayList arrayList) {
        this.h = 14;
        this.i = str;
        this.j = Collections.unmodifiableList(arrayList);
    }

    public jp0(WeakReference weakReference) {
        this.h = 28;
        this.i = weakReference;
        this.j = new LinkedHashMap();
    }

    public jp0(Charset charset) {
        this.h = 24;
        CharsetDecoder newDecoder = charset.newDecoder();
        newDecoder.getClass();
        this.i = newDecoder;
    }

    public jp0(ArrayList arrayList, ArrayList arrayList2) {
        this.h = 3;
        int size = arrayList.size();
        this.i = new int[size];
        this.j = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.i)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.j)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public jp0(HashMap hashMap, fd1 fd1Var) {
        this.h = 21;
        fd1Var.getClass();
        this.i = hashMap;
        this.j = fd1Var;
    }

    public jp0(Map map) {
        this.h = 20;
        this.i = map;
        this.j = new sh1("Java nullability annotation states").c(new j(23, this));
    }

    public jp0(Matcher matcher, CharSequence charSequence) {
        this.h = 15;
        charSequence.getClass();
        this.i = matcher;
    }

    public jp0(l22 l22Var, k22 k22Var) {
        this.h = 18;
        l22Var.getClass();
        k22Var.getClass();
        this.i = l22Var;
        this.j = k22Var;
    }

    public jp0(up0 up0Var) {
        this.h = 0;
        this.i = up0Var;
        this.j = new CopyOnWriteArrayList();
    }

    public jp0(yl1 yl1Var, ky1 ky1Var) {
        this.h = 16;
        ky1Var.getClass();
        this.i = yl1Var;
        this.j = ky1Var;
    }

    public static int P0(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public static jp0 X0(InputStream inputStream) {
        String str;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte readByte = dataInputStream.readByte();
        if (readByte == 1) {
            str = "arm64-v8a";
        } else if (readByte == 2) {
            str = "armeabi-v7a";
        } else if (readByte == 3) {
            str = "x86_64";
        } else {
            if (readByte != 4) {
                ka1.d(jv1.d(readByte, "Unrecognized arch id: "));
                return null;
            }
            str = "x86";
        }
        int readShort = dataInputStream.readShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readShort; i++) {
            byte[] bArr = new byte[dataInputStream.readShort() & 65535];
            dataInputStream.readFully(bArr);
            arrayList.add(new String(bArr, StandardCharsets.UTF_8));
        }
        return new jp0(str, arrayList);
    }

    @Override // defpackage.br
    public h73 A(l63 l63Var, int i) {
        return ir0.A(l63Var, i);
    }

    public void A0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.A0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public m73 B(ao aoVar) {
        return ir0.s0(aoVar);
    }

    public void B0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.B0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean C(l63 l63Var) {
        return ir0.N(l63Var);
    }

    public void C0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.C0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean D(l63 l63Var, l63 l63Var2) {
        l63Var.getClass();
        l63Var2.getClass();
        if (!(l63Var instanceof k63)) {
            ya.i("Failed requirement.");
            return false;
        }
        if (!(l63Var2 instanceof k63)) {
            ya.i("Failed requirement.");
            return false;
        }
        if (ir0.f(l63Var, l63Var2)) {
            return true;
        }
        k63 k63Var = (k63) l63Var;
        k63 k63Var2 = (k63) l63Var2;
        Map map = (Map) this.i;
        if (((fd1) this.j).c(k63Var, k63Var2)) {
            return true;
        }
        if (map != null) {
            k63 k63Var3 = (k63) map.get(k63Var);
            k63 k63Var4 = (k63) map.get(k63Var2);
            if (k63Var3 != null && k63Var3.equals(k63Var2)) {
                return true;
            }
            if (k63Var4 != null && k63Var4.equals(k63Var)) {
                return true;
            }
        }
        return false;
    }

    public void D0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.D0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean E(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.V(R(qj2Var)) && !ir0.W(qj2Var);
    }

    public void E0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        up0 up0Var = (up0) this.i;
        x7 x7Var = up0Var.w.v;
        dp0 dp0Var2 = up0Var.y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.E0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean F(qj2 qj2Var) {
        qj2Var.getClass();
        ks2 l = ir0.l(qj2Var);
        return (l != null ? ir0.i(this, W0(l)) : null) != null;
    }

    public void F0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.F0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean G(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.N(ir0.E0(qj2Var));
    }

    public void G0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.G0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean H(ea3 ea3Var) {
        ea3Var.getClass();
        return ir0.U(P(ea3Var)) != ir0.U(j(ea3Var));
    }

    public void H0(dp0 dp0Var, Bundle bundle, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.H0(dp0Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public m73 I(qj2 qj2Var, int i) {
        qj2Var.getClass();
        if (i < 0 || i >= ir0.g(qj2Var)) {
            return null;
        }
        return ir0.v(qj2Var, i);
    }

    public void I0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.I0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean J(id1 id1Var) {
        id1Var.getClass();
        return id1Var instanceof zs1;
    }

    public void J0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.J0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public ks2 K(wl0 wl0Var) {
        return ir0.g0(wl0Var);
    }

    public void K0(dp0 dp0Var, View view, boolean z) {
        dp0Var.getClass();
        view.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.K0(dp0Var, view, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public void L(qj2 qj2Var) {
        ir0.c0(qj2Var);
    }

    public void L0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.L0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.br
    public boolean M(m73 m73Var) {
        return ir0.a0(m73Var);
    }

    public void M0(String str, String str2, Function1 function1) {
        LinkedHashMap linkedHashMap = ((sq) this.j).a;
        as2 as2Var = new as2(this, str, str2);
        function1.invoke(as2Var);
        String str3 = (String) this.i;
        ArrayList arrayList = as2Var.b;
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).h);
        }
        String str4 = (String) as2Var.c.h;
        str4.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('(');
        sb.append(us.o0(arrayList2, "", null, null, cb1.E, 30));
        sb.append(')');
        if (str4.length() > 1) {
            str4 = "L" + str4 + ';';
        }
        sb.append(str4);
        String str5 = str3 + '.' + sb.toString();
        v63 v63Var = (v63) as2Var.c.i;
        ArrayList arrayList3 = new ArrayList(ws.T(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((v63) ((Pair) it2.next()).i);
        }
        linkedHashMap.put(str5, new zy1(v63Var, arrayList3, as2Var.a));
    }

    @Override // defpackage.br
    public ks2 N(wl0 wl0Var) {
        return ir0.F0(wl0Var);
    }

    public bo1 N0(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        na2 na2Var = new na2();
        na2Var.a = new ArrayList();
        List<yv1> list = (List) this.i;
        for (yv1 yv1Var : list) {
            arrayList.addAll(yv1Var.d(reactApplicationContext));
            if (yv1Var instanceof ha2) {
                na2Var.a.add((ha2) yv1Var);
            }
        }
        arrayList.add(na2Var);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((yv1) it.next()).c();
            arrayList2.addAll(Collections.EMPTY_LIST);
        }
        return new bo1(arrayList, arrayList2);
    }

    @Override // defpackage.br
    public wl0 O(id1 id1Var) {
        return ir0.k(id1Var);
    }

    public List O0() {
        if (((vj1) this.j) == null) {
            this.j = new vj1(this);
        }
        vj1 vj1Var = (vj1) this.j;
        vj1Var.getClass();
        return vj1Var;
    }

    @Override // defpackage.br
    public ks2 P(id1 id1Var) {
        ks2 g0;
        id1Var.getClass();
        wl0 k = ir0.k(id1Var);
        if (k != null && (g0 = ir0.g0(k)) != null) {
            return g0;
        }
        ks2 l = ir0.l(id1Var);
        l.getClass();
        return l;
    }

    @Override // defpackage.br
    public ea3 Q(eo eoVar) {
        return ir0.h0(eoVar);
    }

    public void Q0() {
        ((SparseIntArray) this.i).clear();
    }

    @Override // defpackage.br
    public k63 R(id1 id1Var) {
        id1Var.getClass();
        ks2 l = ir0.l(id1Var);
        if (l == null) {
            l = P(id1Var);
        }
        return ir0.E0(l);
    }

    public void R0(ReactContext reactContext) {
        il0 il0Var = (il0) this.i;
        if (reactContext != null) {
            int ordinal = ((LifecycleState) this.j).ordinal();
            if (ordinal == 1) {
                il0Var.f("ReactContext.onHostDestroy()", null);
                reactContext.onHostDestroy();
            } else if (ordinal == 2) {
                il0Var.f("ReactContext.onHostPause()", null);
                reactContext.onHostPause();
                il0Var.f("ReactContext.onHostDestroy()", null);
                reactContext.onHostDestroy();
            }
        }
        this.j = LifecycleState.h;
    }

    @Override // defpackage.br
    public Collection S(l63 l63Var) {
        return ir0.z0(l63Var);
    }

    public i63 S0() {
        return new i63(true, true, this, jd1.a, kd1.a);
    }

    @Override // defpackage.br
    public boolean T(l63 l63Var) {
        return ir0.P(l63Var);
    }

    public void T0() {
        ph0 ph0Var = (ph0) this.i;
        tf tfVar = ph0Var.b;
        tfVar.c.g(tfVar, "NetworkFetchProducer");
        ph0Var.a.a();
    }

    @Override // defpackage.br
    public ks2 U(wl0 wl0Var) {
        return ir0.g0(wl0Var);
    }

    public void U0(Exception exc) {
        ph0 ph0Var = (ph0) this.i;
        tf tfVar = ph0Var.b;
        tfVar.c.i(tfVar, "NetworkFetchProducer", exc, null);
        tf tfVar2 = ph0Var.b;
        tfVar2.c.c(tfVar2, "NetworkFetchProducer", false);
        tfVar2.j("network", "default");
        ph0Var.a.c(exc);
    }

    @Override // defpackage.br
    public k63 V(qj2 qj2Var) {
        return ir0.E0(qj2Var);
    }

    public void V0(InputStream inputStream, int i) {
        am1 am1Var;
        ir0.d0();
        p70 p70Var = (p70) this.j;
        ph0 ph0Var = (ph0) this.i;
        mt0 mt0Var = (mt0) p70Var.c;
        jp0 jp0Var = (jp0) p70Var.b;
        if (i > 0) {
            jp0Var.getClass();
            am1Var = new am1((yl1) jp0Var.i, i);
        } else {
            jp0Var.getClass();
            yl1 yl1Var = (yl1) jp0Var.i;
            am1Var = new am1(yl1Var, yl1Var.q[0]);
        }
        byte[] bArr = (byte[]) mt0Var.get(16384);
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read < 0) {
                    ((n20) p70Var.d).U(ph0Var);
                    p70Var.d(am1Var, ph0Var);
                    mt0Var.a(bArr);
                    am1Var.close();
                    ir0.d0();
                    return;
                }
                if (read > 0) {
                    am1Var.write(bArr, 0, read);
                    p70Var.e(am1Var, ph0Var);
                    ph0Var.a.g(i > 0 ? am1Var.j / i : 1.0f - ((float) Math.exp((-r5) / 50000.0d)));
                }
            } catch (Throwable th) {
                mt0Var.a(bArr);
                am1Var.close();
                throw th;
            }
        }
    }

    @Override // defpackage.br
    public xn W(eo eoVar) {
        return ir0.o(eoVar);
    }

    public ms2 W0(qj2 qj2Var) {
        ks2 ks2Var;
        qj2Var.getClass();
        m30 j = ir0.j(qj2Var);
        return (j == null || (ks2Var = j.i) == null) ? (ms2) qj2Var : ks2Var;
    }

    @Override // defpackage.br
    public boolean X(id1 id1Var) {
        id1Var.getClass();
        ks2 l = ir0.l(id1Var);
        return (l != null ? ir0.j(l) : null) != null;
    }

    @Override // defpackage.br
    public boolean Y(l63 l63Var) {
        return ir0.S(l63Var);
    }

    public void Y0(Class cls) {
        Service service;
        cls.getClass();
        Object obj = ((WeakReference) this.i).get();
        if (obj == null) {
            ya.i("Cannot register a service to an invalid app context.");
            return;
        }
        xa xaVar = (xa) obj;
        ReactApplicationContext f = xaVar.b.f();
        if (f == null) {
            ya.i("Required value was null.");
            return;
        }
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        Constructor constructor = (Constructor) mc.x0(constructors);
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        parameterTypes.getClass();
        if (parameterTypes.length == 0) {
            Object newInstance = constructor.newInstance(null);
            newInstance.getClass();
            service = (Service) newInstance;
        } else {
            if (parameterTypes.length != 1) {
                ya.i(jv1.g("Service ", cls.getSimpleName(), " has an invalid constructor."));
                return;
            }
            Class cls2 = (Class) mc.x0(parameterTypes);
            if (a21.h(cls2, Context.class)) {
                Object newInstance2 = constructor.newInstance(f);
                newInstance2.getClass();
                service = (Service) newInstance2;
            } else if (!a21.h(cls2, xa.class)) {
                ya.i(jv1.g("Service ", cls.getSimpleName(), " has an invalid constructor."));
                return;
            } else {
                Object newInstance3 = constructor.newInstance(xaVar);
                newInstance3.getClass();
                service = (Service) newInstance3;
            }
        }
        Class<?> cls3 = service.getClass();
        Annotation[] annotationsByType = cls3.getAnnotationsByType(iq2.class);
        annotationsByType.getClass();
        ArrayList arrayList = new ArrayList(annotationsByType.length);
        for (Annotation annotation : annotationsByType) {
            arrayList.add(((iq2) annotation).clazz());
        }
        List list = arrayList.isEmpty() ? null : arrayList;
        if (list == null) {
            list = zk2.w(cls3);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((LinkedHashMap) this.j).put((Class) it.next(), service);
        }
    }

    @Override // defpackage.br
    public ks2 Z(qj2 qj2Var) {
        return ir0.n(qj2Var);
    }

    public v53 Z0(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z = false;
        while (i != -1) {
            j22 j22Var = (j22) ((k22) this.j).i.get(i);
            String str = (String) ((l22) this.i).i.get(j22Var.k);
            i22 i22Var = j22Var.l;
            i22Var.getClass();
            int ordinal = i22Var.ordinal();
            if (ordinal == 0) {
                linkedList2.addFirst(str);
            } else if (ordinal == 1) {
                linkedList.addFirst(str);
            } else {
                if (ordinal != 2) {
                    ka1.a();
                    return null;
                }
                linkedList2.addFirst(str);
                z = true;
            }
            i = j22Var.j;
        }
        return new v53(linkedList, linkedList2, Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004d  */
    @Override // defpackage.ri2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r4 = r3.j
            xi1 r4 = (defpackage.xi1) r4
            java.lang.Object r3 = r3.i
            jy r3 = (defpackage.jy) r3
            monitor-enter(r4)
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L60
            int r0 = r3.c     // Catch: java.lang.Throwable -> L64
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L12
            r0 = r2
            goto L13
        L12:
            r0 = r1
        L13:
            defpackage.aq1.p(r0)     // Catch: java.lang.Throwable -> L64
            int r0 = r3.c     // Catch: java.lang.Throwable -> L64
            int r0 = r0 - r2
            r3.c = r0     // Catch: java.lang.Throwable -> L64
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L60
            boolean r0 = r3.d     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L31
            int r0 = r3.c     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L31
            i9 r0 = r4.h     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r1 = r3.a     // Catch: java.lang.Throwable -> L2f
            r0.i(r1, r3)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
            r1 = r2
            goto L32
        L2f:
            r3 = move-exception
            goto L62
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
        L32:
            j10 r0 = r4.g(r3)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
            defpackage.j10.n(r0)
            if (r1 == 0) goto L3d
            goto L3e
        L3d:
            r3 = 0
        L3e:
            if (r3 == 0) goto L59
            tw2 r0 = r3.e
            if (r0 == 0) goto L59
            java.lang.Object r3 = r3.a
            gm r3 = (defpackage.gm) r3
            java.lang.Object r0 = r0.i
            l r0 = (defpackage.l) r0
            monitor-enter(r0)
            java.lang.Object r1 = r0.l
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1
            r1.add(r3)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r0)
            goto L59
        L56:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r4.e()
            r4.c()
            return
        L60:
            r3 = move-exception
            goto L67
        L62:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            throw r3     // Catch: java.lang.Throwable -> L60
        L64:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L64
            throw r3     // Catch: java.lang.Throwable -> L60
        L67:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp0.a(java.lang.Object):void");
    }

    @Override // defpackage.br
    public ks2 a0(id1 id1Var) {
        return ir0.l(id1Var);
    }

    public void a1(int i, ms msVar) {
        Iterator it = (Iterator) this.i;
        while (true) {
            Map.Entry entry = (Map.Entry) this.j;
            if (entry == null || ((ht0) entry.getKey()).h >= i) {
                return;
            }
            ht0 ht0Var = (ht0) ((Map.Entry) this.j).getKey();
            Object value = ((Map.Entry) this.j).getValue();
            sh0 sh0Var = sh0.c;
            li3 li3Var = ht0Var.i;
            int i2 = ht0Var.h;
            if (ht0Var.j) {
                for (Object obj : (List) value) {
                    if (li3Var == li3.l) {
                        msVar.x(i2, 3);
                        ((j0) obj).f(msVar);
                        msVar.x(i2, 4);
                    } else {
                        msVar.x(i2, li3Var.i);
                        sh0.k(msVar, li3Var, obj);
                    }
                }
            } else if (li3Var == li3.l) {
                msVar.x(i2, 3);
                ((j0) value).f(msVar);
                msVar.x(i2, 4);
            } else {
                msVar.x(i2, li3Var.i);
                sh0.k(msVar, li3Var, value);
            }
            if (it.hasNext()) {
                this.j = (Map.Entry) it.next();
            } else {
                this.j = null;
            }
        }
    }

    @Override // defpackage.hp1
    public boolean b(int i) {
        return ((Boolean) Z0(i).j).booleanValue();
    }

    @Override // defpackage.br
    public eo b0(qj2 qj2Var) {
        qj2Var.getClass();
        return ir0.i(this, W0(qj2Var));
    }

    @Override // defpackage.br
    public ea3 c(id1 id1Var) {
        return ir0.i0(id1Var);
    }

    @Override // defpackage.br
    public boolean c0(l63 l63Var) {
        return ir0.M(l63Var);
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

    @Override // defpackage.vl1
    public j10 get(Object obj) {
        j10 j10Var = ((vl1) this.i).get(obj);
        fd0 fd0Var = (fd0) this.j;
        if (j10Var == null) {
            switch (fd0Var.a) {
                case 0:
                    fd0Var.b.getClass();
                    return j10Var;
                default:
                    fd0Var.b.getClass();
                    return j10Var;
            }
        }
        switch (fd0Var.a) {
            case 0:
                fd0Var.b.getClass();
                return j10Var;
            default:
                fd0Var.b.getClass();
                return j10Var;
        }
    }

    @Override // defpackage.hp1
    public String getString(int i) {
        String str = (String) ((l22) this.i).i.get(i);
        str.getClass();
        return str;
    }

    @Override // defpackage.br
    public int h(id1 id1Var) {
        return ir0.g(id1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.br
    public m73 h0(e63 e63Var, int i) {
        e63Var.getClass();
        if (e63Var instanceof ms2) {
            return ir0.v((id1) e63Var, i);
        }
        if (e63Var instanceof ub) {
            E e = ((ub) e63Var).get(i);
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
        wl0 k = ir0.k(id1Var);
        if (k != null && (F0 = ir0.F0(k)) != null) {
            return F0;
        }
        ks2 l = ir0.l(id1Var);
        l.getClass();
        return l;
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
    public m73 k0(id1 id1Var, int i) {
        return ir0.v(id1Var, i);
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

    @Override // defpackage.hp1
    public String l0(int i) {
        v53 Z0 = Z0(i);
        List list = (List) Z0.h;
        String o0 = us.o0((List) Z0.i, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return o0;
        }
        return us.o0(list, "/", null, null, null, 62) + '/' + o0;
    }

    @Override // defpackage.vl1
    public boolean m(ej ejVar) {
        return ((vl1) this.i).m(ejVar);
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

    @Override // defpackage.rm
    public void onFailure(km kmVar, IOException iOException) {
        ((fe2) this.i).c(iOException, null);
    }

    @Override // defpackage.rm
    public void onResponse(km kmVar, xi2 xi2Var) {
        int intValue;
        String str;
        c5 c5Var = xi2Var.u;
        try {
            ((fe2) this.i).a(xi2Var, c5Var);
            xd2 n = c5Var.n();
            xu0 xu0Var = xi2Var.n;
            int size = xu0Var.size();
            int i = 0;
            int i2 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            Integer num = null;
            Integer num2 = null;
            while (i2 < size) {
                if (gy2.x0(xu0Var.h(i2), "Sec-WebSocket-Extensions")) {
                    String m = xu0Var.m(i2);
                    int i3 = i;
                    while (i3 < m.length()) {
                        xu0 xu0Var2 = xu0Var;
                        int g = ka3.g(m, ',', i3, i, 4);
                        int f = ka3.f(m, ';', i3, g);
                        int m2 = ka3.m(i3, f, m);
                        String substring = m.substring(m2, ka3.n(m2, f, m));
                        int i4 = f + 1;
                        if (substring.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            while (i4 < g) {
                                int f2 = ka3.f(m, ';', i4, g);
                                int f3 = ka3.f(m, '=', i4, f2);
                                int m3 = ka3.m(i4, f3, m);
                                String substring2 = m.substring(m3, ka3.n(m3, f3, m));
                                if (f3 < f2) {
                                    int m4 = ka3.m(f3 + 1, f2, m);
                                    str = yx2.U0(m.substring(m4, ka3.n(m4, f2, m)), "\"", "\"");
                                } else {
                                    str = null;
                                }
                                int i5 = f2 + 1;
                                if (substring2.equalsIgnoreCase("client_max_window_bits")) {
                                    if (num != null) {
                                        z4 = true;
                                    }
                                    Integer u0 = str != null ? fy2.u0(str) : null;
                                    if (u0 == null) {
                                        z4 = true;
                                    }
                                    num = u0;
                                } else if (substring2.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (str != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                } else if (substring2.equalsIgnoreCase("server_max_window_bits")) {
                                    if (num2 != null) {
                                        z4 = true;
                                    }
                                    Integer u02 = str != null ? fy2.u0(str) : null;
                                    if (u02 == null) {
                                        z4 = true;
                                    }
                                    num2 = u02;
                                } else if (substring2.equalsIgnoreCase("server_no_context_takeover")) {
                                    if (z3) {
                                        z4 = true;
                                    }
                                    if (str != null) {
                                        z4 = true;
                                    }
                                    z3 = true;
                                } else {
                                    z4 = true;
                                }
                                i4 = i5;
                            }
                            z = true;
                        } else {
                            z4 = true;
                        }
                        i3 = i4;
                        xu0Var = xu0Var2;
                        i = 0;
                    }
                }
                i2++;
                xu0Var = xu0Var;
                i = 0;
            }
            ((fe2) this.i).u = new cg3(z, num, z2, num2, z3, z4);
            if (z4 || num != null || (num2 != null && (8 > (intValue = num2.intValue()) || 15 < intValue))) {
                synchronized (((fe2) this.i)) {
                    ((fe2) this.i).j.clear();
                    ((fe2) this.i).b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                ((fe2) this.i).d(ka3.g + " WebSocket " + ((sw0) ((c9) this.j).j).f(), n);
                fe2 fe2Var = (fe2) this.i;
                fe2Var.r.N(fe2Var, xi2Var);
                ((fe2) this.i).e();
            } catch (Exception e) {
                ((fe2) this.i).c(e, null);
            }
        } catch (IOException e2) {
            if (c5Var != null) {
                c5Var.j(true, true, null);
            }
            ((fe2) this.i).c(e2, xi2Var);
            ka3.c(xi2Var);
        }
    }

    @Override // defpackage.dq
    public cq p(lq lqVar) {
        lqVar.getClass();
        fg2 fg2Var = (fg2) this.i;
        k50 k50Var = (k50) this.j;
        k50Var.c().c.getClass();
        wg2 y = f73.y(fg2Var, lqVar, kn1.g);
        if (y == null) {
            return null;
        }
        tf2.a(y.a).equals(lqVar);
        return k50Var.g(y);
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

    @Override // defpackage.vl1
    public int s(az1 az1Var) {
        return ((vl1) this.i).s(az1Var);
    }

    @Override // defpackage.br
    public ar s0(qj2 qj2Var) {
        return ir0.y0(this, qj2Var);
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
            case 10:
                return (String) this.i;
            case 23:
                String str = "[ ";
                if (((tt2) this.i) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((tt2) this.i).o[i] + " ";
                    }
                }
                return str + "] " + ((tt2) this.i);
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

    @Override // defpackage.fu0
    public Shader v0(float f, float f2) {
        Throwable th;
        double d;
        double degrees;
        Pair pair;
        Pair pair2;
        ir0 ir0Var = (ir0) this.i;
        if (ir0Var instanceof sf1) {
            degrees = ((sf1) ir0Var).f;
            th = null;
            d = 270.0d;
        } else {
            if (!(ir0Var instanceof tf1)) {
                ka1.a();
                return null;
            }
            double d2 = f;
            th = null;
            d = 270.0d;
            double d3 = f2;
            int ordinal = ((tf1) ir0Var).f.ordinal();
            if (ordinal == 0) {
                degrees = 90.0d - Math.toDegrees(Math.atan(d2 / d3));
            } else if (ordinal == 1) {
                degrees = Math.toDegrees(Math.atan(d2 / d3)) + 90.0d;
            } else if (ordinal == 2) {
                degrees = Math.toDegrees(Math.atan(d2 / d3)) + 270.0d;
            } else {
                if (ordinal != 3) {
                    ka1.a();
                    return null;
                }
                degrees = Math.toDegrees(Math.atan(d3 / d2)) + 180.0d;
            }
        }
        double d4 = degrees % 360.0d;
        if (d4 < 0.0d) {
            d4 += 360.0d;
        }
        if (d4 == 0.0d) {
            pair = new Pair(new float[]{0.0f, f2}, new float[]{0.0f, 0.0f});
        } else {
            if (d4 == 90.0d) {
                pair2 = new Pair(new float[]{0.0f, 0.0f}, new float[]{f, 0.0f});
            } else if (d4 == 180.0d) {
                pair = new Pair(new float[]{0.0f, 0.0f}, new float[]{0.0f, f2});
            } else if (d4 == d) {
                pair2 = new Pair(new float[]{f, 0.0f}, new float[]{0.0f, 0.0f});
            } else {
                float tan = (float) Math.tan(Math.toRadians(90.0d - d4));
                float f3 = (-1.0f) / tan;
                float f4 = f2 / 2.0f;
                float f5 = f / 2.0f;
                float[] fArr = d4 < 90.0d ? new float[]{f5, f4} : d4 < 180.0d ? new float[]{f5, -f4} : d4 < d ? new float[]{-f5, -f4} : new float[]{-f5, f4};
                float f6 = fArr[1] - (fArr[0] * f3);
                float f7 = f6 / (tan - f3);
                float f8 = (f3 * f7) + f6;
                pair = new Pair(new float[]{f5 - f7, f4 + f8}, new float[]{f5 + f7, f4 - f8});
            }
            pair = pair2;
        }
        float[] fArr2 = (float[]) pair.h;
        float[] fArr3 = (float[]) pair.i;
        float f9 = fArr3[0] - fArr2[0];
        float f10 = fArr3[1] - fArr2[1];
        ArrayList w = m83.w((ArrayList) this.j, (float) Math.sqrt((f10 * f10) + (f9 * f9)));
        int[] iArr = new int[w.size()];
        float[] fArr4 = new float[w.size()];
        Iterator it = w.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw th;
            }
            nz1 nz1Var = (nz1) next;
            Integer num = nz1Var.a;
            Float f11 = nz1Var.b;
            if (num != null && f11 != null) {
                iArr[i] = num.intValue();
                fArr4[i] = f11.floatValue();
            }
            i = i2;
        }
        return new LinearGradient(fArr2[0], fArr2[1], fArr3[0], fArr3[1], iArr, fArr4, Shader.TileMode.CLAMP);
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

    public String x0(int i, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.j;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, bArr2.length, i);
            i += bArr2.length;
            bArr = bArr3;
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        byte[] bArr4 = null;
        boolean z = false;
        int i2 = 0;
        CharBuffer charBuffer = null;
        while (!z && i2 < 4) {
            try {
                charBuffer = ((CharsetDecoder) this.i).decode(wrap);
                z = true;
            } catch (CharacterCodingException unused) {
                i2++;
                wrap = ByteBuffer.wrap(bArr, 0, i - i2);
            }
        }
        if (z && i2 > 0) {
            bArr4 = new byte[i2];
            System.arraycopy(bArr, i - i2, bArr4, 0, i2);
        }
        this.j = bArr4;
        if (!z) {
            wg0.t("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBuffer == null) {
            return "";
        }
        char[] array = charBuffer.array();
        array.getClass();
        return new String(array, 0, charBuffer.length());
    }

    @Override // defpackage.br
    public boolean y(qj2 qj2Var, qj2 qj2Var2) {
        return ir0.L(qj2Var, qj2Var2);
    }

    public void y0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        dp0 dp0Var2 = ((up0) this.i).y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.y0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // defpackage.vl1
    public j10 z(Object obj, j10 j10Var) {
        fd0 fd0Var = (fd0) this.j;
        switch (fd0Var.a) {
            case 0:
                fd0Var.b.getClass();
                break;
            default:
                fd0Var.b.getClass();
                break;
        }
        return ((vl1) this.i).z(obj, j10Var);
    }

    public void z0(dp0 dp0Var, boolean z) {
        dp0Var.getClass();
        up0 up0Var = (up0) this.i;
        x7 x7Var = up0Var.w.v;
        dp0 dp0Var2 = up0Var.y;
        if (dp0Var2 != null) {
            dp0Var2.p().o.z0(dp0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.j).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }
}
