package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p4 implements Executor {
    public final /* synthetic */ int h;

    public /* synthetic */ p4(int i) {
        this.h = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.h) {
            case 0:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
            case 1:
                new Thread(runnable).start();
                break;
            case 2:
                runnable.getClass();
                runnable.run();
                break;
            case 3:
                runnable.getClass();
                UiThreadUtil.runOnUiThread(runnable);
                break;
            default:
                runnable.getClass();
                if (!UiThreadUtil.isOnUiThread()) {
                    UiThreadUtil.runOnUiThread(runnable);
                    break;
                } else {
                    runnable.run();
                    break;
                }
        }
    }
}
