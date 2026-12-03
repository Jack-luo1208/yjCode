package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ah0 implements Choreographer.FrameCallback {
    public volatile boolean a;
    public boolean b;
    public final /* synthetic */ bh0 c;

    public ah0(bh0 bh0Var) {
        this.c = bh0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        UiThreadUtil.assertOnUiThread();
        if (this.b) {
            this.a = false;
        } else {
            v62 v62Var = v62.f;
            if (v62Var == null) {
                w82.r("ReactChoreographer needs to be initialized.");
                return;
            }
            v62Var.b(u62.k, this.c.l);
        }
        Trace.beginSection(f00.p0("BatchEventDispatchedListeners"));
        try {
            Iterator it = this.c.k.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((kg) it.next()).onBatchEventDispatched();
            }
        } finally {
            Trace.endSection();
        }
    }
}
