package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rj1 extends l0 {
    public final /* synthetic */ int h;
    public final qj1 i;

    public /* synthetic */ rj1(qj1 qj1Var, int i) {
        this.h = i;
        this.i = qj1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.h) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.h;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.l0
    public final int c() {
        switch (this.h) {
        }
        return this.i.p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.h) {
            case 0:
                this.i.clear();
                break;
            default:
                this.i.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.h;
        qj1 qj1Var = this.i;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                qj1Var.getClass();
                int k = qj1Var.k(entry.getKey());
                if (k < 0) {
                    return false;
                }
                Object[] objArr = qj1Var.i;
                objArr.getClass();
                return a21.h(objArr[k], entry.getValue());
            default:
                return qj1Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.h) {
            case 0:
                collection.getClass();
                return this.i.h(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.h) {
        }
        return this.i.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.h;
        qj1 qj1Var = this.i;
        switch (i) {
            case 0:
                qj1Var.getClass();
                return new nj1(qj1Var, 0);
            default:
                qj1Var.getClass();
                return new nj1(qj1Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.h;
        qj1 qj1Var = this.i;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    qj1Var.getClass();
                    qj1Var.f();
                    int k = qj1Var.k(entry.getKey());
                    if (k >= 0) {
                        Object[] objArr = qj1Var.i;
                        objArr.getClass();
                        if (a21.h(objArr[k], entry.getValue())) {
                            qj1Var.o(k);
                            break;
                        }
                    }
                }
                break;
            default:
                qj1Var.f();
                int k2 = qj1Var.k(obj);
                if (k2 >= 0) {
                    qj1Var.o(k2);
                    break;
                } else {
                    break;
                }
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.h;
        qj1 qj1Var = this.i;
        collection.getClass();
        switch (i) {
            case 0:
                qj1Var.f();
                break;
            default:
                qj1Var.f();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.h;
        qj1 qj1Var = this.i;
        collection.getClass();
        switch (i) {
            case 0:
                qj1Var.f();
                break;
            default:
                qj1Var.f();
                break;
        }
        return super.retainAll(collection);
    }
}
