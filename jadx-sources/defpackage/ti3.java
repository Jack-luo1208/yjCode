package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ti3 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ WorkletsWebSocket i;
    public final /* synthetic */ byte[] j;

    public /* synthetic */ ti3(WorkletsWebSocket workletsWebSocket, int i, byte[] bArr) {
        this.h = i;
        this.i = workletsWebSocket;
        this.j = bArr;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Unit close$lambda$3;
        Unit sendPong$lambda$18;
        int i = this.h;
        byte[] bArr = this.j;
        WorkletsWebSocket workletsWebSocket = this.i;
        switch (i) {
            case 0:
                close$lambda$3 = WorkletsWebSocket.close$lambda$3(workletsWebSocket, bArr);
                return close$lambda$3;
            default:
                sendPong$lambda$18 = WorkletsWebSocket.sendPong$lambda$18(workletsWebSocket, bArr);
                return sendPong$lambda$18;
        }
    }
}
