package defpackage;

import java.io.Closeable;
import java.util.Random;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hg3 implements Closeable {
    public final ik h;
    public final ik i;
    public boolean j;
    public cn1 k;
    public final byte[] l;
    public final fk m;
    public final tk n;
    public final Random o;
    public final boolean p;
    public final boolean q;
    public final long r;

    public hg3(tk tkVar, Random random, boolean z, boolean z2, long j) {
        tkVar.getClass();
        this.n = tkVar;
        this.o = random;
        this.p = z;
        this.q = z2;
        this.r = j;
        this.h = new ik();
        this.i = tkVar.c();
        this.l = new byte[4];
        this.m = new fk();
    }

    public final void b(nl nlVar, int i) {
        if (this.j) {
            ya.t("closed");
            return;
        }
        int c = nlVar.c();
        if (c > 125) {
            ya.i("Payload size must be less than or equal to 125");
            return;
        }
        ik ikVar = this.i;
        ikVar.O(i | 128);
        ikVar.O(c | 128);
        byte[] bArr = this.l;
        bArr.getClass();
        this.o.nextBytes(bArr);
        int i2 = 0;
        ikVar.m1write(bArr, 0, bArr.length);
        if (c > 0) {
            long j = ikVar.i;
            ikVar.N(nlVar);
            fk fkVar = this.m;
            fkVar.getClass();
            ikVar.u(fkVar);
            fkVar.n(j);
            int length = bArr.length;
            do {
                byte[] bArr2 = fkVar.l;
                int i3 = fkVar.m;
                int i4 = fkVar.n;
                if (bArr2 != null) {
                    while (i3 < i4) {
                        int i5 = i2 % length;
                        bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i5]);
                        i3++;
                        i2 = i5 + 1;
                    }
                }
            } while (fkVar.j() != -1);
            fkVar.close();
        }
        this.n.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cn1 cn1Var = this.k;
        if (cn1Var != null) {
            cn1Var.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(defpackage.nl r22, int r23) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg3.j(nl, int):void");
    }
}
