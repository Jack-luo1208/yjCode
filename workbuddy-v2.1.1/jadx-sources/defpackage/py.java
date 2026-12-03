package defpackage;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class py extends to0 {
    public final long h;
    public final Function2 i;
    public long j;

    public py(tk tkVar, long j, Function2 function2) {
        super(tkVar);
        this.h = j;
        this.i = function2;
    }

    @Override // defpackage.to0, defpackage.rs2
    public final void write(ik ikVar, long j) {
        ikVar.getClass();
        super.write(ikVar, j);
        long j2 = this.j + j;
        this.j = j2;
        this.i.invoke(Long.valueOf(j2), Long.valueOf(this.h));
    }
}
