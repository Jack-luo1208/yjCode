package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t0 extends tx2 {
    @Override // defpackage.tx2
    public final void O(u0 u0Var, u0 u0Var2) {
        u0Var.b = u0Var2;
    }

    @Override // defpackage.tx2
    public final void P(u0 u0Var, Thread thread) {
        u0Var.a = thread;
    }

    @Override // defpackage.tx2
    public final boolean n(v0 v0Var, r0 r0Var) {
        r0 r0Var2 = r0.b;
        synchronized (v0Var) {
            try {
                if (v0Var.i != r0Var) {
                    return false;
                }
                v0Var.i = r0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tx2
    public final boolean o(v0 v0Var, Object obj, Object obj2) {
        synchronized (v0Var) {
            try {
                if (v0Var.h != obj) {
                    return false;
                }
                v0Var.h = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tx2
    public final boolean p(v0 v0Var, u0 u0Var, u0 u0Var2) {
        synchronized (v0Var) {
            try {
                if (v0Var.j != u0Var) {
                    return false;
                }
                v0Var.j = u0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
