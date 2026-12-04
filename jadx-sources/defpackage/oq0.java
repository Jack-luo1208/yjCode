package defpackage;

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oq0 implements k53 {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;

    public oq0(View view, ArrayList arrayList) {
        this.a = view;
        this.b = arrayList;
    }

    @Override // defpackage.k53
    public final void b(l53 l53Var) {
        l53Var.C(this);
        l53Var.a(this);
    }

    @Override // defpackage.k53
    public final void c() {
    }

    @Override // defpackage.k53
    public final void d() {
    }

    @Override // defpackage.k53
    public final void e(l53 l53Var) {
        l53Var.C(this);
        this.a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // defpackage.k53
    public final void g(l53 l53Var) {
    }
}
