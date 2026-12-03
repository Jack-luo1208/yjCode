package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y41 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ a51 i;

    public /* synthetic */ y41(a51 a51Var, int i) {
        this.h = i;
        this.i = a51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ed0 ed0Var;
        int i;
        switch (this.h) {
            case 0:
                a51 a51Var = this.i;
                long uptimeMillis = SystemClock.uptimeMillis();
                synchronized (a51Var) {
                    ed0Var = a51Var.e;
                    i = a51Var.f;
                    a51Var.e = null;
                    a51Var.f = 0;
                    a51Var.g = 3;
                    a51Var.i = uptimeMillis;
                }
                try {
                    if (a51.d(ed0Var, i)) {
                        a51Var.b.a(ed0Var, i);
                    }
                    return;
                } finally {
                    ed0.j(ed0Var);
                    a51Var.b();
                }
            default:
                a51 a51Var2 = this.i;
                a51Var2.a.execute(a51Var2.c);
                return;
        }
    }
}
