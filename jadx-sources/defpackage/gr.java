package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class gr implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gr(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                jr jrVar = (jr) obj;
                jrVar.s(jrVar.t());
                break;
            case 1:
                xa0 xa0Var = (xa0) obj;
                xa0Var.l = z;
                xa0Var.p();
                if (!z) {
                    xa0Var.s(false);
                    xa0Var.m = false;
                    break;
                }
                break;
            default:
                to2 to2Var = (to2) obj;
                int i2 = to2Var.P;
                to2Var.y(z ? new z90(i2, to2Var.getId(), 20) : new z90(i2, to2Var.getId(), 18));
                break;
        }
    }
}
