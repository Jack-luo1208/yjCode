package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ik implements uk, tk, Cloneable, ByteChannel {
    public np2 h;
    public long i;

    @Override // defpackage.uk
    public final void A(long j) {
        if (this.i < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk B(String str) {
        U(str);
        return this;
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk C(long j) {
        P(j);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        r3 = r20.i - r2;
        r20.i = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        if (r9 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a5, code lost:
    
        r5 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        if (r2 >= r5) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        if (r3 == r18) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00af, code lost:
    
        if (r9 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
    
        r2 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b6, code lost:
    
        r0 = n(r18);
        r4 = defpackage.ij.a;
        r5 = r4[(r0 >> 4) & 15];
        r0 = r4[r0 & 15];
        r1 = new char[2];
        r1[r16] = r5;
        r1[r17] = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ec, code lost:
    
        throw new java.lang.NumberFormatException(r2 + " but was 0x" + new java.lang.String(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b4, code lost:
    
        r2 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f3, code lost:
    
        if (r9 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f7, code lost:
    
        return -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a7, code lost:
    
        r5 = r17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long D() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik.D():long");
    }

    @Override // defpackage.tk
    public final OutputStream E() {
        return new hk(this, 0);
    }

    @Override // defpackage.uk
    public final void G(ik ikVar, long j) {
        long j2 = this.i;
        if (j2 >= j) {
            ikVar.write(this, j);
        } else {
            ikVar.write(this, j2);
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:37:0x00a2 BREAK  A[LOOP:0: B:4:0x000c->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    @Override // defpackage.uk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long H() {
        /*
            r15 = this;
            long r0 = r15.i
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La9
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            np2 r7 = r15.h
            r7.getClass()
            byte[] r8 = r7.a
            int r9 = r7.b
            int r10 = r7.c
        L17:
            if (r9 >= r10) goto L8e
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L66
            r12 = 70
            if (r11 > r12) goto L66
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            ik r15 = new ik
            r15.<init>()
            r15.Q(r4)
            r15.O(r11)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r15 = r15.K()
            java.lang.String r1 = "Number too large: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        L66:
            r6 = 1
            if (r1 == 0) goto L6a
            goto L8e
        L6a:
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            char[] r1 = defpackage.ij.a
            int r2 = r11 >> 4
            r2 = r2 & 15
            char r2 = r1[r2]
            r3 = r11 & 15
            char r1 = r1[r3]
            r3 = 2
            char[] r3 = new char[r3]
            r3[r0] = r2
            r3[r6] = r1
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r15.<init>(r0)
            throw r15
        L8e:
            if (r9 != r10) goto L9a
            np2 r8 = r7.a()
            r15.h = r8
            defpackage.pp2.a(r7)
            goto L9c
        L9a:
            r7.b = r9
        L9c:
            if (r6 != 0) goto La2
            np2 r7 = r15.h
            if (r7 != 0) goto Lc
        La2:
            long r2 = r15.i
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.i = r2
            return r4
        La9:
            java.io.EOFException r15 = new java.io.EOFException
            r15.<init>()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik.H():long");
    }

    @Override // defpackage.uk
    public final String I(Charset charset) {
        return J(this.i, charset);
    }

    public final String J(long j, Charset charset) {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            ya.k("byteCount: ", j);
            return null;
        }
        if (this.i < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        int i = np2Var.b;
        if (i + j > np2Var.c) {
            return new String(y(j), charset);
        }
        int i2 = (int) j;
        String str = new String(np2Var.a, i, i2, charset);
        int i3 = np2Var.b + i2;
        np2Var.b = i3;
        this.i -= j;
        if (i3 == np2Var.c) {
            this.h = np2Var.a();
            pp2.a(np2Var);
        }
        return str;
    }

    public final String K() {
        return J(this.i, zo.a);
    }

    public final nl L(int i) {
        if (i == 0) {
            return nl.k;
        }
        f00.m(this.i, 0L, i);
        np2 np2Var = this.h;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            np2Var.getClass();
            int i5 = np2Var.c;
            int i6 = np2Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            np2Var = np2Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        np2 np2Var2 = this.h;
        int i7 = 0;
        while (i2 < i) {
            np2Var2.getClass();
            bArr[i7] = np2Var2.a;
            i2 += np2Var2.c - np2Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = np2Var2.b;
            np2Var2.d = true;
            i7++;
            np2Var2 = np2Var2.f;
        }
        return new qp2(bArr, iArr);
    }

    public final np2 M(int i) {
        if (i < 1 || i > 8192) {
            ya.i("unexpected capacity");
            return null;
        }
        np2 np2Var = this.h;
        if (np2Var == null) {
            np2 b = pp2.b();
            this.h = b;
            b.g = b;
            b.f = b;
            return b;
        }
        np2 np2Var2 = np2Var.g;
        np2Var2.getClass();
        if (np2Var2.c + i <= 8192 && np2Var2.e) {
            return np2Var2;
        }
        np2 b2 = pp2.b();
        np2Var2.b(b2);
        return b2;
    }

    public final void N(nl nlVar) {
        nlVar.getClass();
        nlVar.l(this, nlVar.c());
    }

    public final void O(int i) {
        np2 M = M(1);
        byte[] bArr = M.a;
        int i2 = M.c;
        M.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.i++;
    }

    public final void P(long j) {
        boolean z;
        if (j == 0) {
            O(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                U("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = b.a;
        int numberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = numberOfLeadingZeros + (j > b.b[numberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        np2 M = M(i);
        byte[] bArr2 = M.a;
        int i2 = M.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        M.c += i;
        this.i += i;
    }

    public final void Q(long j) {
        if (j == 0) {
            O(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        np2 M = M(i);
        byte[] bArr = M.a;
        int i2 = M.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        M.c += i;
        this.i += i;
    }

    public final void R(int i) {
        np2 M = M(4);
        byte[] bArr = M.a;
        int i2 = M.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        M.c = i2 + 4;
        this.i += 4;
    }

    public final void S(int i) {
        np2 M = M(2);
        byte[] bArr = M.a;
        int i2 = M.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        M.c = i2 + 2;
        this.i += 2;
    }

    public final void T(int i, int i2, String str) {
        char charAt;
        str.getClass();
        if (i < 0) {
            ya.f(jv1.d(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            ya.f(st2.e(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            ya.j("endIndex > string.length: ", i2, " > ", str.length());
            return;
        }
        while (i < i2) {
            char charAt2 = str.charAt(i);
            if (charAt2 < 128) {
                np2 M = M(1);
                byte[] bArr = M.a;
                int i3 = M.c - i;
                int min = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) charAt2;
                while (true) {
                    i = i4;
                    if (i >= min || (charAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) charAt;
                }
                int i5 = M.c;
                int i6 = (i3 + i) - i5;
                M.c = i5 + i6;
                this.i += i6;
            } else {
                if (charAt2 < 2048) {
                    np2 M2 = M(2);
                    byte[] bArr2 = M2.a;
                    int i7 = M2.c;
                    bArr2[i7] = (byte) ((charAt2 >> 6) | JfifUtil.MARKER_SOFn);
                    bArr2[i7 + 1] = (byte) ((charAt2 & '?') | 128);
                    M2.c = i7 + 2;
                    this.i += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    np2 M3 = M(3);
                    byte[] bArr3 = M3.a;
                    int i8 = M3.c;
                    bArr3[i8] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((charAt2 & '?') | 128);
                    M3.c = i8 + 3;
                    this.i += 3;
                } else {
                    int i9 = i + 1;
                    char charAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        O(63);
                        i = i9;
                    } else {
                        int i10 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + WorkletsWebSocket.MAX_HANDSHAKE_BYTES;
                        np2 M4 = M(4);
                        byte[] bArr4 = M4.a;
                        int i11 = M4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        M4.c = i11 + 4;
                        this.i += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void U(String str) {
        str.getClass();
        T(0, str.length(), str);
    }

    public final void V(int i) {
        if (i < 128) {
            O(i);
            return;
        }
        if (i < 2048) {
            np2 M = M(2);
            byte[] bArr = M.a;
            int i2 = M.c;
            bArr[i2] = (byte) ((i >> 6) | JfifUtil.MARKER_SOFn);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            M.c = i2 + 2;
            this.i += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            O(63);
            return;
        }
        if (i < 65536) {
            np2 M2 = M(3);
            byte[] bArr2 = M2.a;
            int i3 = M2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            M2.c = i3 + 3;
            this.i += 3;
            return;
        }
        if (i > 1114111) {
            ya.i("Unexpected code point: 0x".concat(f00.i0(i)));
            return;
        }
        np2 M3 = M(4);
        byte[] bArr3 = M3.a;
        int i4 = M3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        M3.c = i4 + 4;
        this.i += 4;
    }

    public final void b() {
        skip(this.i);
    }

    @Override // defpackage.uk, defpackage.tk
    public final ik c() {
        return this;
    }

    public final Object clone() {
        ik ikVar = new ik();
        if (this.i == 0) {
            return ikVar;
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        np2 c = np2Var.c();
        ikVar.h = c;
        c.g = c;
        c.f = c;
        for (np2 np2Var2 = np2Var.f; np2Var2 != np2Var; np2Var2 = np2Var2.f) {
            np2 np2Var3 = c.g;
            np2Var3.getClass();
            np2Var2.getClass();
            np2Var3.b(np2Var2.c());
        }
        ikVar.i = this.i;
        return ikVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.rs2
    public final void close() {
    }

    @Override // defpackage.uk
    public final InputStream e() {
        return new gk(this, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik)) {
            return false;
        }
        long j = this.i;
        ik ikVar = (ik) obj;
        if (j != ikVar.i) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        np2 np2Var2 = ikVar.h;
        np2Var2.getClass();
        int i = np2Var.b;
        int i2 = np2Var2.b;
        long j2 = 0;
        while (j2 < this.i) {
            long min = Math.min(np2Var.c - i, np2Var2.c - i2);
            long j3 = 0;
            while (j3 < min) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (np2Var.a[i] != np2Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == np2Var.c) {
                np2Var = np2Var.f;
                np2Var.getClass();
                i = np2Var.b;
            }
            if (i2 == np2Var2.c) {
                np2Var2 = np2Var2.f;
                np2Var2.getClass();
                i2 = np2Var2.b;
            }
            j2 += min;
        }
        return true;
    }

    @Override // defpackage.tk, defpackage.rs2, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk g(nl nlVar) {
        N(nlVar);
        return this;
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk h(long j) {
        Q(j);
        return this;
    }

    public final int hashCode() {
        np2 np2Var = this.h;
        if (np2Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = np2Var.c;
            for (int i3 = np2Var.b; i3 < i2; i3++) {
                i = (i * 31) + np2Var.a[i3];
            }
            np2Var = np2Var.f;
            np2Var.getClass();
        } while (np2Var != this.h);
        return i;
    }

    @Override // defpackage.uk
    public final nl i(long j) {
        if (j < 0 || j > 2147483647L) {
            ya.k("byteCount: ", j);
            return null;
        }
        if (this.i < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new nl(y(j));
        }
        nl L = L((int) j);
        skip(j);
        return L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long j() {
        long j = this.i;
        if (j == 0) {
            return 0L;
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        np2 np2Var2 = np2Var.g;
        np2Var2.getClass();
        return (np2Var2.c >= 8192 || !np2Var2.e) ? j : j - (r2 - np2Var2.b);
    }

    @Override // defpackage.tk
    public final tk k() {
        return this;
    }

    @Override // defpackage.uk
    public final boolean l(long j) {
        return this.i >= 1;
    }

    public final void m(ik ikVar, long j, long j2) {
        ikVar.getClass();
        long j3 = j;
        f00.m(this.i, j3, j2);
        if (j2 == 0) {
            return;
        }
        ikVar.i += j2;
        np2 np2Var = this.h;
        while (true) {
            np2Var.getClass();
            long j4 = np2Var.c - np2Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            np2Var = np2Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            np2Var.getClass();
            np2 c = np2Var.c();
            int i = c.b + ((int) j3);
            c.b = i;
            c.c = Math.min(i + ((int) j5), c.c);
            np2 np2Var2 = ikVar.h;
            if (np2Var2 == null) {
                c.g = c;
                c.f = c;
                ikVar.h = c;
            } else {
                np2 np2Var3 = np2Var2.g;
                np2Var3.getClass();
                np2Var3.b(c);
            }
            j5 -= c.c - c.b;
            np2Var = np2Var.f;
            j3 = 0;
        }
    }

    public final byte n(long j) {
        f00.m(this.i, j, 1L);
        np2 np2Var = this.h;
        np2Var.getClass();
        long j2 = this.i;
        if (j2 - j < j) {
            while (j2 > j) {
                np2Var = np2Var.g;
                np2Var.getClass();
                j2 -= np2Var.c - np2Var.b;
            }
            return np2Var.a[(int) ((np2Var.b + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = np2Var.c;
            int i2 = np2Var.b;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return np2Var.a[(int) ((i2 + j) - j3)];
            }
            np2Var = np2Var.f;
            np2Var.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.uk
    public final String o() {
        return v(Long.MAX_VALUE);
    }

    @Override // defpackage.uk
    public final byte[] p() {
        return y(this.i);
    }

    @Override // defpackage.uk
    public final boolean q() {
        return this.i == 0;
    }

    public final long r(byte b, long j, long j2) {
        np2 np2Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.i + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.i;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (np2Var = this.h) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                np2Var = np2Var.g;
                np2Var.getClass();
                j4 -= np2Var.c - np2Var.b;
            }
            while (j4 < j2) {
                byte[] bArr = np2Var.a;
                int min = (int) Math.min(np2Var.c, (np2Var.b + j2) - j4);
                for (int i = (int) ((np2Var.b + j) - j4); i < min; i++) {
                    if (bArr[i] == b) {
                        return (i - np2Var.b) + j4;
                    }
                }
                j4 += np2Var.c - np2Var.b;
                np2Var = np2Var.f;
                np2Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = (np2Var.c - np2Var.b) + j3;
            if (j5 > j) {
                break;
            }
            np2Var = np2Var.f;
            np2Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = np2Var.a;
            int min2 = (int) Math.min(np2Var.c, (np2Var.b + j2) - j3);
            for (int i2 = (int) ((np2Var.b + j) - j3); i2 < min2; i2++) {
                if (bArr2[i2] == b) {
                    return (i2 - np2Var.b) + j3;
                }
            }
            j3 += np2Var.c - np2Var.b;
            np2Var = np2Var.f;
            np2Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        np2 np2Var = this.h;
        if (np2Var == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), np2Var.c - np2Var.b);
        byteBuffer.put(np2Var.a, np2Var.b, min);
        int i = np2Var.b + min;
        np2Var.b = i;
        this.i -= min;
        if (i == np2Var.c) {
            this.h = np2Var.a();
            pp2.a(np2Var);
        }
        return min;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        f00.m(bArr.length, i, i2);
        np2 np2Var = this.h;
        if (np2Var == null) {
            return -1;
        }
        int min = Math.min(i2, np2Var.c - np2Var.b);
        byte[] bArr2 = np2Var.a;
        int i3 = np2Var.b;
        mc.e0(bArr2, bArr, i, i3, i3 + min);
        int i4 = np2Var.b + min;
        np2Var.b = i4;
        this.i -= min;
        if (i4 == np2Var.c) {
            this.h = np2Var.a();
            pp2.a(np2Var);
        }
        return min;
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        if (j < 0) {
            ya.k("byteCount < 0: ", j);
            return 0L;
        }
        long j2 = this.i;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        ikVar.write(this, j);
        return j;
    }

    @Override // defpackage.uk
    public final byte readByte() {
        if (this.i == 0) {
            throw new EOFException();
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        int i = np2Var.b;
        int i2 = np2Var.c;
        int i3 = i + 1;
        byte b = np2Var.a[i];
        this.i--;
        if (i3 != i2) {
            np2Var.b = i3;
            return b;
        }
        this.h = np2Var.a();
        pp2.a(np2Var);
        return b;
    }

    @Override // defpackage.uk
    public final void readFully(byte[] bArr) {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int read = read(bArr, i, bArr.length - i);
            if (read == -1) {
                throw new EOFException();
            }
            i += read;
        }
    }

    @Override // defpackage.uk
    public final int readInt() {
        if (this.i < 4) {
            throw new EOFException();
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        int i = np2Var.b;
        int i2 = np2Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = np2Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.i -= 4;
        if (i5 != i2) {
            np2Var.b = i5;
            return i6;
        }
        this.h = np2Var.a();
        pp2.a(np2Var);
        return i6;
    }

    @Override // defpackage.uk
    public final long readLong() {
        if (this.i < 8) {
            throw new EOFException();
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        int i = np2Var.b;
        int i2 = np2Var.c;
        if (i2 - i < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = np2Var.a;
        int i3 = i + 7;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (bArr[i3] & 255);
        this.i -= 8;
        if (i4 != i2) {
            np2Var.b = i4;
            return j2;
        }
        this.h = np2Var.a();
        pp2.a(np2Var);
        return j2;
    }

    @Override // defpackage.uk
    public final short readShort() {
        if (this.i < 2) {
            throw new EOFException();
        }
        np2 np2Var = this.h;
        np2Var.getClass();
        int i = np2Var.b;
        int i2 = np2Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = np2Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.i -= 2;
        if (i5 == i2) {
            this.h = np2Var.a();
            pp2.a(np2Var);
        } else {
            np2Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.tk
    public final long s(vt2 vt2Var) {
        vt2Var.getClass();
        long j = 0;
        while (true) {
            long read = vt2Var.read(this, 8192L);
            if (read == -1) {
                return j;
            }
            j += read;
        }
    }

    @Override // defpackage.uk
    public final void skip(long j) {
        while (j > 0) {
            np2 np2Var = this.h;
            if (np2Var == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, np2Var.c - np2Var.b);
            long j2 = min;
            this.i -= j2;
            j -= j2;
            int i = np2Var.b + min;
            np2Var.b = i;
            if (i == np2Var.c) {
                this.h = np2Var.a();
                pp2.a(np2Var);
            }
        }
    }

    @Override // defpackage.tk
    public final tk t() {
        return this;
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return k33.d;
    }

    public final String toString() {
        long j = this.i;
        if (j <= 2147483647L) {
            return L((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.i).toString());
    }

    public final fk u(fk fkVar) {
        fkVar.getClass();
        byte[] bArr = b.a;
        if (fkVar == f00.b) {
            fkVar = new fk();
        }
        if (fkVar.h != null) {
            w82.r("already attached to a buffer");
            return null;
        }
        fkVar.h = this;
        fkVar.i = true;
        return fkVar;
    }

    @Override // defpackage.uk
    public final String v(long j) {
        if (j < 0) {
            ya.k("limit < 0: ", j);
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long r = r((byte) 10, 0L, j2);
        if (r != -1) {
            return b.c(this, r);
        }
        if (j2 < this.i && n(j2 - 1) == 13 && n(j2) == 10) {
            return b.c(this, j2);
        }
        ik ikVar = new ik();
        m(ikVar, 0L, Math.min(32L, this.i));
        throw new EOFException("\\n not found: limit=" + Math.min(this.i, j) + " content=" + ikVar.i(ikVar.i).d() + (char) 8230);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            np2 M = M(1);
            int min = Math.min(i, 8192 - M.c);
            byteBuffer.get(M.a, M.c, min);
            i -= min;
            M.c += min;
        }
        this.i += remaining;
        return remaining;
    }

    @Override // defpackage.tk
    public final tk write(byte[] bArr) {
        bArr.getClass();
        m1write(bArr, 0, bArr.length);
        return this;
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk write(byte[] bArr, int i, int i2) {
        m1write(bArr, i, i2);
        return this;
    }

    @Override // defpackage.rs2
    public final void write(ik ikVar, long j) {
        np2 b;
        ikVar.getClass();
        if (ikVar == this) {
            ya.i("source == this");
            return;
        }
        f00.m(ikVar.i, 0L, j);
        while (j > 0) {
            np2 np2Var = ikVar.h;
            np2Var.getClass();
            int i = np2Var.c;
            np2 np2Var2 = ikVar.h;
            np2Var2.getClass();
            long j2 = i - np2Var2.b;
            int i2 = 0;
            if (j < j2) {
                np2 np2Var3 = this.h;
                np2 np2Var4 = np2Var3 != null ? np2Var3.g : null;
                if (np2Var4 != null && np2Var4.e) {
                    if ((np2Var4.c + j) - (np2Var4.d ? 0 : np2Var4.b) <= 8192) {
                        np2 np2Var5 = ikVar.h;
                        np2Var5.getClass();
                        np2Var5.d(np2Var4, (int) j);
                        ikVar.i -= j;
                        this.i += j;
                        return;
                    }
                }
                np2 np2Var6 = ikVar.h;
                np2Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > np2Var6.c - np2Var6.b) {
                    ya.i("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    b = np2Var6.c();
                } else {
                    b = pp2.b();
                    byte[] bArr = np2Var6.a;
                    byte[] bArr2 = b.a;
                    int i4 = np2Var6.b;
                    mc.h0(bArr, bArr2, i4, i4 + i3, 2);
                }
                b.c = b.b + i3;
                np2Var6.b += i3;
                np2 np2Var7 = np2Var6.g;
                np2Var7.getClass();
                np2Var7.b(b);
                ikVar.h = b;
            }
            np2 np2Var8 = ikVar.h;
            np2Var8.getClass();
            long j3 = np2Var8.c - np2Var8.b;
            ikVar.h = np2Var8.a();
            np2 np2Var9 = this.h;
            if (np2Var9 == null) {
                this.h = np2Var8;
                np2Var8.g = np2Var8;
                np2Var8.f = np2Var8;
            } else {
                np2 np2Var10 = np2Var9.g;
                np2Var10.getClass();
                np2Var10.b(np2Var8);
                np2 np2Var11 = np2Var8.g;
                if (np2Var11 == np2Var8) {
                    w82.r("cannot compact");
                    return;
                }
                np2Var11.getClass();
                if (np2Var11.e) {
                    int i5 = np2Var8.c - np2Var8.b;
                    np2 np2Var12 = np2Var8.g;
                    np2Var12.getClass();
                    int i6 = 8192 - np2Var12.c;
                    np2 np2Var13 = np2Var8.g;
                    np2Var13.getClass();
                    if (!np2Var13.d) {
                        np2 np2Var14 = np2Var8.g;
                        np2Var14.getClass();
                        i2 = np2Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        np2 np2Var15 = np2Var8.g;
                        np2Var15.getClass();
                        np2Var8.d(np2Var15, i5);
                        np2Var8.a();
                        pp2.a(np2Var8);
                    }
                }
            }
            ikVar.i -= j3;
            this.i += j3;
            j -= j3;
        }
    }

    /* renamed from: write, reason: collision with other method in class */
    public final void m1write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        f00.m(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            np2 M = M(1);
            int min = Math.min(i3 - i, 8192 - M.c);
            int i4 = i + min;
            mc.e0(bArr, M.a, M.c, i, i4);
            M.c += min;
            i = i4;
        }
        this.i += j;
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk writeByte(int i) {
        O(i);
        return this;
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk writeInt(int i) {
        R(i);
        return this;
    }

    @Override // defpackage.tk
    public final /* bridge */ /* synthetic */ tk writeShort(int i) {
        S(i);
        return this;
    }

    @Override // defpackage.uk
    public final int x(bv1 bv1Var) {
        bv1Var.getClass();
        int d = b.d(this, bv1Var, false);
        if (d == -1) {
            return -1;
        }
        skip(bv1Var.h[d].c());
        return d;
    }

    public final byte[] y(long j) {
        if (j < 0 || j > 2147483647L) {
            ya.k("byteCount: ", j);
            return null;
        }
        if (this.i < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }
}
