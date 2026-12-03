package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a0 implements sy2 {
    public final /* synthetic */ lx1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ b0 f;

    public a0(b0 b0Var, lx1 lx1Var, String str, Object obj, Object obj2, int i) {
        this.f = b0Var;
        this.a = lx1Var;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = i;
    }

    @Override // defpackage.sy2
    public final Object get() {
        wy0 wy0Var;
        b0 b0Var = this.f;
        lx1 lx1Var = this.a;
        String str = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        int i = this.e;
        xy0 xy0Var = (xy0) obj;
        ry0 ry0Var = ((mx1) b0Var).j;
        int x = st2.x(i);
        if (x == 0) {
            wy0Var = wy0.FULL_FETCH;
        } else if (x == 1) {
            wy0Var = wy0.DISK_CACHE;
        } else {
            if (x != 2) {
                throw new RuntimeException("Cache level" + (i != 1 ? i != 2 ? i != 3 ? "null" : "BITMAP_MEMORY_CACHE" : "DISK_CACHE" : "FULL_FETCH") + "is not supported. ");
            }
            wy0Var = wy0.BITMAP_MEMORY_CACHE;
        }
        wy0 wy0Var2 = wy0Var;
        synchronized (lx1Var) {
        }
        return ry0Var.a(xy0Var, obj2, wy0Var2, null, str);
    }

    public final String toString() {
        rz Q = wu1.Q(this);
        Q.o("request", this.c.toString());
        return Q.toString();
    }
}
