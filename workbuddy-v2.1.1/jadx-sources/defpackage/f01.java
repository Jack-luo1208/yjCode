package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f01 extends InputConnectionWrapper {
    public final /* synthetic */ ej a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f01(InputConnection inputConnection, ej ejVar) {
        super(inputConnection, false);
        this.a = ejVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        oc0 oc0Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            oc0Var = new oc0(9, new h01(inputContentInfo));
        }
        if (this.a.f(oc0Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
