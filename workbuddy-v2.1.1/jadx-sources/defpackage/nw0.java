package defpackage;

import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nw0 extends kd {
    public final /* synthetic */ ow0 n;

    public nw0(ow0 ow0Var) {
        this.n = ow0Var;
    }

    @Override // defpackage.kd
    public final void k() {
        this.n.e(9);
        hw0 hw0Var = this.n.n;
        synchronized (hw0Var) {
            long j = hw0Var.u;
            long j2 = hw0Var.t;
            if (j < j2) {
                return;
            }
            hw0Var.t = j2 + 1;
            hw0Var.v = System.nanoTime() + 1000000000;
            hw0Var.o.c(new z70(st2.o(new StringBuilder(), hw0Var.j, " ping"), hw0Var), 0L);
        }
    }

    public final void l() {
        if (j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
