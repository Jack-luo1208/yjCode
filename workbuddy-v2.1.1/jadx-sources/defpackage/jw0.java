package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jw0 implements vt2 {
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final uk m;

    public jw0(uk ukVar) {
        ukVar.getClass();
        this.m = ukVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        int i;
        int readInt;
        ikVar.getClass();
        do {
            int i2 = this.k;
            uk ukVar = this.m;
            if (i2 == 0) {
                ukVar.skip(this.l);
                this.l = 0;
                if ((this.i & 4) == 0) {
                    i = this.j;
                    int s = ka3.s(ukVar);
                    this.k = s;
                    this.h = s;
                    int readByte = ukVar.readByte() & 255;
                    this.i = ukVar.readByte() & 255;
                    Logger logger = kw0.k;
                    if (logger.isLoggable(Level.FINE)) {
                        nl nlVar = yv0.a;
                        logger.fine(yv0.a(true, this.j, this.h, readByte, this.i));
                    }
                    readInt = ukVar.readInt() & Integer.MAX_VALUE;
                    this.j = readInt;
                    if (readByte != 9) {
                        throw new IOException(readByte + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long read = ukVar.read(ikVar, Math.min(8192L, i2));
                if (read != -1) {
                    this.k -= (int) read;
                    return read;
                }
            }
            return -1L;
        } while (readInt == i);
        ya.t("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.m.timeout();
    }
}
