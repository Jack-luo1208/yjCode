package defpackage;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ew0 extends i13 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ hw0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew0(String str, hw0 hw0Var, int i, List list) {
        super(str, true);
        this.f = hw0Var;
        this.g = i;
        this.h = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew0(String str, hw0 hw0Var, int i, List list, boolean z) {
        super(str, true);
        this.f = hw0Var;
        this.g = i;
        this.h = list;
    }

    @Override // defpackage.i13
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.r.getClass();
                try {
                    this.f.D.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.F.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.r.getClass();
                try {
                    this.f.D.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.F.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }
}
