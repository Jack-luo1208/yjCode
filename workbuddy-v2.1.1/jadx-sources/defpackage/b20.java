package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b20 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ h20 j;

    public /* synthetic */ b20(h20 h20Var, ArrayList arrayList, int i) {
        this.h = i;
        this.j = h20Var;
        this.i = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        ArrayList arrayList = this.i;
        switch (i) {
            case 0:
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    h20 h20Var = this.j;
                    if (!hasNext) {
                        arrayList.clear();
                        h20Var.m.remove(arrayList);
                        break;
                    } else {
                        g20 g20Var = (g20) it.next();
                        jf2 jf2Var = g20Var.a;
                        int i2 = g20Var.b;
                        int i3 = g20Var.c;
                        int i4 = g20Var.d;
                        int i5 = g20Var.e;
                        h20Var.getClass();
                        View view = jf2Var.a;
                        int i6 = i4 - i2;
                        int i7 = i5 - i3;
                        if (i6 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i7 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        h20Var.p.add(jf2Var);
                        animate.setDuration(h20Var.e).setListener(new d20(h20Var, jf2Var, i6, view, i7, animate)).start();
                    }
                }
            case 1:
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext2 = it2.hasNext();
                    h20 h20Var2 = this.j;
                    if (!hasNext2) {
                        arrayList.clear();
                        h20Var2.n.remove(arrayList);
                        break;
                    } else {
                        f20 f20Var = (f20) it2.next();
                        ArrayList arrayList2 = h20Var2.r;
                        long j = h20Var2.f;
                        jf2 jf2Var2 = f20Var.a;
                        View view2 = jf2Var2 == null ? null : jf2Var2.a;
                        jf2 jf2Var3 = f20Var.b;
                        View view3 = jf2Var3 != null ? jf2Var3.a : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(f20Var.a);
                            duration.translationX(f20Var.e - f20Var.c);
                            duration.translationY(f20Var.f - f20Var.d);
                            duration.alpha(0.0f).setListener(new e20(h20Var2, f20Var, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList2.add(f20Var.b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new e20(h20Var2, f20Var, animate2, view3, 1)).start();
                        }
                    }
                }
            default:
                Iterator it3 = arrayList.iterator();
                while (true) {
                    boolean hasNext3 = it3.hasNext();
                    h20 h20Var3 = this.j;
                    if (!hasNext3) {
                        arrayList.clear();
                        h20Var3.l.remove(arrayList);
                        break;
                    } else {
                        jf2 jf2Var4 = (jf2) it3.next();
                        h20Var3.getClass();
                        View view4 = jf2Var4.a;
                        ViewPropertyAnimator animate3 = view4.animate();
                        h20Var3.o.add(jf2Var4);
                        animate3.alpha(1.0f).setDuration(h20Var3.c).setListener(new c20(h20Var3, jf2Var4, view4, animate3)).start();
                    }
                }
        }
    }
}
