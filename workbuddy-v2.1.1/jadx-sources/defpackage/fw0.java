package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fw0 extends i13 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw0(String str, Object obj, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = obj;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.i13
    public final long a() {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                is1 is1Var = ((hw0) this.f).r;
                int i3 = this.h;
                is1Var.getClass();
                if (i3 == 0) {
                    throw null;
                }
                synchronized (((hw0) this.f)) {
                    ((hw0) this.f).F.remove(Integer.valueOf(this.g));
                }
                return -1L;
            case 1:
                hw0 hw0Var = (hw0) this.f;
                try {
                    i = this.g;
                    i2 = this.h;
                } catch (IOException e) {
                    hw0Var.b(2, 2, e);
                }
                if (i2 == 0) {
                    throw null;
                }
                hw0Var.D.y(i, i2);
                return -1L;
            default:
                hw0 hw0Var2 = (hw0) ((d1) this.f).j;
                try {
                    hw0Var2.D.u(this.g, this.h, true);
                } catch (IOException e2) {
                    hw0Var2.b(2, 2, e2);
                }
                return -1L;
        }
    }
}
