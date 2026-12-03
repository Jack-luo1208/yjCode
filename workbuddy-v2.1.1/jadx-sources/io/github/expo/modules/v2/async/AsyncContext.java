package io.github.expo.modules.v2.async;

import defpackage.ey;
import defpackage.f73;
import defpackage.k80;
import defpackage.mw;
import defpackage.pt;
import defpackage.ry2;
import defpackage.vx;
import defpackage.wu1;
import defpackage.xc0;
import defpackage.zx;
import io.github.expo.modules.v2.args.Bridge;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.core.ExpoModulesV2;
import io.github.expo.modules.v2.errors.ThrowableHelper;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u001eH\u0080\bø\u0001\u0000¢\u0006\u0004\b \u0010!J1\u0010*\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0000¢\u0006\u0004\b(\u0010)J1\u00101\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010+H\u0000¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u00105R\u0017\u00107\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010<\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020;8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010?R$\u0010B\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006L"}, d2 = {"Lio/github/expo/modules/v2/async/AsyncContext;", "", "Lio/github/expo/modules/v2/async/JSScheduler;", "scheduler", "<init>", "(Lio/github/expo/modules/v2/async/JSScheduler;)V", "", "pointer", "", "attach$react_release", "(J)V", "attach", "id", "Lio/github/expo/modules/v2/async/PromiseHandle;", "createPromise", "(J)Lio/github/expo/modules/v2/async/PromiseHandle;", "firstId", "", "count", "", "createPromises", "(JI)[Lio/github/expo/modules/v2/async/PromiseHandle;", "invalidate", "()V", "Ljava/lang/Runnable;", "job", "postSettle$react_release", "(Ljava/lang/Runnable;)V", "postSettle", "T", "Lkotlin/Function1;", "body", "inlineWindow$react_release", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "inlineWindow", "value", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "type", "", "buffered", "resolveOnJSThread$react_release", "(JLjava/lang/Object;Lio/github/expo/modules/v2/types/TypeDescriptor;Z)V", "resolveOnJSThread", "", "code", "message", "stack", "rejectOnJSThread$react_release", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "rejectOnJSThread", "drainInlineSettle", "Lio/github/expo/modules/v2/async/JSScheduler;", "getScheduler", "()Lio/github/expo/modules/v2/async/JSScheduler;", "Lio/github/expo/modules/v2/async/JSDispatcher;", "dispatcher", "Lio/github/expo/modules/v2/async/JSDispatcher;", "getDispatcher", "()Lio/github/expo/modules/v2/async/JSDispatcher;", "Ley;", "scope", "Ley;", "getScope", "()Ley;", "exportScope", "getExportScope$react_release", "runtimePointer", "J", "getRuntimePointer$react_release", "()J", "inlineSettle", "Ljava/lang/Runnable;", "Ljava/lang/Thread;", "inlineThread", "Ljava/lang/Thread;", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AsyncContext {
    private static final Companion Companion = new Companion(null);
    private final JSDispatcher dispatcher;
    private final ey exportScope;
    private Runnable inlineSettle;
    private volatile Thread inlineThread;
    private volatile long runtimePointer;
    private final JSScheduler scheduler;
    private final ey scope;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0083 J#\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0083 J!\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0083 J!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0010H\u0083 J3\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0083 ¨\u0006\u0016"}, d2 = {"Lio/github/expo/modules/v2/async/AsyncContext$Companion;", "", "<init>", "()V", "nativeResolveBuffered", "", "runtimePointer", "", "id", "payloadLength", "", "nativeResolve", "value", "nativeResolveNumber", "", "nativeResolveBoolean", "", "nativeReject", "code", "", "message", "stack", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeReject(long runtimePointer, long id, String code, String message, String stack) {
            AsyncContext.nativeReject(runtimePointer, id, code, message, stack);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolve(long runtimePointer, long id, Object value) {
            AsyncContext.nativeResolve(runtimePointer, id, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolveBoolean(long runtimePointer, long id, boolean value) {
            AsyncContext.nativeResolveBoolean(runtimePointer, id, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolveBuffered(long runtimePointer, long id, int payloadLength) {
            AsyncContext.nativeResolveBuffered(runtimePointer, id, payloadLength);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolveNumber(long runtimePointer, long id, double value) {
            AsyncContext.nativeResolveNumber(runtimePointer, id, value);
        }
    }

    static {
        ExpoModulesV2.INSTANCE.load();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AsyncContext() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AsyncContext(JSScheduler jSScheduler) {
        jSScheduler.getClass();
        this.scheduler = jSScheduler;
        JSDispatcher jSDispatcher = new JSDispatcher(jSScheduler);
        this.dispatcher = jSDispatcher;
        vx ry2Var = new ry2();
        mw a = wu1.a((jSDispatcher != xc0.h ? (vx) jSDispatcher.fold(ry2Var, new pt(1)) : ry2Var).plus(new zx("expo-modules-v2")));
        this.scope = a;
        this.exportScope = new mw(a.h.plus(k80.b));
    }

    public /* synthetic */ AsyncContext(JSScheduler jSScheduler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DefaultJSScheduler() : jSScheduler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drainInlineSettle() {
        Runnable runnable = this.inlineSettle;
        if (runnable == null) {
            return;
        }
        this.inlineSettle = null;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeReject(long j, long j2, String str, String str2, String str3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolve(long j, long j2, Object obj);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolveBoolean(long j, long j2, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolveBuffered(long j, long j2, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolveNumber(long j, long j2, double d);

    public final void attach$react_release(long pointer) {
        this.runtimePointer = pointer;
    }

    public final PromiseHandle createPromise(long id) {
        return new PromiseHandle(id, this);
    }

    public final PromiseHandle[] createPromises(long firstId, int count) {
        PromiseHandle[] promiseHandleArr = new PromiseHandle[count];
        for (int i = 0; i < count; i++) {
            promiseHandleArr[i] = new PromiseHandle(i + firstId, this);
        }
        return promiseHandleArr;
    }

    public final JSDispatcher getDispatcher() {
        return this.dispatcher;
    }

    /* renamed from: getExportScope$react_release, reason: from getter */
    public final ey getExportScope() {
        return this.exportScope;
    }

    /* renamed from: getRuntimePointer$react_release, reason: from getter */
    public final long getRuntimePointer() {
        return this.runtimePointer;
    }

    public final JSScheduler getScheduler() {
        return this.scheduler;
    }

    public final ey getScope() {
        return this.scope;
    }

    public final <T> T inlineWindow$react_release(Function1 body) {
        body.getClass();
        try {
            this.inlineThread = Thread.currentThread();
            T t = (T) body.invoke(this);
            this.inlineThread = null;
            drainInlineSettle();
            return t;
        } finally {
        }
    }

    public final void invalidate() {
        this.runtimePointer = 0L;
        wu1.f(this.scope, new CancellationException("The JavaScript runtime was closed"));
        this.scheduler.close();
    }

    public final void postSettle$react_release(Runnable job) {
        job.getClass();
        if (this.inlineThread == Thread.currentThread() && this.inlineSettle == null) {
            this.inlineSettle = job;
        } else {
            this.scheduler.post(job);
        }
    }

    public final void rejectOnJSThread$react_release(long id, String code, String message, String stack) {
        code.getClass();
        message.getClass();
        long j = this.runtimePointer;
        if (j == 0) {
            return;
        }
        Companion.nativeReject(j, id, code, message, stack);
    }

    public final void resolveOnJSThread$react_release(long id, Object value, TypeDescriptor type, boolean buffered) {
        type.getClass();
        long j = this.runtimePointer;
        long j2 = 0;
        if (j == 0) {
            return;
        }
        try {
            if (buffered) {
                try {
                    Companion.nativeResolveBuffered(j, id, Trampoline.writeResult(value, type));
                    return;
                } catch (Throwable th) {
                    th = th;
                    j2 = id;
                    Throwable th2 = th;
                    ThrowableHelper throwableHelper = ThrowableHelper.INSTANCE;
                    rejectOnJSThread$react_release(j2, throwableHelper.codeOf(th2), throwableHelper.messageOf(th2), f73.Z(th2));
                    return;
                }
            }
            if (type == TypeDescriptor.Bool.INSTANCE) {
                Companion companion = Companion;
                value.getClass();
                companion.nativeResolveBoolean(j, id, ((Boolean) value).booleanValue());
            } else {
                if (!(type instanceof TypeDescriptor.Primitive)) {
                    Companion.nativeResolve(j, id, Bridge.toJni(value, type));
                    return;
                }
                Companion companion2 = Companion;
                value.getClass();
                companion2.nativeResolveNumber(j, id, ((Number) value).doubleValue());
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
