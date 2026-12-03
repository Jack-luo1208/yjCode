package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ch implements Executor {
    public final /* synthetic */ int h;
    public Object i;

    public ch(int i) {
        this.h = i;
        switch (i) {
            case 1:
                this.i = new Handler(Looper.getMainLooper());
                break;
            case 4:
                break;
            default:
                this.i = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public /* synthetic */ ch(Handler handler, int i) {
        this.h = i;
        this.i = handler;
    }

    public void a() {
        ThreadLocal threadLocal = (ThreadLocal) this.i;
        Integer num = (Integer) threadLocal.get();
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue() - 1;
        if (intValue == 0) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(intValue));
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.h) {
            case 0:
                ((Handler) this.i).post(runnable);
                return;
            case 1:
                ((Handler) this.i).post(runnable);
                return;
            case 2:
                Handler handler = (Handler) this.i;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 3:
                Handler handler2 = (Handler) this.i;
                runnable.getClass();
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            default:
                ThreadLocal threadLocal = (ThreadLocal) this.i;
                Integer num = (Integer) threadLocal.get();
                if (num == null) {
                    num = 0;
                }
                int intValue = num.intValue() + 1;
                threadLocal.set(Integer.valueOf(intValue));
                try {
                    if (intValue <= 15) {
                        runnable.run();
                    } else {
                        ii.c.a.execute(runnable);
                    }
                    a();
                    return;
                } catch (Throwable th) {
                    a();
                    throw th;
                }
        }
    }
}
