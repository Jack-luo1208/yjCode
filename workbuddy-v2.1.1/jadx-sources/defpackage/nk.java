package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.dialog.DialogModule;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class nk implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ nk(Object obj, Object obj2, Object obj3, int i) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                sk skVar = (sk) this.i;
                gm gmVar = (gm) this.j;
                ed0 ed0Var = (ed0) this.k;
                tw2 tw2Var = skVar.g;
                try {
                    skVar.e(gmVar, ed0Var);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        ed0Var.getClass();
                        tw2Var.H(gmVar, ed0Var);
                        ed0Var.close();
                    }
                }
            case 1:
                ViewGroup viewGroup = (ViewGroup) this.i;
                View view = (View) this.j;
                q20 q20Var = (q20) this.k;
                viewGroup.getClass();
                viewGroup.endViewTransition(view);
                ((du2) q20Var.c.h).c(q20Var);
                return;
            case 2:
                DialogModule.showAlert$lambda$0((x60) this.i, (Bundle) this.j, (Callback) this.k);
                return;
            case 3:
                hh hhVar = (hh) this.i;
                a21 a21Var = (a21) this.j;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.k;
                try {
                    um0 q = pa3.q(hhVar.h);
                    if (q == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    tm0 tm0Var = (tm0) ((zb0) q.b);
                    synchronized (tm0Var.k) {
                        tm0Var.m = threadPoolExecutor;
                    }
                    ((zb0) q.b).a(new bc0(a21Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    a21Var.S(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 4:
                Runnable runnable = (Runnable) this.i;
                AtomicReference atomicReference = (AtomicReference) this.j;
                CountDownLatch countDownLatch = (CountDownLatch) this.k;
                try {
                    runnable.run();
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            default:
                PseudoSelectorManager.attachHover$lambda$8((PseudoSelectorManager) this.i, (View) this.j, (View) this.k);
                return;
        }
    }
}
