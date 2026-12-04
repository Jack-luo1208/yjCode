package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p2 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ActionBarOverlayLayout i;

    public /* synthetic */ p2(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.h = i;
        this.i = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        ActionBarOverlayLayout actionBarOverlayLayout = this.i;
        switch (i) {
            case 0:
                actionBarOverlayLayout.e();
                actionBarOverlayLayout.D = actionBarOverlayLayout.k.animate().translationY(0.0f).setListener(actionBarOverlayLayout.E);
                break;
            default:
                actionBarOverlayLayout.e();
                actionBarOverlayLayout.D = actionBarOverlayLayout.k.animate().translationY(-actionBarOverlayLayout.k.getHeight()).setListener(actionBarOverlayLayout.E);
                break;
        }
    }
}
