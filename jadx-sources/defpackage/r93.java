package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r93 extends AbstractList implements RandomAccess, ve1 {
    public final ue1 h;

    public r93(ue1 ue1Var) {
        this.h = ue1Var;
    }

    @Override // defpackage.ve1
    public final ol d(int i) {
        return this.h.d(i);
    }

    @Override // defpackage.ve1
    public final r93 f() {
        return this;
    }

    @Override // defpackage.ve1
    public final void g(ug1 ug1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.h.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        q93 q93Var = new q93();
        q93Var.h = this.h.iterator();
        return q93Var;
    }

    @Override // defpackage.ve1
    public final List j() {
        return Collections.unmodifiableList(this.h.h);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        p93 p93Var = new p93();
        p93Var.h = this.h.listIterator(i);
        return p93Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.size();
    }
}
