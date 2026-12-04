package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class sv0 implements vt2 {
    public final vo0 h;
    public boolean i;
    public final /* synthetic */ xv0 j;

    public sv0(xv0 xv0Var) {
        this.j = xv0Var;
        this.h = new vo0(((uk) xv0Var.g).timeout());
    }

    public final void b() {
        xv0 xv0Var = this.j;
        int i = xv0Var.b;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + xv0Var.b);
        }
        vo0 vo0Var = this.h;
        k33 k33Var = vo0Var.e;
        vo0Var.e = k33.d;
        k33Var.a();
        k33Var.b();
        xv0Var.b = 6;
    }

    @Override // defpackage.vt2
    public long read(ik ikVar, long j) {
        xv0 xv0Var = this.j;
        ikVar.getClass();
        try {
            return ((uk) xv0Var.g).read(ikVar, j);
        } catch (IOException e) {
            ((yd2) xv0Var.f).k();
            this.b();
            throw e;
        }
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.h;
    }
}
