package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.uimanager.UIManagerModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xa2 extends GuardedRunnable {
    public final /* synthetic */ ya2 h;
    public final /* synthetic */ m01 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa2(ya2 ya2Var, m01 m01Var, v23 v23Var) {
        super(v23Var);
        this.h = ya2Var;
        this.i = m01Var;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        ya2 ya2Var = this.h;
        UIManagerModule uIManagerModule = (UIManagerModule) ya2Var.getReactContext().a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            int id = ya2Var.getId();
            m01 m01Var = this.i;
            uIManagerModule.updateInsetsPadding(id, m01Var.b, m01Var.a, m01Var.d, m01Var.c);
        }
    }
}
