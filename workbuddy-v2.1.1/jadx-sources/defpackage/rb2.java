package defpackage;

import com.facebook.yoga.YogaNative;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rb2 implements qb2 {
    public static final fj3 b;
    public final lj3 a;

    static {
        long jni_YGConfigNewJNI = YogaNative.jni_YGConfigNewJNI();
        fj3 fj3Var = new fj3();
        fj3Var.a = jni_YGConfigNewJNI;
        if (jni_YGConfigNewJNI == 0) {
            w82.r("Failed to allocate native memory");
            return;
        }
        b = fj3Var;
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(jni_YGConfigNewJNI, 0.0f);
        YogaNative.jni_YGConfigSetErrataJNI(fj3Var.a, Integer.MAX_VALUE);
    }

    public rb2() {
        float[] fArr = new float[9];
        fj3 fj3Var = b;
        fj3Var.getClass();
        long jni_YGNodeNewWithConfigJNI = YogaNative.jni_YGNodeNewWithConfigJNI(fj3Var.a);
        lj3 lj3Var = new lj3();
        if (jni_YGNodeNewWithConfigJNI == 0) {
            w82.r("Failed to allocate native memory");
            throw null;
        }
        lj3Var.i = jni_YGNodeNewWithConfigJNI;
        lj3Var.h = fj3Var;
        this.a = lj3Var;
        Arrays.fill(fArr, Float.NaN);
    }

    public final void a(ej3 ej3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(lj3Var.i, ej3Var.h);
    }

    public final void b(ej3 ej3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(lj3Var.i, ej3Var.h);
    }

    public final void c(ej3 ej3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(lj3Var.i, ej3Var.h);
    }

    public final void d(gj3 gj3Var) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.a.i, gj3Var.h);
    }

    public final void e(hj3 hj3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(lj3Var.i, hj3Var.h);
    }

    public final void f(pj3 pj3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(lj3Var.i, pj3Var.h);
    }

    public final void g(ij3 ij3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(lj3Var.i, ij3Var.h);
    }

    public final void h(mj3 mj3Var) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.a.i, mj3Var.h);
    }

    public final void i(nj3 nj3Var) {
        lj3 lj3Var = this.a;
        lj3Var.getClass();
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(lj3Var.i, nj3Var.h);
    }

    public final String toString() {
        return "[null 0]";
    }
}
