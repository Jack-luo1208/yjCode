package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sa0 implements Iterator, n81 {
    public final /* synthetic */ int h;
    public final Iterator i;
    public int j;
    public Object k;
    public final /* synthetic */ zp2 l;

    public sa0(bl0 bl0Var) {
        this.h = 1;
        this.l = bl0Var;
        this.i = bl0Var.a.iterator();
        this.j = -1;
    }

    public sa0(qk0 qk0Var) {
        this.h = 2;
        this.l = qk0Var;
        this.i = ((zp2) qk0Var.b).iterator();
    }

    public sa0(ta0 ta0Var) {
        this.h = 0;
        this.l = ta0Var;
        this.i = ((zp2) ta0Var.b).iterator();
        this.j = -1;
    }

    public sa0(ta0 ta0Var, byte b) {
        this.h = 3;
        this.l = ta0Var;
        this.i = ((zp2) ta0Var.b).iterator();
        this.j = -1;
    }

    public void c() {
        Object next;
        bl0 bl0Var = (bl0) this.l;
        do {
            Iterator it = this.i;
            if (!it.hasNext()) {
                this.j = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) bl0Var.c.invoke(next)).booleanValue() != bl0Var.b);
        this.k = next;
        this.j = 1;
    }

    public void d() {
        Iterator it = this.i;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((ta0) this.l).c.invoke(next)).booleanValue()) {
                this.j = 1;
                this.k = next;
                return;
            }
        }
        this.j = 0;
    }

    public void f() {
        Object next;
        do {
            Iterator it = this.i;
            if (!it.hasNext()) {
                this.j = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((ta0) this.l).c.invoke(next)).booleanValue());
        this.k = next;
        this.j = 1;
    }

    public boolean g() {
        Iterator it;
        Iterator it2 = (Iterator) this.k;
        if (it2 != null && it2.hasNext()) {
            this.j = 1;
            return true;
        }
        do {
            Iterator it3 = this.i;
            if (!it3.hasNext()) {
                this.j = 2;
                this.k = null;
                return false;
            }
            Object next = it3.next();
            qk0 qk0Var = (qk0) this.l;
            it = (Iterator) ((Function1) qk0Var.d).invoke(((Function1) qk0Var.c).invoke(next));
        } while (!it.hasNext());
        this.k = it;
        this.j = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.h) {
            case 0:
                if (this.j == -1) {
                    f();
                }
                return this.j == 1 || this.i.hasNext();
            case 1:
                if (this.j == -1) {
                    c();
                }
                return this.j == 1;
            case 2:
                int i = this.j;
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                return g();
            default:
                if (this.j == -1) {
                    d();
                }
                return this.j == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.h) {
            case 0:
                if (this.j == -1) {
                    f();
                }
                if (this.j != 1) {
                    return this.i.next();
                }
                Object obj = this.k;
                this.k = null;
                this.j = 0;
                return obj;
            case 1:
                if (this.j == -1) {
                    c();
                }
                if (this.j == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.k;
                this.k = null;
                this.j = -1;
                return obj2;
            case 2:
                int i = this.j;
                if (i == 2) {
                    throw new NoSuchElementException();
                }
                if (i == 0 && !g()) {
                    throw new NoSuchElementException();
                }
                this.j = 0;
                Iterator it = (Iterator) this.k;
                it.getClass();
                return it.next();
            default:
                if (this.j == -1) {
                    d();
                }
                if (this.j == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.k;
                this.k = null;
                this.j = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
