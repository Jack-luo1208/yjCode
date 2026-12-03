package expo.modules.kotlin.jni;

import defpackage.h02;
import expo.modules.kotlin.exception.CodedException;
import io.github.expo.modules.v2.jsi.AttachedRuntime;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lexpo/modules/kotlin/jni/PromiseImpl;", "Lh02;", "Lexpo/modules/kotlin/jni/JavaCallback;", "callback", "<init>", "(Lexpo/modules/kotlin/jni/JavaCallback;)V", "Lexpo/modules/kotlin/jni/JavaCallback;", "h", "()Lexpo/modules/kotlin/jni/JavaCallback;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PromiseImpl implements h02 {
    public final AtomicBoolean a;
    private final JavaCallback callback;

    public PromiseImpl(JavaCallback javaCallback) {
        javaCallback.getClass();
        this.callback = javaCallback;
        this.a = new AtomicBoolean(false);
    }

    @Override // defpackage.h02
    public final void a() {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.j();
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    @Override // defpackage.h02
    public final void b(boolean z) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.i(z);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    @Override // defpackage.h02
    public final void c(int i) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.d(i);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    @Override // defpackage.h02
    public final void d(double d) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.a(d);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    @Override // defpackage.h02
    public final void e(float f) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.c(f);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    @Override // defpackage.h02
    public final void f(CodedException codedException) {
        reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
    }

    @Override // defpackage.h02
    public final void g(Map map) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.h(map);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    /* renamed from: h, reason: from getter */
    public final JavaCallback getCallback() {
        return this.callback;
    }

    @Override // defpackage.h02
    public final void reject(String str, String str2, Throwable th) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                JavaCallback javaCallback = this.callback;
                if (str2 == null) {
                    str2 = th != null ? th.getMessage() : null;
                    if (str2 == null) {
                        str2 = AttachedRuntime.DEFAULT_ENGINE_NAME;
                    }
                }
                javaCallback.g(str, str2);
            } catch (Throwable th2) {
                atomicBoolean.set(false);
                throw th2;
            }
        }
    }

    @Override // defpackage.h02
    public final void resolve(Object obj) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.e(obj);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    @Override // defpackage.h02
    public final void resolve(String str) {
        str.getClass();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.f(str);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }
}
