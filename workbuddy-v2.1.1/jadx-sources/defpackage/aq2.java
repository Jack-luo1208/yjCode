package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class aq2 implements Iterator, pw, n81 {
    public int h;
    public Object i;
    public Iterator j;
    public pw k;

    public final RuntimeException f() {
        int i = this.h;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.h);
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return xc0.h;
    }

    public final Object h(pc pcVar, vc vcVar) {
        Object obj;
        Iterator it = pcVar.iterator();
        boolean hasNext = ((aq2) it).hasNext();
        fy fyVar = fy.h;
        if (hasNext) {
            this.j = it;
            this.h = 2;
            this.k = vcVar;
            obj = fyVar;
        } else {
            obj = Unit.INSTANCE;
        }
        return obj == fyVar ? obj : Unit.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw f();
                }
                Iterator it = this.j;
                it.getClass();
                if (it.hasNext()) {
                    this.h = 2;
                    return true;
                }
                this.j = null;
            }
            this.h = 5;
            pw pwVar = this.k;
            pwVar.getClass();
            this.k = null;
            pwVar.resumeWith(Unit.INSTANCE);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.h = 1;
            Iterator it = this.j;
            it.getClass();
            return it.next();
        }
        if (i != 3) {
            throw f();
        }
        this.h = 0;
        Object obj = this.i;
        this.i = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        f73.f0(obj);
        this.h = 4;
    }
}
