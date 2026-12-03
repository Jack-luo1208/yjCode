package defpackage;

import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class l32 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ PseudoSelectorManager i;

    public /* synthetic */ l32(PseudoSelectorManager pseudoSelectorManager, int i) {
        this.h = i;
        this.i = pseudoSelectorManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        PseudoSelectorManager pseudoSelectorManager = this.i;
        switch (i) {
            case 0:
                PseudoSelectorManager.invalidate$lambda$21(pseudoSelectorManager);
                break;
            default:
                PseudoSelectorManager._init_$lambda$2(pseudoSelectorManager);
                break;
        }
    }
}
