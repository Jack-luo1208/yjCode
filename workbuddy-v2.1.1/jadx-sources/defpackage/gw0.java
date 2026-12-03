package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gw0 extends i13 {
    public final /* synthetic */ hw0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw0(String str, hw0 hw0Var, int i, long j) {
        super(str, true);
        this.e = hw0Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.i13
    public final long a() {
        hw0 hw0Var = this.e;
        try {
            hw0Var.D.D(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            hw0Var.b(2, 2, e);
            return -1L;
        }
    }
}
