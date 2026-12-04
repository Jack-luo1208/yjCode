package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ve0 extends xx {
    public static final /* synthetic */ int k = 0;
    public long h;
    public boolean i;
    public wb j;

    public final void D(i80 i80Var) {
        wb wbVar = this.j;
        if (wbVar == null) {
            wbVar = new wb();
            this.j = wbVar;
        }
        wbVar.addLast(i80Var);
    }

    public final void J(boolean z) {
        this.h = (z ? 4294967296L : 1L) + this.h;
        if (z) {
            return;
        }
        this.i = true;
    }

    public abstract long K();

    public final boolean L() {
        wb wbVar = this.j;
        if (wbVar == null) {
            return false;
        }
        i80 i80Var = (i80) (wbVar.isEmpty() ? null : wbVar.removeFirst());
        if (i80Var == null) {
            return false;
        }
        i80Var.run();
        return true;
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i, String str) {
        fr0.b(i);
        return str != null ? new jp1(this, str) : this;
    }

    public abstract void shutdown();

    public final void y(boolean z) {
        long j = this.h - (z ? 4294967296L : 1L);
        this.h = j;
        if (j <= 0 && this.i) {
            shutdown();
        }
    }
}
