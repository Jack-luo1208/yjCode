package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t30 implements Iterator, n81 {
    public int h = -1;
    public int i;
    public int j;
    public z01 k;
    public int l;
    public final /* synthetic */ u30 m;

    public t30(u30 u30Var) {
        this.m = u30Var;
        int l = a21.l(0, 0, u30Var.a.length());
        this.i = l;
        this.j = l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r7 < r4) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r8 = this;
            u30 r0 = r8.m
            java.lang.CharSequence r1 = r0.a
            int r2 = r8.j
            r3 = 0
            if (r2 >= 0) goto Lf
            r8.h = r3
            r0 = 0
            r8.k = r0
            return
        Lf:
            int r4 = r0.b
            r5 = -1
            r6 = 1
            if (r4 <= 0) goto L1c
            int r7 = r8.l
            int r7 = r7 + r6
            r8.l = r7
            if (r7 >= r4) goto L22
        L1c:
            int r4 = r1.length()
            if (r2 <= r4) goto L36
        L22:
            z01 r0 = new z01
            int r2 = r8.i
            r1.getClass()
            int r1 = r1.length()
            int r1 = r1 - r6
            r0.<init>(r2, r1, r6)
            r8.k = r0
            r8.j = r5
            goto L7b
        L36:
            kotlin.jvm.functions.Function2 r0 = r0.c
            int r2 = r8.j
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.invoke(r1, r2)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 != 0) goto L5a
            z01 r0 = new z01
            int r2 = r8.i
            r1.getClass()
            int r1 = r1.length()
            int r1 = r1 - r6
            r0.<init>(r2, r1, r6)
            r8.k = r0
            r8.j = r5
            goto L7b
        L5a:
            java.lang.Object r1 = r0.h
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.i
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r2 = r8.i
            z01 r2 = defpackage.a21.d0(r2, r1)
            r8.k = r2
            int r1 = r1 + r0
            r8.i = r1
            if (r0 != 0) goto L78
            r3 = r6
        L78:
            int r1 = r1 + r3
            r8.j = r1
        L7b:
            r8.h = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t30.c():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.h == -1) {
            c();
        }
        return this.h == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.h == -1) {
            c();
        }
        if (this.h == 0) {
            throw new NoSuchElementException();
        }
        z01 z01Var = this.k;
        z01Var.getClass();
        this.k = null;
        this.h = -1;
        return z01Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
