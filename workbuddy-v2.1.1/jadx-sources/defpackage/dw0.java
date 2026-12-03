package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dw0 extends i13 {
    public final /* synthetic */ hw0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ik g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw0(String str, hw0 hw0Var, int i, ik ikVar, int i2, boolean z) {
        super(str, true);
        this.e = hw0Var;
        this.f = i;
        this.g = ikVar;
        this.h = i2;
    }

    @Override // defpackage.i13
    public final long a() {
        try {
            is1 is1Var = this.e.r;
            ik ikVar = this.g;
            int i = this.h;
            is1Var.getClass();
            ikVar.skip(i);
            this.e.D.y(this.f, 9);
            synchronized (this.e) {
                this.e.F.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
