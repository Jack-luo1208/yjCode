package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class si3 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ WorkletsWebSocket i;

    public /* synthetic */ si3(WorkletsWebSocket workletsWebSocket, int i) {
        this.h = i;
        this.i = workletsWebSocket;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        WorkletsWebSocket workletsWebSocket = this.i;
        switch (i) {
            case 0:
                workletsWebSocket.abort("The peer did not complete the closing handshake.");
                break;
            default:
                workletsWebSocket.run();
                break;
        }
    }
}
