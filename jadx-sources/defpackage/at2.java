package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class at2 implements Iterator {
    public int h = -1;
    public boolean i;
    public Iterator j;
    public final /* synthetic */ xs2 k;

    public at2(xs2 xs2Var) {
        this.k = xs2Var;
    }

    public final Iterator a() {
        if (this.j == null) {
            this.j = this.k.j.entrySet().iterator();
        }
        return this.j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h + 1 < this.k.i.size() || a().hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.i = true;
        int i = this.h + 1;
        this.h = i;
        xs2 xs2Var = this.k;
        return i < xs2Var.i.size() ? (Map.Entry) xs2Var.i.get(this.h) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.i) {
            w82.r("remove() was called before next()");
            return;
        }
        this.i = false;
        int i = xs2.m;
        xs2 xs2Var = this.k;
        xs2Var.b();
        if (this.h >= xs2Var.i.size()) {
            a().remove();
            return;
        }
        int i2 = this.h;
        this.h = i2 - 1;
        xs2Var.f(i2);
    }
}
