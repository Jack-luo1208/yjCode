package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hj {
    public boolean a;
    public boolean b;

    public final void a(pm2 pm2Var) {
        if (this.a && this.b) {
            if (!pm2Var.I) {
                pm2Var.K = true;
            }
            if (pm2Var.K) {
                pm2Var.K = false;
                dp0 fragment = pm2Var.getFragment();
                if (fragment != null) {
                    fragment.V();
                }
            }
        }
    }
}
