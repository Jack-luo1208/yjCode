package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gf extends gv {
    public int o;
    public int p;
    public hf q;

    public boolean getAllowsGoneWidget() {
        return this.q.s0;
    }

    public int getMargin() {
        return this.q.t0;
    }

    public int getType() {
        return this.o;
    }

    @Override // defpackage.gv
    public final void h(tv tvVar, boolean z) {
        int i = this.o;
        this.p = i;
        if (z) {
            if (i == 5) {
                this.p = 1;
            } else if (i == 6) {
                this.p = 0;
            }
        } else if (i == 5) {
            this.p = 0;
        } else if (i == 6) {
            this.p = 1;
        }
        if (tvVar instanceof hf) {
            ((hf) tvVar).r0 = this.p;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.q.s0 = z;
    }

    public void setDpMargin(int i) {
        this.q.t0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.q.t0 = i;
    }

    public void setType(int i) {
        this.o = i;
    }
}
