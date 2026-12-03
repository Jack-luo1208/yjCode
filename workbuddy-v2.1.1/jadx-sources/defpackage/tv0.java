package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tv0 implements rs2 {
    public final vo0 h;
    public boolean i;
    public final /* synthetic */ xv0 j;

    public tv0(xv0 xv0Var) {
        this.j = xv0Var;
        this.h = new vo0(((tk) xv0Var.h).timeout());
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.i) {
            return;
        }
        this.i = true;
        ((tk) this.j.h).B("0\r\n\r\n");
        vo0 vo0Var = this.h;
        k33 k33Var = vo0Var.e;
        vo0Var.e = k33.d;
        k33Var.a();
        k33Var.b();
        this.j.b = 3;
    }

    @Override // defpackage.rs2, java.io.Flushable
    public final synchronized void flush() {
        if (this.i) {
            return;
        }
        ((tk) this.j.h).flush();
    }

    @Override // defpackage.rs2
    public final k33 timeout() {
        return this.h;
    }

    @Override // defpackage.rs2
    public final void write(ik ikVar, long j) {
        tk tkVar = (tk) this.j.h;
        ikVar.getClass();
        if (this.i) {
            w82.r("closed");
        } else {
            if (j == 0) {
                return;
            }
            tkVar.h(j);
            tkVar.B("\r\n");
            tkVar.write(ikVar, j);
            tkVar.B("\r\n");
        }
    }
}
