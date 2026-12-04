package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class n7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n7(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                u7 u7Var = (u7) obj;
                zk1 zk1Var = (zk1) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk1Var.n(floatValue);
                Drawable drawable = u7Var.E;
                if (drawable instanceof zk1) {
                    ((zk1) drawable).n(floatValue);
                }
                Iterator it = u7Var.y.iterator();
                if (it.hasNext()) {
                    throw st2.d(it);
                }
                Iterator it2 = u7Var.z.iterator();
                if (it2.hasNext()) {
                    throw st2.d(it2);
                }
                return;
            default:
                ((View) ((rg3) ((uz1) obj).i).i.getParent()).invalidate();
                return;
        }
    }
}
