package defpackage;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v62 {
    public static v62 f;
    public tw2 a;
    public final ArrayDeque[] b;
    public int c;
    public boolean d;
    public final rl e;

    public v62(op opVar) {
        int c = u62.n.c();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[c];
        for (int i = 0; i < c; i++) {
            arrayDequeArr[i] = new ArrayDeque();
        }
        this.b = arrayDequeArr;
        this.e = new rl(1, this);
        UiThreadUtil.runOnUiThread(new t62(this, opVar));
    }

    public final void a() {
        f73.g(this.c >= 0);
        if (this.c == 0 && this.d) {
            tw2 tw2Var = this.a;
            if (tw2Var != null) {
                rl rlVar = this.e;
                rlVar.getClass();
                ((Choreographer) tw2Var.i).removeFrameCallback(rlVar);
            }
            this.d = false;
        }
    }

    public final void b(u62 u62Var, Choreographer.FrameCallback frameCallback) {
        frameCallback.getClass();
        synchronized (this.b) {
            this.b[u62Var.h].addLast(frameCallback);
            boolean z = true;
            int i = this.c + 1;
            this.c = i;
            if (i <= 0) {
                z = false;
            }
            f73.g(z);
            c();
        }
    }

    public final void c() {
        if (this.d) {
            return;
        }
        tw2 tw2Var = this.a;
        if (tw2Var == null) {
            UiThreadUtil.runOnUiThread(new t62(this));
            return;
        }
        rl rlVar = this.e;
        rlVar.getClass();
        ((Choreographer) tw2Var.i).postFrameCallback(rlVar);
        this.d = true;
    }

    public final void d(u62 u62Var, Choreographer.FrameCallback frameCallback) {
        synchronized (this.b) {
            try {
                if (this.b[u62Var.h].removeFirstOccurrence(frameCallback)) {
                    this.c--;
                    a();
                } else {
                    wg0.g("ReactNative", "Tried to remove non-existent frame callback");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
