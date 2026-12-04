package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ht2 extends ye2 {
    public boolean a = false;
    public final /* synthetic */ jw1 b;

    public ht2(jw1 jw1Var) {
        this.b = jw1Var;
    }

    @Override // defpackage.ye2
    public final void a(int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.f();
        }
    }

    @Override // defpackage.ye2
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
