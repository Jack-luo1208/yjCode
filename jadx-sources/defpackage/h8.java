package defpackage;

import android.content.Context;
import androidx.profileinstaller.ProfileInstallerInitializer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class h8 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Context i;

    public /* synthetic */ h8(Context context, int i) {
        this.h = i;
        this.i = context;
    }

    public /* synthetic */ h8(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.h = 1;
        this.i = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ba, code lost:
    
        if (r2 != null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r10 = this;
            int r0 = r10.h
            r1 = 1
            android.content.Context r10 = r10.i
            switch(r0) {
                case 0: goto L62;
                case 1: goto L2e;
                case 2: goto L14;
                default: goto L8;
            }
        L8:
            tz1 r0 = new tz1
            r0.<init>()
            jj1 r1 = defpackage.n20.h
            r2 = 0
            defpackage.n20.o0(r10, r0, r1, r2)
            return
        L14:
            java.util.concurrent.ThreadPoolExecutor r3 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.LinkedBlockingQueue r9 = new java.util.concurrent.LinkedBlockingQueue
            r9.<init>()
            r4 = 0
            r5 = 1
            r6 = 0
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS
            r3.<init>(r4, r5, r6, r8, r9)
            h8 r0 = new h8
            r1 = 3
            r0.<init>(r10, r1)
            r3.execute(r0)
            return
        L2e:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r0 < r2) goto L3d
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Handler r0 = defpackage.xz1.a(r0)
            goto L46
        L3d:
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r0.<init>(r2)
        L46:
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            r3 = 1000(0x3e8, float:1.401E-42)
            int r1 = java.lang.Math.max(r3, r1)
            int r1 = r2.nextInt(r1)
            h8 r2 = new h8
            r3 = 2
            r2.<init>(r10, r3)
            int r1 = r1 + 5000
            long r3 = (long) r1
            r0.postDelayed(r2, r3)
            return
        L62:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r0 < r2) goto Le1
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.String r4 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r3.<init>(r10, r4)
            android.content.pm.PackageManager r4 = r10.getPackageManager()
            int r4 = r4.getComponentEnabledSetting(r3)
            if (r4 == r1) goto Le1
            java.lang.String r4 = "locale"
            if (r0 < r2) goto Lb8
            jc r0 = defpackage.l8.n
            r0.getClass()
            ac r2 = new ac
            r2.<init>(r0)
        L87:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r2.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            l8 r0 = (defpackage.l8) r0
            if (r0 == 0) goto L87
            z8 r0 = (defpackage.z8) r0
            android.content.Context r0 = r0.r
            if (r0 == 0) goto L87
            java.lang.Object r0 = r0.getSystemService(r4)
            goto La7
        La6:
            r0 = 0
        La7:
            if (r0 == 0) goto Lbd
            android.os.LocaleList r0 = defpackage.j8.a(r0)
            hh1 r2 = new hh1
            ih1 r5 = new ih1
            r5.<init>(r0)
            r2.<init>(r5)
            goto Lbf
        Lb8:
            hh1 r2 = defpackage.l8.j
            if (r2 == 0) goto Lbd
            goto Lbf
        Lbd:
            hh1 r2 = defpackage.hh1.b
        Lbf:
            ih1 r0 = r2.a
            android.os.LocaleList r0 = r0.a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lda
            java.lang.String r0 = defpackage.jo0.K(r10)
            java.lang.Object r2 = r10.getSystemService(r4)
            if (r2 == 0) goto Lda
            android.os.LocaleList r0 = defpackage.i8.a(r0)
            defpackage.j8.b(r2, r0)
        Lda:
            android.content.pm.PackageManager r10 = r10.getPackageManager()
            r10.setComponentEnabledSetting(r3, r1, r1)
        Le1:
            defpackage.l8.m = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h8.run():void");
    }
}
