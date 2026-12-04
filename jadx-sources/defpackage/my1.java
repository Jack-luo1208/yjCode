package defpackage;

import androidx.core.util.Pools$SimplePool;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class my1 extends Pools$SimplePool {
    public final Object c;

    public my1(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, defpackage.ly1
    public final boolean a(Object obj) {
        boolean a;
        obj.getClass();
        synchronized (this.c) {
            a = super.a(obj);
        }
        return a;
    }

    @Override // androidx.core.util.Pools$SimplePool, defpackage.ly1
    public final Object b() {
        Object b;
        synchronized (this.c) {
            b = super.b();
        }
        return b;
    }
}
