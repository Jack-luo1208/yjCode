package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y10 {
    public static final byte[] b = {-1, -40, -1};
    public static final int c = 3;
    public static final byte[] d = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final int e = 8;
    public static final byte[] f = tx2.k("GIF87a");
    public static final byte[] g = tx2.k("GIF89a");
    public static final byte[] h;
    public static final int i;
    public static final byte[] j;
    public static final int k;
    public static final byte[] l;
    public static final byte[][] m;
    public static final byte[] n;
    public static final byte[] o;
    public static final int p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public final int a;

    static {
        byte[] k2 = tx2.k("BM");
        h = k2;
        i = k2.length;
        j = new byte[]{0, 0, 1, 0};
        k = 4;
        l = tx2.k("ftyp");
        m = new byte[][]{tx2.k("heic"), tx2.k("heix"), tx2.k("hevc"), tx2.k("hevx"), tx2.k("mif1"), tx2.k("msf1")};
        n = new byte[]{73, 73, 42, 0};
        o = new byte[]{77, 77, 0, 42};
        p = 4;
        q = new byte[]{3, 0, 8, 0};
        r = tx2.k("ftyp");
        s = tx2.k("avif");
    }

    public y10() {
        Integer num;
        Integer[] numArr = {21, 20, Integer.valueOf(c), Integer.valueOf(e), 6, Integer.valueOf(i), Integer.valueOf(k), 12, 4, 12};
        if (numArr.length == 0) {
            num = null;
        } else {
            num = numArr[0];
            int i2 = 1;
            int length = numArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer num2 = numArr[i2];
                    num = num.compareTo(num2) < 0 ? num2 : num;
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        if (num != null) {
            this.a = num.intValue();
        } else {
            w82.r("Required value was null.");
            throw null;
        }
    }
}
