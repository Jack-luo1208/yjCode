package defpackage;

import com.facebook.react.fabric.ViewTransitionSnapshotManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class le3 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ViewTransitionSnapshotManager i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    public /* synthetic */ le3(ViewTransitionSnapshotManager viewTransitionSnapshotManager, int i, int i2, int i3) {
        this.h = i3;
        this.i = viewTransitionSnapshotManager;
        this.j = i;
        this.k = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = this.k;
        int i3 = this.j;
        ViewTransitionSnapshotManager viewTransitionSnapshotManager = this.i;
        switch (i) {
            case 0:
                ViewTransitionSnapshotManager.setViewSnapshot$lambda$6(viewTransitionSnapshotManager, i3, i2);
                break;
            default:
                ViewTransitionSnapshotManager.captureViewSnapshot$lambda$2(viewTransitionSnapshotManager, i3, i2);
                break;
        }
    }
}
