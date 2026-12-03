package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lx1 extends y {
    public final rz t;
    public final vl1 u;
    public th v;
    public sy2 w;
    public boolean x;

    public lx1(Resources resources, i30 i30Var, b10 b10Var, o23 o23Var, y83 y83Var, vl1 vl1Var) {
        super(i30Var, y83Var);
        this.t = new rz(resources, b10Var, o23Var, 11);
        this.u = vl1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static em2 p(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof em2) {
            return (em2) drawable;
        }
        if (drawable instanceof l90) {
            return p(((l90) drawable).n());
        }
        if (!(drawable instanceof fh0)) {
            return null;
        }
        fh0 fh0Var = (fh0) drawable;
        int length = fh0Var.j.length;
        for (int i = 0; i < length; i++) {
            em2 p = p(fh0Var.c(i));
            if (p != null) {
                return p;
            }
        }
        return null;
    }

    @Override // defpackage.y
    public final Drawable b(Object obj) {
        j10 j10Var = (j10) obj;
        try {
            ir0.d0();
            aq1.p(j10.D(j10Var));
            hs hsVar = (hs) j10Var.u();
            q(hsVar);
            Drawable f = this.t.f(hsVar);
            if (f != null) {
                return f;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + hsVar);
        } finally {
            ir0.d0();
        }
    }

    @Override // defpackage.y
    public final jy0 d(Object obj) {
        j10 j10Var = (j10) obj;
        aq1.p(j10.D(j10Var));
        kf kfVar = (kf) ((hs) j10Var.u());
        if (kfVar.i == null) {
            int d = kfVar.d();
            int a = kfVar.a();
            kfVar.z();
            kfVar.f();
            kfVar.i = new jy0(d, a, kfVar.h);
        }
        return kfVar.i;
    }

    public final void q(hs hsVar) {
        em2 p;
        if (this.x) {
            if (this.g == null) {
                b00 b00Var = new b00();
                a(new qy0(b00Var));
                this.g = b00Var;
                nt0 nt0Var = this.f;
                if (nt0Var != null) {
                    sj2 sj2Var = nt0Var.d;
                    sj2Var.k = b00Var;
                    sj2Var.invalidateSelf();
                }
            }
            b00 b00Var2 = this.g;
            if (b00Var2 != null) {
                String str = this.h;
                if (str == null) {
                    str = "none";
                }
                b00Var2.a = str;
                b00Var2.invalidateSelf();
                nt0 nt0Var2 = this.f;
                b00Var2.e = (nt0Var2 == null || (p = p(nt0Var2.d)) == null) ? null : p.k;
                Object obj = this.i;
                String obj2 = obj != null ? obj.toString() : null;
                if (obj2 != null) {
                    b00Var2.f.put("cc", obj2);
                }
                if (hsVar == null) {
                    b00Var2.b();
                    return;
                }
                int d = hsVar.d();
                int a = hsVar.a();
                b00Var2.b = d;
                b00Var2.c = a;
                b00Var2.invalidateSelf();
                b00Var2.d = hsVar.z();
            }
        }
    }

    public final void r(x90 x90Var) {
        wg0.a.getClass();
        if (js1.k(2)) {
            wg0.m(y.s, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.h, x90Var);
        }
        this.a.a(x90Var != null ? v90.h : v90.i);
        if (this.k) {
            this.b.d(this);
            m();
        }
        nt0 nt0Var = this.f;
        if (nt0Var != null) {
            sj2 sj2Var = nt0Var.d;
            sj2Var.k = null;
            sj2Var.invalidateSelf();
            this.f = null;
        }
        if (x90Var != null) {
            aq1.l(Boolean.valueOf(x90Var instanceof nt0));
            nt0 nt0Var2 = (nt0) x90Var;
            this.f = nt0Var2;
            b00 b00Var = this.g;
            sj2 sj2Var2 = nt0Var2.d;
            sj2Var2.k = b00Var;
            sj2Var2.invalidateSelf();
        }
        q(null);
    }

    @Override // defpackage.y
    public final String toString() {
        rz Q = wu1.Q(this);
        Q.o("super", super.toString());
        Q.o("dataSourceSupplier", this.w);
        return Q.toString();
    }
}
