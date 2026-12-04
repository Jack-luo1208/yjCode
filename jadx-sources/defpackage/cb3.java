package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cb3 extends ql1 {
    public static final cb3 d = new cb3("must have no value parameters", 0);
    public static final cb3 e = new cb3("must have a single value parameter", 1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb3(String str, int i) {
        super(str, 1);
        this.c = i;
    }

    @Override // defpackage.ap
    public final boolean c(r31 r31Var) {
        switch (this.c) {
            case 0:
                return r31Var.f0().isEmpty();
            default:
                return r31Var.f0().size() == 1;
        }
    }
}
