package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class lf {
    public boolean a;

    public final synchronized void a() {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            b();
        } catch (Exception e) {
            i(e);
        }
    }

    public abstract void b();

    public final synchronized void c(Throwable th) {
        try {
            if (this.a) {
                return;
            }
            this.a = true;
            if (th == null) {
                try {
                    th = new Throwable("null throwable");
                } catch (Exception e) {
                    i(e);
                }
            }
            d(th);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void d(Throwable th);

    public final synchronized void e(int i, Object obj) {
        if (this.a) {
            return;
        }
        this.a = (i & 1) == 1;
        try {
            f(i, obj);
        } catch (Exception e) {
            i(e);
        }
    }

    public abstract void f(int i, Object obj);

    public final synchronized void g(float f) {
        if (this.a) {
            return;
        }
        try {
            h(f);
        } catch (Exception e) {
            i(e);
        }
    }

    public abstract void h(float f);

    public final void i(Exception exc) {
        Class<?> cls = getClass();
        wg0.a.getClass();
        if (js1.k(6)) {
            js1.m(6, cls.getSimpleName(), "unhandled exception", exc);
        }
    }
}
