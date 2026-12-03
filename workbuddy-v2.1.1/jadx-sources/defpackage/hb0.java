package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hb0 implements b80 {
    public final int a;
    public final sy2 b;
    public final String c;
    public final is1 d;
    public volatile m9 e;

    public hb0(int i, e10 e10Var, String str, is1 is1Var) {
        this.a = i;
        this.d = is1Var;
        this.b = e10Var;
        this.c = str;
        Object obj = null;
        this.e = new m9(obj, 26, obj);
    }

    @Override // defpackage.b80
    public final Collection a() {
        return i().a();
    }

    @Override // defpackage.b80
    public final th0 b(String str, ds2 ds2Var) {
        return i().b(str, ds2Var);
    }

    @Override // defpackage.b80
    public final boolean c(String str, ds2 ds2Var) {
        return i().c(str, ds2Var);
    }

    @Override // defpackage.b80
    public final void d() {
        try {
            i().d();
        } catch (IOException e) {
            wg0.e(hb0.class, "purgeUnexpectedResources", e);
        }
    }

    @Override // defpackage.b80
    public final void e() {
        i().e();
    }

    @Override // defpackage.b80
    public final rz f(String str, Object obj) {
        return i().f(str, obj);
    }

    @Override // defpackage.b80
    public final long g(o10 o10Var) {
        return i().g(o10Var);
    }

    public final void h() {
        File file = new File((File) this.b.get(), this.c);
        try {
            wa2.H(file);
            String absolutePath = file.getAbsolutePath();
            wg0.a.getClass();
            if (js1.k(3)) {
                js1.n(hb0.class.getSimpleName(), 3, wg0.k("Created cache directory %s", absolutePath));
            }
            this.e = new m9(file, 26, new c5(file, this.a, this.d));
        } catch (rk0 e) {
            this.d.getClass();
            throw e;
        }
    }

    public final synchronized b80 i() {
        b80 b80Var;
        File file;
        m9 m9Var = this.e;
        if (((b80) m9Var.i) == null || (file = (File) m9Var.j) == null || !file.exists()) {
            if (((b80) this.e.i) != null && ((File) this.e.j) != null) {
                bq1.n((File) this.e.j);
            }
            h();
        }
        b80Var = (b80) this.e.i;
        b80Var.getClass();
        return b80Var;
    }

    @Override // defpackage.b80
    public final boolean isExternal() {
        try {
            return i().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // defpackage.b80
    public final long remove(String str) {
        return i().remove(str);
    }
}
