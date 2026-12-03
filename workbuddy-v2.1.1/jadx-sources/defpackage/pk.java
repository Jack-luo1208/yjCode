package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class pk implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pk(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r1 == null) goto L8;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() {
        /*
            r6 = this;
            int r0 = r6.a
            switch(r0) {
                case 0: goto L42;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.b
            com.facebook.react.runtime.ReactHostImpl r0 = (com.facebook.react.runtime.ReactHostImpl) r0
            java.lang.Object r6 = r6.c
            java.lang.String r6 = (java.lang.String) r6
            g13 r1 = r0.w
            java.util.concurrent.Executor r2 = r0.d
            if (r1 == 0) goto L28
            il0 r3 = r0.n
            java.lang.String r4 = "reload()"
            java.lang.String r5 = "Waiting for destroy to finish, before reloading React Native."
            r3.f(r4, r5)
            i82 r3 = new i82
            r4 = 3
            r3.<init>(r0, r6, r4)
            g13 r1 = r1.b(r3, r2)
            if (r1 != 0) goto L2c
        L28:
            g13 r1 = r0.f(r6)
        L2c:
            o82 r6 = new o82
            r3 = 1
            r6.<init>(r3)
            p4 r4 = defpackage.fr0.h
            g13 r6 = r1.b(r6, r4)
            m82 r1 = new m82
            r1.<init>(r0, r3)
            g13 r6 = r6.b(r1, r2)
            return r6
        L42:
            java.lang.Object r0 = r6.b
            sk r0 = (defpackage.sk) r0
            java.lang.Object r6 = r6.c
            gm r6 = (defpackage.gm) r6
            tw2 r1 = r0.g
            r1.G(r6)
            e80 r0 = r0.a
            r0.getClass()
            java.lang.Object r1 = r0.l
            monitor-enter(r1)
            java.util.ArrayList r6 = defpackage.ir0.C(r6)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            int r2 = r6.size()     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            r3 = 0
        L60:
            if (r3 >= r2) goto L80
            java.lang.Object r4 = r6.get(r3)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            hb0 r5 = r0.a     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            r5.remove(r4)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            java.util.HashSet r5 = r0.g     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            r5.remove(r4)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            int r3 = r3 + 1
            goto L60
        L75:
            r6 = move-exception
            goto L83
        L77:
            r6 = move-exception
            is1 r0 = r0.c     // Catch: java.lang.Throwable -> L75
            r6.getMessage()     // Catch: java.lang.Throwable -> L75
            r0.getClass()     // Catch: java.lang.Throwable -> L75
        L80:
            monitor-exit(r1)
            r6 = 0
            return r6
        L83:
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk.call():java.lang.Object");
    }
}
