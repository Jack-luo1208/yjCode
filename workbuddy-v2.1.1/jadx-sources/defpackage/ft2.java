package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ft2 extends l0 {
    public static final /* synthetic */ int j = 0;
    public Object h;
    public int i;

    public ft2(int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (defpackage.f73.f(r2).add(r7) == false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.AbstractCollection, java.util.Collection, java.util.LinkedHashSet] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean add(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.i
            r1 = 1
            if (r0 != 0) goto L8
            r6.h = r7
            goto L69
        L8:
            java.lang.Object r2 = r6.h
            r3 = 0
            if (r0 != r1) goto L1d
            boolean r0 = defpackage.a21.h(r2, r7)
            if (r0 == 0) goto L14
            goto L68
        L14:
            java.lang.Object r0 = r6.h
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r7}
            r6.h = r7
            goto L69
        L1d:
            r4 = 5
            if (r0 >= r4) goto L5b
            r2.getClass()
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            boolean r0 = defpackage.mc.b0(r7, r2)
            if (r0 == 0) goto L2c
            goto L68
        L2c:
            int r0 = r6.i
            r4 = 4
            if (r0 != r4) goto L4f
            int r0 = r2.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            int r4 = r0.length
            int r4 = defpackage.uj1.j0(r4)
            r2.<init>(r4)
            int r4 = r0.length
        L41:
            if (r3 >= r4) goto L4b
            r5 = r0[r3]
            r2.add(r5)
            int r3 = r3 + 1
            goto L41
        L4b:
            r2.add(r7)
            goto L58
        L4f:
            int r0 = r0 + r1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            int r0 = r2.length
            int r0 = r0 - r1
            r2[r0] = r7
        L58:
            r6.h = r2
            goto L69
        L5b:
            r2.getClass()
            java.util.Set r0 = defpackage.f73.f(r2)
            boolean r7 = r0.add(r7)
            if (r7 != 0) goto L69
        L68:
            return r3
        L69:
            int r7 = r6.i
            int r7 = r7 + r1
            r6.i = r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft2.add(java.lang.Object):boolean");
    }

    @Override // defpackage.l0
    public final int c() {
        return this.i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.h = null;
        this.i = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (c() == 0) {
            return false;
        }
        if (c() == 1) {
            return a21.h(this.h, obj);
        }
        int c = c();
        Object obj2 = this.h;
        if (c < 5) {
            obj2.getClass();
            return mc.b0(obj, (Object[]) obj2);
        }
        obj2.getClass();
        return ((Set) obj2).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.i;
        if (i == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        Object obj = this.h;
        if (i == 1) {
            return new dq2(1, obj);
        }
        if (i < 5) {
            obj.getClass();
            return new et2((Object[]) obj);
        }
        obj.getClass();
        return f73.f(obj).iterator();
    }
}
