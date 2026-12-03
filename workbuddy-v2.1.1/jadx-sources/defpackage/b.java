package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(zo.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(ik ikVar, nl nlVar, long j, long j2, int i) {
        np2 np2Var;
        long j3 = j;
        long j4 = j2;
        nlVar.getClass();
        long j5 = i;
        f00.m(nlVar.c(), 0L, j5);
        if (i <= 0) {
            ya.i("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            ya.k("fromIndex < 0: ", j3);
            return 0L;
        }
        if (j3 > j4) {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j3 + " > " + j4).toString());
        }
        long j6 = ikVar.i;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (np2Var = ikVar.h) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                np2Var = np2Var.g;
                np2Var.getClass();
                j6 -= np2Var.c - np2Var.b;
            }
            byte[] e = nlVar.e();
            byte b2 = e[0];
            long min = Math.min(j4, (ikVar.i - j5) + 1);
            while (j6 < min) {
                byte[] bArr = np2Var.a;
                int min2 = (int) Math.min(np2Var.c, (np2Var.b + min) - j6);
                for (int i2 = (int) ((np2Var.b + j3) - j6); i2 < min2; i2++) {
                    if (bArr[i2] == b2 && b(np2Var, i2 + 1, e, 1, i)) {
                        return (i2 - np2Var.b) + j6;
                    }
                }
                j6 += np2Var.c - np2Var.b;
                np2Var = np2Var.f;
                np2Var.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + (np2Var.c - np2Var.b);
            if (j8 > j3) {
                break;
            }
            np2Var = np2Var.f;
            np2Var.getClass();
            j7 = j8;
        }
        byte[] e2 = nlVar.e();
        byte b3 = e2[0];
        long min3 = Math.min(j4, (ikVar.i - j5) + 1);
        while (j7 < min3) {
            byte[] bArr2 = np2Var.a;
            int min4 = (int) Math.min(np2Var.c, (np2Var.b + min3) - j7);
            for (int i3 = (int) ((np2Var.b + j3) - j7); i3 < min4; i3++) {
                if (bArr2[i3] == b3 && b(np2Var, i3 + 1, e2, 1, i)) {
                    return (i3 - np2Var.b) + j7;
                }
            }
            j7 += np2Var.c - np2Var.b;
            np2Var = np2Var.f;
            np2Var.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(np2 np2Var, int i, byte[] bArr, int i2, int i3) {
        int i4 = np2Var.c;
        byte[] bArr2 = np2Var.a;
        while (i2 < i3) {
            if (i == i4) {
                np2Var = np2Var.f;
                np2Var.getClass();
                byte[] bArr3 = np2Var.a;
                bArr2 = bArr3;
                i = np2Var.b;
                i4 = np2Var.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(ik ikVar, long j) {
        if (j > 0) {
            long j2 = j - 1;
            if (ikVar.n(j2) == 13) {
                String J = ikVar.J(j2, zo.a);
                ikVar.skip(2L);
                return J;
            }
        }
        String J2 = ikVar.J(j, zo.a);
        ikVar.skip(1L);
        return J2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005a, code lost:
    
        if (r18 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005c, code lost:
    
        return -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int d(defpackage.ik r16, defpackage.bv1 r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b.d(ik, bv1, boolean):int");
    }
}
