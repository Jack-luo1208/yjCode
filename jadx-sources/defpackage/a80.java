package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a80 implements Closeable, Flushable {
    public final long h;
    public final File i;
    public final File j;
    public final File k;
    public long l;
    public qd2 m;
    public final LinkedHashMap n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public long v;
    public final l13 w;
    public final z70 x;
    public final File y;
    public static final gh2 z = new gh2("[a-z0-9_-]{1,120}");
    public static final String A = "CLEAN";
    public static final String B = "DIRTY";
    public static final String C = "REMOVE";
    public static final String D = "READ";

    public a80(File file, long j, n13 n13Var) {
        n13Var.getClass();
        this.y = file;
        this.h = j;
        this.n = new LinkedHashMap(0, 0.75f, true);
        this.w = n13Var.e();
        this.x = new z70(0, this, st2.o(new StringBuilder(), ka3.g, " Cache"));
        if (j <= 0) {
            ya.i("maxSize <= 0");
            throw null;
        }
        this.i = new File(file, "journal");
        this.j = new File(file, "journal.tmp");
        this.k = new File(file, "journal.bkp");
    }

    public static void O(String str) {
        if (z.b(str)) {
            return;
        }
        ya.u("keys must match regex [a-z0-9_-]{1,120}: \"", str);
    }

    public final void D() {
        ks1 ks1Var = ks1.l;
        ks1Var.e(this.j);
        Iterator it = this.n.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            x70 x70Var = (x70) next;
            int i = 0;
            if (x70Var.f == null) {
                while (i < 2) {
                    this.l += x70Var.a[i];
                    i++;
                }
            } else {
                x70Var.f = null;
                while (i < 2) {
                    ks1Var.e((File) x70Var.b.get(i));
                    ks1Var.e((File) x70Var.c.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void J() {
        File file = this.i;
        file.getClass();
        rd2 rd2Var = new rd2(new jd(new FileInputStream(file), k33.d));
        try {
            String v = rd2Var.v(Long.MAX_VALUE);
            String v2 = rd2Var.v(Long.MAX_VALUE);
            String v3 = rd2Var.v(Long.MAX_VALUE);
            String v4 = rd2Var.v(Long.MAX_VALUE);
            String v5 = rd2Var.v(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(v) || !"1".equals(v2) || !a21.h(String.valueOf(201105), v3) || !a21.h(String.valueOf(2), v4) || v5.length() > 0) {
                throw new IOException("unexpected journal header: [" + v + ", " + v2 + ", " + v4 + ", " + v5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    K(rd2Var.v(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.o = i - this.n.size();
                    if (rd2Var.q()) {
                        this.m = y();
                    } else {
                        L();
                    }
                    rd2Var.close();
                    return;
                }
            }
        } finally {
        }
    }

    public final void K(String str) {
        String substring;
        int J0 = yx2.J0(str, ' ', 0, 6);
        if (J0 == -1) {
            ya.t("unexpected journal line: ".concat(str));
            return;
        }
        int i = J0 + 1;
        int J02 = yx2.J0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.n;
        if (J02 == -1) {
            substring = str.substring(i);
            String str2 = C;
            if (J0 == str2.length() && gy2.D0(str, str2, false)) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, J02);
        }
        x70 x70Var = (x70) linkedHashMap.get(substring);
        if (x70Var == null) {
            x70Var = new x70(this, substring);
            linkedHashMap.put(substring, x70Var);
        }
        if (J02 != -1) {
            String str3 = A;
            if (J0 == str3.length() && gy2.D0(str, str3, false)) {
                List Y0 = yx2.Y0(str.substring(J02 + 1), new char[]{' '}, 6);
                x70Var.d = true;
                x70Var.f = null;
                int size = Y0.size();
                x70Var.j.getClass();
                if (size != 2) {
                    w82.j("unexpected journal line: ", Y0);
                    return;
                }
                try {
                    int size2 = Y0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        x70Var.a[i2] = Long.parseLong((String) Y0.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    w82.j("unexpected journal line: ", Y0);
                    return;
                }
            }
        }
        if (J02 == -1) {
            String str4 = B;
            if (J0 == str4.length() && gy2.D0(str, str4, false)) {
                x70Var.f = new gr0(this, x70Var);
                return;
            }
        }
        if (J02 == -1) {
            String str5 = D;
            if (J0 == str5.length() && gy2.D0(str, str5, false)) {
                return;
            }
        }
        ya.t("unexpected journal line: ".concat(str));
    }

    public final synchronized void L() {
        id H;
        try {
            qd2 qd2Var = this.m;
            if (qd2Var != null) {
                qd2Var.close();
            }
            File file = this.j;
            file.getClass();
            try {
                H = zk2.H(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                H = zk2.H(file);
            }
            qd2 qd2Var2 = new qd2(H);
            try {
                qd2Var2.B("libcore.io.DiskLruCache");
                qd2Var2.writeByte(10);
                qd2Var2.B("1");
                qd2Var2.writeByte(10);
                qd2Var2.C(201105L);
                qd2Var2.writeByte(10);
                qd2Var2.C(2L);
                qd2Var2.writeByte(10);
                qd2Var2.writeByte(10);
                Iterator it = this.n.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    x70 x70Var = (x70) it.next();
                    if (x70Var.f != null) {
                        qd2Var2.B(B);
                        qd2Var2.writeByte(32);
                        qd2Var2.B(x70Var.i);
                        qd2Var2.writeByte(10);
                    } else {
                        qd2Var2.B(A);
                        qd2Var2.writeByte(32);
                        qd2Var2.B(x70Var.i);
                        for (long j : x70Var.a) {
                            qd2Var2.writeByte(32);
                            qd2Var2.C(j);
                        }
                        qd2Var2.writeByte(10);
                    }
                }
                qd2Var2.close();
                ks1 ks1Var = ks1.l;
                if (ks1Var.h(this.i)) {
                    ks1Var.n(this.i, this.k);
                }
                ks1Var.n(this.j, this.i);
                ks1Var.e(this.k);
                this.m = y();
                this.p = false;
                this.u = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void M(x70 x70Var) {
        qd2 qd2Var;
        String str = x70Var.i;
        if (!this.q) {
            if (x70Var.g > 0 && (qd2Var = this.m) != null) {
                qd2Var.B(B);
                qd2Var.writeByte(32);
                qd2Var.B(str);
                qd2Var.writeByte(10);
                qd2Var.flush();
            }
            if (x70Var.g > 0 || x70Var.f != null) {
                x70Var.e = true;
                return;
            }
        }
        gr0 gr0Var = x70Var.f;
        if (gr0Var != null) {
            gr0Var.i();
        }
        for (int i = 0; i < 2; i++) {
            File file = (File) x70Var.b.get(i);
            file.getClass();
            if (!file.delete() && file.exists()) {
                w82.j("failed to delete ", file);
                return;
            }
            long j = this.l;
            long[] jArr = x70Var.a;
            this.l = j - jArr[i];
            jArr[i] = 0;
        }
        this.o++;
        qd2 qd2Var2 = this.m;
        if (qd2Var2 != null) {
            qd2Var2.B(C);
            qd2Var2.writeByte(32);
            qd2Var2.B(str);
            qd2Var2.writeByte(10);
        }
        this.n.remove(str);
        if (u()) {
            this.w.c(this.x, 0L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        M(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N() {
        /*
            r4 = this;
        L0:
            long r0 = r4.l
            long r2 = r4.h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.LinkedHashMap r0 = r4.n
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            x70 r1 = (defpackage.x70) r1
            boolean r2 = r1.e
            if (r2 != 0) goto L12
            r4.M(r1)
            goto L0
        L26:
            return
        L27:
            r0 = 0
            r4.t = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a80.N():void");
    }

    public final synchronized void b() {
        if (this.s) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.r && !this.s) {
                Collection values = this.n.values();
                values.getClass();
                Object[] array = values.toArray(new x70[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (x70 x70Var : (x70[]) array) {
                    gr0 gr0Var = x70Var.f;
                    if (gr0Var != null) {
                        gr0Var.i();
                    }
                }
                N();
                qd2 qd2Var = this.m;
                qd2Var.getClass();
                qd2Var.close();
                this.m = null;
                this.s = true;
                return;
            }
            this.s = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.r) {
            b();
            N();
            qd2 qd2Var = this.m;
            qd2Var.getClass();
            qd2Var.flush();
        }
    }

    public final synchronized void j(gr0 gr0Var, boolean z2) {
        x70 x70Var = (x70) gr0Var.j;
        if (!a21.h(x70Var.f, gr0Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z2 && !x70Var.d) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) gr0Var.i;
                zArr.getClass();
                if (!zArr[i]) {
                    gr0Var.e();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                File file = (File) x70Var.c.get(i);
                file.getClass();
                if (!file.exists()) {
                    gr0Var.e();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            File file2 = (File) x70Var.c.get(i2);
            if (!z2 || x70Var.e) {
                file2.getClass();
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                ks1 ks1Var = ks1.l;
                if (ks1Var.h(file2)) {
                    File file3 = (File) x70Var.b.get(i2);
                    ks1Var.n(file2, file3);
                    long j = x70Var.a[i2];
                    long length = file3.length();
                    x70Var.a[i2] = length;
                    this.l = (this.l - j) + length;
                }
            }
        }
        x70Var.f = null;
        if (x70Var.e) {
            M(x70Var);
            return;
        }
        this.o++;
        qd2 qd2Var = this.m;
        qd2Var.getClass();
        if (!x70Var.d && !z2) {
            this.n.remove(x70Var.i);
            qd2Var.B(C);
            qd2Var.writeByte(32);
            qd2Var.B(x70Var.i);
            qd2Var.writeByte(10);
            qd2Var.flush();
            if (this.l <= this.h || u()) {
                this.w.c(this.x, 0L);
            }
        }
        x70Var.d = true;
        qd2Var.B(A);
        qd2Var.writeByte(32);
        qd2Var.B(x70Var.i);
        for (long j2 : x70Var.a) {
            qd2Var.writeByte(32);
            qd2Var.C(j2);
        }
        qd2Var.writeByte(10);
        if (z2) {
            long j3 = this.v;
            this.v = 1 + j3;
            x70Var.h = j3;
        }
        qd2Var.flush();
        if (this.l <= this.h) {
        }
        this.w.c(this.x, 0L);
    }

    public final synchronized gr0 m(String str, long j) {
        str.getClass();
        r();
        b();
        O(str);
        x70 x70Var = (x70) this.n.get(str);
        if (j != -1 && (x70Var == null || x70Var.h != j)) {
            return null;
        }
        if ((x70Var != null ? x70Var.f : null) != null) {
            return null;
        }
        if (x70Var != null && x70Var.g != 0) {
            return null;
        }
        if (!this.t && !this.u) {
            qd2 qd2Var = this.m;
            qd2Var.getClass();
            qd2Var.B(B);
            qd2Var.writeByte(32);
            qd2Var.B(str);
            qd2Var.writeByte(10);
            qd2Var.flush();
            if (this.p) {
                return null;
            }
            if (x70Var == null) {
                x70Var = new x70(this, str);
                this.n.put(str, x70Var);
            }
            gr0 gr0Var = new gr0(this, x70Var);
            x70Var.f = gr0Var;
            return gr0Var;
        }
        this.w.c(this.x, 0L);
        return null;
    }

    public final synchronized y70 n(String str) {
        str.getClass();
        r();
        b();
        O(str);
        x70 x70Var = (x70) this.n.get(str);
        if (x70Var == null) {
            return null;
        }
        y70 a = x70Var.a();
        if (a == null) {
            return null;
        }
        this.o++;
        qd2 qd2Var = this.m;
        qd2Var.getClass();
        qd2Var.B(D);
        qd2Var.writeByte(32);
        qd2Var.B(str);
        qd2Var.writeByte(10);
        if (u()) {
            this.w.c(this.x, 0L);
        }
        return a;
    }

    public final synchronized void r() {
        id H;
        boolean z2;
        try {
            byte[] bArr = ka3.a;
            if (this.r) {
                return;
            }
            ks1 ks1Var = ks1.l;
            if (ks1Var.h(this.k)) {
                boolean h = ks1Var.h(this.i);
                File file = this.k;
                if (h) {
                    ks1Var.e(file);
                } else {
                    ks1Var.n(file, this.i);
                }
            }
            File file2 = this.k;
            file2.getClass();
            file2.getClass();
            try {
                H = zk2.H(file2);
            } catch (FileNotFoundException unused) {
                file2.getParentFile().mkdirs();
                H = zk2.H(file2);
            }
            try {
                try {
                    ks1Var.e(file2);
                    H.close();
                    z2 = true;
                } catch (IOException unused2) {
                    H.close();
                    ks1Var.e(file2);
                    z2 = false;
                }
                this.q = z2;
                File file3 = this.i;
                file3.getClass();
                if (file3.exists()) {
                    try {
                        J();
                        D();
                        this.r = true;
                        return;
                    } catch (IOException e) {
                        ox1 ox1Var = ox1.a;
                        ox1 ox1Var2 = ox1.a;
                        String str = "DiskLruCache " + this.y + " is corrupt: " + e.getMessage() + ", removing";
                        ox1Var2.getClass();
                        ox1.i(str, 5, e);
                        try {
                            close();
                            ks1.l.g(this.y);
                            this.s = false;
                        } catch (Throwable th) {
                            this.s = false;
                            throw th;
                        }
                    }
                }
                L();
                this.r = true;
            } finally {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean u() {
        int i = this.o;
        return i >= 2000 && i >= this.n.size();
    }

    public final qd2 y() {
        id idVar;
        File file = this.i;
        file.getClass();
        try {
            idVar = new id(new FileOutputStream(file, true), 1, new k33());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            idVar = new id(new FileOutputStream(file, true), 1, new k33());
        }
        return new qd2(new oh0(idVar, new v70(1, this)));
    }
}
