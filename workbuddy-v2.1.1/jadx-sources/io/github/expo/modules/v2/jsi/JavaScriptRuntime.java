package io.github.expo.modules.v2.jsi;

import defpackage.ab0;
import defpackage.cb0;
import defpackage.io1;
import defpackage.jr0;
import defpackage.n20;
import defpackage.w82;
import defpackage.ya;
import io.github.expo.kolibri.NativeObject;
import io.github.expo.modules.v2.ExpoContext;
import io.github.expo.modules.v2.ExpoObject;
import io.github.expo.modules.v2.async.AsyncContext;
import io.github.expo.modules.v2.async.JSScheduler;
import io.github.expo.modules.v2.modules.ModuleRegistry;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 >2\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001>B)\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0082 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0018\u0010\u0017J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0087 ¢\u0006\u0004\b\u0013\u0010\u001fJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0016\u0010 J\u0010\u0010\u0018\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0018\u0010 J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0087 ¢\u0006\u0004\b\u001b\u0010!J\u0010\u0010\u001d\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u001d\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\"J%\u0010+\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R$\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b9\u0010\"R\u0011\u0010=\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lio/github/expo/modules/v2/jsi/JavaScriptRuntime;", "Lio/github/expo/kolibri/NativeObject;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lio/github/expo/modules/v2/async/AsyncContext;", "asyncContext", "Lio/github/expo/kolibri/NativePointer;", "pointer", "Lio/github/expo/modules/v2/ExpoContext;", "context", "", "ownsContext", "<init>", "(Lio/github/expo/modules/v2/async/AsyncContext;JLio/github/expo/modules/v2/ExpoContext;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "script", "sourceURL", "Lio/github/expo/modules/v2/jsi/JavaScriptValue;", "evaluate", "(JLjava/lang/String;Ljava/lang/String;)Lio/github/expo/modules/v2/jsi/JavaScriptValue;", "Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "global", "(J)Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "createObject", "Lio/github/expo/modules/v2/ExpoObject;", "instance", "jsObjectOf", "(JLio/github/expo/modules/v2/ExpoObject;)Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "drainMicrotasks", "(J)Z", "(Ljava/lang/String;Ljava/lang/String;)Lio/github/expo/modules/v2/jsi/JavaScriptValue;", "()Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "(Lio/github/expo/modules/v2/ExpoObject;)Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "()Z", "drainJobs", "Lab0;", "timeout", "Lkotlin/Function0;", "until", "", "runEventLoop-VtjQ1oo", "(JLjr0;)V", "runEventLoop", "close", "()V", "Lio/github/expo/modules/v2/async/AsyncContext;", "getAsyncContext", "()Lio/github/expo/modules/v2/async/AsyncContext;", "Lio/github/expo/modules/v2/ExpoContext;", "getContext", "()Lio/github/expo/modules/v2/ExpoContext;", "Z", "Ljava/lang/Thread;", "jsThread", "Ljava/lang/Thread;", "value", "isClosed", "Lio/github/expo/modules/v2/modules/ModuleRegistry;", "getModuleRegistry", "()Lio/github/expo/modules/v2/modules/ModuleRegistry;", "moduleRegistry", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class JavaScriptRuntime extends NativeObject implements AutoCloseable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AsyncContext asyncContext;
    private final ExpoContext context;
    private volatile boolean isClosed;
    private final Thread jsThread;
    private final boolean ownsContext;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/jsi/JavaScriptRuntime$Companion;", "", "<init>", "()V", "current", "Lio/github/expo/modules/v2/jsi/JavaScriptRuntime;", "getCurrent$annotations", "getCurrent", "()Lio/github/expo/modules/v2/jsi/JavaScriptRuntime;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getCurrent$annotations() {
        }

        public final JavaScriptRuntime getCurrent() {
            return CurrentRuntime.INSTANCE.get();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JavaScriptRuntime(AsyncContext asyncContext, long j, ExpoContext expoContext, boolean z) {
        super(j, null);
        asyncContext.getClass();
        expoContext.getClass();
        this.asyncContext = asyncContext;
        this.context = expoContext;
        this.ownsContext = z;
        Thread currentThread = Thread.currentThread();
        currentThread.getClass();
        this.jsThread = currentThread;
        asyncContext.attach$react_release(j);
        CurrentRuntime.INSTANCE.set(new WeakReference<>(this));
    }

    public /* synthetic */ JavaScriptRuntime(AsyncContext asyncContext, long j, ExpoContext expoContext, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(asyncContext, j, expoContext, z);
    }

    private final native JavaScriptObject createObject(long pointer);

    private final native boolean drainMicrotasks(long pointer);

    private final native JavaScriptValue evaluate(long pointer, String script, String sourceURL);

    public static /* synthetic */ JavaScriptValue evaluate$default(JavaScriptRuntime javaScriptRuntime, String str, String str2, int i, Object obj) {
        if (obj != null) {
            w82.t("Super calls with default arguments not supported in this target, function: evaluate");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = "<eval>";
        }
        return javaScriptRuntime.evaluate(str, str2);
    }

    public static final JavaScriptRuntime getCurrent() {
        return INSTANCE.getCurrent();
    }

    private final native JavaScriptObject global(long pointer);

    private final native JavaScriptObject jsObjectOf(long pointer, ExpoObject instance);

    /* renamed from: runEventLoop-VtjQ1oo$default, reason: not valid java name */
    public static /* synthetic */ void m168runEventLoopVtjQ1oo$default(JavaScriptRuntime javaScriptRuntime, long j, jr0 jr0Var, int i, Object obj) {
        if (obj != null) {
            w82.t("Super calls with default arguments not supported in this target, function: runEventLoop-VtjQ1oo");
            return;
        }
        if ((i & 1) != 0) {
            int i2 = ab0.k;
            j = n20.k0(5, cb0.SECONDS);
        }
        javaScriptRuntime.m169runEventLoopVtjQ1oo(j, jr0Var);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.isClosed = true;
        if (Thread.currentThread() == this.jsThread) {
            CurrentRuntime currentRuntime = CurrentRuntime.INSTANCE;
            WeakReference<JavaScriptRuntime> raw = currentRuntime.raw();
            if ((raw != null ? raw.get() : null) == this) {
                currentRuntime.set(null);
            }
        }
        if (this.ownsContext) {
            this.context.close();
        }
        this.asyncContext.invalidate();
        destroy();
    }

    public final JavaScriptObject createObject() {
        return createObject(this.nativePointer);
    }

    public final boolean drainJobs() {
        int drainPending;
        boolean z = false;
        do {
            drainPending = this.asyncContext.getScheduler().drainPending();
            z = z || drainPending > 0;
            drainMicrotasks();
        } while (drainPending != 0);
        return z;
    }

    public final boolean drainMicrotasks() {
        return drainMicrotasks(this.nativePointer);
    }

    public final JavaScriptValue evaluate(String script, String sourceURL) {
        script.getClass();
        sourceURL.getClass();
        return evaluate(this.nativePointer, script, sourceURL);
    }

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    public final ExpoContext getContext() {
        return this.context;
    }

    public final ModuleRegistry getModuleRegistry() {
        return this.context.getModuleRegistry();
    }

    public final JavaScriptObject global() {
        return global(this.nativePointer);
    }

    /* renamed from: isClosed, reason: from getter */
    public final boolean getIsClosed() {
        return this.isClosed;
    }

    public final JavaScriptObject jsObjectOf(ExpoObject instance) {
        instance.getClass();
        return jsObjectOf(this.nativePointer, instance);
    }

    /* renamed from: runEventLoop-VtjQ1oo, reason: not valid java name */
    public final void m169runEventLoopVtjQ1oo(long timeout, jr0 until) {
        long l0;
        until.getClass();
        int i = io1.b;
        long nanoTime = System.nanoTime() - io1.a;
        while (true) {
            drainJobs();
            if (((Boolean) until.invoke()).booleanValue()) {
                return;
            }
            int i2 = io1.b;
            long nanoTime2 = System.nanoTime() - io1.a;
            long j = Long.MAX_VALUE;
            if ((1 | (nanoTime - 1)) == Long.MAX_VALUE) {
                l0 = ab0.j(nanoTime < 0 ? ab0.j : ab0.i);
            } else {
                long j2 = nanoTime2 - nanoTime;
                long j3 = (j2 ^ nanoTime2) & (~(j2 ^ nanoTime));
                cb0 cb0Var = cb0.NANOSECONDS;
                if (j3 < 0) {
                    cb0 cb0Var2 = cb0.MILLISECONDS;
                    if (cb0Var.compareTo(cb0Var2) < 0) {
                        int i3 = ab0.k;
                        l0 = ab0.f(n20.l0((nanoTime2 / 1000000) - (nanoTime / 1000000), cb0Var2), n20.l0((nanoTime2 % 1000000) - (nanoTime % 1000000), cb0Var));
                    } else {
                        l0 = ab0.j(j2 < 0 ? ab0.j : ab0.i);
                    }
                } else {
                    l0 = n20.l0(j2, cb0Var);
                }
            }
            long f = ab0.f(timeout, ab0.j(l0));
            if (ab0.c(f, 0L) <= 0) {
                ya.h(ab0.i(timeout), " with the condition still unmet", "runEventLoop timed out after ");
                return;
            }
            JSScheduler scheduler = this.asyncContext.getScheduler();
            long j4 = f >> 1;
            if ((((int) f) & 1) == 0) {
                j = j4;
            } else if (j4 <= 9223372036854L) {
                j = j4 < -9223372036854L ? Long.MIN_VALUE : j4 * 1000000;
            }
            scheduler.awaitJob(j);
        }
    }
}
