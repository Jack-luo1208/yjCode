package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bh1 extends nx2 {
    public final /* synthetic */ xy0 m;
    public final /* synthetic */ ch1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(ch1 ch1Var, lf lfVar, qz1 qz1Var, tf tfVar, xy0 xy0Var) {
        super(lfVar, qz1Var, tfVar, "LocalExifThumbnailProducer");
        this.n = ch1Var;
        this.m = xy0Var;
    }

    @Override // defpackage.nx2
    public final void b(Object obj) {
        ed0.j((ed0) obj);
    }

    @Override // defpackage.nx2
    public final Map c(Object obj) {
        return gz0.a("createdThumbnail", Boolean.toString(((ed0) obj) != null));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003e A[Catch: IOException -> 0x000f, StackOverflowError -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x000f, StackOverflowError -> 0x004c, blocks: (B:37:0x0011, B:39:0x001c, B:41:0x0022, B:42:0x0028, B:49:0x0034, B:46:0x003e), top: B:36:0x0011 }] */
    @Override // defpackage.nx2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d() {
        /*
            r6 = this;
            xy0 r0 = r6.m
            android.net.Uri r0 = r0.b
            ch1 r6 = r6.n
            android.content.ContentResolver r1 = r6.c
            java.lang.String r2 = defpackage.ha3.a(r1, r0)
            r3 = 0
            if (r2 != 0) goto L11
        Lf:
            r0 = r3
            goto L54
        L11:
            java.io.File r4 = new java.io.File     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            r4.<init>(r2)     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            boolean r5 = r4.exists()     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            if (r5 == 0) goto L28
            boolean r4 = r4.canRead()     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            if (r4 == 0) goto L28
            android.media.ExifInterface r0 = new android.media.ExifInterface     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            r0.<init>(r2)     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            goto L54
        L28:
            java.lang.String r2 = defpackage.ha3.b(r0)     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            java.lang.String r4 = "content"
            boolean r2 = r4.equals(r2)     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            if (r2 == 0) goto L3b
            java.lang.String r2 = "r"
            android.content.res.AssetFileDescriptor r0 = r1.openAssetFileDescriptor(r0, r2)     // Catch: java.io.IOException -> Lf java.io.FileNotFoundException -> L3b java.lang.StackOverflowError -> L4c
            goto L3c
        L3b:
            r0 = r3
        L3c:
            if (r0 == 0) goto Lf
            java.io.FileDescriptor r1 = r0.getFileDescriptor()     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            android.media.ExifInterface r2 = new android.media.ExifInterface     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            r2.<init>(r1)     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            r0.close()     // Catch: java.io.IOException -> Lf java.lang.StackOverflowError -> L4c
            r0 = r2
            goto L54
        L4c:
            java.lang.Class<ch1> r0 = defpackage.ch1.class
            java.lang.String r1 = "StackOverflowError in ExifInterface constructor"
            defpackage.wg0.f(r1, r0)
            goto Lf
        L54:
            if (r0 == 0) goto Ld9
            boolean r1 = r0.hasThumbnail()
            if (r1 != 0) goto L5e
            goto Ld9
        L5e:
            byte[] r1 = r0.getThumbnail()
            r1.getClass()
            jp0 r6 = r6.b
            r6.getClass()
            am1 r2 = new am1
            java.lang.Object r6 = r6.i
            yl1 r6 = (defpackage.yl1) r6
            int r4 = r1.length
            r2.<init>(r6, r4)
            int r6 = r1.length     // Catch: java.lang.Throwable -> Lce java.io.IOException -> Ld0
            r4 = 0
            r2.write(r1, r4, r6)     // Catch: java.lang.Throwable -> Lce java.io.IOException -> Ld0
            zl1 r6 = r2.j()     // Catch: java.lang.Throwable -> Lce java.io.IOException -> Ld0
            r2.close()
            jy1 r1 = new jy1
            r1.<init>(r6)
            android.util.Pair r1 = com.facebook.imageutils.BitmapUtil.decodeDimensions(r1)
            java.lang.String r2 = "Orientation"
            java.lang.String r0 = r0.getAttribute(r2)
            r0.getClass()
            int r0 = java.lang.Integer.parseInt(r0)
            int r0 = com.facebook.imageutils.JfifUtil.getAutoRotateAngleFromOrientation(r0)
            r2 = -1
            if (r1 == 0) goto La6
            java.lang.Object r3 = r1.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto La7
        La6:
            r3 = r2
        La7:
            if (r1 == 0) goto Lb1
            java.lang.Object r1 = r1.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r2 = r1.intValue()
        Lb1:
            j10 r6 = defpackage.j10.J(r6)
            ed0 r1 = new ed0     // Catch: java.lang.Throwable -> Lc9
            r1.<init>(r6)     // Catch: java.lang.Throwable -> Lc9
            r6.close()
            gy0 r6 = defpackage.z10.a
            r1.i = r6
            r1.j = r0
            r1.l = r3
            r1.m = r2
            r3 = r1
            goto Ld9
        Lc9:
            r0 = move-exception
            defpackage.j10.n(r6)
            throw r0
        Lce:
            r6 = move-exception
            goto Ld5
        Ld0:
            r6 = move-exception
            defpackage.zk2.B(r6)     // Catch: java.lang.Throwable -> Lce
            throw r3     // Catch: java.lang.Throwable -> Lce
        Ld5:
            r2.close()
            throw r6
        Ld9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.d():java.lang.Object");
    }
}
