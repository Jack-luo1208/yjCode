package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sk {
    public final e80 a;
    public final jp0 b;
    public final ky1 c;
    public final Executor d;
    public final Executor e;
    public final ks1 f;
    public final tw2 g;

    /* JADX WARN: Multi-variable type inference failed */
    public sk(e80 e80Var, jp0 jp0Var, ky1 ky1Var, Executor executor, Executor executor2, ks1 ks1Var) {
        e80Var.getClass();
        ky1Var.getClass();
        executor.getClass();
        executor2.getClass();
        ks1Var.getClass();
        this.a = e80Var;
        this.b = jp0Var;
        this.c = ky1Var;
        this.d = executor;
        this.e = executor2;
        this.f = ks1Var;
        tw2 tw2Var = new tw2(0, (boolean) (0 == true ? 1 : 0));
        tw2Var.i = new HashMap();
        this.g = tw2Var;
    }

    public final void a() {
        this.g.u();
        try {
            j13.a(new qk(0, this), this.e).getClass();
        } catch (Exception e) {
            wg0.s(e, "Failed to schedule disk-cache clear", new Object[0]);
            j13.b(e);
        }
    }

    public final boolean b(ds2 ds2Var) {
        tw2 tw2Var = this.g;
        synchronized (tw2Var) {
            if (((HashMap) tw2Var.i).containsKey(ds2Var)) {
                ed0 ed0Var = (ed0) ((HashMap) tw2Var.i).get(ds2Var);
                synchronized (ed0Var) {
                    if (ed0.K(ed0Var)) {
                        return true;
                    }
                    ((HashMap) tw2Var.i).remove(ds2Var);
                    wg0.r(tw2.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(ed0Var)), ds2Var.a, Integer.valueOf(System.identityHashCode(ds2Var)));
                }
            }
            if (this.a.e(ds2Var)) {
                return true;
            }
            ks1 ks1Var = this.f;
            ed0 y = this.g.y(ds2Var);
            if (y != null) {
                y.close();
                wg0.n("Found image for %s in staging area", ds2Var.a, sk.class);
                ks1Var.getClass();
                return true;
            }
            wg0.n("Did not find image for %s in staging area", ds2Var.a, sk.class);
            ks1Var.getClass();
            try {
                return this.a.d(ds2Var);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public final tw2 c(ds2 ds2Var) {
        String str = ds2Var.a;
        ks1 ks1Var = this.f;
        try {
            wg0.n("Disk cache read for %s", str, sk.class);
            th0 b = this.a.b(ds2Var);
            if (b == null) {
                wg0.n("Disk cache miss for %s", str, sk.class);
                ks1Var.getClass();
                return null;
            }
            File file = b.a;
            wg0.n("Found entry in disk cache for %s", str, sk.class);
            ks1Var.getClass();
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                jp0 jp0Var = this.b;
                am1 am1Var = new am1((yl1) jp0Var.i, (int) file.length());
                try {
                    ((ky1) jp0Var.j).a(fileInputStream, am1Var);
                    zl1 j = am1Var.j();
                    fileInputStream.close();
                    wg0.n("Successful read from disk cache for %s", str, sk.class);
                    return new tw2(13, j);
                } finally {
                    am1Var.close();
                }
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
        } catch (IOException e) {
            wg0.s(e, "Exception reading from cache for %s", str);
            ks1Var.getClass();
            throw e;
        }
    }

    public final void d(ds2 ds2Var) {
        ds2Var.getClass();
        this.g.G(ds2Var);
        try {
            j13.a(new pk(this, 0, ds2Var), this.e).getClass();
        } catch (Exception e) {
            wg0.s(e, "Failed to schedule disk-cache remove for %s", ds2Var.a);
            j13.b(e);
        }
    }

    public final void e(gm gmVar, ed0 ed0Var) {
        wg0.n("About to write to disk-cache for key %s", gmVar.c(), sk.class);
        try {
            this.a.f(new rk(ed0Var, this, gmVar), gmVar);
            this.f.getClass();
            wg0.n("Successful disk-cache write for key %s", gmVar.c(), sk.class);
        } catch (IOException e) {
            wg0.s(e, "Failed to write to disk-cache for key %s", gmVar.c());
        }
    }
}
