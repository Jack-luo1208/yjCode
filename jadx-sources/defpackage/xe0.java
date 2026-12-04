package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class xe0 implements Runnable, Comparable, o80 {
    private volatile Object _heap;
    public long h;
    public int i;

    @Override // defpackage.o80
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                kc0 kc0Var = jo0.b;
                if (obj == kc0Var) {
                    return;
                }
                ye0 ye0Var = obj instanceof ye0 ? (ye0) obj : null;
                if (ye0Var != null) {
                    synchronized (ye0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof z23 ? (z23) obj2 : null) != null) {
                            ye0Var.b(this.i);
                        }
                    }
                }
                this._heap = kc0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, ye0 ye0Var, ze0 ze0Var) {
        synchronized (this) {
            if (this._heap == jo0.b) {
                return 2;
            }
            synchronized (ye0Var) {
                try {
                    xe0[] xe0VarArr = ye0Var.a;
                    xe0 xe0Var = xe0VarArr != null ? xe0VarArr[0] : null;
                    if (ze0.n.get(ze0Var) == 1) {
                        return 1;
                    }
                    if (xe0Var == null) {
                        ye0Var.c = j;
                    } else {
                        long j2 = xe0Var.h;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - ye0Var.c > 0) {
                            ye0Var.c = j;
                        }
                    }
                    long j3 = this.h;
                    long j4 = ye0Var.c;
                    if (j3 - j4 < 0) {
                        this.h = j4;
                    }
                    ye0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.h - ((xe0) obj).h;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(ye0 ye0Var) {
        if (this._heap != jo0.b) {
            this._heap = ye0Var;
        } else {
            ya.i("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.h + ']';
    }
}
