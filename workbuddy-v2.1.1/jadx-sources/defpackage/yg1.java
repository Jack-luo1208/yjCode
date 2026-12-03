package defpackage;

import android.content.res.AssetManager;
import android.content.res.Resources;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yg1 extends eh1 {
    public final /* synthetic */ int c = 0;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg1(Executor executor, jp0 jp0Var, AssetManager assetManager) {
        super(executor, jp0Var);
        executor.getClass();
        jp0Var.getClass();
        assetManager.getClass();
        this.d = assetManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg1(Executor executor, jp0 jp0Var, Resources resources) {
        super(executor, jp0Var);
        executor.getClass();
        jp0Var.getClass();
        resources.getClass();
        this.d = resources;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (0 != 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008d, code lost:
    
        if (r4 != null) goto L44;
     */
    @Override // defpackage.eh1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ed0 d(defpackage.xy0 r7) {
        /*
            r6 = this;
            int r0 = r6.c
            r1 = -1
            java.lang.Object r2 = r6.d
            r3 = 1
            r4 = 0
            r7.getClass()
            switch(r0) {
                case 0: goto L5a;
                default: goto Ld;
            }
        Ld:
            android.content.res.Resources r2 = (android.content.res.Resources) r2
            android.net.Uri r7 = r7.b
            java.lang.String r0 = r7.getPath()
            java.lang.String r5 = "Required value was null."
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.substring(r3)
            int r0 = java.lang.Integer.parseInt(r0)
            java.io.InputStream r0 = r2.openRawResource(r0)
            java.lang.String r7 = r7.getPath()     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            if (r7 == 0) goto L42
            java.lang.String r7 = r7.substring(r3)     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            android.content.res.AssetFileDescriptor r4 = r2.openRawResourceFd(r7)     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            long r1 = r4.getLength()     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            int r1 = (int) r1
        L3c:
            r4.close()     // Catch: java.io.IOException -> L51
            goto L51
        L40:
            r6 = move-exception
            goto L48
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
            throw r7     // Catch: java.lang.Throwable -> L40 android.content.res.Resources.NotFoundException -> L4e
        L48:
            if (r4 == 0) goto L4d
            r4.close()     // Catch: java.io.IOException -> L4d
        L4d:
            throw r6
        L4e:
            if (r4 == 0) goto L51
            goto L3c
        L51:
            ed0 r4 = r6.c(r0, r1)
            goto L59
        L56:
            defpackage.w82.r(r5)
        L59:
            return r4
        L5a:
            android.content.res.AssetManager r2 = (android.content.res.AssetManager) r2
            android.net.Uri r7 = r7.b
            java.lang.String r0 = r7.getPath()
            r0.getClass()
            java.lang.String r0 = r0.substring(r3)
            r5 = 2
            java.io.InputStream r0 = r2.open(r0, r5)
            java.lang.String r7 = r7.getPath()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L8d
            r7.getClass()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L8d
            java.lang.String r7 = r7.substring(r3)     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L8d
            android.content.res.AssetFileDescriptor r4 = r2.openFd(r7)     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L8d
            long r1 = r4.getLength()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L8d
            int r1 = (int) r1
        L82:
            r4.close()     // Catch: java.io.IOException -> L90
            goto L90
        L86:
            r6 = move-exception
            if (r4 == 0) goto L8c
            r4.close()     // Catch: java.io.IOException -> L8c
        L8c:
            throw r6
        L8d:
            if (r4 == 0) goto L90
            goto L82
        L90:
            ed0 r6 = r6.c(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.d(xy0):ed0");
    }

    @Override // defpackage.eh1
    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalAssetFetchProducer";
            default:
                return "LocalResourceFetchProducer";
        }
    }
}
