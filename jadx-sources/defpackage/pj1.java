package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pj1 {
    public int h;
    public int i;
    public int j;
    public Object k;

    public pj1() {
        if (j43.a == null) {
            j43.a = new j43();
        }
    }

    public int c(int i) {
        if (i < this.j) {
            return ((ByteBuffer) this.k).getShort(this.i + i);
        }
        return 0;
    }

    public void d() {
        if (((qj1) this.k).o != this.j) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object f(View view);

    public abstract void g(View view, Object obj);

    public void h() {
        while (true) {
            int i = this.h;
            qj1 qj1Var = (qj1) this.k;
            if (i >= qj1Var.m || qj1Var.j[i] >= 0) {
                return;
            } else {
                this.h = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.h < ((qj1) this.k).m;
    }

    public void j(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.i) {
            g(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.i) {
            tag = f(view);
        } else {
            tag = view.getTag(this.h);
            if (!((Class) this.k).isInstance(tag)) {
                tag = null;
            }
        }
        if (k(tag, obj)) {
            j1 e = tc3.e(view);
            if (e == null) {
                e = new j1();
            }
            tc3.p(view, e);
            view.setTag(this.h, obj);
            tc3.j(view, this.j);
        }
    }

    public abstract boolean k(Object obj, Object obj2);

    public void remove() {
        qj1 qj1Var = (qj1) this.k;
        d();
        if (this.i == -1) {
            w82.r("Call next() before removing element from the iterator.");
            return;
        }
        qj1Var.f();
        qj1Var.o(this.i);
        this.i = -1;
        this.j = qj1Var.o;
    }
}
