package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kt0 implements Iterator, n81 {
    public Object h;
    public int i = -2;
    public final /* synthetic */ ta0 j;

    public kt0(ta0 ta0Var) {
        this.j = ta0Var;
    }

    public final void c() {
        Object invoke;
        int i = this.i;
        ta0 ta0Var = this.j;
        if (i == -2) {
            invoke = ((jr0) ta0Var.b).invoke();
        } else {
            Function1 function1 = ta0Var.c;
            Object obj = this.h;
            obj.getClass();
            invoke = function1.invoke(obj);
        }
        this.h = invoke;
        this.i = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.i < 0) {
            c();
        }
        return this.i == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.i < 0) {
            c();
        }
        if (this.i == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.h;
        obj.getClass();
        this.i = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
