package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class yi2 implements Closeable {
    public final InputStream b() {
        return r().e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ka3.c(r());
    }

    public final byte[] j() {
        long m = m();
        if (m > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + m);
        }
        uk r = r();
        try {
            byte[] p = r.p();
            r.close();
            int length = p.length;
            if (m == -1 || m == length) {
                return p;
            }
            throw new IOException("Content-Length (" + m + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public abstract long m();

    public abstract fl1 n();

    public abstract uk r();

    public final String u() {
        Charset charset;
        uk r = r();
        try {
            fl1 n = n();
            if (n == null || (charset = n.a(zo.a)) == null) {
                charset = zo.a;
            }
            String I = r.I(ka3.r(r, charset));
            r.close();
            return I;
        } finally {
        }
    }
}
