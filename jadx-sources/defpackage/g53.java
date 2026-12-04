package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g53 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g53(Object obj, View view, int i) {
        this.a = i;
        this.b = obj;
        this.c = view;
    }

    public g53(l53 l53Var, fc fcVar) {
        this.a = 0;
        this.c = l53Var;
        this.b = fcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                ((ie3) this.b).b();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((fc) obj2).remove(animator);
                ((l53) obj).v.remove(animator);
                break;
            case 1:
                ((ie3) obj2).a();
                break;
            default:
                ah3 ah3Var = (ah3) obj2;
                ah3Var.a.d(1.0f);
                wg3.e((View) obj, ah3Var);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((l53) this.c).v.add(animator);
                break;
            case 1:
                ((ie3) this.b).d();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
