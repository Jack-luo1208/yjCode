package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.SparseArray;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gr0 implements qh {
    public boolean h;
    public final Object i;
    public final Object j;
    public Object k;

    public gr0(a80 a80Var, x70 x70Var) {
        boolean[] zArr;
        this.k = a80Var;
        this.j = x70Var;
        if (x70Var.d) {
            zArr = null;
        } else {
            a80Var.getClass();
            zArr = new boolean[2];
        }
        this.i = zArr;
    }

    public gr0(d5 d5Var, boolean z, tw2 tw2Var) {
        this.i = d5Var;
        this.j = tw2Var;
        this.h = z;
        Paint paint = new Paint();
        this.k = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public gr0(ie ieVar) {
        ieVar.getClass();
        this.i = (e10) ieVar.j;
        this.j = new s5(this);
        this.k = (ks1) ieVar.k;
        this.h = ieVar.i;
    }

    public gr0(l lVar, boolean z) {
        this.i = lVar;
        this.h = z;
        this.j = new SparseArray();
    }

    @Override // defpackage.qh
    public synchronized boolean a(int i) {
        boolean containsKey;
        l lVar = (l) this.i;
        ky kyVar = (ky) lVar.j;
        i5 i5Var = new i5((w5) lVar.i, i);
        xi1 xi1Var = (xi1) kyVar;
        synchronized (xi1Var) {
            i9 i9Var = xi1Var.i;
            synchronized (i9Var) {
                containsKey = ((LinkedHashMap) i9Var.d).containsKey(i5Var);
            }
        }
        return containsKey;
    }

    @Override // defpackage.qh
    public synchronized j10 b() {
        return ks1.b(j10.m((j10) this.k));
    }

    @Override // defpackage.qh
    public synchronized void c(int i, j10 j10Var) {
        j10 j10Var2;
        j10Var.getClass();
        try {
            hz0 hz0Var = hz0.d;
            int i2 = k10.p;
            j10Var2 = j10.J(new k10(j10Var, hz0Var, 0, 0));
            if (j10Var2 == null) {
                j10.n(j10Var2);
                return;
            }
            try {
                l lVar = (l) this.i;
                j10 a = ((xi1) ((ky) lVar.j)).a(new i5((w5) lVar.i, i), j10Var2, (tw2) lVar.k);
                if (j10.D(a)) {
                    j10.n((j10) ((SparseArray) this.j).get(i));
                    ((SparseArray) this.j).put(i, a);
                    wg0.l(gr0.class, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.j);
                }
                j10Var2.close();
            } catch (Throwable th) {
                th = th;
                j10.n(j10Var2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j10Var2 = null;
        }
    }

    @Override // defpackage.qh
    public synchronized void clear() {
        try {
            j10.n((j10) this.k);
            this.k = null;
            int size = ((SparseArray) this.j).size();
            int i = 0;
            while (true) {
                SparseArray sparseArray = (SparseArray) this.j;
                if (i < size) {
                    j10.n((j10) sparseArray.valueAt(i));
                    i++;
                } else {
                    sparseArray.clear();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.qh
    public synchronized void d(int i, j10 j10Var) {
        j10 j10Var2;
        j10Var.getClass();
        m(i);
        try {
            hz0 hz0Var = hz0.d;
            int i2 = k10.p;
            j10Var2 = j10.J(new k10(j10Var, hz0Var, 0, 0));
            if (j10Var2 != null) {
                try {
                    j10.n((j10) this.k);
                    l lVar = (l) this.i;
                    this.k = ((xi1) ((ky) lVar.j)).a(new i5((w5) lVar.i, i), j10Var2, (tw2) lVar.k);
                } catch (Throwable th) {
                    th = th;
                    j10.n(j10Var2);
                    throw th;
                }
            }
            j10.n(j10Var2);
        } catch (Throwable th2) {
            th = th2;
            j10Var2 = null;
        }
    }

    public void e() {
        synchronized (((a80) this.k)) {
            try {
                if (this.h) {
                    throw new IllegalStateException("Check failed.");
                }
                if (a21.h(((x70) this.j).f, this)) {
                    ((a80) this.k).j(this, false);
                }
                this.h = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qh
    public synchronized j10 f() {
        if (!this.h) {
            return null;
        }
        return ks1.b(((l) this.i).t());
    }

    @Override // defpackage.qh
    public synchronized j10 g(int i) {
        l lVar;
        lVar = (l) this.i;
        return ks1.b(((xi1) ((ky) lVar.j)).get(new i5((w5) lVar.i, i)));
    }

    public void h() {
        synchronized (((a80) this.k)) {
            try {
                if (this.h) {
                    throw new IllegalStateException("Check failed.");
                }
                if (a21.h(((x70) this.j).f, this)) {
                    ((a80) this.k).j(this, true);
                }
                this.h = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i() {
        x70 x70Var = (x70) this.j;
        if (a21.h(x70Var.f, this)) {
            a80 a80Var = (a80) this.k;
            if (a80Var.q) {
                a80Var.j(this, false);
            } else {
                x70Var.e = true;
            }
        }
    }

    public boolean j(f5 f5Var) {
        Rect rect = ((d5) this.i).d;
        return f5Var.a == 0 && f5Var.b == 0 && f5Var.c == rect.width() && f5Var.d == rect.height();
    }

    public boolean k(int i) {
        if (i != 0) {
            f5[] f5VarArr = ((d5) this.i).g;
            f5 f5Var = f5VarArr[i];
            f5 f5Var2 = f5VarArr[i - 1];
            f5Var.getClass();
            if (f5Var2.e != 2 || !j(f5Var2)) {
                return false;
            }
        }
        return true;
    }

    public rs2 l(int i) {
        id H;
        synchronized (((a80) this.k)) {
            try {
                if (this.h) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!a21.h(((x70) this.j).f, this)) {
                    return new zh();
                }
                if (!((x70) this.j).d) {
                    boolean[] zArr = (boolean[]) this.i;
                    zArr.getClass();
                    zArr[i] = true;
                }
                File file = (File) ((x70) this.j).c.get(i);
                try {
                    ((a80) this.k).getClass();
                    file.getClass();
                    try {
                        H = zk2.H(file);
                    } catch (FileNotFoundException unused) {
                        file.getParentFile().mkdirs();
                        H = zk2.H(file);
                    }
                    return new oh0(H, new v70(0, this));
                } catch (FileNotFoundException unused2) {
                    return new zh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void m(int i) {
        j10 j10Var = (j10) ((SparseArray) this.j).get(i);
        if (j10Var != null) {
            ((SparseArray) this.j).delete(i);
            j10Var.close();
            wg0.l(gr0.class, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n(int r14, android.graphics.Bitmap r15) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr0.n(int, android.graphics.Bitmap):void");
    }
}
