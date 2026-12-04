package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.SparseArray;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d10 implements yc1 {
    public static final byte[] n = {-1, -39};
    public final /* synthetic */ int h = 3;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public /* synthetic */ d10() {
    }

    public d10(g43 g43Var, g43 g43Var2, gp1 gp1Var, ArrayList arrayList) {
        this.j = g43Var;
        this.k = g43Var2;
        this.l = gp1Var;
        this.m = arrayList;
        this.i = g43Var;
    }

    public d10(ly1 ly1Var, ks1 ks1Var, yh yhVar, xr0 xr0Var) {
        ks1Var.getClass();
        this.i = ly1Var;
        this.j = ks1Var;
        this.k = yhVar;
        this.l = xr0Var;
        this.m = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
    }

    public d10(px1 px1Var, c5 c5Var, Bitmap.Config config, gq2 gq2Var) {
        config.getClass();
        this.i = px1Var;
        this.j = c5Var;
        this.k = config;
        this.l = gq2Var;
        this.m = new SparseArray();
    }

    public d10(yb3 yb3Var, b32 b32Var, b40 b40Var, Integer num, String str) {
        b32Var.getClass();
        this.i = yb3Var;
        this.j = b32Var;
        this.k = b40Var;
        this.l = num;
        this.m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.BitmapFactory.Options a(int r4, java.io.InputStream r5, android.graphics.Bitmap.Config r6) {
        /*
            r3 = this;
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r0.inSampleSize = r4
            r4 = 1
            r0.inJustDecodeBounds = r4
            java.lang.Object r3 = r3.j
            ks1 r3 = (defpackage.ks1) r3
            r3.getClass()
            r0.inDither = r4
            int r3 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            r2 = 0
            if (r3 < r1) goto L22
            android.graphics.Bitmap$Config r3 = defpackage.vz.c()
            if (r6 != r3) goto L22
            r3 = r4
            goto L23
        L22:
            r3 = r2
        L23:
            if (r3 != 0) goto L27
            r0.inPreferredConfig = r6
        L27:
            r0.inMutable = r4
            if (r3 == 0) goto L2d
            r0.inMutable = r2
        L2d:
            if (r5 == 0) goto L41
            r4 = 0
            android.graphics.BitmapFactory.decodeStream(r5, r4, r0)
            int r5 = r0.outWidth
            r1 = -1
            if (r5 == r1) goto L3d
            int r5 = r0.outHeight
            if (r5 == r1) goto L3d
            goto L41
        L3d:
            defpackage.w82.a()
            return r4
        L41:
            if (r3 == 0) goto L45
            r0.inPreferredConfig = r6
        L45:
            r0.inJustDecodeBounds = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d10.a(int, java.io.InputStream, android.graphics.Bitmap$Config):android.graphics.BitmapFactory$Options");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070 A[Catch: Error -> 0x0079, RuntimeException -> 0x007b, IllegalArgumentException -> 0x007d, TRY_LEAVE, TryCatch #4 {Error -> 0x0079, IllegalArgumentException -> 0x007d, RuntimeException -> 0x007b, blocks: (B:15:0x0068, B:17:0x0070, B:20:0x0089, B:33:0x00a2, B:34:0x00a8), top: B:14:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap b(java.io.InputStream r10, android.graphics.BitmapFactory.Options r11, android.graphics.ColorSpace r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.i
            ly1 r0 = (defpackage.ly1) r0
            java.lang.Object r1 = r9.k
            yh r1 = (defpackage.yh) r1
            int r2 = r11.outWidth
            int r3 = r11.outHeight
            java.lang.Object r4 = r9.j
            ks1 r4 = (defpackage.ks1) r4
            r4.getClass()
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 26
            r6 = 0
            if (r4 < r5) goto L2d
            java.lang.Object r7 = r9.m
            com.facebook.imagepipeline.platform.PreverificationHelper r7 = (com.facebook.imagepipeline.platform.PreverificationHelper) r7
            if (r7 == 0) goto L2d
            android.graphics.Bitmap$Config r8 = r11.inPreferredConfig
            boolean r7 = r7.shouldUseHardwareBitmapConfig(r8)
            r8 = 1
            if (r7 != r8) goto L2d
            r9 = 0
            r11.inMutable = r9
            goto L54
        L2d:
            if (r1 == 0) goto L54
            java.lang.Object r9 = r9.l
            xr0 r9 = (defpackage.xr0) r9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r9 = r9.f(r2, r3, r11)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r9 = r1.get(r9)
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 == 0) goto L4e
            goto L55
        L4e:
            java.lang.String r9 = "BitmapPool.get returned null"
            defpackage.ya.v(r9)
            return r6
        L54:
            r9 = r6
        L55:
            r11.inBitmap = r9
            if (r4 < r5) goto L68
            if (r12 != 0) goto L65
            defpackage.q1.C()
            android.graphics.ColorSpace r12 = defpackage.q1.k()
            r12.getClass()
        L65:
            defpackage.q1.v(r11, r12)
        L68:
            java.lang.Object r12 = r0.b()     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            java.nio.ByteBuffer r12 = (java.nio.ByteBuffer) r12     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            if (r12 != 0) goto L7f
            yz r12 = defpackage.r00.a     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            r12 = 16384(0x4000, float:2.2959E-41)
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.allocate(r12)     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            goto L7f
        L79:
            r10 = move-exception
            goto La9
        L7b:
            r10 = move-exception
            goto Lb1
        L7d:
            r11 = move-exception
            goto Lb9
        L7f:
            byte[] r2 = r12.array()     // Catch: java.lang.Throwable -> La1
            r11.inTempStorage = r2     // Catch: java.lang.Throwable -> La1
            android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeStream(r10, r6, r11)     // Catch: java.lang.Throwable -> La1
            r0.a(r12)     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            if (r9 == 0) goto La0
            if (r9 == r11) goto La0
            if (r1 == 0) goto L95
            r1.a(r9)
        L95:
            if (r11 == 0) goto L9a
            r11.recycle()
        L9a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>()
            throw r9
        La0:
            return r11
        La1:
            r11 = move-exception
            r12.getClass()     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            r0.a(r12)     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
            throw r11     // Catch: java.lang.Error -> L79 java.lang.RuntimeException -> L7b java.lang.IllegalArgumentException -> L7d
        La9:
            if (r9 == 0) goto Lb0
            if (r1 == 0) goto Lb0
            r1.a(r9)
        Lb0:
            throw r10
        Lb1:
            if (r9 == 0) goto Lb8
            if (r1 == 0) goto Lb8
            r1.a(r9)
        Lb8:
            throw r10
        Lb9:
            if (r9 == 0) goto Lc0
            if (r1 == 0) goto Lc0
            r1.a(r9)
        Lc0:
            r10.reset()     // Catch: java.io.IOException -> Lcb
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeStream(r10)     // Catch: java.io.IOException -> Lcb
            if (r9 == 0) goto Lca
            return r9
        Lca:
            throw r11     // Catch: java.io.IOException -> Lcb
        Lcb:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d10.b(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.ColorSpace):android.graphics.Bitmap");
    }

    @Override // defpackage.yc1
    public void g() {
        ((g43) this.j).g();
        g43 g43Var = (g43) this.k;
        ((HashMap) g43Var.j).put((gp1) this.l, new u6((l6) us.x0((ArrayList) this.m)));
    }

    @Override // defpackage.yc1
    public void h(gp1 gp1Var, oq oqVar) {
        ((g43) this.i).h(gp1Var, oqVar);
    }

    @Override // defpackage.yc1
    public zc1 i(gp1 gp1Var) {
        return ((g43) this.i).i(gp1Var);
    }

    @Override // defpackage.yc1
    public void j(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
        ((g43) this.i).j(gp1Var, lqVar, gp1Var2);
    }

    @Override // defpackage.yc1
    public void l(gp1 gp1Var, Object obj) {
        ((g43) this.i).l(gp1Var, obj);
    }

    @Override // defpackage.yc1
    public yc1 n(lq lqVar, gp1 gp1Var) {
        return ((g43) this.i).n(lqVar, gp1Var);
    }

    public String toString() {
        String str;
        switch (this.h) {
            case 4:
                String str2 = (String) this.m;
                StringBuilder sb = new StringBuilder("since ");
                sb.append((yb3) this.i);
                sb.append(' ');
                sb.append((b40) this.k);
                Integer num = (Integer) this.l;
                if (num != null) {
                    str = " error " + num;
                } else {
                    str = "";
                }
                sb.append(str);
                sb.append(str2 != null ? ": ".concat(str2) : "");
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
