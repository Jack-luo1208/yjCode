package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ac implements Iterator, n81 {
    public int h;
    public int i;
    public boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public ac(int i) {
        this.h = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ac(fc fcVar, int i) {
        this(fcVar.j);
        this.k = i;
        switch (i) {
            case 1:
                this.l = fcVar;
                this(fcVar.j);
                break;
            default:
                this.l = fcVar;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ac(jc jcVar) {
        this(jcVar.j);
        this.k = 2;
        this.l = jcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.h;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.i;
        int i2 = this.k;
        Object obj = this.l;
        switch (i2) {
            case 0:
                f = ((fc) obj).f(i);
                break;
            case 1:
                f = ((fc) obj).i(i);
                break;
            default:
                f = ((jc) obj).i[i];
                break;
        }
        this.i++;
        this.j = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.j) {
            w82.r("Call next() before removing an element.");
            return;
        }
        int i = this.i - 1;
        this.i = i;
        int i2 = this.k;
        Object obj = this.l;
        switch (i2) {
            case 0:
                ((fc) obj).g(i);
                break;
            case 1:
                ((fc) obj).g(i);
                break;
            default:
                ((jc) obj).c(i);
                break;
        }
        this.h--;
        this.j = false;
    }
}
