package defpackage;

import android.view.Choreographer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e41 implements Choreographer.FrameCallback {
    public WritableArray a;
    public final /* synthetic */ JavaTimerManager b;

    public e41(JavaTimerManager javaTimerManager) {
        this.b = javaTimerManager;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        d41 d41Var;
        if (!this.b.o.get() || this.b.p.get()) {
            long j2 = j / 1000000;
            JavaTimerManager javaTimerManager = this.b;
            synchronized (javaTimerManager.l) {
                while (!javaTimerManager.w.isEmpty()) {
                    try {
                        Object peek = javaTimerManager.w.peek();
                        peek.getClass();
                        if (((d41) peek).b >= j2 || (d41Var = (d41) javaTimerManager.w.poll()) == null) {
                            break;
                        }
                        if (this.a == null) {
                            this.a = Arguments.createArray();
                        }
                        WritableArray writableArray = this.a;
                        if (writableArray != null) {
                            writableArray.pushInt(d41Var.a);
                        }
                        if (d41Var.d) {
                            d41Var.b = d41Var.c + j2;
                            javaTimerManager.w.add(d41Var);
                        } else {
                            javaTimerManager.n.remove(d41Var.a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            WritableArray writableArray2 = this.a;
            if (writableArray2 != null) {
                this.b.i.callTimers(writableArray2);
                this.a = null;
            }
            this.b.j.b(u62.k, this);
        }
    }
}
