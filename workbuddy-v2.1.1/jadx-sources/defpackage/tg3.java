package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tg3 {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    wh3 mDispachedInsets;
    private final int mDispatchMode;

    public tg3(int i) {
        this.mDispatchMode = i;
    }

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public abstract void onEnd(ah3 ah3Var);

    public void onPrepare(ah3 ah3Var) {
    }

    public abstract wh3 onProgress(wh3 wh3Var, List list);

    public sg3 onStart(ah3 ah3Var, sg3 sg3Var) {
        return sg3Var;
    }
}
