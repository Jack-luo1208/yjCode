package defpackage;

import java.lang.ref.SoftReference;
import java.util.LinkedList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jt1 extends ck {
    public LinkedList d;

    @Override // defpackage.ck
    public final void a(Object obj) {
        it1 it1Var = (it1) this.d.poll();
        if (it1Var == null) {
            it1Var = new it1();
            it1Var.a = null;
            it1Var.b = null;
            it1Var.c = null;
        }
        it1Var.a = new SoftReference(obj);
        it1Var.b = new SoftReference(obj);
        it1Var.c = new SoftReference(obj);
        this.b.add(it1Var);
    }

    @Override // defpackage.ck
    public final Object b() {
        it1 it1Var = (it1) this.b.poll();
        it1Var.getClass();
        SoftReference softReference = it1Var.a;
        Object obj = softReference == null ? null : softReference.get();
        SoftReference softReference2 = it1Var.a;
        if (softReference2 != null) {
            softReference2.clear();
            it1Var.a = null;
        }
        SoftReference softReference3 = it1Var.b;
        if (softReference3 != null) {
            softReference3.clear();
            it1Var.b = null;
        }
        SoftReference softReference4 = it1Var.c;
        if (softReference4 != null) {
            softReference4.clear();
            it1Var.c = null;
        }
        this.d.add(it1Var);
        return obj;
    }
}
