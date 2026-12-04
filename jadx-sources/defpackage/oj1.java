package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oj1 implements Map.Entry, n81 {
    public final qj1 h;
    public final int i;
    public final int j;

    public oj1(qj1 qj1Var, int i) {
        qj1Var.getClass();
        this.h = qj1Var;
        this.i = i;
        this.j = qj1Var.o;
    }

    public final void c() {
        if (this.h.o != this.j) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a21.h(entry.getKey(), getKey()) && a21.h(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        c();
        return this.h.h[this.i];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        c();
        Object[] objArr = this.h.i;
        objArr.getClass();
        return objArr[this.i];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        c();
        qj1 qj1Var = this.h;
        qj1Var.f();
        Object[] objArr = qj1Var.i;
        if (objArr == null) {
            int length = qj1Var.h.length;
            if (length < 0) {
                ya.i("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            qj1Var.i = objArr;
        }
        int i = this.i;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
