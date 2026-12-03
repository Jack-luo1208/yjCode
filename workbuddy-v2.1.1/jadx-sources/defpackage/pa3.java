package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.facebook.react.bridge.SoftAssertions;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pa3 {
    public static final ig a = new ig();
    public static final boolean[] b = new boolean[3];
    public static final int[] c = {R.attr.colorPrimary};
    public static final int[] d = {R.attr.colorPrimaryVariant};
    public static int e;

    public static final p71 A(Annotation annotation) {
        annotation.getClass();
        Class<? extends Annotation> annotationType = annotation.annotationType();
        annotationType.getClass();
        return ah2.a.b(annotationType);
    }

    public static final String B(hp1 hp1Var, int i) {
        hp1Var.getClass();
        String l0 = hp1Var.l0(i);
        return hp1Var.b(i) ? ".".concat(l0) : l0;
    }

    public static final Class B0(k00 k00Var) {
        if (!(k00Var instanceof rn1) || !d01.b(k00Var)) {
            return null;
        }
        rn1 rn1Var = (rn1) k00Var;
        Class j = ma3.j(rn1Var);
        if (j != null) {
            return j;
        }
        StringBuilder sb = new StringBuilder("Class object for the class ");
        sb.append(rn1Var.getName());
        lq f = t40.f((cr) k00Var);
        sb.append(" cannot be found (classId=");
        sb.append(f);
        sb.append(')');
        throw new iy(sb.toString());
    }

    public static final Class C0(ed1 ed1Var) {
        ks2 g;
        Class B0 = B0(ed1Var.h0().c());
        if (B0 == null) {
            return null;
        }
        if (u73.e(ed1Var) && ((g = d01.g(ed1Var)) == null || u73.e(g) || vc1.F(g))) {
            return null;
        }
        return B0;
    }

    public static final ed1 D(om omVar) {
        pd1 z = omVar.z();
        pd1 r = omVar.r();
        if (z != null) {
            return z.getType();
        }
        if (r != null) {
            if (omVar instanceof wv) {
                return r.getType();
            }
            k00 i = omVar.i();
            rn1 rn1Var = i instanceof rn1 ? (rn1) i : null;
            if (rn1Var != null) {
                return rn1Var.J();
            }
        }
        return null;
    }

    public static final boolean D0(pm2 pm2Var) {
        pm2Var.getClass();
        return pm2Var.getStackPresentation() == nm2.k;
    }

    public static final Method E(Class cls, om omVar) {
        omVar.getClass();
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            declaredMethod.getClass();
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            w82.p("No unbox method found in inline class: ", cls, " (calling ", omVar);
            return null;
        }
    }

    public static void E0(int i, jv jvVar, tv tvVar) {
        ev evVar;
        ev evVar2;
        float f;
        ev evVar3;
        ev evVar4;
        ev evVar5;
        if (tvVar.m) {
            return;
        }
        if (!(tvVar instanceof uv) && tvVar.w() && a(tvVar)) {
            uv.Q(tvVar, jvVar, new ig());
        }
        ev i2 = tvVar.i(3);
        ev i3 = tvVar.i(5);
        int d2 = i2.d();
        int d3 = i3.d();
        HashSet hashSet = i2.a;
        if (hashSet != null && i2.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ev evVar6 = (ev) it.next();
                tv tvVar2 = evVar6.d;
                int i4 = i + 1;
                boolean a2 = a(tvVar2);
                ev evVar7 = tvVar2.I;
                ev evVar8 = tvVar2.K;
                if (tvVar2.w() && a2) {
                    f = 0.0f;
                    uv.Q(tvVar2, jvVar, new ig());
                } else {
                    f = 0.0f;
                }
                int i5 = tvVar2.o0[1];
                if (i5 != 3 || a2) {
                    if (!tvVar2.w()) {
                        if (evVar6 == evVar7 && evVar8.f == null) {
                            int e2 = evVar7.e() + d2;
                            tvVar2.F(e2, tvVar2.k() + e2);
                            E0(i4, jvVar, tvVar2);
                        } else if (evVar6 == evVar8 && evVar8.f == null) {
                            int e3 = d2 - evVar8.e();
                            tvVar2.F(e3 - tvVar2.k(), e3);
                            E0(i4, jvVar, tvVar2);
                        } else if (evVar6 == evVar7 && (evVar3 = evVar8.f) != null && evVar3.c) {
                            y0(i4, jvVar, tvVar2);
                        }
                    }
                } else if (i5 == 3 && tvVar2.x >= 0 && tvVar2.w >= 0 && (tvVar2.f0 == 8 || (tvVar2.r == 0 && tvVar2.V == f))) {
                    if (!tvVar2.v() && !tvVar2.E && ((evVar6 == evVar7 && (evVar5 = evVar8.f) != null && evVar5.c) || (evVar6 == evVar8 && (evVar4 = evVar7.f) != null && evVar4.c))) {
                        if (!tvVar2.v()) {
                            z0(i4, tvVar, jvVar, tvVar2);
                        }
                    }
                }
            }
        }
        if (tvVar instanceof ju0) {
            return;
        }
        HashSet hashSet2 = i3.a;
        if (hashSet2 != null && i3.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                ev evVar9 = (ev) it2.next();
                tv tvVar3 = evVar9.d;
                int i6 = i + 1;
                boolean a3 = a(tvVar3);
                ev evVar10 = tvVar3.I;
                ev evVar11 = tvVar3.K;
                if (tvVar3.w() && a3) {
                    uv.Q(tvVar3, jvVar, new ig());
                }
                boolean z = (evVar9 == evVar10 && (evVar2 = evVar11.f) != null && evVar2.c) || (evVar9 == evVar11 && (evVar = evVar10.f) != null && evVar.c);
                int i7 = tvVar3.o0[1];
                if (i7 != 3 || a3) {
                    if (!tvVar3.w()) {
                        if (evVar9 == evVar10 && evVar11.f == null) {
                            int e4 = evVar10.e() + d3;
                            tvVar3.F(e4, tvVar3.k() + e4);
                            E0(i6, jvVar, tvVar3);
                        } else if (evVar9 == evVar11 && evVar10.f == null) {
                            int e5 = d3 - evVar11.e();
                            tvVar3.F(e5 - tvVar3.k(), e5);
                            E0(i6, jvVar, tvVar3);
                        } else if (z && !tvVar3.v()) {
                            y0(i6, jvVar, tvVar3);
                        }
                    }
                } else if (i7 == 3 && tvVar3.x >= 0 && tvVar3.w >= 0 && (tvVar3.f0 == 8 || (tvVar3.r == 0 && tvVar3.V == 0.0f))) {
                    if (!tvVar3.v() && !tvVar3.E && z && !tvVar3.v()) {
                        z0(i6, tvVar, jvVar, tvVar3);
                    }
                }
            }
        }
        ev i8 = tvVar.i(6);
        if (i8.a != null && i8.c) {
            int d4 = i8.d();
            Iterator it3 = i8.a.iterator();
            while (it3.hasNext()) {
                ev evVar12 = (ev) it3.next();
                tv tvVar4 = evVar12.d;
                int i9 = i + 1;
                boolean a4 = a(tvVar4);
                ev evVar13 = tvVar4.L;
                if (tvVar4.w() && a4) {
                    uv.Q(tvVar4, jvVar, new ig());
                }
                if (tvVar4.o0[1] != 3 || a4) {
                    if (!tvVar4.w() && evVar12 == evVar13) {
                        int e6 = evVar12.e() + d4;
                        if (tvVar4.D) {
                            int i10 = e6 - tvVar4.Z;
                            int i11 = tvVar4.U + i10;
                            tvVar4.Y = i10;
                            tvVar4.I.l(i10);
                            tvVar4.K.l(i11);
                            evVar13.l(e6);
                            tvVar4.k = true;
                        }
                        E0(i9, jvVar, tvVar4);
                    }
                }
            }
        }
        tvVar.m = true;
    }

    public static final Class F(p71 p71Var) {
        p71Var.getClass();
        Class a2 = ((wp) p71Var).a();
        a2.getClass();
        return a2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class G(p71 p71Var) {
        p71Var.getClass();
        Class a2 = ((wp) p71Var).a();
        if (!a2.isPrimitive()) {
            return a2;
        }
        String name = a2.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return a2;
    }

    public static final Class H(p71 p71Var) {
        p71Var.getClass();
        Class a2 = ((wp) p71Var).a();
        if (a2.isPrimitive()) {
            return a2;
        }
        String name = a2.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final p71 I(Class cls) {
        cls.getClass();
        return ah2.a.b(cls);
    }

    public static final ArrayList J(ks2 ks2Var) {
        ArrayList K = K(m83.d(ks2Var));
        if (K == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ws.T(K));
        Iterator it = K.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        cr c2 = ks2Var.h0().c();
        c2.getClass();
        Class j = ma3.j((rn1) c2);
        j.getClass();
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(j.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final ArrayList K(ks2 ks2Var) {
        ?? w;
        if (!d01.f(ks2Var)) {
            return null;
        }
        cr c2 = ks2Var.h0().c();
        c2.getClass();
        int i = t40.a;
        va3 p0 = ((rn1) c2).p0();
        qo1 qo1Var = p0 instanceof qo1 ? (qo1) p0 : null;
        qo1Var.getClass();
        ArrayList arrayList = qo1Var.a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            gp1 gp1Var = (gp1) pair.h;
            ArrayList K = K((ks2) pair.i);
            if (K != null) {
                w = new ArrayList(ws.T(K));
                Iterator it2 = K.iterator();
                while (it2.hasNext()) {
                    w.add(gp1Var.c() + '-' + ((String) it2.next()));
                }
            } else {
                w = zk2.w(gp1Var.c());
            }
            at.W(arrayList2, w);
        }
        return arrayList2;
    }

    public static final Object N(xs1 xs1Var, v91 v91Var) {
        xs1Var.getClass();
        v91Var.getClass();
        return xs1Var.invoke();
    }

    public static long O(tb0 tb0Var, ByteBuffer byteBuffer, long j) {
        g0(tb0Var, byteBuffer, 4, j);
        return byteBuffer.getInt() & 4294967295L;
    }

    public static void P(int i, jv jvVar, tv tvVar, boolean z) {
        ev evVar;
        ev evVar2;
        char c2;
        ev evVar3;
        ev evVar4;
        ev evVar5;
        if (tvVar.l) {
            return;
        }
        if (!(tvVar instanceof uv) && tvVar.w() && a(tvVar)) {
            uv.Q(tvVar, jvVar, new ig());
        }
        ev i2 = tvVar.i(2);
        ev i3 = tvVar.i(4);
        int d2 = i2.d();
        int d3 = i3.d();
        HashSet hashSet = i2.a;
        if (hashSet != null && i2.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ev evVar6 = (ev) it.next();
                tv tvVar2 = evVar6.d;
                int i4 = i + 1;
                boolean a2 = a(tvVar2);
                ev evVar7 = tvVar2.H;
                ev evVar8 = tvVar2.J;
                if (tvVar2.w() && a2) {
                    c2 = 0;
                    uv.Q(tvVar2, jvVar, new ig());
                } else {
                    c2 = 0;
                }
                int i5 = tvVar2.o0[c2];
                if (i5 != 3 || a2) {
                    if (!tvVar2.w()) {
                        if (evVar6 == evVar7 && evVar8.f == null) {
                            int e2 = evVar7.e() + d2;
                            tvVar2.E(e2, tvVar2.n() + e2);
                            P(i4, jvVar, tvVar2, z);
                        } else if (evVar6 == evVar8 && evVar7.f == null) {
                            int e3 = d2 - evVar8.e();
                            tvVar2.E(e3 - tvVar2.n(), e3);
                            P(i4, jvVar, tvVar2, z);
                        } else if (evVar6 == evVar7 && (evVar3 = evVar8.f) != null && evVar3.c && !tvVar2.u()) {
                            w0(i4, jvVar, tvVar2, z);
                        }
                    }
                } else if (i5 == 3 && tvVar2.u >= 0 && tvVar2.t >= 0 && (tvVar2.f0 == 8 || (tvVar2.q == 0 && tvVar2.V == 0.0f))) {
                    if (!tvVar2.u() && !tvVar2.E && ((evVar6 == evVar7 && (evVar5 = evVar8.f) != null && evVar5.c) || (evVar6 == evVar8 && (evVar4 = evVar7.f) != null && evVar4.c))) {
                        if (!tvVar2.u()) {
                            x0(i4, tvVar, jvVar, tvVar2, z);
                        }
                    }
                }
            }
        }
        if (tvVar instanceof ju0) {
            return;
        }
        HashSet hashSet2 = i3.a;
        if (hashSet2 != null && i3.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                ev evVar9 = (ev) it2.next();
                tv tvVar3 = evVar9.d;
                int i6 = i + 1;
                boolean a3 = a(tvVar3);
                ev evVar10 = tvVar3.H;
                ev evVar11 = tvVar3.J;
                if (tvVar3.w() && a3) {
                    uv.Q(tvVar3, jvVar, new ig());
                }
                boolean z2 = (evVar9 == evVar10 && (evVar2 = evVar11.f) != null && evVar2.c) || (evVar9 == evVar11 && (evVar = evVar10.f) != null && evVar.c);
                int i7 = tvVar3.o0[0];
                if (i7 != 3 || a3) {
                    if (!tvVar3.w()) {
                        if (evVar9 == evVar10 && evVar11.f == null) {
                            int e4 = evVar10.e() + d3;
                            tvVar3.E(e4, tvVar3.n() + e4);
                            P(i6, jvVar, tvVar3, z);
                        } else if (evVar9 == evVar11 && evVar10.f == null) {
                            int e5 = d3 - evVar11.e();
                            tvVar3.E(e5 - tvVar3.n(), e5);
                            P(i6, jvVar, tvVar3, z);
                        } else if (z2 && !tvVar3.u()) {
                            w0(i6, jvVar, tvVar3, z);
                        }
                    }
                } else if (i7 == 3 && tvVar3.u >= 0 && tvVar3.t >= 0 && (tvVar3.f0 == 8 || (tvVar3.q == 0 && tvVar3.V == 0.0f))) {
                    if (!tvVar3.u() && !tvVar3.E && z2 && !tvVar3.u()) {
                        x0(i6, tvVar, jvVar, tvVar3, z);
                    }
                }
            }
        }
        tvVar.l = true;
    }

    public static final boolean R(cw1 cw1Var, xo0 xo0Var) {
        cw1Var.getClass();
        xo0Var.getClass();
        return cw1Var.a(xo0Var);
    }

    public static final boolean S(ed1 ed1Var) {
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        if (m0 instanceof ee0) {
            return true;
        }
        return (m0 instanceof wl0) && (((wl0) m0).q0() instanceof ee0);
    }

    public static final boolean T(pm2 pm2Var) {
        pm2Var.getClass();
        return pm2Var.getStackPresentation() == nm2.k && pm2Var.getSheetDetents().a.size() == 1 && ((Number) us.i0(pm2Var.getSheetDetents().a)).doubleValue() == -1.0d;
    }

    public static boolean U(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [expo.modules.kotlin.jni.SingleType] */
    public static ExpectedType V(ExpectedType... expectedTypeArr) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (ExpectedType expectedType : expectedTypeArr) {
            SingleType[] singleTypeArr = expectedType.a;
            singleTypeArr.getClass();
            at.W(arrayList, singleTypeArr.length == 0 ? zc0.h : new oc(i, singleTypeArr));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            qy qyVar = ((SingleType) next).a;
            Object obj = linkedHashMap.get(qyVar);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(qyVar, obj);
            }
            ((List) obj).add(next);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) ((Map.Entry) it2.next()).getValue()).iterator();
            if (!it3.hasNext()) {
                w82.t("Empty collection can't be reduced.");
                return null;
            }
            Object next2 = it3.next();
            while (it3.hasNext()) {
                SingleType singleType = (SingleType) it3.next();
                next2 = (SingleType) next2;
                next2.getClass();
                singleType.getClass();
                qy qyVar2 = next2.a;
                qy qyVar3 = singleType.a;
                if (qyVar2 != qyVar3) {
                    ya.m("Cannot merge types with different CppType: ", qyVar2, " and ", qyVar3);
                    return null;
                }
                ExpectedType[] expectedTypeArr2 = next2.b;
                ExpectedType[] expectedTypeArr3 = singleType.b;
                if (expectedTypeArr2 != null && expectedTypeArr3 != null) {
                    if (expectedTypeArr2.length != expectedTypeArr3.length) {
                        ya.f(st2.e(expectedTypeArr2.length, expectedTypeArr3.length, "Cannot merge types with different number of parameters: ", " and "));
                        return null;
                    }
                    z01 d0 = a21.d0(0, expectedTypeArr2.length);
                    ArrayList arrayList3 = new ArrayList(ws.T(d0));
                    Iterator it4 = d0.iterator();
                    while (true) {
                        y01 y01Var = (y01) it4;
                        if (!y01Var.j) {
                            break;
                        }
                        int nextInt = y01Var.nextInt();
                        arrayList3.add(V(expectedTypeArr2[nextInt], expectedTypeArr3[nextInt]));
                    }
                    next2 = new SingleType(qyVar2, (ExpectedType[]) arrayList3.toArray(new ExpectedType[0]));
                }
            }
            arrayList2.add((SingleType) next2);
        }
        SingleType[] singleTypeArr2 = (SingleType[]) arrayList2.toArray(new SingleType[0]);
        return new ExpectedType((SingleType[]) Arrays.copyOf(singleTypeArr2, singleTypeArr2.length));
    }

    public static h42 W(n42 n42Var, uq1 uq1Var, l42 l42Var) {
        h42 h42Var = (h42) h42.g.b();
        if (h42Var == null) {
            h42Var = new h42();
        }
        h42Var.j(a21.D(n42Var), n42Var.getId());
        h42Var.e = l42Var;
        h42Var.f = new g42(jo0.b0(uq1Var.y), jo0.b0(uq1Var.z), jo0.b0(uq1Var.o()), jo0.b0(uq1Var.p()), uq1Var.D, uq1Var.I, uq1Var.k);
        return h42Var;
    }

    public static i43 X(int i, int i2, k43 k43Var, MotionEvent motionEvent, long j, float f, float f2, uz1 uz1Var) {
        uz1Var.getClass();
        SparseIntArray sparseIntArray = (SparseIntArray) uz1Var.i;
        i43 i43Var = (i43) i43.j.b();
        if (i43Var == null) {
            i43Var = new i43();
        }
        f73.i(motionEvent);
        long eventTime = motionEvent.getEventTime();
        i43Var.a = i;
        i43Var.b = i2;
        i43Var.c = eventTime;
        short s = 0;
        SoftAssertions.assertCondition(j != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            sparseIntArray.put((int) j, 0);
        } else if (action == 1) {
            sparseIntArray.delete((int) j);
        } else if (action == 2) {
            int i3 = sparseIntArray.get((int) j, -1);
            if (i3 == -1) {
                ka1.d("Tried to get non-existent cookie");
                return null;
            }
            s = (short) (i3 & WorkletsWebSocket.MAX_16_BIT_LENGTH);
        } else if (action == 3) {
            sparseIntArray.delete((int) j);
        } else if (action == 5 || action == 6) {
            int i4 = (int) j;
            int i5 = sparseIntArray.get(i4, -1);
            if (i5 == -1) {
                ka1.d("Tried to increment non-existent cookie");
                return null;
            }
            sparseIntArray.put(i4, i5 + 1);
        }
        i43Var.e = MotionEvent.obtain(motionEvent);
        i43Var.f = k43Var;
        i43Var.g = s;
        i43Var.h = f;
        i43Var.i = f2;
        return i43Var;
    }

    public static TypedArray Y(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        b(context, attributeSet, i, i2);
        e(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    public static rz Z(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        b(context, attributeSet, i, i2);
        e(context, attributeSet, iArr, i, i2, iArr2);
        return new rz(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static boolean a(tv tvVar) {
        int[] iArr = tvVar.o0;
        int i = iArr[0];
        int i2 = iArr[1];
        tv tvVar2 = tvVar.S;
        uv uvVar = tvVar2 != null ? (uv) tvVar2 : null;
        if (uvVar != null) {
            int i3 = uvVar.o0[0];
        }
        if (uvVar != null) {
            int i4 = uvVar.o0[1];
        }
        boolean z = i == 1 || tvVar.x() || i == 2 || (i == 3 && tvVar.q == 0 && tvVar.V == 0.0f && tvVar.q(0)) || (i == 3 && tvVar.q == 1 && tvVar.r(0, tvVar.n()));
        boolean z2 = i2 == 1 || tvVar.y() || i2 == 2 || (i2 == 3 && tvVar.r == 0 && tvVar.V == 0.0f && tvVar.q(1)) || (i == 3 && tvVar.r == 1 && tvVar.r(1, tvVar.k()));
        return (tvVar.V > 0.0f && (z || z2)) || (z && z2);
    }

    public static void b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.M, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                f(context, d, "Theme.MaterialComponents");
            }
        }
        f(context, c, "Theme.AppCompat");
    }

    public static void c(uv uvVar, cg1 cg1Var, tv tvVar) {
        tvVar.n = -1;
        ev evVar = tvVar.L;
        int[] iArr = tvVar.o0;
        ev evVar2 = tvVar.K;
        ev evVar3 = tvVar.I;
        ev evVar4 = tvVar.J;
        ev evVar5 = tvVar.H;
        tvVar.o = -1;
        int[] iArr2 = uvVar.o0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = evVar5.g;
            int n = uvVar.n() - evVar4.g;
            evVar5.i = cg1Var.k(evVar5);
            evVar4.i = cg1Var.k(evVar4);
            cg1Var.d(evVar5.i, i);
            cg1Var.d(evVar4.i, n);
            tvVar.n = 2;
            tvVar.X = i;
            int i2 = n - i;
            tvVar.T = i2;
            int i3 = tvVar.a0;
            if (i2 < i3) {
                tvVar.T = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = evVar3.g;
        int k = uvVar.k() - evVar2.g;
        evVar3.i = cg1Var.k(evVar3);
        evVar2.i = cg1Var.k(evVar2);
        cg1Var.d(evVar3.i, i4);
        cg1Var.d(evVar2.i, k);
        if (tvVar.Z > 0 || tvVar.f0 == 8) {
            tt2 k2 = cg1Var.k(evVar);
            evVar.i = k2;
            cg1Var.d(k2, tvVar.Z + i4);
        }
        tvVar.o = 2;
        tvVar.Y = i4;
        int i5 = k - i4;
        tvVar.U = i5;
        int i6 = tvVar.b0;
        if (i5 < i6) {
            tvVar.U = i6;
        }
    }

    public static void d(int i) {
        if (2 > i || i >= 37) {
            throw new IllegalArgumentException("radix " + i + " was not in valid range " + new z01(2, 36, 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.getResourceId(0, -1) != (-1)) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(android.content.Context r5, android.util.AttributeSet r6, int[] r7, int r8, int r9, int... r10) {
        /*
            int[] r0 = defpackage.a42.M
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r8, r9)
            r1 = 2
            r2 = 0
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 != 0) goto L12
            r0.recycle()
            return
        L12:
            int r1 = r10.length
            r3 = 1
            r4 = -1
            if (r1 != 0) goto L1f
            int r5 = r0.getResourceId(r2, r4)
            if (r5 == r4) goto L3a
        L1d:
            r2 = r3
            goto L3a
        L1f:
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r7, r8, r9)
            int r6 = r10.length
            r7 = r2
        L25:
            if (r7 >= r6) goto L36
            r8 = r10[r7]
            int r8 = r5.getResourceId(r8, r4)
            if (r8 != r4) goto L33
            r5.recycle()
            goto L3a
        L33:
            int r7 = r7 + 1
            goto L25
        L36:
            r5.recycle()
            goto L1d
        L3a:
            r0.recycle()
            if (r2 == 0) goto L40
            return
        L40:
            java.lang.String r5 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant)."
            defpackage.ya.i(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.e(android.content.Context, android.util.AttributeSet, int[], int, int, int[]):void");
    }

    public static void f(Context context, int[] iArr, String str) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!obtainStyledAttributes.hasValue(i)) {
                obtainStyledAttributes.recycle();
                ya.i(jv1.g("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        obtainStyledAttributes.recycle();
    }

    public static int f0(InputStream inputStream, byte[] bArr, int i) {
        inputStream.getClass();
        int i2 = 0;
        if (i < 0) {
            ya.q("len is negative");
            return 0;
        }
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        return i2;
    }

    public static final void g(AutoCloseable autoCloseable, Throwable th) {
        boolean isTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    st2.u(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    f73.b(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    w82.a();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g0(tb0 tb0Var, ByteBuffer byteBuffer, int i, long j) {
        int w;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (w = tb0Var.w(byteBuffer, j)) != -1) {
            j += w;
        }
        if (byteBuffer.remaining() > 0) {
            throw new mn1("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    public static final db1 h0(f12 f12Var, hp1 hp1Var) {
        f12Var.getClass();
        hp1Var.getClass();
        String B = B(hp1Var, f12Var.j);
        List<d12> list = f12Var.k;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (d12 d12Var : list) {
            c12 c12Var = d12Var.k;
            c12Var.getClass();
            xb1 i0 = i0(c12Var, hp1Var);
            Pair pair = i0 != null ? new Pair(hp1Var.getString(d12Var.j), i0) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new db1(B, tj1.s0(arrayList));
    }

    public static final Object i(Object obj, om omVar) {
        ed1 D;
        Class C0;
        return (((omVar instanceof r02) && d01.d((fb3) omVar)) || (D = D(omVar)) == null || (C0 = C0(D)) == null) ? obj : E(C0, omVar).invoke(obj, null);
    }

    public static final xb1 i0(c12 c12Var, hp1 hp1Var) {
        c12Var.getClass();
        hp1Var.getClass();
        boolean booleanValue = ul0.P.c(c12Var.t).booleanValue();
        b12 b12Var = c12Var.j;
        if (booleanValue) {
            int i = b12Var != null ? jd2.a[b12Var.ordinal()] : -1;
            if (i == 1) {
                return new tb1((byte) c12Var.k);
            }
            if (i == 2) {
                return new wb1((short) c12Var.k);
            }
            if (i == 3) {
                return new ub1((int) c12Var.k);
            }
            if (i == 4) {
                return new vb1(c12Var.k);
            }
            wc3.b("Cannot read value of unsigned type: ", c12Var.j);
            return null;
        }
        switch (b12Var != null ? jd2.a[b12Var.ordinal()] : -1) {
            case -1:
                return null;
            case 0:
            default:
                ka1.a();
                return null;
            case 1:
                return new ib1((byte) c12Var.k);
            case 2:
                return new rb1((short) c12Var.k);
            case 3:
                return new nb1((int) c12Var.k);
            case 4:
                return new qb1(c12Var.k);
            case BinaryTag.DOUBLE /* 5 */:
                return new jb1((char) c12Var.k);
            case BinaryTag.LIST /* 6 */:
                return new mb1(c12Var.l);
            case BinaryTag.MAP /* 7 */:
                return new kb1(c12Var.m);
            case 8:
                return new hb1(c12Var.k != 0);
            case 9:
                return new sb1(hp1Var.getString(c12Var.n));
            case 10:
                String B = B(hp1Var, c12Var.o);
                int i2 = c12Var.s;
                return i2 == 0 ? new ob1(B) : new fb1(B, i2);
            case 11:
                return new lb1(B(hp1Var, c12Var.o), hp1Var.getString(c12Var.p));
            case 12:
                f12 f12Var = c12Var.q;
                f12Var.getClass();
                return new eb1(h0(f12Var, hp1Var));
            case 13:
                List<c12> list = c12Var.r;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (c12 c12Var2 : list) {
                    c12Var2.getClass();
                    xb1 i0 = i0(c12Var2, hp1Var);
                    if (i0 != null) {
                        arrayList.add(i0);
                    }
                }
                return new gb1(arrayList);
        }
    }

    public static TypedValue j0(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static final void k(cw1 cw1Var, xo0 xo0Var, ArrayList arrayList) {
        cw1Var.getClass();
        xo0Var.getClass();
        cw1Var.b(xo0Var, arrayList);
    }

    public static boolean k0(Context context, int i, boolean z) {
        TypedValue j0 = j0(context, i);
        return (j0 == null || j0.type != 18) ? z : j0.data != 0;
    }

    public static final w73 l(ib3 ib3Var) {
        int ordinal = ib3Var.ordinal();
        if (ordinal == 0) {
            return w73.INV;
        }
        if (ordinal == 1) {
            return w73.IN;
        }
        if (ordinal == 2) {
            return w73.OUT;
        }
        ka1.a();
        return null;
    }

    public static final int l0(pm2 pm2Var, int i, float f) {
        SheetDelegate sheetDelegate;
        Integer h;
        int intValue;
        pm2Var.getClass();
        dp0 fragment = pm2Var.getFragment();
        return (fragment == null || (sheetDelegate = ((ScreenStackFragment) fragment).w0) == null || (h = sheetDelegate.h()) == null || i <= (intValue = (int) (((float) h.intValue()) + f))) ? i : intValue;
    }

    public static Object m(n93 n93Var, n93 n93Var2, pt ptVar, x50 x50Var, int i) {
        Function2 function2 = ptVar;
        if ((i & 4) != 0) {
            function2 = na3.h;
        }
        mj0 mj0Var = new mj0(n93Var, n93Var2, function2, null);
        im2 im2Var = new im2(x50Var, x50Var.getContext());
        Object N = wu1.N(im2Var, im2Var, mj0Var);
        return N == fy.h ? N : Unit.INSTANCE;
    }

    public static int m0(Context context, int i) {
        context.getClass();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue.data;
        }
        Log.w("ColorUtils", "[RNScreens] Failed to resolve color attribute. Falling back to 0.");
        return 0;
    }

    public static final void n(n93 n93Var, n93 n93Var2) {
        n93Var.getClass();
        n93Var2.getClass();
        if (!n93Var.isDirectory()) {
            ya.i("Source must be directory");
            return;
        }
        if (!n93Var2.isDirectory()) {
            ya.i("Dest must be directory");
            return;
        }
        for (n93 n93Var3 : n93Var.b()) {
            String fileName = n93Var3.getFileName();
            if (fileName == null) {
                throw new bs("Child has no file name", (Throwable) null);
            }
            if (n93Var3.isDirectory()) {
                n93 k = n93Var2.k(fileName);
                if (k == null) {
                    throw new bs("Failed to create directory: ".concat(fileName), (Throwable) null);
                }
                n(n93Var3, k);
            } else {
                String type = n93Var3.getType();
                if (type == null) {
                    type = "*/*";
                }
                n93 g = n93Var2.g(type, fileName);
                if (g == null) {
                    throw new bs("Failed to create file: ".concat(fileName), (Throwable) null);
                }
                p(n93Var3, g);
            }
        }
    }

    public static TypedValue n0(Context context, int i, String str) {
        TypedValue j0 = j0(context, i);
        if (j0 != null) {
            return j0;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static final void o(n93 n93Var, n93 n93Var2) {
        n93Var.getClass();
        n93Var2.getClass();
        if (!n93Var.isFile()) {
            ya.i("Source must be a file");
            return;
        }
        InputStream e2 = n93Var.e();
        try {
            OutputStream a2 = n93Var2.a(false);
            try {
                ij.g(e2, a2, WorkletsWebSocket.MAX_HANDSHAKE_BYTES);
                a2.close();
                e2.close();
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(defpackage.n93 r16, defpackage.n93 r17) {
        /*
            r16.getClass()
            r17.getClass()
            java.lang.String r0 = "r"
            r1 = r16
            android.os.ParcelFileDescriptor r2 = r1.h(r0)
            r0 = 0
            if (r2 != 0) goto L15
        L11:
            r4 = r17
            goto L9e
        L15:
            long r3 = r2.getStatSize()     // Catch: java.lang.Throwable -> La4
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L23
            r2.close()
            goto L11
        L23:
            java.lang.String r3 = "w"
            r4 = r17
            android.os.ParcelFileDescriptor r3 = r4.h(r3)     // Catch: java.lang.Throwable -> La4
            if (r3 != 0) goto L32
            r2.close()
            goto L9e
        L32:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L72
            java.io.FileDescriptor r8 = r2.getFileDescriptor()     // Catch: java.lang.Throwable -> L72
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L72
            java.nio.channels.FileChannel r9 = r7.getChannel()     // Catch: java.lang.Throwable -> L72
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L74
            java.io.FileDescriptor r8 = r3.getFileDescriptor()     // Catch: java.lang.Throwable -> L74
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L74
            java.nio.channels.FileChannel r14 = r7.getChannel()     // Catch: java.lang.Throwable -> L74
            long r7 = r9.size()     // Catch: java.lang.Throwable -> L62
            r10 = r5
        L51:
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 >= 0) goto L65
            long r12 = r7 - r10
            long r12 = r9.transferTo(r10, r12, r14)     // Catch: java.lang.Throwable -> L62
            int r15 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r15 > 0) goto L60
            goto L66
        L60:
            long r10 = r10 + r12
            goto L51
        L62:
            r0 = move-exception
            r5 = r0
            goto L77
        L65:
            r0 = 1
        L66:
            r5 = 0
            defpackage.wu1.h(r14, r5)     // Catch: java.lang.Throwable -> L74
            r9.close()     // Catch: java.lang.Throwable -> L72
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L72
            goto L89
        L72:
            r0 = move-exception
            goto L83
        L74:
            r0 = move-exception
            r5 = r0
            goto L7d
        L77:
            throw r5     // Catch: java.lang.Throwable -> L78
        L78:
            r0 = move-exception
            defpackage.wu1.h(r14, r5)     // Catch: java.lang.Throwable -> L74
            throw r0     // Catch: java.lang.Throwable -> L74
        L7d:
            throw r5     // Catch: java.lang.Throwable -> L7e
        L7e:
            r0 = move-exception
            defpackage.wu1.h(r9, r5)     // Catch: java.lang.Throwable -> L72
            throw r0     // Catch: java.lang.Throwable -> L72
        L83:
            cj2 r5 = new cj2     // Catch: java.lang.Throwable -> La7
            r5.<init>(r0)     // Catch: java.lang.Throwable -> La7
            r0 = r5
        L89:
            java.lang.Throwable r5 = defpackage.dj2.a(r0)     // Catch: java.lang.Throwable -> La7
            if (r5 != 0) goto L90
            goto L92
        L90:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> La7
        L92:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> La7
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> La7
            r3.close()     // Catch: java.lang.Throwable -> La4
            r2.close()
        L9e:
            if (r0 != 0) goto La3
            o(r16, r17)
        La3:
            return
        La4:
            r0 = move-exception
            r1 = r0
            goto Laf
        La7:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> Laa
        Laa:
            r0 = move-exception
            defpackage.wu1.h(r3, r1)     // Catch: java.lang.Throwable -> La4
            throw r0     // Catch: java.lang.Throwable -> La4
        Laf:
            throw r1     // Catch: java.lang.Throwable -> Lb0
        Lb0:
            r0 = move-exception
            defpackage.wu1.h(r2, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.p(n93, n93):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.um0 q(android.content.Context r13) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 16
            if (r0 < r1) goto Le
            q10 r0 = new q10
            r0.<init>(r2)
            goto L13
        Le:
            is1 r0 = new is1
            r0.<init>(r2)
        L13:
            android.content.pm.PackageManager r1 = r13.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            defpackage.bq1.g(r2, r1)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2c:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L48
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L2c
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L2c
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L2c
            goto L49
        L48:
            r4 = r5
        L49:
            if (r4 != 0) goto L4d
        L4b:
            r6 = r5
            goto L7e
        L4d:
            java.lang.String r7 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.lang.String r8 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            android.content.pm.Signature[] r0 = r0.r(r1, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            int r2 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
        L5b:
            if (r3 >= r2) goto L69
            r4 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            byte[] r4 = r4.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            r1.add(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            int r3 = r3 + 1
            goto L5b
        L69:
            java.util.List r10 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            sm0 r6 = new sm0     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.lang.String r9 = "emojicompat-emoji-font"
            r11 = 0
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            goto L7e
        L77:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L4b
        L7e:
            if (r6 != 0) goto L81
            goto L8b
        L81:
            um0 r5 = new um0
            tm0 r0 = new tm0
            r0.<init>(r13, r6)
            r5.<init>(r0)
        L8b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.q(android.content.Context):um0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        if ((r0 != null ? defpackage.d01.b(r0) : false) == true) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
    
        if ((r0 != null ? defpackage.d01.e(r0) : false) == true) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.um r(defpackage.om r3, defpackage.um r4, boolean r5) {
        /*
            r3.getClass()
            boolean r0 = defpackage.d01.a(r3)
            if (r0 != 0) goto Laa
            java.util.List r0 = r3.K()
            r0.getClass()
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto L18
            goto L40
        L18:
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r0.next()
            pd1 r1 = (defpackage.pd1) r1
            ed1 r1 = r1.getType()
            k63 r1 = r1.h0()
            cr r1 = r1.c()
            if (r1 == 0) goto L3b
            boolean r1 = defpackage.d01.e(r1)
            goto L3c
        L3b:
            r1 = r2
        L3c:
            if (r1 == 0) goto L1c
            goto Laa
        L40:
            java.util.List r0 = r3.f0()
            r0.getClass()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L4e
            goto L78
        L4e:
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r0.next()
            eb3 r1 = (defpackage.eb3) r1
            ed1 r1 = r1.getType()
            r1.getClass()
            k63 r1 = r1.h0()
            cr r1 = r1.c()
            if (r1 == 0) goto L74
            boolean r1 = defpackage.d01.e(r1)
            goto L75
        L74:
            r1 = r2
        L75:
            if (r1 == 0) goto L52
            goto Laa
        L78:
            ed1 r0 = r3.getReturnType()
            r1 = 1
            if (r0 == 0) goto L92
            k63 r0 = r0.h0()
            cr r0 = r0.c()
            if (r0 == 0) goto L8e
            boolean r0 = defpackage.d01.b(r0)
            goto L8f
        L8e:
            r0 = r2
        L8f:
            if (r0 != r1) goto L92
            goto Laa
        L92:
            ed1 r0 = D(r3)
            if (r0 == 0) goto La9
            k63 r0 = r0.h0()
            cr r0 = r0.c()
            if (r0 == 0) goto La6
            boolean r2 = defpackage.d01.e(r0)
        La6:
            if (r2 != r1) goto La9
            goto Laa
        La9:
            return r4
        Laa:
            ua3 r0 = new ua3
            r0.<init>(r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.r(om, um, boolean):um");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int s(defpackage.ak2 r18, defpackage.ki2 r19, defpackage.ed0 r20, int r21) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.s(ak2, ki2, ed0, int):int");
    }

    public static final boolean u(int i, int i2) {
        return (i & i2) == i2;
    }

    public static final boolean v(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static String[] w(tb0 tb0Var) {
        if (!(tb0Var instanceof ub0)) {
            return x(tb0Var);
        }
        ub0 ub0Var = (ub0) tb0Var;
        int i = 0;
        while (true) {
            try {
                return x(ub0Var);
            } catch (ClosedByInterruptException e2) {
                i++;
                if (i > 4) {
                    throw e2;
                }
                Thread.interrupted();
                Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e2);
                FileInputStream fileInputStream = new FileInputStream(ub0Var.h);
                ub0Var.i = fileInputStream;
                ub0Var.j = fileInputStream.getChannel();
            }
        }
    }

    public static void w0(int i, jv jvVar, tv tvVar, boolean z) {
        float f = tvVar.c0;
        ev evVar = tvVar.H;
        int d2 = evVar.f.d();
        ev evVar2 = tvVar.J;
        int d3 = evVar2.f.d();
        int e2 = evVar.e() + d2;
        int e3 = d3 - evVar2.e();
        if (d2 == d3) {
            f = 0.5f;
        } else {
            d2 = e2;
            d3 = e3;
        }
        int n = tvVar.n();
        int i2 = (d3 - d2) - n;
        if (d2 > d3) {
            i2 = (d2 - d3) - n;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + d2;
        int i4 = i3 + n;
        if (d2 > d3) {
            i4 = i3 - n;
        }
        tvVar.E(i3, i4);
        P(i + 1, jvVar, tvVar, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0242 A[LOOP:1: B:43:0x00f4->B:54:0x0242, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0140 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] x(defpackage.tb0 r37) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.x(tb0):java.lang.String[]");
    }

    public static void x0(int i, tv tvVar, jv jvVar, tv tvVar2, boolean z) {
        float f = tvVar2.c0;
        ev evVar = tvVar2.H;
        int e2 = evVar.e() + evVar.f.d();
        ev evVar2 = tvVar2.J;
        int d2 = evVar2.f.d() - evVar2.e();
        if (d2 >= e2) {
            int n = tvVar2.n();
            if (tvVar2.f0 != 8) {
                int i2 = tvVar2.q;
                if (i2 == 2) {
                    n = (int) (tvVar2.c0 * 0.5f * (tvVar instanceof uv ? tvVar.n() : tvVar.S.n()));
                } else if (i2 == 0) {
                    n = d2 - e2;
                }
                n = Math.max(tvVar2.t, n);
                int i3 = tvVar2.u;
                if (i3 > 0) {
                    n = Math.min(i3, n);
                }
            }
            int i4 = e2 + ((int) ((f * ((d2 - e2) - n)) + 0.5f));
            tvVar2.E(i4, n + i4);
            P(i + 1, jvVar, tvVar2, z);
        }
    }

    public static ExpectedType y(qy qyVar) {
        qyVar.getClass();
        return new ExpectedType(new SingleType(qy.w, new ExpectedType[]{new ExpectedType(qyVar)}));
    }

    public static void y0(int i, jv jvVar, tv tvVar) {
        float f = tvVar.d0;
        ev evVar = tvVar.I;
        int d2 = evVar.f.d();
        ev evVar2 = tvVar.K;
        int d3 = evVar2.f.d();
        int e2 = evVar.e() + d2;
        int e3 = d3 - evVar2.e();
        if (d2 == d3) {
            f = 0.5f;
        } else {
            d2 = e2;
            d3 = e3;
        }
        int k = tvVar.k();
        int i2 = (d3 - d2) - k;
        if (d2 > d3) {
            i2 = (d2 - d3) - k;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = d2 + i3;
        int i5 = i4 + k;
        if (d2 > d3) {
            i4 = d2 - i3;
            i5 = i4 - k;
        }
        tvVar.F(i4, i5);
        E0(i + 1, jvVar, tvVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ru0 z(javax.net.ssl.SSLSession r6) {
        /*
            zc0 r0 = defpackage.zc0.h
            java.lang.String r1 = r6.getCipherSuite()
            r2 = 0
            if (r1 == 0) goto L87
            int r3 = r1.hashCode()
            r4 = 1019404634(0x3cc2e15a, float:0.023789097)
            if (r3 == r4) goto L21
            r4 = 1208658923(0x480aabeb, float:141999.67)
            if (r3 == r4) goto L18
            goto L29
        L18:
            java.lang.String r3 = "SSL_NULL_WITH_NULL_NULL"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L7d
            goto L29
        L21:
            java.lang.String r3 = "TLS_NULL_WITH_NULL_NULL"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L7d
        L29:
            ms1 r3 = defpackage.pp.t
            pp r1 = r3.q(r1)
            java.lang.String r3 = r6.getProtocol()
            if (r3 == 0) goto L77
            java.lang.String r4 = "NONE"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L71
            p33 r2 = defpackage.f73.z(r3)
            java.security.cert.Certificate[] r3 = r6.getPeerCertificates()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L53
            if (r3 == 0) goto L53
            int r4 = r3.length     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L53
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L53
            java.security.cert.Certificate[] r3 = (java.security.cert.Certificate[]) r3     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L53
            java.util.List r3 = defpackage.ka3.k(r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L53
            goto L54
        L53:
            r3 = r0
        L54:
            ru0 r4 = new ru0
            java.security.cert.Certificate[] r6 = r6.getLocalCertificates()
            if (r6 == 0) goto L67
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.security.cert.Certificate[] r6 = (java.security.cert.Certificate[]) r6
            java.util.List r0 = defpackage.ka3.k(r6)
        L67:
            pu0 r6 = new pu0
            r5 = 1
            r6.<init>(r5, r3)
            r4.<init>(r2, r1, r0, r6)
            return r4
        L71:
            java.lang.String r6 = "tlsVersion == NONE"
            defpackage.ya.t(r6)
            return r2
        L77:
            java.lang.String r6 = "tlsVersion == null"
            defpackage.w82.r(r6)
            return r2
        L7d:
            java.lang.String r6 = "cipherSuite == "
            java.lang.String r6 = r6.concat(r1)
            defpackage.ya.t(r6)
            return r2
        L87:
            java.lang.String r6 = "cipherSuite == null"
            defpackage.w82.r(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.z(javax.net.ssl.SSLSession):ru0");
    }

    public static void z0(int i, tv tvVar, jv jvVar, tv tvVar2) {
        float f = tvVar2.d0;
        ev evVar = tvVar2.I;
        int e2 = evVar.e() + evVar.f.d();
        ev evVar2 = tvVar2.K;
        int d2 = evVar2.f.d() - evVar2.e();
        if (d2 >= e2) {
            int k = tvVar2.k();
            if (tvVar2.f0 != 8) {
                int i2 = tvVar2.r;
                if (i2 == 2) {
                    k = (int) (f * 0.5f * (tvVar instanceof uv ? tvVar.k() : tvVar.S.k()));
                } else if (i2 == 0) {
                    k = d2 - e2;
                }
                k = Math.max(tvVar2.w, k);
                int i3 = tvVar2.x;
                if (i3 > 0) {
                    k = Math.min(i3, k);
                }
            }
            int i4 = e2 + ((int) ((f * ((d2 - e2) - k)) + 0.5f));
            tvVar2.F(i4, k + i4);
            E0(i + 1, jvVar, tvVar2);
        }
    }

    public ra3 A0(m9 m9Var) {
        return null;
    }

    public abstract int C();

    public abstract Context L();

    public abstract float M(gr2 gr2Var);

    public boolean Q() {
        return false;
    }

    public abstract void a0();

    public void b0() {
    }

    public abstract boolean c0(int i, KeyEvent keyEvent);

    public boolean d0(KeyEvent keyEvent) {
        return false;
    }

    public boolean e0() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public abstract boolean j();

    public abstract void o0(boolean z);

    public abstract void p0(boolean z);

    public abstract void q0(boolean z);

    public abstract void r0(Drawable drawable);

    public abstract void s0(boolean z);

    public abstract void t(boolean z);

    public abstract void t0(CharSequence charSequence);

    public abstract void u0(gr2 gr2Var, float f);

    public abstract void v0(CharSequence charSequence);
}
