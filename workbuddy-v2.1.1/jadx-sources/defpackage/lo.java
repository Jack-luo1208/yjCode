package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lo implements Runnable {
    public final /* synthetic */ int h = 1;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public lo(View view, ah3 ah3Var, sg3 sg3Var, ValueAnimator valueAnimator) {
        this.i = view;
        this.j = ah3Var;
        this.k = sg3Var;
        this.l = valueAnimator;
    }

    public lo(tw2 tw2Var, mo moVar, lm1 lm1Var, hm1 hm1Var) {
        this.l = tw2Var;
        this.i = moVar;
        this.j = lm1Var;
        this.k = hm1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.l;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (i) {
            case 0:
                no noVar = (no) ((tw2) obj).i;
                lm1 lm1Var = (lm1) obj3;
                mo moVar = (mo) obj4;
                if (moVar != null) {
                    noVar.G = true;
                    moVar.b.c(false);
                    noVar.G = false;
                }
                if (lm1Var.isEnabled() && lm1Var.hasSubMenu()) {
                    ((hm1) obj2).q(lm1Var, null, 4);
                    break;
                }
                break;
            default:
                wg3.h((View) obj4, (ah3) obj3, (sg3) obj2);
                ((ValueAnimator) obj).start();
                break;
        }
    }
}
