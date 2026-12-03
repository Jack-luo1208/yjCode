package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l20 extends jf0 {
    public static final l20 i;
    public dy h;

    static {
        int i2 = p13.c;
        int i3 = p13.d;
        long j = p13.e;
        String str = p13.a;
        l20 l20Var = new l20();
        l20Var.h = new dy(i2, i3, j, str);
        i = l20Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        dy.m(this.h, runnable, 6);
    }

    @Override // defpackage.xx
    public final void dispatchYield(vx vxVar, Runnable runnable) {
        dy.m(this.h, runnable, 2);
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i2, String str) {
        fr0.b(i2);
        return i2 >= p13.c ? str != null ? new jp1(this, str) : this : super.limitedParallelism(i2, str);
    }

    @Override // defpackage.xx
    public final String toString() {
        return "Dispatchers.Default";
    }
}
