package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import expo.modules.filesystem.FileSystemDownloadTask;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ni0 implements rm {
    public long h;
    public boolean i;
    public final Object j;
    public Object k;
    public Object l;
    public final Object m;

    public ni0() {
        this.h = -1L;
        this.m = new b43(this);
        this.j = new ArrayList();
    }

    public ni0(FileSystemDownloadTask fileSystemDownloadTask, AtomicBoolean atomicBoolean, sn snVar, n93 n93Var, boolean z, long j) {
        this.j = fileSystemDownloadTask;
        this.k = atomicBoolean;
        this.l = snVar;
        this.m = n93Var;
        this.i = z;
        this.h = j;
    }

    public void a() {
        if (this.i) {
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                ((he3) it.next()).b();
            }
            this.i = false;
        }
    }

    public void b() {
        View view;
        if (this.i) {
            return;
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            he3 he3Var = (he3) it.next();
            long j = this.h;
            if (j >= 0) {
                he3Var.c(j);
            }
            Interpolator interpolator = (Interpolator) this.k;
            if (interpolator != null && (view = (View) he3Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (((ie3) this.l) != null) {
                he3Var.d((b43) this.m);
            }
            View view2 = (View) he3Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.i = true;
    }

    @Override // defpackage.rm
    public void onFailure(km kmVar, IOException iOException) {
        if (((FileSystemDownloadTask) this.j).k) {
            AtomicBoolean atomicBoolean = (AtomicBoolean) this.k;
            sn snVar = (sn) this.l;
            if (atomicBoolean.compareAndSet(false, true)) {
                snVar.resumeWith(null);
                return;
            }
            return;
        }
        boolean z = ((FileSystemDownloadTask) this.j).l;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.k;
        sn snVar2 = (sn) this.l;
        if (z) {
            oi0.h(atomicBoolean2, snVar2, new bs(7));
            return;
        }
        String message = iOException.getMessage();
        if (message == null) {
            message = "Download failed";
        }
        oi0.h(atomicBoolean2, snVar2, new tl2(message, 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009d, code lost:
    
        if (r9.compareAndSet(false, true) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
    
        r5 = null;
        r10.resumeWith(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a5, code lost:
    
        defpackage.wu1.h(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a8, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a4, code lost:
    
        r5 = null;
     */
    @Override // defpackage.rm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResponse(defpackage.km r21, defpackage.xi2 r22) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni0.onResponse(km, xi2):void");
    }
}
