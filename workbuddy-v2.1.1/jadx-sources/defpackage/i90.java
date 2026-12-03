package defpackage;

import com.swmansion.reanimated.DrawPassDetector;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class i90 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ DrawPassDetector i;

    public /* synthetic */ i90(DrawPassDetector drawPassDetector, int i) {
        this.h = i;
        this.i = drawPassDetector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        DrawPassDetector drawPassDetector = this.i;
        switch (i) {
            case 0:
                drawPassDetector.mIsInDrawPass = false;
                break;
            default:
                drawPassDetector.invalidateOnUiThread();
                break;
        }
    }
}
