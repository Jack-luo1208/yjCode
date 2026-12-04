package defpackage;

import android.os.Handler;
import android.os.Message;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z52 extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        message.getClass();
        View view = (View) message.obj;
        if (view != null) {
            view.sendAccessibilityEvent(4);
        }
    }
}
