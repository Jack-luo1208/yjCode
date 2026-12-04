package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u3 implements oz1 {
    public final /* synthetic */ int a;
    public final Object b;

    public u3(oz1 oz1Var) {
        this.a = 1;
        oz1Var.getClass();
        this.b = oz1Var;
    }

    public /* synthetic */ u3(oz1 oz1Var, int i) {
        this.a = i;
        this.b = oz1Var;
    }

    public u3(h33[] h33VarArr) {
        this.a = 3;
        h33[] h33VarArr2 = h33VarArr;
        this.b = h33VarArr2;
        int length = h33VarArr2.length;
        if (length <= 0) {
            if (length >= 0) {
                throw new IndexOutOfBoundsException(aq1.y("%s (%s) must be less than size (%s)", "index", 0, Integer.valueOf(length)));
            }
            ya.i(jv1.d(length, "negative size: "));
            throw null;
        }
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((oz1) obj).b(new t3(lfVar, 0), tfVar);
                break;
            case 1:
                lfVar.getClass();
                tfVar.getClass();
                ((oz1) obj).b(new t3(lfVar, 2), tfVar);
                break;
            case 2:
                ((oz1) obj).b(new t3(lfVar, 3), tfVar);
                break;
            default:
                if (tfVar.a.h != null) {
                    if (!c(0, lfVar, tfVar)) {
                        lfVar.e(1, null);
                        break;
                    }
                } else {
                    lfVar.e(1, null);
                    break;
                }
                break;
        }
    }

    public boolean c(int i, lf lfVar, tf tfVar) {
        h33[] h33VarArr = (h33[]) this.b;
        ki2 ki2Var = tfVar.a.h;
        while (true) {
            if (i >= h33VarArr.length) {
                i = -1;
                break;
            }
            if (h33VarArr[i].a(ki2Var)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return false;
        }
        h33VarArr[i].b(new g33(this, lfVar, tfVar, i), tfVar);
        return true;
    }
}
