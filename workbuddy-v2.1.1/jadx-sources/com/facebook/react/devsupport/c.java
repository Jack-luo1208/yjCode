package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate i;

    public /* synthetic */ c(CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate, int i) {
        this.h = i;
        this.i = webSocketDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.i;
        switch (i) {
            case 0:
                webSocketDelegate.didClose();
                webSocketDelegate.close();
                break;
            default:
                webSocketDelegate.didOpen();
                break;
        }
    }
}
