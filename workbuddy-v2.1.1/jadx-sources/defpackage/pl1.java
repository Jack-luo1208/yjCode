package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pl1 extends ql1 {
    public static final pl1 d = new pl1("must be a member function", 0);
    public static final pl1 e = new pl1("must be a member or an extension function", 1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pl1(String str, int i) {
        super(str, 0);
        this.c = i;
    }

    @Override // defpackage.ap
    public final boolean c(r31 r31Var) {
        switch (this.c) {
            case 0:
                if (r31Var.q == null) {
                    break;
                }
                break;
            default:
                if (r31Var.q == null && r31Var.p == null) {
                    break;
                }
                break;
        }
        return false;
    }
}
