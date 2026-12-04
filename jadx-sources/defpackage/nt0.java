package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nt0 implements x90 {
    public final ColorDrawable a;
    public final Resources b;
    public kk2 c;
    public final sj2 d;
    public final fh0 e;
    public final oo0 f;

    public nt0(ot0 ot0Var) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.a = colorDrawable;
        ir0.d0();
        this.b = ot0Var.a;
        this.c = ot0Var.g;
        oo0 oo0Var = new oo0(colorDrawable);
        this.f = oo0Var;
        Drawable[] drawableArr = new Drawable[7];
        drawableArr[0] = a(null);
        drawableArr[1] = a(ot0Var.b);
        fm2 fm2Var = ot0Var.f;
        oo0Var.setColorFilter(null);
        drawableArr[2] = wi3.e(oo0Var, fm2Var);
        drawableArr[3] = a(ot0Var.e);
        drawableArr[4] = a(ot0Var.c);
        drawableArr[5] = a(ot0Var.d);
        fh0 fh0Var = new fh0(drawableArr);
        this.e = fh0Var;
        fh0Var.s = 300;
        if (fh0Var.r == 1) {
            fh0Var.r = 0;
        }
        Drawable d = wi3.d(fh0Var, this.c);
        d.getClass();
        sj2 sj2Var = new sj2(d);
        sj2Var.k = null;
        this.d = sj2Var;
        sj2Var.mutate();
        g();
        ir0.d0();
    }

    public final Drawable a(gm2 gm2Var) {
        return wi3.e(wi3.c(null, this.c, this.b), gm2Var);
    }

    public final void b(int i) {
        if (i >= 0) {
            fh0 fh0Var = this.e;
            fh0Var.r = 0;
            fh0Var.x[i] = true;
            fh0Var.invalidateSelf();
        }
    }

    public final void c() {
        d(1);
        d(2);
        d(3);
        d(4);
        d(5);
    }

    public final void d(int i) {
        if (i >= 0) {
            fh0 fh0Var = this.e;
            fh0Var.r = 0;
            fh0Var.x[i] = false;
            fh0Var.invalidateSelf();
        }
    }

    public final l90 e(int i) {
        fh0 fh0Var = this.e;
        l90[] l90VarArr = fh0Var.k;
        aq1.l(Boolean.valueOf(i >= 0));
        aq1.l(Boolean.valueOf(i < l90VarArr.length));
        if (l90VarArr[i] == null) {
            l90VarArr[i] = new xb(fh0Var, i);
        }
        l90 l90Var = l90VarArr[i];
        l90Var.n();
        return l90Var.n() instanceof em2 ? (em2) l90Var.n() : l90Var;
    }

    public final em2 f(int i) {
        l90 e = e(i);
        if (e instanceof em2) {
            return (em2) e;
        }
        Drawable e2 = wi3.e(e.c(wi3.a), fm2.l);
        e.c(e2);
        aq1.o("Child drawable cannot be null after wrapping", e2);
        return (em2) e2;
    }

    public final void g() {
        fh0 fh0Var = this.e;
        if (fh0Var != null) {
            fh0Var.y++;
            fh0Var.r = 0;
            Arrays.fill(fh0Var.x, true);
            fh0Var.invalidateSelf();
            c();
            b(1);
            fh0Var.b();
            fh0Var.a();
        }
    }

    public final void h(Drawable drawable, float f, boolean z) {
        Drawable c = wi3.c(drawable, this.c, this.b);
        if (c != null) {
            c.mutate();
        }
        this.f.u(c);
        fh0 fh0Var = this.e;
        fh0Var.y++;
        c();
        b(2);
        i(f);
        if (z) {
            fh0Var.b();
        }
        fh0Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(float f) {
        Drawable c = this.e.c(3);
        if (c == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (c instanceof Animatable) {
                ((Animatable) c).stop();
            }
            d(3);
        } else {
            if (c instanceof Animatable) {
                ((Animatable) c).start();
            }
            b(3);
        }
        c.setLevel(Math.round(f * 10000.0f));
    }
}
