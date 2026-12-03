package defpackage;

import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ig3 {
    public static final byte[] a = a("RIFF");
    public static final byte[] b = a("WEBP");
    public static final byte[] c = a("VP8 ");
    public static final byte[] d = a("VP8L");
    public static final byte[] e = a("VP8X");

    public static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e2) {
            w82.l("ASCII not found!", e2);
            return null;
        }
    }

    public static boolean b(int i, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length + i <= bArr.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2 + i] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }
}
