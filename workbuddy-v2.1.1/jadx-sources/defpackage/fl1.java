package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fl1 {
    public static final Pattern d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    public final String a;
    public final String b;
    public final String[] c;

    public fl1(String str, String str2, String[] strArr) {
        this.a = str;
        this.b = str2;
        this.c = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.nio.charset.Charset a(java.nio.charset.Charset r7) {
        /*
            r6 = this;
            z01 r0 = new z01
            java.lang.String[] r6 = r6.c
            int r1 = r6.length
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r0.<init>(r3, r1, r2)
            r1 = 2
            x01 r0 = defpackage.a21.Y(r0, r1)
            int r1 = r0.h
            int r3 = r0.i
            int r0 = r0.j
            if (r0 < 0) goto L1b
            if (r1 > r3) goto L2f
            goto L1d
        L1b:
            if (r1 < r3) goto L2f
        L1d:
            r4 = r6[r1]
            java.lang.String r5 = "charset"
            boolean r4 = defpackage.gy2.x0(r4, r5)
            if (r4 == 0) goto L2b
            int r1 = r1 + r2
            r6 = r6[r1]
            goto L30
        L2b:
            if (r1 == r3) goto L2f
            int r1 = r1 + r0
            goto L1d
        L2f:
            r6 = 0
        L30:
            if (r6 == 0) goto L37
            java.nio.charset.Charset r6 = java.nio.charset.Charset.forName(r6)     // Catch: java.lang.IllegalArgumentException -> L37
            return r6
        L37:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl1.a(java.nio.charset.Charset):java.nio.charset.Charset");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fl1) && a21.h(((fl1) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
