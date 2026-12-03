package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c33 extends p30 {
    public final /* synthetic */ d33 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c33(d33 d33Var, lf lfVar) {
        super(lfVar);
        this.c = d33Var;
    }

    @Override // defpackage.p30, defpackage.lf
    public final void b() {
        this.b.a();
        j();
    }

    @Override // defpackage.p30, defpackage.lf
    public final void d(Throwable th) {
        this.b.c(th);
        j();
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        this.b.e(i, obj);
        if ((i & 1) == 1) {
            j();
        }
    }

    public final void j() {
        Pair pair;
        synchronized (this.c) {
            try {
                pair = (Pair) this.c.c.poll();
                if (pair == null) {
                    this.c.b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pair != null) {
            this.c.d.execute(new u(this, 12, pair));
        }
    }
}
