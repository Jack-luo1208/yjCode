package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m11 implements ei2, qz1 {
    public final fi2 a;
    public final ro0 b;
    public final fi2 c;
    public final ei2 d;

    public m11(so0 so0Var, ro0 ro0Var) {
        this.a = so0Var;
        this.b = ro0Var;
        this.c = so0Var;
        this.d = ro0Var;
    }

    @Override // defpackage.ei2
    public final void a(nq2 nq2Var) {
        fi2 fi2Var = this.c;
        if (fi2Var != null) {
            fi2Var.b(nq2Var.a, nq2Var.d, nq2Var.b, nq2Var.g());
        }
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.a(nq2Var);
        }
    }

    @Override // defpackage.qz1
    public final void b(tf tfVar, String str, Map map) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.f(tfVar.b, str, map);
        }
        ro0 ro0Var = this.b;
        if (ro0Var != null) {
            ro0Var.b(tfVar, str, map);
        }
    }

    @Override // defpackage.qz1
    public final void c(tf tfVar, String str, boolean z) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.k(tfVar.b, str, z);
        }
        ro0 ro0Var = this.b;
        if (ro0Var != null) {
            ro0Var.c(tfVar, str, z);
        }
    }

    @Override // defpackage.ei2
    public final void d(tf tfVar, Throwable th) {
        tfVar.getClass();
        fi2 fi2Var = this.c;
        if (fi2Var != null) {
            fi2Var.c(tfVar.a, tfVar.b, th, tfVar.g());
        }
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.d(tfVar, th);
        }
    }

    @Override // defpackage.ei2
    public final void e(tf tfVar) {
        tfVar.getClass();
        fi2 fi2Var = this.c;
        if (fi2Var != null) {
            fi2Var.a(tfVar.a, tfVar.b, tfVar.g());
        }
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.e(tfVar);
        }
    }

    @Override // defpackage.qz1
    public final void f(tf tfVar, String str) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.g(tfVar.b, str);
        }
        ro0 ro0Var = this.b;
        if (ro0Var != null) {
            ro0Var.f(tfVar, str);
        }
    }

    @Override // defpackage.qz1
    public final void g(tf tfVar, String str) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.h(tfVar.b, str);
        }
        ro0 ro0Var = this.b;
        if (ro0Var != null) {
            ro0Var.g(tfVar, str);
        }
    }

    @Override // defpackage.ei2
    public final void h(tf tfVar) {
        tfVar.getClass();
        fi2 fi2Var = this.c;
        if (fi2Var != null) {
            fi2Var.j(tfVar.b);
        }
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.h(tfVar);
        }
    }

    @Override // defpackage.qz1
    public final void i(tf tfVar, String str, Throwable th, Map map) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.i(tfVar.b, str, th, map);
        }
        ro0 ro0Var = this.b;
        if (ro0Var != null) {
            ro0Var.i(tfVar, str, th, map);
        }
    }

    @Override // defpackage.qz1
    public final boolean j(tf tfVar, String str) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        Boolean valueOf = fi2Var != null ? Boolean.valueOf(fi2Var.e(tfVar.b)) : null;
        if (!a21.h(valueOf, Boolean.TRUE)) {
            ro0 ro0Var = this.b;
            valueOf = ro0Var != null ? Boolean.valueOf(ro0Var.j(tfVar, str)) : null;
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        return false;
    }

    @Override // defpackage.qz1
    public final void k(tf tfVar) {
        tfVar.getClass();
        fi2 fi2Var = this.a;
        if (fi2Var != null) {
            fi2Var.d(tfVar.b);
        }
        ro0 ro0Var = this.b;
        if (ro0Var != null) {
            ro0Var.k(tfVar);
        }
    }
}
