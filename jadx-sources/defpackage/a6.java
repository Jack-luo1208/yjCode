package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class a6 implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ a6(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread writer$lambda$0;
        Thread FORCED_CLOSE_TIMER$lambda$25;
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setPriority(1);
                return thread;
            case 1:
                writer$lambda$0 = WorkletsWebSocket.writer$lambda$0(runnable);
                return writer$lambda$0;
            default:
                FORCED_CLOSE_TIMER$lambda$25 = WorkletsWebSocket.FORCED_CLOSE_TIMER$lambda$25(runnable);
                return FORCED_CLOSE_TIMER$lambda$25;
        }
    }
}
