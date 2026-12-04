package defpackage;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.runtime.ReactHostImpl;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.webview.DomWebView;
import expo.modules.webview.ScrollToParam;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.react.ReactJSScheduler;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class z7 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ z7(Object obj, int i, Object obj2) {
        this.h = i;
        this.j = obj;
        this.i = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = 0;
        switch (this.h) {
            case 0:
                ((yt1) this.j).a((x7) this.i);
                return;
            case 1:
                m9 m9Var = (m9) this.j;
                x7 x7Var = (x7) this.i;
                Iterator it = ((CopyOnWriteArrayList) m9Var.i).iterator();
                it.getClass();
                while (it.hasNext()) {
                    ((yt1) it.next()).a(x7Var);
                }
                return;
            case 2:
                k8 k8Var = (k8) this.j;
                try {
                    ((Runnable) this.i).run();
                    return;
                } finally {
                    k8Var.a();
                }
            case 3:
                z20 z20Var = (z20) this.j;
                ViewGroup viewGroup = (ViewGroup) this.i;
                viewGroup.getClass();
                Iterator it2 = z20Var.c.iterator();
                while (it2.hasNext()) {
                    du2 du2Var = (du2) ((a30) it2.next()).h;
                    View view = du2Var.c.O;
                    if (view != null) {
                        jv1.a(du2Var.a, view, viewGroup);
                    }
                }
                return;
            case 4:
                DomWebView.scrollTo$lambda$4((ScrollToParam) this.j, (DomWebView) this.i);
                return;
            case BinaryTag.DOUBLE /* 5 */:
                ((sn) this.j).E((nu0) this.i, Unit.INSTANCE);
                return;
            case BinaryTag.LIST /* 6 */:
                ((Function1) this.j).invoke((Drawable) this.i);
                return;
            case BinaryTag.MAP /* 7 */:
                AtomicReference atomicReference = (AtomicReference) this.j;
                CountDownLatch countDownLatch = (CountDownLatch) this.i;
                IllegalStateException illegalStateException = new IllegalStateException("JavaScript heap work was cancelled before it could run.");
                while (!atomicReference.compareAndSet(null, illegalStateException) && atomicReference.get() == null) {
                }
                countDownLatch.countDown();
                return;
            case 8:
                MessageQueueThreadImpl.callOnQueue$lambda$0((SimpleSettableFuture) this.j, (Callable) this.i);
                return;
            case 9:
                ((yp1) this.j).k((me0) this.i);
                return;
            case 10:
                PseudoSelectorManager.attachFocusListener$lambda$7((View) this.j, (p32) this.i);
                return;
            case 11:
                n42 n42Var = (n42) this.j;
                uq1 uq1Var = (uq1) this.i;
                n42Var.a0 = null;
                n42Var.l0 = true;
                n42Var.w(l42.k, uq1Var);
                return;
            case 12:
                n42 n42Var2 = (n42) this.j;
                h42 h42Var = (h42) this.i;
                n42Var2.V = null;
                n42Var2.u(h42Var);
                h42 h42Var2 = n42Var2.W;
                if (h42Var2 != null) {
                    n42Var2.W = null;
                    n42Var2.u(h42Var2);
                    return;
                }
                return;
            case 13:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.j;
                g13 g13Var = (g13) this.i;
                AtomicInteger atomicInteger = ReactHostImpl.x;
                Exception c = g13Var.c();
                if (c != null) {
                    reactHostImpl.g(c);
                    return;
                } else {
                    w82.r("Required value was null.");
                    return;
                }
            case 14:
                i92 i92Var = (i92) this.j;
                uz1 uz1Var = (uz1) this.i;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
                synchronized (i92Var.p) {
                    while (i92Var.o.booleanValue()) {
                        try {
                            i92Var.p.wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                }
                i92Var.n = true;
                try {
                    Process.setThreadPriority(-4);
                    ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
                    ((JavaScriptExecutorFactory) uz1Var.i).create();
                    throw new UnsupportedOperationException("ReactInstanceManager.createReactContext is unsupported. CatalystInstanceImpl has been removed.");
                } catch (Exception e) {
                    i92Var.n = false;
                    i92Var.c = null;
                    jh2 jh2Var = i92Var.g;
                    jh2Var.getClass();
                    jh2Var.a.handleException(e);
                    return;
                }
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                ReactJSScheduler.post$lambda$0((Runnable) this.j, (ReactJSScheduler) this.i);
                return;
            case 16:
                ((zk2) this.j).A((Typeface) this.i);
                return;
            case 17:
                Callable callable = (Callable) this.j;
                uz1 uz1Var2 = (uz1) this.i;
                e13 e13Var = new e13(uz1Var2, i);
                try {
                    g13 g13Var2 = (g13) callable.call();
                    synchronized (g13Var2.a) {
                        try {
                            synchronized (g13Var2.a) {
                                z = g13Var2.b;
                            }
                            if (z) {
                                e13Var.a(g13Var2);
                            } else {
                                g13Var2.f.add(e13Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (CancellationException unused2) {
                    uz1Var2.n();
                    return;
                } catch (Exception e2) {
                    uz1Var2.o(e2);
                    return;
                }
            default:
                WorkletsWebSocket.enqueue$lambda$22((jr0) this.j, (WorkletsWebSocket) this.i);
                return;
        }
    }
}
