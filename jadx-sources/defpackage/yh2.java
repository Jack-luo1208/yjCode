package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yh2 {
    public static xh2 a(String str, fl1 fl1Var) {
        str.getClass();
        Charset charset = zo.a;
        if (fl1Var != null) {
            Pattern pattern = fl1.d;
            Charset a = fl1Var.a(null);
            if (a == null) {
                try {
                    fl1Var = aq1.z(fl1Var + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    fl1Var = null;
                }
            } else {
                charset = a;
            }
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return b(bytes, fl1Var, 0, bytes.length);
    }

    public static xh2 b(byte[] bArr, fl1 fl1Var, int i, int i2) {
        bArr.getClass();
        long length = bArr.length;
        long j = i;
        long j2 = i2;
        byte[] bArr2 = ka3.a;
        if ((j | j2) < 0 || j > length || length - j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new xh2(bArr, fl1Var, i2, i);
    }

    public static xh2 c(yh2 yh2Var, fl1 fl1Var, byte[] bArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        int length = bArr.length;
        yh2Var.getClass();
        bArr.getClass();
        return b(bArr, fl1Var, i, length);
    }

    public static /* synthetic */ xh2 d(yh2 yh2Var, byte[] bArr, fl1 fl1Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            fl1Var = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int length = bArr.length;
        yh2Var.getClass();
        return b(bArr, fl1Var, i, length);
    }
}
