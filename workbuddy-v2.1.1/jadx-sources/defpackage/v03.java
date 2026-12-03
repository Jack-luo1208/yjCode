package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v03 extends pt1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ w03 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v03(w03 w03Var) {
        super(x03.i);
        this.b = 1;
        this.c = w03Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v03(w03 w03Var, int i) {
        super(null);
        this.b = i;
        this.c = w03Var;
    }

    @Override // defpackage.pt1
    public final void a(v91 v91Var, Object obj, Object obj2) {
        int i = this.b;
        w03 w03Var = this.c;
        v91Var.getClass();
        switch (i) {
            case 0:
                if (!a21.h((String) obj2, (String) obj)) {
                    w03Var.g = true;
                    break;
                }
                break;
            case 1:
                if (((x03) obj2) != ((x03) obj)) {
                    w03Var.g = true;
                    break;
                }
                break;
            default:
                if (!a21.h((String) obj2, (String) obj)) {
                    w03Var.g = true;
                    break;
                }
                break;
        }
    }
}
