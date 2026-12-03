package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c5 implements b80 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;
    public final Object e;

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|2|3|(3:5|6|(7:8|9|(4:11|(1:13)|14|15)|17|18|14|15))|22|9|(0)|17|18|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r5 = (defpackage.is1) r3.d;
        java.util.Objects.toString(r4);
        r5.getClass();
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c5(java.io.File r4, int r5, defpackage.is1 r6) {
        /*
            r3 = this;
            r6.getClass()
            r3.<init>()
            r3.b = r4
            java.io.File r0 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L24
            r0.getClass()     // Catch: java.lang.Throwable -> L24
            java.lang.String r4 = r4.getCanonicalPath()     // Catch: java.lang.Throwable -> L24
            r4.getClass()     // Catch: java.lang.Throwable -> L24
            boolean r4 = defpackage.yx2.F0(r4, r0)     // Catch: java.lang.Throwable -> L24
            if (r4 == 0) goto L24
            r4 = 1
            goto L25
        L24:
            r4 = 0
        L25:
            r3.a = r4
            java.io.File r4 = new java.io.File
            java.lang.Object r0 = r3.b
            java.io.File r0 = (java.io.File) r0
            r1 = 100
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r2 = "v2"
            java.lang.Object[] r5 = new java.lang.Object[]{r2, r1, r5}
            r1 = 3
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            r1 = 0
            java.lang.String r2 = "%s.ols%d.%d"
            java.lang.String r5 = java.lang.String.format(r1, r2, r5)
            r4.<init>(r0, r5)
            r3.c = r4
            r3.d = r6
            java.lang.Object r5 = r3.b
            java.io.File r5 = (java.io.File) r5
            boolean r6 = r5.exists()
            if (r6 != 0) goto L5b
            goto L64
        L5b:
            boolean r6 = r4.exists()
            if (r6 != 0) goto L72
            defpackage.bq1.n(r5)
        L64:
            defpackage.wa2.H(r4)     // Catch: defpackage.rk0 -> L68
            goto L72
        L68:
            java.lang.Object r5 = r3.d
            is1 r5 = (defpackage.is1) r5
            java.util.Objects.toString(r4)
            r5.getClass()
        L72:
            js1 r4 = defpackage.js1.u
            r3.e = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c5.<init>(java.io.File, int, is1):void");
    }

    public c5(qh qhVar, d5 d5Var, boolean z) {
        this.b = qhVar;
        this.c = d5Var;
        this.a = z;
        tw2 tw2Var = new tw2(7, this);
        this.e = tw2Var;
        this.d = new gr0(d5Var, z, tw2Var);
    }

    public c5(vd2 vd2Var, hf0 hf0Var, gf0 gf0Var) {
        hf0Var.getClass();
        this.c = vd2Var;
        this.d = hf0Var;
        this.e = gf0Var;
        this.b = gf0Var.h();
    }

    public c5(yl ylVar, gr0 gr0Var) {
        this.e = ylVar;
        this.d = gr0Var;
        rs2 l = gr0Var.l(1);
        this.b = l;
        this.c = new xl(this, l);
    }

    public static final m9 i(c5 c5Var, File file) {
        m9 m9Var;
        String name = file.getName();
        name.getClass();
        boolean z = false;
        int O0 = yx2.O0(name, '.', 0, 6);
        if (O0 > 0) {
            String substring = name.substring(O0);
            String str = ".cnt".equals(substring) ? ".cnt" : ".tmp".equals(substring) ? ".tmp" : null;
            if (str != null) {
                String substring2 = name.substring(0, O0);
                if (str.equals(".tmp")) {
                    int O02 = yx2.O0(substring2, '.', 0, 6);
                    if (O02 > 0) {
                        substring2 = substring2.substring(0, O02);
                    }
                }
                m9Var = new m9(str, substring2, 24, z);
                if (m9Var != null && new File(c5Var.m((String) m9Var.j)).equals(file.getParentFile())) {
                    return m9Var;
                }
                return null;
            }
        }
        m9Var = null;
        if (m9Var != null) {
            return m9Var;
        }
        return null;
    }

    @Override // defpackage.b80
    public Collection a() {
        m9 m9Var = new m9(this);
        bq1.S((File) this.c, m9Var);
        List unmodifiableList = Collections.unmodifiableList((ArrayList) m9Var.i);
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    @Override // defpackage.b80
    public th0 b(String str, ds2 ds2Var) {
        File l = l(str);
        if (!l.exists()) {
            return null;
        }
        ((js1) this.e).getClass();
        l.setLastModified(System.currentTimeMillis());
        return new th0(l);
    }

    @Override // defpackage.b80
    public boolean c(String str, ds2 ds2Var) {
        str.getClass();
        return l(str).exists();
    }

    @Override // defpackage.b80
    public void d() {
        bq1.S((File) this.b, new xi(1, this));
    }

    @Override // defpackage.b80
    public void e() {
        File[] listFiles = ((File) this.b).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                bq1.n(file);
            }
        }
    }

    @Override // defpackage.b80
    public rz f(String str, Object obj) {
        is1 is1Var = (is1) this.d;
        obj.getClass();
        File file = new File(m(str));
        if (!file.exists()) {
            try {
                wa2.H(file);
            } catch (rk0 e) {
                is1Var.getClass();
                throw e;
            }
        }
        try {
            File createTempFile = File.createTempFile(str.concat("."), ".tmp", file);
            createTempFile.getClass();
            return new rz((Object) this, str, (Object) createTempFile, 10);
        } catch (IOException e2) {
            is1Var.getClass();
            throw e2;
        }
    }

    @Override // defpackage.b80
    public long g(o10 o10Var) {
        o10Var.getClass();
        File file = o10Var.b.a;
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    public void h() {
        synchronized (((yl) this.e)) {
            if (this.a) {
                return;
            }
            this.a = true;
            ((yl) this.e).getClass();
            ka3.c((rs2) this.b);
            try {
                ((gr0) this.d).e();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.b80
    public boolean isExternal() {
        return this.a;
    }

    public IOException j(boolean z, boolean z2, IOException iOException) {
        vd2 vd2Var = (vd2) this.c;
        if (iOException != null) {
            q(iOException);
        }
        return vd2Var.i(this, z2, z, iOException);
    }

    public ef0 k(c9 c9Var, boolean z) {
        this.a = z;
        zh2 zh2Var = (zh2) c9Var.m;
        zh2Var.getClass();
        long contentLength = zh2Var.contentLength();
        return new ef0(this, ((gf0) this.e).f(c9Var, contentLength), contentLength);
    }

    public File l(String str) {
        str.getClass();
        return new File(m(str) + File.separator + str + ".cnt");
    }

    public String m(String str) {
        String valueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        return ((File) this.c) + File.separator + valueOf;
    }

    public xd2 n() {
        vd2 vd2Var = (vd2) this.c;
        if (vd2Var.n) {
            w82.r("Check failed.");
            return null;
        }
        vd2Var.n = true;
        vd2Var.i.j();
        yd2 h = ((gf0) this.e).h();
        h.getClass();
        Socket socket = h.c;
        socket.getClass();
        rd2 rd2Var = h.g;
        rd2Var.getClass();
        qd2 qd2Var = h.h;
        qd2Var.getClass();
        socket.setSoTimeout(0);
        h.k();
        return new xd2(this, rd2Var, qd2Var);
    }

    public wi2 o(boolean z) {
        try {
            wi2 g = ((gf0) this.e).g(z);
            if (g == null) {
                return g;
            }
            g.m = this;
            return g;
        } catch (IOException e) {
            q(e);
            throw e;
        }
    }

    public boolean p(int i, Bitmap bitmap) {
        try {
            ((gr0) this.d).n(i, bitmap);
            return true;
        } catch (IllegalStateException e) {
            wg0.d(c5.class, e, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(i));
            return false;
        }
    }

    public void q(IOException iOException) {
        ((hf0) this.d).b(iOException);
        yd2 h = ((gf0) this.e).h();
        vd2 vd2Var = (vd2) this.c;
        synchronized (h) {
            try {
                if (!(iOException instanceof vx2)) {
                    if (!(h.f != null) || (iOException instanceof qu)) {
                        h.i = true;
                        if (h.l == 0) {
                            yd2.d(vd2Var.v, h.q, iOException);
                            h.k++;
                        }
                    }
                } else if (((vx2) iOException).h == 8) {
                    int i = h.m + 1;
                    h.m = i;
                    if (i > 1) {
                        h.i = true;
                        h.k++;
                    }
                } else if (((vx2) iOException).h != 9 || !vd2Var.s) {
                    h.i = true;
                    h.k++;
                }
            } finally {
            }
        }
    }

    @Override // defpackage.b80
    public long remove(String str) {
        str.getClass();
        File l = l(str);
        if (!l.exists()) {
            return 0L;
        }
        long length = l.length();
        if (l.delete()) {
            return length;
        }
        return -1L;
    }
}
