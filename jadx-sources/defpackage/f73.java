package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class f73 {
    public static final j50 a = new j50();
    public static final kc0 b = new kc0("NO_OWNER", 2);
    public static final kc0 c = new kc0("StdlibClassFinder", 1);
    public static DisplayMetrics d;

    public static final void A(ql0 ql0Var) {
        int i = ll0.i;
        if (ql0Var.b == 1 && ql0Var.c == 1) {
            return;
        }
        ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var, " was passed"));
    }

    public static float B(MotionEvent motionEvent, boolean z) {
        motionEvent.getClass();
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            int i = pointerCount - 1;
            if (i == actionIndex) {
                i = pointerCount - 2;
            }
            return motionEvent.getX(i);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < pointerCount2; i3++) {
            if (i3 != actionIndex) {
                i2++;
                f = motionEvent.getX(i3) + f;
            }
        }
        return f / i2;
    }

    public static float C(MotionEvent motionEvent, boolean z) {
        motionEvent.getClass();
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            int i = pointerCount - 1;
            if (i == actionIndex) {
                i = pointerCount - 2;
            }
            return motionEvent.getY(i);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < pointerCount2; i3++) {
            if (i3 != actionIndex) {
                i2++;
                f = motionEvent.getY(i3) + f;
            }
        }
        return f / i2;
    }

    public static final DisplayMetrics D() {
        DisplayMetrics displayMetrics = d;
        if (displayMetrics != null) {
            return displayMetrics;
        }
        w82.r("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean[], java.io.Serializable] */
    public static Boolean F(List list, oz ozVar, Function1 function1) {
        return (Boolean) t(list, ozVar, new nz(function1, new boolean[1], 0));
    }

    public static final void G(Context context) {
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        try {
            Object systemService = context.getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        } catch (Exception unused) {
        }
        displayMetrics2.scaledDensity = displayMetrics.scaledDensity;
        d = displayMetrics2;
    }

    public static final void H(Context context) {
        context.getClass();
        if (d != null) {
            return;
        }
        G(context);
    }

    public static final o80 I(u41 u41Var, boolean z, x41 x41Var) {
        if (u41Var instanceof e51) {
            return ((e51) u41Var).B(z, x41Var);
        }
        return u41Var.u(x41Var.r(), z, new dl(1, x41Var, x41.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 3));
    }

    public static boolean K(int i, Object obj) {
        if (obj instanceof es0) {
            if ((obj instanceof gs0 ? ((gs0) obj).getArity() : obj instanceof jr0 ? 0 : obj instanceof Function1 ? 1 : obj instanceof Function2 ? 2 : obj instanceof xr0 ? 3 : obj instanceof yr0 ? 4 : obj instanceof zr0 ? 5 : obj instanceof as0 ? 6 : obj instanceof bs0 ? 7 : obj instanceof cs0 ? 8 : obj instanceof ds0 ? 9 : obj instanceof kr0 ? 10 : obj instanceof lr0 ? 11 : obj instanceof mr0 ? 12 : obj instanceof nr0 ? 13 : obj instanceof or0 ? 14 : obj instanceof pr0 ? 15 : obj instanceof qr0 ? 16 : obj instanceof rr0 ? 17 : obj instanceof sr0 ? 18 : obj instanceof tr0 ? 19 : obj instanceof ur0 ? 20 : obj instanceof vr0 ? 21 : obj instanceof wr0 ? 22 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof n81) || (obj instanceof qj1);
        }
        return false;
    }

    public static final void M(cp1 cp1Var) {
        ul0.p.getClass();
        nd0 nd0Var = ol1.j;
        ArrayList arrayList = new ArrayList(ws.T(nd0Var));
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            arrayList.add(((ol1) e0Var.next()).h);
        }
    }

    public static final void N(cp1 cp1Var) {
        ul0.e.getClass();
        nd0 nd0Var = on1.j;
        ArrayList arrayList = new ArrayList(ws.T(nd0Var));
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            arrayList.add(((on1) e0Var.next()).h);
        }
    }

    public static final q22 O(q22 q22Var, vn0 vn0Var) {
        q22Var.getClass();
        int i = q22Var.j;
        if ((i & 256) == 256) {
            return q22Var.t;
        }
        if ((i & 512) == 512) {
            return vn0Var.a(q22Var.u);
        }
        return null;
    }

    public static final q22 P(y12 y12Var, vn0 vn0Var) {
        y12Var.getClass();
        vn0Var.getClass();
        int i = y12Var.j;
        if ((i & 32) == 32) {
            return y12Var.q;
        }
        if ((i & 64) == 64) {
            return vn0Var.a(y12Var.r);
        }
        return null;
    }

    public static final q22 Q(g22 g22Var, vn0 vn0Var) {
        g22Var.getClass();
        int i = g22Var.j;
        if ((i & 32) == 32) {
            return g22Var.q;
        }
        if ((i & 64) == 64) {
            return vn0Var.a(g22Var.r);
        }
        return null;
    }

    public static final q22 R(y12 y12Var, vn0 vn0Var) {
        y12Var.getClass();
        vn0Var.getClass();
        int i = y12Var.j;
        if ((i & 8) == 8) {
            q22 q22Var = y12Var.n;
            q22Var.getClass();
            return q22Var;
        }
        if ((i & 16) == 16) {
            return vn0Var.a(y12Var.o);
        }
        w82.r("No returnType in ProtoBuf.Function");
        return null;
    }

    public static final q22 S(g22 g22Var, vn0 vn0Var) {
        g22Var.getClass();
        vn0Var.getClass();
        int i = g22Var.j;
        if ((i & 8) == 8) {
            q22 q22Var = g22Var.n;
            q22Var.getClass();
            return q22Var;
        }
        if ((i & 16) == 16) {
            return vn0Var.a(g22Var.o);
        }
        w82.r("No returnType in ProtoBuf.Property");
        return null;
    }

    public static void V(int i, View view, boolean z) {
        view.getClass();
        if (tc3.f(view) != null) {
            return;
        }
        if (view.getTag(R.id.accessibility_role) == null && view.getTag(R.id.accessibility_state) == null && view.getTag(R.id.accessibility_actions) == null && view.getTag(R.id.react_test_id) == null && view.getTag(R.id.accessibility_collection_item) == null && view.getTag(R.id.accessibility_links) == null && view.getTag(R.id.role) == null) {
            return;
        }
        tc3.p(view, new sc2(i, view, z));
    }

    public static Set W(Object obj) {
        Set singleton = Collections.singleton(obj);
        singleton.getClass();
        return singleton;
    }

    public static String Z(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        stringWriter2.getClass();
        return stringWriter2;
    }

    public static final xo0 a(xo0 xo0Var, String str) {
        return xo0Var.a(gp1.e(str));
    }

    public static final ed1 a0(h73 h73Var) {
        h73Var.getClass();
        k00 i = h73Var.i();
        i.getClass();
        boolean z = i instanceof dr;
        int i2 = 0;
        ib3 ib3Var = ib3.l;
        if (z) {
            List parameters = ((dr) i).s().getParameters();
            parameters.getClass();
            ArrayList arrayList = new ArrayList(ws.T(parameters));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                k63 s = ((h73) it.next()).s();
                s.getClass();
                arrayList.add(s);
            }
            List upperBounds = h73Var.getUpperBounds();
            upperBounds.getClass();
            vc1 e = t40.e(h73Var);
            ed1 h = new r73(new dx2(i2, arrayList)).h((ed1) us.i0(upperBounds), ib3Var);
            return h == null ? e.o() : h;
        }
        if (!(i instanceof ms0)) {
            ya.i("Unsupported descriptor type to build star projection type based on type parameters of it");
            return null;
        }
        List typeParameters = ((ms0) i).getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList2 = new ArrayList(ws.T(typeParameters));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            k63 s2 = ((h73) it2.next()).s();
            s2.getClass();
            arrayList2.add(s2);
        }
        List upperBounds2 = h73Var.getUpperBounds();
        upperBounds2.getClass();
        vc1 e2 = t40.e(h73Var);
        ed1 h2 = new r73(new dx2(i2, arrayList2)).h((ed1) us.i0(upperBounds2), ib3Var);
        return h2 == null ? e2.o() : h2;
    }

    public static void b(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = p21.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = ux1.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static boolean b0(br brVar, qj2 qj2Var, qj2 qj2Var2) {
        if (brVar.h(qj2Var) == brVar.h(qj2Var2) && brVar.p0(qj2Var) == brVar.p0(qj2Var2) && brVar.g0(qj2Var) == brVar.g0(qj2Var2) && brVar.D(brVar.V(qj2Var), brVar.V(qj2Var2))) {
            if (brVar.y(qj2Var, qj2Var2)) {
                return true;
            }
            int h = brVar.h(qj2Var);
            for (int i = 0; i < h; i++) {
                m73 k0 = brVar.k0(qj2Var, i);
                m73 k02 = brVar.k0(qj2Var2, i);
                if (brVar.M(k0) == brVar.M(k02)) {
                    if (!brVar.M(k0)) {
                        if (brVar.j0(k0) == brVar.j0(k02)) {
                            ea3 d2 = brVar.d(k0);
                            d2.getClass();
                            ea3 d3 = brVar.d(k02);
                            d3.getClass();
                            if (!c0(brVar, d2, d3)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x028a, code lost:
    
        if (r7.d == r6) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0112, code lost:
    
        if (r4.d == r12) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(defpackage.uv r40, defpackage.cg1 r41, java.util.ArrayList r42, int r43) {
        /*
            Method dump skipped, instructions count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f73.c(uv, cg1, java.util.ArrayList, int):void");
    }

    public static boolean c0(br brVar, id1 id1Var, id1 id1Var2) {
        if (id1Var == id1Var2) {
            return true;
        }
        ks2 a0 = brVar.a0(id1Var);
        ks2 a02 = brVar.a0(id1Var2);
        if (a0 != null && a02 != null) {
            return b0(brVar, a0, a02);
        }
        wl0 O = brVar.O(id1Var);
        wl0 O2 = brVar.O(id1Var2);
        return O != null && O2 != null && b0(brVar, brVar.K(O), brVar.K(O2)) && b0(brVar, brVar.w(O), brVar.w(O2));
    }

    public static Collection d(HashSet hashSet) {
        if (!(hashSet instanceof n81) || (hashSet instanceof p81)) {
            return hashSet;
        }
        e0("kotlin.collections.MutableCollection", hashSet);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List d0(i12 i12Var, vn0 vn0Var) {
        i12Var.getClass();
        List list = i12Var.o;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List<Integer> list2 = i12Var.p;
            list2.getClass();
            r0 = new ArrayList(ws.T(list2));
            for (Integer num : list2) {
                num.getClass();
                r0.add(vn0Var.a(num.intValue()));
            }
        }
        return r0;
    }

    public static Map e(Object obj) {
        if ((obj instanceof n81) && !(obj instanceof qj1)) {
            e0("kotlin.collections.MutableMap", obj);
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            a21.W(e, f73.class.getName());
            throw e;
        }
    }

    public static void e0(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException(st2.k(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        a21.W(classCastException, f73.class.getName());
        throw classCastException;
    }

    public static Set f(Object obj) {
        if ((obj instanceof n81) && !(obj instanceof y81)) {
            e0("kotlin.collections.MutableSet", obj);
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            a21.W(e, f73.class.getName());
            throw e;
        }
    }

    public static final void f0(Object obj) {
        if (obj instanceof cj2) {
            throw ((cj2) obj).h;
        }
    }

    public static void g(boolean z) {
        if (!z) {
            throw new AssertionError();
        }
    }

    public static final lq g0(String str) {
        boolean D0 = gy2.D0(str, ".", false);
        if (D0) {
            str = str.substring(1);
        }
        int O0 = yx2.O0(str, '/', 0, 6);
        String replace = (O0 == -1 ? "" : str.substring(0, O0)).replace('/', '.');
        replace.getClass();
        return new lq(new xo0(replace), new xo0(yx2.b1(str, '/')), D0);
    }

    public static void h(boolean z, String str) {
        if (!z) {
            throw new AssertionError(str);
        }
    }

    public static final q22 h0(y22 y22Var, vn0 vn0Var) {
        y22Var.getClass();
        vn0Var.getClass();
        int i = y22Var.j;
        if ((i & 4) == 4) {
            q22 q22Var = y22Var.m;
            q22Var.getClass();
            return q22Var;
        }
        if ((i & 8) == 8) {
            return vn0Var.a(y22Var.n);
        }
        w82.r("No type in ProtoBuf.ValueParameter");
        return null;
    }

    public static void i(Object obj) {
        if (obj == null) {
            throw new AssertionError();
        }
    }

    public static final q22 i0(s22 s22Var, vn0 vn0Var) {
        int i = s22Var.j;
        if ((i & 4) == 4) {
            q22 q22Var = s22Var.n;
            q22Var.getClass();
            return q22Var;
        }
        if ((i & 8) == 8) {
            return vn0Var.a(s22Var.o);
        }
        w82.r("No underlyingType in ProtoBuf.TypeAlias");
        return null;
    }

    public static void j(String str, Object obj) {
        if (obj == null) {
            throw new AssertionError(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List j0(v22 v22Var, vn0 vn0Var) {
        v22Var.getClass();
        List list = v22Var.o;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List<Integer> list2 = v22Var.p;
            list2.getClass();
            r0 = new ArrayList(ws.T(list2));
            for (Integer num : list2) {
                num.getClass();
                r0.add(vn0Var.a(num.intValue()));
            }
        }
        return r0;
    }

    public static void k(Object obj) {
        if (obj == null || K(2, obj)) {
            return;
        }
        e0("kotlin.jvm.functions.Function2", obj);
        throw null;
    }

    public static Color k0(float f, float f2, float f3, float f4) {
        Color valueOf;
        if (Build.VERSION.SDK_INT >= 26) {
            valueOf = Color.valueOf(f, f2, f3, f4);
            valueOf.getClass();
            return valueOf;
        }
        float k = a21.k(f);
        float k2 = a21.k(f2);
        float k3 = a21.k(f3);
        Color.argb((int) ((a21.k(f4) * 255.0f) + 0.5f), (int) ((k * 255.0f) + 0.5f), (int) ((k2 * 255.0f) + 0.5f), (int) ((255.0f * k3) + 0.5f));
        return new dt(k, k2, k3);
    }

    public static final Object l(Object obj, boolean z) {
        k61 k61Var;
        obj.getClass();
        if (z) {
            obj = (g71) obj;
            if ((obj instanceof f71) && (k61Var = ((f71) obj).i) != null) {
                xo0 xo0Var = k61Var.k;
                if (xo0Var == null) {
                    k61.a(15);
                    throw null;
                }
                String d2 = v51.b(xo0Var).d();
                d2.getClass();
                return new e71(d2);
            }
        }
        return obj;
    }

    public static Color l0(int i) {
        Color valueOf;
        if (Build.VERSION.SDK_INT >= 26) {
            valueOf = Color.valueOf(i);
            valueOf.getClass();
            return valueOf;
        }
        float red = Color.red(i) / 255.0f;
        float green = Color.green(i) / 255.0f;
        float blue = Color.blue(i) / 255.0f;
        Color.alpha(i);
        return new dt(red, green, blue);
    }

    public static void m(long j, ik ikVar, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            ya.i("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((nl) arrayList4.get(i8)).c() < i7) {
                ya.i("Failed requirement.");
                return;
            }
        }
        nl nlVar = (nl) arrayList.get(i2);
        nl nlVar2 = (nl) arrayList4.get(i3 - 1);
        if (i7 == nlVar.c()) {
            int intValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            nl nlVar3 = (nl) arrayList4.get(i9);
            i4 = i9;
            i5 = intValue;
            nlVar = nlVar3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (nlVar.f(i7) == nlVar2.f(i7)) {
            int min = Math.min(nlVar.c(), nlVar2.c());
            int i10 = 0;
            for (int i11 = i7; i11 < min && nlVar.f(i11) == nlVar2.f(i11); i11++) {
                i10++;
            }
            long j3 = (ikVar.i / 4) + j + 2 + i10 + 1;
            ikVar.R(-i10);
            ikVar.R(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                ikVar.R(nlVar.f(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((nl) arrayList4.get(i4)).c()) {
                    ikVar.R(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    w82.r("Check failed.");
                    return;
                }
            }
            ik ikVar2 = new ik();
            ikVar.R(((int) ((ikVar2.i / 4) + j3)) * (-1));
            m(j3, ikVar2, i12, arrayList4, i4, i3, arrayList5);
            ikVar.s(ikVar2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((nl) arrayList4.get(i14 - 1)).f(i7) != ((nl) arrayList4.get(i14)).f(i7)) {
                i13++;
            }
        }
        long j4 = (ikVar.i / 4) + j + 2 + (i13 * 2);
        ikVar.R(i13);
        ikVar.R(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int f = ((nl) arrayList4.get(i15)).f(i7);
            if (i15 == i4 || f != ((nl) arrayList4.get(i15 - 1)).f(i7)) {
                ikVar.R(f & 255);
            }
        }
        ik ikVar3 = new ik();
        int i16 = i4;
        while (i16 < i3) {
            byte f2 = ((nl) arrayList4.get(i16)).f(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (f2 != ((nl) arrayList4.get(i18)).f(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((nl) arrayList4.get(i16)).c()) {
                ikVar.R(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
            } else {
                ikVar.R(((int) ((ikVar3.i / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
                m(j2, ikVar3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        ikVar.s(ikVar3);
    }

    public static final void m0(cp1 cp1Var) {
        ul0.d.getClass();
        nd0 nd0Var = vf3.j;
        ArrayList arrayList = new ArrayList(ws.T(nd0Var));
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            arrayList.add(((vf3) e0Var.next()).h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List n(i12 i12Var, vn0 vn0Var) {
        i12Var.getClass();
        List list = i12Var.t;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List<Integer> list2 = i12Var.u;
            list2.getClass();
            r0 = new ArrayList(ws.T(list2));
            for (Integer num : list2) {
                num.getClass();
                r0.add(vn0Var.a(num.intValue()));
            }
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List o(y12 y12Var, vn0 vn0Var) {
        y12Var.getClass();
        List list = y12Var.s;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List<Integer> list2 = y12Var.t;
            list2.getClass();
            r0 = new ArrayList(ws.T(list2));
            for (Integer num : list2) {
                num.getClass();
                r0.add(vn0Var.a(num.intValue()));
            }
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List p(g22 g22Var, vn0 vn0Var) {
        g22Var.getClass();
        List list = g22Var.s;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List<Integer> list2 = g22Var.t;
            list2.getClass();
            r0 = new ArrayList(ws.T(list2));
            for (Integer num : list2) {
                num.getClass();
                r0.add(vn0Var.a(num.intValue()));
            }
        }
        return r0;
    }

    public static final cj2 q(Throwable th) {
        th.getClass();
        return new cj2(th);
    }

    public static final dx2 r(rn1 rn1Var, rn1 rn1Var2) {
        rn1Var.getClass();
        rn1Var2.getClass();
        rn1Var.g0().size();
        rn1Var2.g0().size();
        List g0 = rn1Var.g0();
        g0.getClass();
        ArrayList arrayList = new ArrayList(ws.T(g0));
        Iterator it = g0.iterator();
        while (it.hasNext()) {
            arrayList.add(((h73) it.next()).s());
        }
        List g02 = rn1Var2.g0();
        g02.getClass();
        ArrayList arrayList2 = new ArrayList(ws.T(g02));
        Iterator it2 = g02.iterator();
        while (it2.hasNext()) {
            ks2 J = ((h73) it2.next()).J();
            J.getClass();
            arrayList2.add(new cx2(J));
        }
        return new dx2(1, tj1.s0(us.M0(arrayList, arrayList2)));
    }

    public static final String s(k63 k63Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("type: " + k63Var);
        sb.append('\n');
        sb.append("hashCode: " + k63Var.hashCode());
        sb.append('\n');
        sb.append("javaClass: " + k63Var.getClass().getCanonicalName());
        sb.append('\n');
        for (k00 c2 = k63Var.c(); c2 != null; c2 = c2.i()) {
            sb.append("fqName: ".concat(m40.c.w(c2)));
            sb.append('\n');
            sb.append("javaClass: " + c2.getClass().getCanonicalName());
            sb.append('\n');
        }
        return sb.toString();
    }

    public static Object t(List list, oz ozVar, tx2 tx2Var) {
        tw2 tw2Var = new tw2(21);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u(it.next(), ozVar, tw2Var, tx2Var);
        }
        return tx2Var.T();
    }

    public static void u(Object obj, oz ozVar, tw2 tw2Var, tx2 tx2Var) {
        if (obj != null) {
            if (((HashSet) tw2Var.i).add(obj) && tx2Var.l(obj)) {
                Iterator it = ozVar.p(obj).iterator();
                while (it.hasNext()) {
                    u(it.next(), ozVar, tw2Var, tx2Var);
                }
                tx2Var.j(obj);
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        switch (22) {
            case 1:
            case BinaryTag.DOUBLE /* 5 */:
            case 8:
            case 11:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case BinaryTag.LIST /* 6 */:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case BinaryTag.MAP /* 7 */:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (22) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void v(vx vxVar) {
        u41 u41Var = (u41) vxVar.get(is1.q);
        if (u41Var != null && !u41Var.b()) {
            throw u41Var.n();
        }
    }

    public static String w(int i) {
        if (i == 1) {
            return "topError";
        }
        if (i == 2) {
            return "topLoad";
        }
        if (i == 3) {
            return "topLoadEnd";
        }
        if (i == 4) {
            return "topLoadStart";
        }
        if (i == 5) {
            return "topProgress";
        }
        throw new IllegalStateException(("Invalid image event: " + i).toString());
    }

    public static final q22 x(s22 s22Var, vn0 vn0Var) {
        int i = s22Var.j;
        if ((i & 16) == 16) {
            q22 q22Var = s22Var.p;
            q22Var.getClass();
            return q22Var;
        }
        if ((i & 32) == 32) {
            return vn0Var.a(s22Var.q);
        }
        w82.r("No expandedType in ProtoBuf.TypeAlias");
        return null;
    }

    public static final wg2 y(fg2 fg2Var, lq lqVar, kn1 kn1Var) {
        lqVar.getClass();
        kn1Var.getClass();
        String A0 = gy2.A0(lqVar.b.a.a, '.', '$');
        xo0 xo0Var = lqVar.a;
        if (!xo0Var.a.c()) {
            A0 = xo0Var + '.' + A0;
        }
        oc0 a2 = fg2Var.a(A0);
        if (a2 != null) {
            return (wg2) a2.i;
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static p33 z(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return p33.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return p33.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return p33.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return p33.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return p33.SSL_3_0;
        }
        ya.i("Unexpected TLS version: ".concat(str));
        return null;
    }

    public abstract void E(int i);

    public abstract boolean J();

    public void T(boolean z) {
    }

    public abstract void U(boolean z);

    public abstract void X();

    public abstract void Y(int i);
}
