package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tz0 extends p73 {
    public final h73[] b;
    public final m73[] c;
    public final boolean d;

    public tz0(h73[] h73VarArr, m73[] m73VarArr, boolean z) {
        h73VarArr.getClass();
        m73VarArr.getClass();
        this.b = h73VarArr;
        this.c = m73VarArr;
        this.d = z;
    }

    @Override // defpackage.p73
    public final boolean b() {
        return this.d;
    }

    @Override // defpackage.p73
    public final m73 d(ed1 ed1Var) {
        cr c = ed1Var.h0().c();
        h73 h73Var = c instanceof h73 ? (h73) c : null;
        if (h73Var != null) {
            int index = h73Var.getIndex();
            h73[] h73VarArr = this.b;
            if (index < h73VarArr.length && a21.h(h73VarArr[index].s(), h73Var.s())) {
                return this.c[index];
            }
        }
        return null;
    }

    @Override // defpackage.p73
    public final boolean e() {
        return this.c.length == 0;
    }
}
