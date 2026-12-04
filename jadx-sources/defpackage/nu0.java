package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nu0 extends xx implements o30 {
    public final Handler h;
    public final boolean i;
    public final nu0 j;

    public nu0(Handler handler, boolean z) {
        this.h = handler;
        this.i = z;
        this.j = z ? this : new nu0(handler, true);
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        if (this.h.post(runnable)) {
            return;
        }
        y(vxVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nu0)) {
            return false;
        }
        nu0 nu0Var = (nu0) obj;
        return nu0Var.h == this.h && nu0Var.i == this.i;
    }

    public final int hashCode() {
        return (this.i ? 1231 : 1237) ^ System.identityHashCode(this.h);
    }

    @Override // defpackage.xx
    public final boolean isDispatchNeeded(vx vxVar) {
        return (this.i && a21.h(Looper.myLooper(), this.h.getLooper())) ? false : true;
    }

    @Override // defpackage.o30
    public final void j(long j, sn snVar) {
        z7 z7Var = new z7(snVar, 5, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.h.postDelayed(z7Var, j)) {
            snVar.w(new mu0(this, 0, z7Var));
        } else {
            y(snVar.l, z7Var);
        }
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i, String str) {
        fr0.b(i);
        return str != null ? new jp1(this, str) : this;
    }

    @Override // defpackage.xx
    public final String toString() {
        nu0 nu0Var;
        String str;
        l20 l20Var = k80.a;
        nu0 nu0Var2 = zi1.a;
        if (this == nu0Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                nu0Var = nu0Var2.j;
            } catch (UnsupportedOperationException unused) {
                nu0Var = null;
            }
            str = this == nu0Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.h.toString();
        if (!this.i) {
            return handler;
        }
        return handler + ".immediate";
    }

    public final void y(vx vxVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        u41 u41Var = (u41) vxVar.get(is1.q);
        if (u41Var != null) {
            u41Var.r(cancellationException);
        }
        l20 l20Var = k80.a;
        a20.h.dispatch(vxVar, runnable);
    }
}
