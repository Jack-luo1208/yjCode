package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e62 extends e72 {
    public final /* synthetic */ f62 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e62(f62 f62Var, Activity activity, y92 y92Var, Bundle bundle) {
        super(activity, y92Var, bundle);
        this.h = f62Var;
    }

    @Override // defpackage.e72
    public final va2 a() {
        va2 createRootView = this.h.createRootView();
        return createRootView == null ? super.a() : createRootView;
    }
}
