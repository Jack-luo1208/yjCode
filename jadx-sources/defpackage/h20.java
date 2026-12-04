package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h20 extends re2 {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((jf2) arrayList.get(size)).a.animate().cancel();
        }
    }

    @Override // defpackage.re2
    public final boolean a(jf2 jf2Var, jf2 jf2Var2, uc ucVar, uc ucVar2) {
        int i;
        int i2;
        int i3 = ucVar.a;
        int i4 = ucVar.b;
        if (jf2Var2.o()) {
            int i5 = ucVar.a;
            i2 = ucVar.b;
            i = i5;
        } else {
            i = ucVar2.a;
            i2 = ucVar2.b;
        }
        if (jf2Var == jf2Var2) {
            return g(jf2Var, i3, i4, i, i2);
        }
        View view = jf2Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(jf2Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = jf2Var2.a;
        l(jf2Var2);
        view2.setTranslationX(-((int) ((i - i3) - translationX)));
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        f20 f20Var = new f20();
        f20Var.a = jf2Var;
        f20Var.b = jf2Var2;
        f20Var.c = i3;
        f20Var.d = i4;
        f20Var.e = i;
        f20Var.f = i2;
        arrayList.add(f20Var);
        return true;
    }

    @Override // defpackage.re2
    public final void d(jf2 jf2Var) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = jf2Var.a;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((g20) arrayList4.get(size)).a == jf2Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(jf2Var);
                arrayList4.remove(size);
            }
        }
        j(this.k, jf2Var);
        if (this.h.remove(jf2Var)) {
            view.setAlpha(1.0f);
            c(jf2Var);
        }
        if (this.i.remove(jf2Var)) {
            view.setAlpha(1.0f);
            c(jf2Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, jf2Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((g20) arrayList6.get(size4)).a == jf2Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(jf2Var);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(jf2Var)) {
                view.setAlpha(1.0f);
                c(jf2Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(jf2Var);
        this.o.remove(jf2Var);
        this.r.remove(jf2Var);
        this.p.remove(jf2Var);
        i();
    }

    @Override // defpackage.re2
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            g20 g20Var = (g20) arrayList7.get(size);
            View view = g20Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(g20Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((jf2) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            jf2 jf2Var = (jf2) arrayList5.get(size3);
            jf2Var.a.setAlpha(1.0f);
            c(jf2Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            f20 f20Var = (f20) arrayList.get(size4);
            jf2 jf2Var2 = f20Var.a;
            if (jf2Var2 != null) {
                k(f20Var, jf2Var2);
            }
            jf2 jf2Var3 = f20Var.b;
            if (jf2Var3 != null) {
                k(f20Var, jf2Var3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    g20 g20Var2 = (g20) arrayList8.get(size6);
                    View view2 = g20Var2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(g20Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    jf2 jf2Var4 = (jf2) arrayList9.get(size8);
                    jf2Var4.a.setAlpha(1.0f);
                    c(jf2Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    f20 f20Var2 = (f20) arrayList10.get(size10);
                    jf2 jf2Var5 = f20Var2.a;
                    if (jf2Var5 != null) {
                        k(f20Var2, jf2Var5);
                    }
                    jf2 jf2Var6 = f20Var2.b;
                    if (jf2Var6 != null) {
                        k(f20Var2, jf2Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                ya.a();
            }
        }
    }

    @Override // defpackage.re2
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(jf2 jf2Var, int i, int i2, int i3, int i4) {
        View view = jf2Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) jf2Var.a.getTranslationY());
        l(jf2Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(jf2Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        g20 g20Var = new g20();
        g20Var.a = jf2Var;
        g20Var.b = translationX;
        g20Var.c = translationY;
        g20Var.d = i3;
        g20Var.e = i4;
        arrayList.add(g20Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            ya.a();
        }
    }

    public final void j(ArrayList arrayList, jf2 jf2Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f20 f20Var = (f20) arrayList.get(size);
            if (k(f20Var, jf2Var) && f20Var.a == null && f20Var.b == null) {
                arrayList.remove(f20Var);
            }
        }
    }

    public final boolean k(f20 f20Var, jf2 jf2Var) {
        if (f20Var.b == jf2Var) {
            f20Var.b = null;
        } else {
            if (f20Var.a != jf2Var) {
                return false;
            }
            f20Var.a = null;
        }
        View view = jf2Var.a;
        View view2 = jf2Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(jf2Var);
        return true;
    }

    public final void l(jf2 jf2Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        jf2Var.a.animate().setInterpolator(s);
        d(jf2Var);
    }
}
