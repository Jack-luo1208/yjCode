package defpackage;

import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gt2 implements Handler.Callback {
    public final /* synthetic */ a2 a;

    public gt2(a2 a2Var) {
        this.a = a2Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        a2 a2Var = this.a;
        if (message.obj != null) {
            ya.a();
            return false;
        }
        synchronized (a2Var.a) {
            throw null;
        }
    }
}
