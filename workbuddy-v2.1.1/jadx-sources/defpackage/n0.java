package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n0 extends lf {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n0(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.lf
    public final void b() {
        switch (this.b) {
            case 0:
                is isVar = (is) this.c;
                synchronized (isVar) {
                    aq1.p(isVar.f());
                }
                return;
            default:
                try {
                    ir0.d0();
                    xo1 xo1Var = (xo1) this.c;
                    synchronized (xo1Var) {
                        try {
                            if (xo1Var.g == this) {
                                xo1Var.g = null;
                                xo1Var.f = null;
                                xo1.b(xo1Var.c);
                                xo1Var.c = null;
                                xo1Var.i(3);
                            }
                        } finally {
                        }
                    }
                    return;
                } finally {
                    ir0.d0();
                }
        }
    }

    @Override // defpackage.lf
    public final void d(Throwable th) {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                is isVar = (is) obj;
                nq2 nq2Var = isVar.h;
                nq2Var.getClass();
                if (isVar.i(th, nq2Var.f)) {
                    isVar.i.d(nq2Var, th);
                    return;
                }
                return;
            default:
                try {
                    ir0.d0();
                    ((xo1) obj).f(this, th);
                    return;
                } finally {
                    ir0.d0();
                }
        }
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        int i2 = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                is isVar = (is) obj2;
                nq2 nq2Var = isVar.h;
                switch (isVar.j) {
                    case 0:
                        isVar.n(j10.m((j10) obj), i, nq2Var);
                        return;
                    default:
                        isVar.n(obj, i, nq2Var);
                        return;
                }
            default:
                Closeable closeable = (Closeable) obj;
                try {
                    ir0.d0();
                    ((xo1) obj2).g(this, closeable, i);
                    return;
                } finally {
                    ir0.d0();
                }
        }
    }

    @Override // defpackage.lf
    public final void h(float f) {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((is) obj).j(f);
                return;
            default:
                try {
                    ir0.d0();
                    ((xo1) obj).h(this, f);
                    return;
                } finally {
                    ir0.d0();
                }
        }
    }
}
