package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k21 extends x41 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(k21.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final dl o;

    public k21(dl dlVar) {
        this.o = dlVar;
    }

    @Override // defpackage.x41
    public final boolean r() {
        return true;
    }

    @Override // defpackage.x41
    public final void s(Throwable th) {
        if (p.compareAndSet(this, 0, 1)) {
            this.o.invoke(th);
        }
    }
}
