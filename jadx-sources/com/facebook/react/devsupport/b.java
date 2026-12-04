package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import java.io.Serializable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int h = 0;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate i;
    public final /* synthetic */ Serializable j;

    public /* synthetic */ b(Exception exc, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.j = exc;
        this.i = webSocketDelegate;
    }

    public /* synthetic */ b(String str, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.i = webSocketDelegate;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Serializable serializable = this.j;
        CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.i;
        switch (i) {
            case 0:
                String message = ((Exception) serializable).getMessage();
                if (message == null) {
                    message = "<Unknown error>";
                }
                webSocketDelegate.didFailWithError(null, message);
                webSocketDelegate.close();
                break;
            default:
                webSocketDelegate.didReceiveMessage((String) serializable);
                break;
        }
    }
}
