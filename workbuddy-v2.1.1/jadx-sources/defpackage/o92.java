package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.uimanager.UIManagerModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o92 extends GuardedRunnable {
    public final /* synthetic */ p92 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(p92 p92Var, v23 v23Var) {
        super(v23Var);
        this.h = p92Var;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        v23 reactContext;
        p92 p92Var = this.h;
        reactContext = p92Var.getReactContext();
        UIManagerModule uIManagerModule = (UIManagerModule) reactContext.a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.updateNodeSize(p92Var.getId(), p92Var.F, p92Var.G);
        }
    }
}
