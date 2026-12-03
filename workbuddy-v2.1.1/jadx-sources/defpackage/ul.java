package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ul extends uo0 {
    public final /* synthetic */ int i = 1;
    public final /* synthetic */ yi2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(uk ukVar, e02 e02Var) {
        super(ukVar);
        this.j = e02Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(vl vlVar, vt2 vt2Var) {
        super(vt2Var);
        this.j = vlVar;
    }

    @Override // defpackage.uo0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        switch (this.i) {
            case 0:
                ((vl) this.j).i.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if ((r7 + 100000000) < r5) goto L17;
     */
    @Override // defpackage.uo0, defpackage.vt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(defpackage.ik r12, long r13) {
        /*
            r11 = this;
            int r0 = r11.i
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            long r11 = super.read(r12, r13)
            return r11
        La:
            r12.getClass()
            vt2 r13 = r11.h
            r0 = 8192(0x2000, double:4.0474E-320)
            long r12 = r13.read(r12, r0)
            yi2 r11 = r11.j
            e02 r11 = (defpackage.e02) r11
            r0 = -1
            int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r14 == 0) goto L24
            long r0 = r11.k
            long r0 = r0 + r12
            r11.k = r0
        L24:
            yr1 r0 = r11.i
            long r1 = r11.k
            yi2 r11 = r11.h
            long r3 = r11.m()
            if (r14 != 0) goto L32
            r11 = 1
            goto L33
        L32:
            r11 = 0
        L33:
            long r5 = java.lang.System.nanoTime()
            if (r11 != 0) goto L48
            tr1 r11 = com.facebook.react.modules.network.NetworkingModule.Companion
            long r7 = r0.a
            r11.getClass()
            r9 = 100000000(0x5f5e100, double:4.94065646E-316)
            long r7 = r7 + r9
            int r11 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r11 >= 0) goto L74
        L48:
            java.lang.String r11 = r0.b
            java.lang.String r14 = "text"
            boolean r11 = defpackage.a21.h(r11, r14)
            if (r11 == 0) goto L53
            goto L74
        L53:
            com.facebook.react.bridge.ReactApplicationContext r11 = r0.c
            int r14 = r0.d
            if (r11 == 0) goto L72
            com.facebook.react.bridge.WritableArray r7 = com.facebook.react.bridge.Arguments.createArray()
            com.facebook.react.bridge.ReadableArrayBuilder r8 = new com.facebook.react.bridge.ReadableArrayBuilder
            r8.<init>(r7)
            r8.add(r14)
            int r14 = (int) r1
            r8.add(r14)
            int r14 = (int) r3
            r8.add(r14)
            java.lang.String r14 = "didReceiveNetworkDataProgress"
            r11.emitDeviceEvent(r14, r7)
        L72:
            r0.a = r5
        L74:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul.read(ik, long):long");
    }
}
