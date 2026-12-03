package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yp2 extends op2 {
    public final /* synthetic */ AtomicReferenceArray g;

    public yp2(long j, yp2 yp2Var, int i) {
        super(j, yp2Var, i);
        this.g = new AtomicReferenceArray(xp2.f);
    }

    @Override // defpackage.op2
    public final int i() {
        return xp2.f;
    }

    @Override // defpackage.op2
    public final void j(int i) {
        this.g.set(i, xp2.e);
        if (op2.f.incrementAndGet(this) == xp2.f) {
            f();
        }
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.e + ", hashCode=" + hashCode() + ']';
    }
}
