package defpackage;

import com.swmansion.worklets.WorkletsModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class pi3 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ WorkletsModule i;

    public /* synthetic */ pi3(WorkletsModule workletsModule, int i) {
        this.h = i;
        this.i = workletsModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        WorkletsModule workletsModule = this.i;
        switch (i) {
            case 0:
                workletsModule.prepareProxyCpp();
                break;
            default:
                workletsModule.prepareBundleModeAOTCpp();
                break;
        }
    }
}
