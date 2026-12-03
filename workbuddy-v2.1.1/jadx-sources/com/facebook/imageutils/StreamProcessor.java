package com.facebook.imageutils;

import defpackage.ya;
import java.io.InputStream;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imageutils/StreamProcessor;", "", "Ljava/io/InputStream;", "stream", "", "numBytes", "", "isLittleEndian", "readPackedInt", "(Ljava/io/InputStream;IZ)I", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class StreamProcessor {
    public static final StreamProcessor INSTANCE = new StreamProcessor();

    public static final int readPackedInt(InputStream stream, int numBytes, boolean isLittleEndian) {
        int i;
        stream.getClass();
        int i2 = 0;
        for (int i3 = 0; i3 < numBytes; i3++) {
            int read = stream.read();
            if (read == -1) {
                ya.t("no more bytes");
                return 0;
            }
            if (isLittleEndian) {
                i = (read & 255) << (i3 * 8);
            } else {
                i2 <<= 8;
                i = read & 255;
            }
            i2 |= i;
        }
        return i2;
    }
}
