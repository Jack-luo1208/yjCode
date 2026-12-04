package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ky1 {
    public final int a;
    public final mt0 b;

    public ky1(mt0 mt0Var) {
        aq1.l(true);
        this.a = 16384;
        this.b = mt0Var;
    }

    public final void a(InputStream inputStream, OutputStream outputStream) {
        mt0 mt0Var = this.b;
        int i = this.a;
        byte[] bArr = (byte[]) mt0Var.get(i);
        while (true) {
            try {
                int read = inputStream.read(bArr, 0, i);
                if (read == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, read);
                }
            } finally {
                mt0Var.a(bArr);
            }
        }
    }
}
