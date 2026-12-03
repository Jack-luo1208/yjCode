package defpackage;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dh implements Runnable {
    public final /* synthetic */ int h;
    public final WeakReference i;

    public dh(eh ehVar) {
        this.h = 0;
        this.i = new WeakReference(ehVar);
    }

    public dh(mh mhVar, int i) {
        this.h = i;
        switch (i) {
            case 2:
                this.i = new WeakReference(mhVar);
                break;
            default:
                this.i = new WeakReference(mhVar);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        WeakReference weakReference = this.i;
        switch (i) {
            case 0:
                if (weakReference.get() != null) {
                    ((eh) weakReference.get()).g0();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((mh) weakReference.get()).p = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((mh) weakReference.get()).q = false;
                    break;
                }
                break;
        }
    }
}
