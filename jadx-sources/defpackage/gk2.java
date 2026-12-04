package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gk2 extends ir0 {
    @Override // defpackage.ir0
    public final void w(fr2 fr2Var, float f, float f2) {
        float f3 = f2 * f;
        fr2Var.d(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        br2 br2Var = new br2(0.0f, 0.0f, f4, f4);
        br2Var.f = 180.0f;
        br2Var.g = 90.0f;
        fr2Var.f.add(br2Var);
        zq2 zq2Var = new zq2(br2Var);
        fr2Var.a(180.0f);
        fr2Var.g.add(zq2Var);
        fr2Var.d = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        fr2Var.b = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        fr2Var.c = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
