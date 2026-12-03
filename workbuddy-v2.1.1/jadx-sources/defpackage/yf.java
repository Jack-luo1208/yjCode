package defpackage;

import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yf implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            message.obj.getClass();
            ya.a();
            return false;
        }
        if (i != 1) {
            return false;
        }
        message.obj.getClass();
        ya.a();
        return false;
    }
}
