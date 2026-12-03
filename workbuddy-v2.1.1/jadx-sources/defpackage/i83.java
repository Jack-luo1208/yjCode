package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i83 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final l b;
    public volatile int c = 0;

    public i83(l lVar, int i) {
        this.b = lVar;
        this.a = i;
    }

    public final int a(int i) {
        hn1 b = b();
        int c = b.c(16);
        if (c == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) b.k;
        int i2 = c + b.h;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final hn1 b() {
        ThreadLocal threadLocal = d;
        hn1 hn1Var = (hn1) threadLocal.get();
        if (hn1Var == null) {
            hn1Var = new hn1();
            threadLocal.set(hn1Var);
        }
        in1 in1Var = (in1) this.b.i;
        int c = in1Var.c(6);
        if (c != 0) {
            int i = c + in1Var.h;
            int i2 = (this.a * 4) + ((ByteBuffer) in1Var.k).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) in1Var.k).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) in1Var.k;
            hn1Var.k = byteBuffer;
            if (byteBuffer != null) {
                hn1Var.h = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                hn1Var.i = i4;
                hn1Var.j = ((ByteBuffer) hn1Var.k).getShort(i4);
                return hn1Var;
            }
            hn1Var.h = 0;
            hn1Var.i = 0;
            hn1Var.j = 0;
        }
        return hn1Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        hn1 b = b();
        int c = b.c(4);
        sb.append(Integer.toHexString(c != 0 ? ((ByteBuffer) b.k).getInt(c + b.h) : 0));
        sb.append(", codepoints:");
        hn1 b2 = b();
        int c2 = b2.c(16);
        if (c2 != 0) {
            int i2 = c2 + b2.h;
            i = ((ByteBuffer) b2.k).getInt(((ByteBuffer) b2.k).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
