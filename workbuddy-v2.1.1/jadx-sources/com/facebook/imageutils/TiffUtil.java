package com.facebook.imageutils;

import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/facebook/imageutils/TiffUtil;", "", "", "orientation", "getAutoRotateAngleFromOrientation", "(I)I", "Ljava/io/InputStream;", "stream", "length", "readOrientationFromTIFF", "(Ljava/io/InputStream;I)I", "TIFF_BYTE_ORDER_BIG_END", "I", "TIFF_BYTE_ORDER_LITTLE_END", "TIFF_TAG_ORIENTATION", "TIFF_TYPE_SHORT", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TiffUtil {
    public static final TiffUtil INSTANCE = new TiffUtil();
    public static final int TIFF_BYTE_ORDER_BIG_END = 1296891946;
    public static final int TIFF_BYTE_ORDER_LITTLE_END = 1229531648;
    public static final int TIFF_TAG_ORIENTATION = 274;
    public static final int TIFF_TYPE_SHORT = 3;

    public static final int getAutoRotateAngleFromOrientation(int orientation) {
        if (orientation == 0 || orientation == 1) {
            return 0;
        }
        if (orientation == 3) {
            return 180;
        }
        if (orientation != 6) {
            return orientation != 8 ? 0 : 270;
        }
        return 90;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int readOrientationFromTIFF(java.io.InputStream r9, int r10) {
        /*
            r9.getClass()
            com.facebook.imageutils.TiffUtil r0 = com.facebook.imageutils.TiffUtil.INSTANCE
            r0.getClass()
            r0 = 1
            r1 = 0
            r2 = 4
            r3 = 8
            if (r10 > r3) goto L13
        Lf:
            r10 = r1
            r4 = r10
            r6 = r4
            goto L40
        L13:
            int r4 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r2, r1)
            java.lang.Class<com.facebook.imageutils.TiffUtil> r5 = com.facebook.imageutils.TiffUtil.class
            r6 = 1229531648(0x49492a00, float:823968.0)
            if (r4 == r6) goto L29
            r7 = 1296891946(0x4d4d002a, float:2.14958752E8)
            if (r4 == r7) goto L29
            java.lang.String r10 = "Invalid TIFF header"
            defpackage.wg0.f(r10, r5)
            goto Lf
        L29:
            if (r4 != r6) goto L2d
            r4 = r0
            goto L2e
        L2d:
            r4 = r1
        L2e:
            int r6 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r2, r4)
            int r10 = r10 + (-8)
            if (r6 < r3) goto L3a
            int r7 = r6 + (-8)
            if (r7 <= r10) goto L40
        L3a:
            java.lang.String r10 = "Invalid offset"
            defpackage.wg0.f(r10, r5)
            r10 = r1
        L40:
            int r6 = r6 - r3
            if (r10 == 0) goto L92
            if (r6 <= r10) goto L46
            goto L92
        L46:
            long r7 = (long) r6
            r9.skip(r7)
            int r10 = r10 - r6
            r3 = 14
            r5 = 2
            if (r10 >= r3) goto L52
        L50:
            r7 = r1
            goto L74
        L52:
            int r3 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r5, r4)
            int r10 = r10 + (-2)
        L58:
            int r6 = r3 + (-1)
            if (r3 <= 0) goto L50
            r3 = 12
            if (r10 < r3) goto L50
            int r3 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r5, r4)
            int r7 = r10 + (-2)
            r8 = 274(0x112, float:3.84E-43)
            if (r3 != r8) goto L6b
            goto L74
        L6b:
            r7 = 10
            r9.skip(r7)
            int r10 = r10 + (-12)
            r3 = r6
            goto L58
        L74:
            com.facebook.imageutils.TiffUtil r10 = com.facebook.imageutils.TiffUtil.INSTANCE
            r10.getClass()
            r10 = 10
            if (r7 >= r10) goto L7e
            goto L92
        L7e:
            int r10 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r5, r4)
            r3 = 3
            if (r10 == r3) goto L86
            goto L92
        L86:
            int r10 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r2, r4)
            if (r10 == r0) goto L8d
            goto L92
        L8d:
            int r9 = com.facebook.imageutils.StreamProcessor.readPackedInt(r9, r5, r4)
            return r9
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imageutils.TiffUtil.readOrientationFromTIFF(java.io.InputStream, int):int");
    }
}
