package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vj2 implements Iterator {
    public final Stack h = new Stack();
    public ug1 i;

    public vj2(ol olVar) {
        while (olVar instanceof xj2) {
            xj2 xj2Var = (xj2) olVar;
            this.h.push(xj2Var);
            olVar = xj2Var.j;
        }
        this.i = (ug1) olVar;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ug1 next() {
        ug1 ug1Var;
        ug1 ug1Var2 = this.i;
        if (ug1Var2 == null) {
            throw new NoSuchElementException();
        }
        while (true) {
            Stack stack = this.h;
            if (!stack.isEmpty()) {
                Object obj = ((xj2) stack.pop()).k;
                while (obj instanceof xj2) {
                    xj2 xj2Var = (xj2) obj;
                    stack.push(xj2Var);
                    obj = xj2Var.j;
                }
                ug1Var = (ug1) obj;
                if (ug1Var.i.length != 0) {
                    break;
                }
            } else {
                ug1Var = null;
                break;
            }
        }
        this.i = ug1Var;
        return ug1Var2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
