package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class we0 extends xe0 {
    public final sn j;
    public final /* synthetic */ ze0 k;

    public we0(ze0 ze0Var, long j, sn snVar) {
        this.k = ze0Var;
        this.h = j;
        this.i = -1;
        this.j = snVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.E(this.k, Unit.INSTANCE);
    }

    @Override // defpackage.xe0
    public final String toString() {
        return super.toString() + this.j;
    }
}
