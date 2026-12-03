package defpackage;

import android.view.Choreographer;
import com.swmansion.reanimated.css.CSSPlatformTransitionsManager;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class rl implements Choreographer.FrameCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rl(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CSSPlatformTransitionsManager.scheduleRetry$lambda$2((CSSPlatformTransitionsManager) obj, j);
                return;
            case 1:
                v62 v62Var = (v62) obj;
                synchronized (v62Var.b) {
                    try {
                        v62Var.d = false;
                        int length = v62Var.b.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            ArrayDeque arrayDeque = v62Var.b[i2];
                            int size = arrayDeque.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) arrayDeque.pollFirst();
                                if (frameCallback != null) {
                                    frameCallback.doFrame(j);
                                    v62Var.c--;
                                } else {
                                    wg0.g("ReactNative", "Tried to execute non-existent frame callback");
                                }
                            }
                        }
                        v62Var.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                ru ruVar = (ru) obj;
                ruVar.b = false;
                ((iu1) ruVar.d).invoke();
                return;
        }
    }
}
