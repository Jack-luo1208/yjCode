package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dv implements zp2 {
    public final AtomicReference a;

    public dv(zp2 zp2Var) {
        this.a = new AtomicReference(zp2Var);
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        zp2 zp2Var = (zp2) this.a.getAndSet(null);
        if (zp2Var != null) {
            return zp2Var.iterator();
        }
        w82.r("This sequence can be consumed only once.");
        return null;
    }
}
