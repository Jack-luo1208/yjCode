package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class w41 extends e51 {
    public final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w41() {
        super(true);
        boolean z = true;
        A(null);
        gp w = w();
        hp hpVar = w instanceof hp ? (hp) w : null;
        if (hpVar != null) {
            e51 q = hpVar.q();
            while (!q.s()) {
                gp w2 = q.w();
                hp hpVar2 = w2 instanceof hp ? (hp) w2 : null;
                if (hpVar2 != null) {
                    q = hpVar2.q();
                }
            }
            this.l = z;
        }
        z = false;
        this.l = z;
    }

    @Override // defpackage.e51
    public final boolean s() {
        return this.l;
    }

    @Override // defpackage.e51
    public final boolean t() {
        return true;
    }
}
