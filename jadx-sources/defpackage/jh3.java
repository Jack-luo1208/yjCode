package defpackage;

import android.graphics.Rect;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class jh3 {
    public final wh3 a;
    public m01[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public jh3() {
        this(new wh3());
    }

    public jh3(wh3 wh3Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = wh3Var;
        c(wh3Var);
    }

    public final void a() {
        m01[] m01VarArr = this.b;
        if (m01VarArr != null) {
            m01 m01Var = m01VarArr[0];
            m01 m01Var2 = m01VarArr[1];
            wh3 wh3Var = this.a;
            if (m01Var2 == null) {
                m01Var2 = wh3Var.a.h(2);
            }
            if (m01Var == null) {
                m01Var = wh3Var.a.h(1);
            }
            h(m01.a(m01Var, m01Var2));
            m01 m01Var3 = this.b[tx2.I(16)];
            if (m01Var3 != null) {
                g(m01Var3);
            }
            m01 m01Var4 = this.b[tx2.I(32)];
            if (m01Var4 != null) {
                e(m01Var4);
            }
            m01 m01Var5 = this.b[tx2.I(64)];
            if (m01Var5 != null) {
                i(m01Var5);
            }
        }
    }

    public abstract wh3 b();

    public void c(wh3 wh3Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> e = wh3Var.a.e(i);
            int I = tx2.I(i);
            this.c[I] = (Rect[]) e.toArray(new Rect[e.size()]);
            if (i != 8) {
                List<Rect> f = wh3Var.a.f(i);
                this.d[I] = (Rect[]) f.toArray(new Rect[f.size()]);
            }
        }
    }

    public void d(int i, m01 m01Var) {
        if (this.b == null) {
            this.b = new m01[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[tx2.I(i2)] = m01Var;
            }
        }
    }

    public void e(m01 m01Var) {
    }

    public abstract void f(m01 m01Var);

    public void g(m01 m01Var) {
    }

    public abstract void h(m01 m01Var);

    public void i(m01 m01Var) {
    }
}
