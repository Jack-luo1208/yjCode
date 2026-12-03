package defpackage;

import androidx.lifecycle.b;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wg1 {
    public final rt1 h;
    public boolean i;
    public int j = -1;
    public final /* synthetic */ b k;

    public wg1(b bVar, rt1 rt1Var) {
        this.k = bVar;
        this.h = rt1Var;
    }

    public final void a(boolean z) {
        if (z == this.i) {
            return;
        }
        this.i = z;
        int i = z ? 1 : -1;
        b bVar = this.k;
        int i2 = bVar.c;
        bVar.c = i + i2;
        if (!bVar.d) {
            bVar.d = true;
            while (true) {
                try {
                    int i3 = bVar.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } finally {
                    bVar.d = false;
                }
            }
        }
        if (this.i) {
            bVar.c(this);
        }
    }

    public void c() {
    }

    public boolean e(dp0 dp0Var) {
        return false;
    }

    public abstract boolean f();
}
