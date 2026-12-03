package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yw1 extends jh2 {
    public final l b;

    public yw1(Context context) {
        context.getClass();
        b60 b60Var = new b60(context, new is1(24));
        this.b = new l(b60Var, context, b60Var.b);
    }

    @Override // defpackage.jh2, defpackage.k60
    public final void p() {
        l lVar = this.b;
        if (((CxxInspectorPackagerConnection) lVar.l) != null) {
            wg0.t("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new h60(lVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
