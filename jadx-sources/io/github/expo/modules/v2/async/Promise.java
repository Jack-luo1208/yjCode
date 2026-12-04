package io.github.expo.modules.v2.async;

import defpackage.a21;
import io.github.expo.modules.v2.async.Promise;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002#\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004BI\b\u0016\u0012>\u0010\u000b\u001a:\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00028\u0000`\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\n\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\u0003\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lio/github/expo/modules/v2/async/Promise;", "T", "", "<init>", "()V", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "Lio/github/expo/modules/v2/async/Resolve;", "", "Lio/github/expo/modules/v2/async/Reject;", "executor", "(Lkotlin/jvm/functions/Function2;)V", "Lio/github/expo/modules/v2/async/Promise$State;", "state", "settle-IIjgR3k", "(Ljava/lang/Object;)V", "settle", "notifySubscribers-IIjgR3k", "notifySubscribers", "value", "resolve", "throwable", "reject", "(Ljava/lang/Throwable;)V", "Lio/github/expo/modules/v2/async/PromiseHandle;", "handle", "subscribe$react_release", "(Lio/github/expo/modules/v2/async/PromiseHandle;)V", "subscribe", "_state", "Ljava/lang/Object;", "_subscribers", "Lio/github/expo/modules/v2/async/PromiseHandle;", "Companion", "State", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Promise<T> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicReferenceFieldUpdater<Promise<?>, Object> OUTCOME = AtomicReferenceFieldUpdater.newUpdater(Promise.class, Object.class, "_state");
    private static final AtomicReferenceFieldUpdater<Promise<?>, PromiseHandle> SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(Promise.class, PromiseHandle.class, "_subscribers");
    private volatile Object _state;
    private volatile PromiseHandle _subscribers;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u0006¢\u0006\u0002\u0010\bJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u000b\u001a\u00020\fJ#\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\bR \u0010\u0011\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$Companion;", "", "<init>", "()V", "resolve", "Lio/github/expo/modules/v2/async/Promise;", "T", "value", "(Ljava/lang/Object;)Lio/github/expo/modules/v2/async/Promise;", "", "reject", "throwable", "", "settled", "state", "Lio/github/expo/modules/v2/async/Promise$State;", "settled-IIjgR3k", "OUTCOME", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "SUBSCRIBERS", "Lio/github/expo/modules/v2/async/PromiseHandle;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: settled-IIjgR3k, reason: not valid java name */
        private final <T> Promise<T> m88settledIIjgR3k(Object state) {
            Promise<T> promise = new Promise<>();
            ((Promise) promise)._state = state;
            return promise;
        }

        public final <T> Promise<T> reject(Throwable throwable) {
            throwable.getClass();
            return m88settledIIjgR3k(State.INSTANCE.m100rejected3i3jzCg(throwable));
        }

        public final Promise<Unit> resolve() {
            return m88settledIIjgR3k(State.INSTANCE.m101resolved3i3jzCg(Unit.INSTANCE));
        }

        public final <T> Promise<T> resolve(T value) {
            return m88settledIIjgR3k(State.INSTANCE.m101resolved3i3jzCg(value));
        }
    }

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0083@\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0088\u0001\u0002¨\u0006 "}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State;", "", "raw", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getRaw", "()Ljava/lang/Object;", "isSettled", "", "isSettled-impl", "(Ljava/lang/Object;)Z", "deliverTo", "", "handle", "Lio/github/expo/modules/v2/async/PromiseHandle;", "deliverTo-impl", "(Ljava/lang/Object;Lio/github/expo/modules/v2/async/PromiseHandle;)V", "equals", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Rejected", "PENDING", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Object Pending = m91constructorimpl(PENDING.INSTANCE);
        private final Object raw;

        /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State$Companion;", "", "<init>", "()V", "Pending", "Lio/github/expo/modules/v2/async/Promise$State;", "getPending-O54qCNY", "()Ljava/lang/Object;", "Ljava/lang/Object;", "resolved", "value", "resolved-3i3jzCg", "(Ljava/lang/Object;)Ljava/lang/Object;", "rejected", "throwable", "", "rejected-3i3jzCg", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: getPending-O54qCNY, reason: not valid java name */
            public final Object m99getPendingO54qCNY() {
                return State.Pending;
            }

            /* renamed from: rejected-3i3jzCg, reason: not valid java name */
            public final Object m100rejected3i3jzCg(Throwable throwable) {
                throwable.getClass();
                return State.m91constructorimpl(new Rejected(throwable));
            }

            /* renamed from: resolved-3i3jzCg, reason: not valid java name */
            public final Object m101resolved3i3jzCg(Object value) {
                return State.m91constructorimpl(value);
            }
        }

        /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State$PENDING;", "", "<init>", "()V", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PENDING {
            public static final PENDING INSTANCE = new PENDING();

            private PENDING() {
            }
        }

        /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/github/expo/modules/v2/async/Promise$State$Rejected;", "", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Rejected {
            private final Throwable throwable;

            public Rejected(Throwable th) {
                th.getClass();
                this.throwable = th;
            }

            public final Throwable getThrowable() {
                return this.throwable;
            }
        }

        private /* synthetic */ State(Object obj) {
            this.raw = obj;
        }

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ State m90boximpl(Object obj) {
            return new State(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: constructor-impl, reason: not valid java name */
        public static Object m91constructorimpl(Object obj) {
            return obj;
        }

        /* renamed from: deliverTo-impl, reason: not valid java name */
        public static final void m92deliverToimpl(Object obj, PromiseHandle promiseHandle) {
            promiseHandle.getClass();
            if (obj instanceof Rejected) {
                promiseHandle.reject(((Rejected) obj).getThrowable());
            } else {
                promiseHandle.resolveFollowed$react_release(obj);
            }
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m93equalsimpl(Object obj, Object obj2) {
            return (obj2 instanceof State) && a21.h(obj, ((State) obj2).m98unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m94equalsimpl0(Object obj, Object obj2) {
            return a21.h(obj, obj2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m95hashCodeimpl(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* renamed from: isSettled-impl, reason: not valid java name */
        public static final boolean m96isSettledimpl(Object obj) {
            return obj != PENDING.INSTANCE;
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m97toStringimpl(Object obj) {
            return "State(raw=" + obj + ")";
        }

        public boolean equals(Object obj) {
            return m93equalsimpl(this.raw, obj);
        }

        public final Object getRaw() {
            return this.raw;
        }

        public int hashCode() {
            return m95hashCodeimpl(this.raw);
        }

        public String toString() {
            return m97toStringimpl(this.raw);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Object m98unboximpl() {
            return this.raw;
        }
    }

    public Promise() {
        this._state = State.INSTANCE.m99getPendingO54qCNY();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Promise(Function2 function2) {
        this();
        function2.getClass();
        try {
            final int i = 0;
            final int i2 = 1;
            function2.invoke(new Function1(this) { // from class: g02
                public final /* synthetic */ Promise i;

                {
                    this.i = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit _init_$lambda$0;
                    Unit _init_$lambda$1;
                    int i3 = i;
                    Promise promise = this.i;
                    switch (i3) {
                        case 0:
                            _init_$lambda$0 = Promise._init_$lambda$0(promise, obj);
                            return _init_$lambda$0;
                        default:
                            _init_$lambda$1 = Promise._init_$lambda$1(promise, (Throwable) obj);
                            return _init_$lambda$1;
                    }
                }
            }, new Function1(this) { // from class: g02
                public final /* synthetic */ Promise i;

                {
                    this.i = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit _init_$lambda$0;
                    Unit _init_$lambda$1;
                    int i3 = i2;
                    Promise promise = this.i;
                    switch (i3) {
                        case 0:
                            _init_$lambda$0 = Promise._init_$lambda$0(promise, obj);
                            return _init_$lambda$0;
                        default:
                            _init_$lambda$1 = Promise._init_$lambda$1(promise, (Throwable) obj);
                            return _init_$lambda$1;
                    }
                }
            });
        } catch (Throwable th) {
            reject(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Promise promise, Object obj) {
        promise.resolve(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(Promise promise, Throwable th) {
        th.getClass();
        promise.reject(th);
        return Unit.INSTANCE;
    }

    /* renamed from: notifySubscribers-IIjgR3k, reason: not valid java name */
    private final void m86notifySubscribersIIjgR3k(Object state) {
        PromiseHandle andSet = SUBSCRIBERS.getAndSet(this, null);
        while (andSet != null) {
            PromiseHandle promiseHandle = andSet.nextSubscriber;
            State.m92deliverToimpl(state, andSet);
            andSet = promiseHandle;
        }
    }

    /* renamed from: settle-IIjgR3k, reason: not valid java name */
    private final void m87settleIIjgR3k(Object state) {
        AtomicReferenceFieldUpdater<Promise<?>, Object> atomicReferenceFieldUpdater = OUTCOME;
        Object m99getPendingO54qCNY = State.INSTANCE.m99getPendingO54qCNY();
        while (!atomicReferenceFieldUpdater.compareAndSet(this, m99getPendingO54qCNY, state)) {
            if (atomicReferenceFieldUpdater.get(this) != m99getPendingO54qCNY) {
                return;
            }
        }
        m86notifySubscribersIIjgR3k(state);
    }

    public final void reject(Throwable throwable) {
        throwable.getClass();
        m87settleIIjgR3k(State.INSTANCE.m100rejected3i3jzCg(throwable));
    }

    public final void resolve(T value) {
        m87settleIIjgR3k(State.INSTANCE.m101resolved3i3jzCg(value));
    }

    public final void subscribe$react_release(PromiseHandle handle) {
        handle.getClass();
        Object obj = this._state;
        if (State.m96isSettledimpl(obj)) {
            State.m92deliverToimpl(obj, handle);
            return;
        }
        loop0: while (true) {
            PromiseHandle promiseHandle = this._subscribers;
            handle.nextSubscriber = promiseHandle;
            AtomicReferenceFieldUpdater<Promise<?>, PromiseHandle> atomicReferenceFieldUpdater = SUBSCRIBERS;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, promiseHandle, handle)) {
                if (atomicReferenceFieldUpdater.get(this) != promiseHandle) {
                    break;
                }
            }
        }
        Object obj2 = this._state;
        if (State.m96isSettledimpl(obj2)) {
            m86notifySubscribersIIjgR3k(obj2);
        }
    }
}
