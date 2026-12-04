package com.facebook.imageutils;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/facebook/imageutils/JfifUtil;", "", "", "orientation", "getAutoRotateAngleFromOrientation", "(I)I", "", "jpeg", "getOrientation", "([B)I", "Ljava/io/InputStream;", "inputStream", "(Ljava/io/InputStream;)I", "markerToFind", "", "moveToMarker", "(Ljava/io/InputStream;I)Z", "MARKER_FIRST_BYTE", "I", "MARKER_ESCAPE_BYTE", "MARKER_SOI", "MARKER_TEM", "MARKER_EOI", "MARKER_SOS", "MARKER_APP1", "MARKER_SOFn", "MARKER_RST0", "MARKER_RST7", "APP1_EXIF_MAGIC", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JfifUtil {
    public static final int APP1_EXIF_MAGIC = 1165519206;
    public static final JfifUtil INSTANCE = new JfifUtil();
    public static final int MARKER_APP1 = 225;
    public static final int MARKER_EOI = 217;
    public static final int MARKER_ESCAPE_BYTE = 0;
    public static final int MARKER_FIRST_BYTE = 255;
    public static final int MARKER_RST0 = 208;
    public static final int MARKER_RST7 = 215;
    public static final int MARKER_SOFn = 192;
    public static final int MARKER_SOI = 216;
    public static final int MARKER_SOS = 218;
    public static final int MARKER_TEM = 1;

    public static final int getAutoRotateAngleFromOrientation(int orientation) {
        return TiffUtil.getAutoRotateAngleFromOrientation(orientation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[Catch: IOException -> 0x0037, TRY_LEAVE, TryCatch #0 {IOException -> 0x0037, blocks: (B:3:0x0004, B:5:0x0011, B:7:0x001b, B:14:0x0032), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getOrientation(java.io.InputStream r5) {
        /*
            r5.getClass()
            r0 = 0
            com.facebook.imageutils.JfifUtil r1 = com.facebook.imageutils.JfifUtil.INSTANCE     // Catch: java.io.IOException -> L37
            r1.getClass()     // Catch: java.io.IOException -> L37
            r1 = 225(0xe1, float:3.15E-43)
            boolean r1 = moveToMarker(r5, r1)     // Catch: java.io.IOException -> L37
            if (r1 == 0) goto L2e
            r1 = 2
            int r2 = com.facebook.imageutils.StreamProcessor.readPackedInt(r5, r1, r0)     // Catch: java.io.IOException -> L37
            int r3 = r2 + (-2)
            r4 = 6
            if (r3 <= r4) goto L2e
            r3 = 4
            int r3 = com.facebook.imageutils.StreamProcessor.readPackedInt(r5, r3, r0)     // Catch: java.io.IOException -> L37
            int r1 = com.facebook.imageutils.StreamProcessor.readPackedInt(r5, r1, r0)     // Catch: java.io.IOException -> L37
            int r2 = r2 + (-8)
            r4 = 1165519206(0x45786966, float:3974.5874)
            if (r3 != r4) goto L2e
            if (r1 != 0) goto L2e
            goto L2f
        L2e:
            r2 = r0
        L2f:
            if (r2 != 0) goto L32
            return r0
        L32:
            int r5 = com.facebook.imageutils.TiffUtil.readOrientationFromTIFF(r5, r2)     // Catch: java.io.IOException -> L37
            return r5
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imageutils.JfifUtil.getOrientation(java.io.InputStream):int");
    }

    public static final int getOrientation(byte[] jpeg) {
        return getOrientation(new ByteArrayInputStream(jpeg));
    }

    public static final boolean moveToMarker(InputStream inputStream, int markerToFind) {
        inputStream.getClass();
        while (StreamProcessor.readPackedInt(inputStream, 1, false) == 255) {
            int i = 255;
            while (i == 255) {
                i = StreamProcessor.readPackedInt(inputStream, 1, false);
            }
            if (markerToFind == 192) {
                INSTANCE.getClass();
                switch (i) {
                    case MARKER_SOFn /* 192 */:
                    case 193:
                    case 194:
                    case 195:
                    case 197:
                    case 198:
                    case 199:
                    case 201:
                    case 202:
                    case 203:
                    case 205:
                    case 206:
                    case 207:
                        return true;
                }
            }
            if (i == markerToFind) {
                return true;
            }
            if (i != 1 && i != 216) {
                if (i != 217 && i != 218) {
                    inputStream.skip(StreamProcessor.readPackedInt(inputStream, 2, false) - 2);
                }
                return false;
            }
        }
        return false;
    }
}
