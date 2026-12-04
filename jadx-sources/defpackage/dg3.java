package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dg3 {
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004e, code lost:
    
        if (r0.equals("ws") == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b A[Catch: URISyntaxException -> 0x0095, TRY_ENTER, TryCatch #0 {URISyntaxException -> 0x0095, blocks: (B:3:0x0003, B:5:0x000e, B:14:0x002a, B:17:0x0038, B:18:0x0052, B:21:0x005b, B:24:0x007e, B:26:0x0031, B:29:0x003d, B:33:0x0048), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[Catch: URISyntaxException -> 0x0095, TRY_LEAVE, TryCatch #0 {URISyntaxException -> 0x0095, blocks: (B:3:0x0003, B:5:0x000e, B:14:0x002a, B:17:0x0038, B:18:0x0052, B:21:0x005b, B:24:0x007e, B:26:0x0031, B:29:0x003d, B:33:0x0048), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String a(defpackage.dg3 r5, java.lang.String r6) {
        /*
            r5.getClass()
            java.net.URI r5 = new java.net.URI     // Catch: java.net.URISyntaxException -> L95
            r5.<init>(r6)     // Catch: java.net.URISyntaxException -> L95
            java.lang.String r0 = r5.getScheme()     // Catch: java.net.URISyntaxException -> L95
            if (r0 == 0) goto L50
            int r1 = r0.hashCode()     // Catch: java.net.URISyntaxException -> L95
            r2 = 3804(0xedc, float:5.33E-42)
            java.lang.String r3 = "http"
            if (r1 == r2) goto L48
            r2 = 118039(0x1cd17, float:1.65408E-40)
            java.lang.String r4 = "https"
            if (r1 == r2) goto L3d
            r2 = 3213448(0x310888, float:4.503E-39)
            if (r1 == r2) goto L31
            r2 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r1 == r2) goto L2a
            goto L50
        L2a:
            boolean r0 = r0.equals(r4)     // Catch: java.net.URISyntaxException -> L95
            if (r0 != 0) goto L38
            goto L50
        L31:
            boolean r0 = r0.equals(r3)     // Catch: java.net.URISyntaxException -> L95
            if (r0 != 0) goto L38
            goto L50
        L38:
            java.lang.String r3 = r5.getScheme()     // Catch: java.net.URISyntaxException -> L95
            goto L52
        L3d:
            java.lang.String r1 = "wss"
            boolean r0 = r0.equals(r1)     // Catch: java.net.URISyntaxException -> L95
            if (r0 != 0) goto L46
            goto L50
        L46:
            r3 = r4
            goto L52
        L48:
            java.lang.String r1 = "ws"
            boolean r0 = r0.equals(r1)     // Catch: java.net.URISyntaxException -> L95
            if (r0 != 0) goto L52
        L50:
            java.lang.String r3 = ""
        L52:
            int r0 = r5.getPort()     // Catch: java.net.URISyntaxException -> L95
            r1 = -1
            java.lang.String r2 = "://"
            if (r0 == r1) goto L7e
            java.lang.String r0 = r5.getHost()     // Catch: java.net.URISyntaxException -> L95
            int r5 = r5.getPort()     // Catch: java.net.URISyntaxException -> L95
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> L95
            r1.<init>()     // Catch: java.net.URISyntaxException -> L95
            r1.append(r3)     // Catch: java.net.URISyntaxException -> L95
            r1.append(r2)     // Catch: java.net.URISyntaxException -> L95
            r1.append(r0)     // Catch: java.net.URISyntaxException -> L95
            java.lang.String r0 = ":"
            r1.append(r0)     // Catch: java.net.URISyntaxException -> L95
            r1.append(r5)     // Catch: java.net.URISyntaxException -> L95
            java.lang.String r5 = r1.toString()     // Catch: java.net.URISyntaxException -> L95
            return r5
        L7e:
            java.lang.String r5 = r5.getHost()     // Catch: java.net.URISyntaxException -> L95
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> L95
            r0.<init>()     // Catch: java.net.URISyntaxException -> L95
            r0.append(r3)     // Catch: java.net.URISyntaxException -> L95
            r0.append(r2)     // Catch: java.net.URISyntaxException -> L95
            r0.append(r5)     // Catch: java.net.URISyntaxException -> L95
            java.lang.String r5 = r0.toString()     // Catch: java.net.URISyntaxException -> L95
            return r5
        L95:
            java.lang.String r5 = "Unable to set "
            java.lang.String r0 = " as default origin header"
            java.lang.String r5 = defpackage.jv1.g(r5, r6, r0)
            defpackage.ya.i(r5)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg3.a(dg3, java.lang.String):java.lang.String");
    }
}
