package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.view.MenuItem;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class w8 implements qx1, e60 {
    public Object a;
    public Object b;

    public w8(Context context) {
        this.a = context;
    }

    public w8(yh yhVar, ks1 ks1Var, d10 d10Var) {
        this.a = yhVar;
        this.b = d10Var;
        if (yhVar instanceof ya0) {
            ks1Var.getClass();
        }
    }

    public w8(z8 z8Var) {
        this.b = z8Var;
    }

    @Override // defpackage.qx1
    public j10 c(ed0 ed0Var, Bitmap.Config config) {
        boolean z = config != Bitmap.Config.ARGB_8888;
        try {
            InputStream r = ed0Var.r();
            r.getClass();
            d10 d10Var = (d10) this.b;
            InputStream r2 = ed0Var.r();
            int i = ed0Var.n;
            config.getClass();
            Bitmap b = d10Var.b(r, d10Var.a(i, r2, config), null);
            nb0 nb0Var = j10.m;
            if (b == null) {
                return null;
            }
            return j10.K(b, (yh) this.a, nb0Var);
        } catch (RuntimeException e) {
            if (z) {
                return this.c(ed0Var, Bitmap.Config.ARGB_8888);
            }
            throw e;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(2:44|(14:50|6|(1:8)|9|10|11|(1:13)|(2:15|16)|17|18|20|21|22|(2:24|25)(2:27|28)))|10|11|(0)|(0)|17|18|20|21|22|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[Catch: RuntimeException -> 0x008a, TryCatch #3 {RuntimeException -> 0x008a, blocks: (B:11:0x003e, B:13:0x0055, B:15:0x005d, B:21:0x0069, B:22:0x0071, B:27:0x0077, B:34:0x0081, B:35:0x0089, B:38:0x0086, B:31:0x006e, B:18:0x0065), top: B:10:0x003e, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: RuntimeException -> 0x008a, TRY_LEAVE, TryCatch #3 {RuntimeException -> 0x008a, blocks: (B:11:0x003e, B:13:0x0055, B:15:0x005d, B:21:0x0069, B:22:0x0071, B:27:0x0077, B:34:0x0081, B:35:0x0089, B:38:0x0086, B:31:0x006e, B:18:0x0065), top: B:10:0x003e, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[Catch: RuntimeException -> 0x008a, TRY_LEAVE, TryCatch #3 {RuntimeException -> 0x008a, blocks: (B:11:0x003e, B:13:0x0055, B:15:0x005d, B:21:0x0069, B:22:0x0071, B:27:0x0077, B:34:0x0081, B:35:0x0089, B:38:0x0086, B:31:0x006e, B:18:0x0065), top: B:10:0x003e, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // defpackage.qx1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.j10 d(defpackage.ed0 r8, android.graphics.Bitmap.Config r9, int r10, android.graphics.ColorSpace r11) {
        /*
            r7 = this;
            j10 r0 = r8.h
            gy0 r1 = r8.i
            gy0 r2 = defpackage.z10.a
            r3 = 0
            r4 = 1
            if (r1 == r2) goto Lf
            gy0 r2 = defpackage.z10.l
            if (r1 == r2) goto Lf
            goto L2f
        Lf:
            r0.getClass()
            java.lang.Object r0 = r0.u()
            zl1 r0 = (defpackage.zl1) r0
            r1 = 2
            if (r10 >= r1) goto L1c
            goto L31
        L1c:
            int r1 = r10 + (-2)
            byte r1 = r0.j(r1)
            r2 = -1
            if (r1 != r2) goto L31
            int r1 = r10 + (-1)
            byte r0 = r0.j(r1)
            r1 = -39
            if (r0 != r1) goto L31
        L2f:
            r0 = r4
            goto L32
        L31:
            r0 = r3
        L32:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            if (r9 == r1) goto L37
            r3 = r4
        L37:
            java.io.InputStream r1 = r8.r()
            r1.getClass()
            java.lang.Object r2 = r7.b     // Catch: java.lang.RuntimeException -> L8a
            d10 r2 = (defpackage.d10) r2     // Catch: java.lang.RuntimeException -> L8a
            java.io.InputStream r4 = r8.r()     // Catch: java.lang.RuntimeException -> L8a
            int r5 = r8.n     // Catch: java.lang.RuntimeException -> L8a
            int r6 = r8.u()     // Catch: java.lang.RuntimeException -> L8a
            r9.getClass()     // Catch: java.lang.RuntimeException -> L8a
            android.graphics.BitmapFactory$Options r9 = r2.a(r5, r4, r9)     // Catch: java.lang.RuntimeException -> L8a
            if (r6 <= r10) goto L5b
            rf1 r4 = new rf1     // Catch: java.lang.RuntimeException -> L8a
            r4.<init>(r1, r10)     // Catch: java.lang.RuntimeException -> L8a
            r1 = r4
        L5b:
            if (r0 != 0) goto L65
            z03 r0 = new z03     // Catch: java.lang.RuntimeException -> L8a
            byte[] r4 = defpackage.d10.n     // Catch: java.lang.RuntimeException -> L8a
            r0.<init>(r1, r4)     // Catch: java.lang.RuntimeException -> L8a
            r1 = r0
        L65:
            android.graphics.Bitmap r9 = r2.b(r1, r9, r11)     // Catch: java.lang.Throwable -> L80
            r1.close()     // Catch: java.io.IOException -> L6d java.lang.RuntimeException -> L8a
            goto L71
        L6d:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.RuntimeException -> L8a
        L71:
            nb0 r0 = defpackage.j10.m     // Catch: java.lang.RuntimeException -> L8a
            if (r9 != 0) goto L77
            r7 = 0
            goto L7f
        L77:
            java.lang.Object r1 = r7.a     // Catch: java.lang.RuntimeException -> L8a
            yh r1 = (defpackage.yh) r1     // Catch: java.lang.RuntimeException -> L8a
            j10 r7 = defpackage.j10.K(r9, r1, r0)     // Catch: java.lang.RuntimeException -> L8a
        L7f:
            return r7
        L80:
            r9 = move-exception
            r1.close()     // Catch: java.io.IOException -> L85 java.lang.RuntimeException -> L8a
            goto L89
        L85:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.RuntimeException -> L8a
        L89:
            throw r9     // Catch: java.lang.RuntimeException -> L8a
        L8a:
            r9 = move-exception
            if (r3 == 0) goto L94
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888
            j10 r7 = r7.d(r8, r9, r10, r11)
            return r7
        L94:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8.d(ed0, android.graphics.Bitmap$Config, int, android.graphics.ColorSpace):j10");
    }

    public void e() {
        v8 v8Var = (v8) this.a;
        if (v8Var != null) {
            try {
                ((z8) this.b).r.unregisterReceiver(v8Var);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter f();

    public abstract int g();

    public MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof xy2)) {
            return menuItem;
        }
        xy2 xy2Var = (xy2) menuItem;
        if (((cs2) this.b) == null) {
            this.b = new cs2(0);
        }
        MenuItem menuItem2 = (MenuItem) ((cs2) this.b).get(xy2Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        pm1 pm1Var = new pm1((Context) this.a, xy2Var);
        ((cs2) this.b).put(xy2Var, pm1Var);
        return pm1Var;
    }

    public abstract void i();

    public abstract void j();

    public void k() {
        e();
        IntentFilter f = f();
        if (f.countActions() == 0) {
            return;
        }
        if (((v8) this.a) == null) {
            this.a = new v8(this);
        }
        ((z8) this.b).r.registerReceiver((v8) this.a, f);
    }
}
