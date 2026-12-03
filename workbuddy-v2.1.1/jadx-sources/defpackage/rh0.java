package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rh0 implements sg0 {
    @Override // defpackage.sg0
    public final int a() {
        return 3;
    }

    @Override // defpackage.sg0
    public final int b(mm mmVar, mm mmVar2, rn1 rn1Var) {
        mmVar.getClass();
        mmVar2.getClass();
        if (!(mmVar2 instanceof r02) || !(mmVar instanceof r02)) {
            return 3;
        }
        r02 r02Var = (r02) mmVar2;
        r02 r02Var2 = (r02) mmVar;
        if (!a21.h(r02Var.getName(), r02Var2.getName())) {
            return 3;
        }
        if (wa2.D(r02Var) && wa2.D(r02Var2)) {
            return 1;
        }
        return (wa2.D(r02Var) || wa2.D(r02Var2)) ? 2 : 3;
    }
}
