package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tt {
    public final Object a;
    public final nn b;
    public final xr0 c;
    public final Object d;
    public final Throwable e;

    public tt(Object obj, nn nnVar, xr0 xr0Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = nnVar;
        this.c = xr0Var;
        this.d = obj2;
        this.e = th;
    }

    public /* synthetic */ tt(Object obj, nn nnVar, xr0 xr0Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : nnVar, (i & 4) != 0 ? null : xr0Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static tt a(tt ttVar, nn nnVar, Throwable th, int i) {
        Object obj = ttVar.a;
        if ((i & 2) != 0) {
            nnVar = ttVar.b;
        }
        nn nnVar2 = nnVar;
        xr0 xr0Var = ttVar.c;
        Object obj2 = ttVar.d;
        if ((i & 16) != 0) {
            th = ttVar.e;
        }
        return new tt(obj, nnVar2, xr0Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt)) {
            return false;
        }
        tt ttVar = (tt) obj;
        return a21.h(this.a, ttVar.a) && a21.h(this.b, ttVar.b) && a21.h(this.c, ttVar.c) && a21.h(this.d, ttVar.d) && a21.h(this.e, ttVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        nn nnVar = this.b;
        int hashCode2 = (hashCode + (nnVar == null ? 0 : nnVar.hashCode())) * 31;
        xr0 xr0Var = this.c;
        int hashCode3 = (hashCode2 + (xr0Var == null ? 0 : xr0Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }
}
