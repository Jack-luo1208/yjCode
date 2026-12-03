package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nj1 extends pj1 implements Iterator, n81 {
    public final /* synthetic */ int l;

    public nj1(qj1 qj1Var, int i) {
        this.l = i;
        qj1Var.getClass();
        this.k = qj1Var;
        this.i = -1;
        this.j = qj1Var.o;
        h();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.l) {
            case 0:
                d();
                int i = this.h;
                qj1 qj1Var = (qj1) this.k;
                if (i >= qj1Var.m) {
                    throw new NoSuchElementException();
                }
                this.h = i + 1;
                this.i = i;
                oj1 oj1Var = new oj1(qj1Var, i);
                h();
                return oj1Var;
            case 1:
                d();
                int i2 = this.h;
                qj1 qj1Var2 = (qj1) this.k;
                if (i2 >= qj1Var2.m) {
                    throw new NoSuchElementException();
                }
                this.h = i2 + 1;
                this.i = i2;
                Object obj = qj1Var2.h[i2];
                h();
                return obj;
            default:
                d();
                int i3 = this.h;
                qj1 qj1Var3 = (qj1) this.k;
                if (i3 >= qj1Var3.m) {
                    throw new NoSuchElementException();
                }
                this.h = i3 + 1;
                this.i = i3;
                Object[] objArr = qj1Var3.i;
                objArr.getClass();
                Object obj2 = objArr[this.i];
                h();
                return obj2;
        }
    }
}
