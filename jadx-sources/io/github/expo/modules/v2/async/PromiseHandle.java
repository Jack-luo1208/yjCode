package io.github.expo.modules.v2.async;

import com.facebook.react.bridge.BaseJavaModule;
import defpackage.f73;
import defpackage.u41;
import defpackage.vw2;
import defpackage.w82;
import defpackage.wa2;
import io.github.expo.modules.v2.errors.ThrowableHelper;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082\b¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u001e\u0010\u0011\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\u00172\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u001c\u0010)\u001a\u00020(8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b)\u0010*\u0012\u0004\b+\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010/R\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00100R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100¨\u00063"}, d2 = {"Lio/github/expo/modules/v2/async/PromiseHandle;", "Ljava/lang/Runnable;", "", "id", "Lio/github/expo/modules/v2/async/AsyncContext;", "context", "<init>", "(JLio/github/expo/modules/v2/async/AsyncContext;)V", "", "settled", "()Z", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "type", "buffered", "Lkotlin/Function1;", "Lpw;", "", "block", "Lu41;", "launch", "(Lio/github/expo/modules/v2/types/TypeDescriptor;ZLkotlin/jvm/functions/Function1;)Lu41;", "Lio/github/expo/modules/v2/async/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "", "subscribeTo", "(Lio/github/expo/modules/v2/async/Promise;Lio/github/expo/modules/v2/types/TypeDescriptor;Z)V", "value", "resolve", "(Ljava/lang/Object;Lio/github/expo/modules/v2/types/TypeDescriptor;Z)V", "resolveFollowed$react_release", "(Ljava/lang/Object;)V", "resolveFollowed", "", "throwable", "reject", "(Ljava/lang/Throwable;)V", "run", "()V", "J", "Lio/github/expo/modules/v2/async/AsyncContext;", "", "_settled", "I", "get_settled$react_release$annotations", "nextSubscriber", "Lio/github/expo/modules/v2/async/PromiseHandle;", "Ljava/lang/Object;", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "Z", "rejected", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PromiseHandle implements Runnable {

    @Deprecated
    public static final String CANCELLED_CODE = "ERR_CANCELED";
    private static final Companion Companion = new Companion(null);
    private static final AtomicIntegerFieldUpdater<PromiseHandle> SETTLED = AtomicIntegerFieldUpdater.newUpdater(PromiseHandle.class, "_settled");
    public volatile int _settled;
    private boolean buffered;
    private final AsyncContext context;
    private final long id;
    public PromiseHandle nextSubscriber;
    private boolean rejected;
    private TypeDescriptor type;
    private Object value;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/async/PromiseHandle$Companion;", "", "<init>", "()V", "CANCELLED_CODE", "", "SETTLED", "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "Lio/github/expo/modules/v2/async/PromiseHandle;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PromiseHandle(long j, AsyncContext asyncContext) {
        asyncContext.getClass();
        this.id = j;
        this.context = asyncContext;
    }

    public static /* synthetic */ void get_settled$react_release$annotations() {
    }

    private final boolean settled() {
        return SETTLED.compareAndSet(this, 0, 1);
    }

    public final u41 launch(TypeDescriptor type, boolean buffered, Function1 block) {
        type.getClass();
        block.getClass();
        AsyncContext asyncContext = this.context;
        try {
            asyncContext.inlineThread = Thread.currentThread();
            vw2 G = wa2.G(asyncContext.getExportScope(), null, null, new PromiseHandle$launch$1$1(this, block, type, buffered, null), 3);
            asyncContext.inlineThread = null;
            asyncContext.drainInlineSettle();
            return G;
        } finally {
        }
    }

    public final void reject(Throwable throwable) {
        throwable.getClass();
        if (SETTLED.compareAndSet(this, 0, 1)) {
            this.value = new String[]{throwable instanceof CancellationException ? CANCELLED_CODE : ThrowableHelper.INSTANCE.codeOf(throwable), ThrowableHelper.INSTANCE.messageOf(throwable), f73.Z(throwable)};
            this.rejected = true;
            this.context.postSettle$react_release(this);
        }
    }

    public final void resolve(Object value, TypeDescriptor type, boolean buffered) {
        type.getClass();
        if (SETTLED.compareAndSet(this, 0, 1)) {
            this.value = value;
            this.type = type;
            this.buffered = buffered;
            this.context.postSettle$react_release(this);
        }
    }

    public final void resolveFollowed$react_release(Object value) {
        if (SETTLED.compareAndSet(this, 0, 1)) {
            this.value = value;
            this.context.postSettle$react_release(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.value;
        this.value = null;
        if (this.rejected) {
            obj.getClass();
            String[] strArr = (String[]) obj;
            this.context.rejectOnJSThread$react_release(this.id, strArr[0], strArr[1], strArr[2]);
            return;
        }
        AsyncContext asyncContext = this.context;
        long j = this.id;
        TypeDescriptor typeDescriptor = this.type;
        if (typeDescriptor != null) {
            asyncContext.resolveOnJSThread$react_release(j, obj, typeDescriptor, this.buffered);
        } else {
            w82.r("Required value was null.");
        }
    }

    public final void subscribeTo(Promise<?> promise, TypeDescriptor type, boolean buffered) {
        promise.getClass();
        type.getClass();
        this.type = type;
        this.buffered = buffered;
        AsyncContext asyncContext = this.context;
        try {
            asyncContext.inlineThread = Thread.currentThread();
            promise.subscribe$react_release(this);
            asyncContext.inlineThread = null;
            asyncContext.drainInlineSettle();
        } finally {
        }
    }
}
