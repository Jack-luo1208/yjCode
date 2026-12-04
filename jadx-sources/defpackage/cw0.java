package defpackage;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cw0 extends i13 {
    public final /* synthetic */ ow0 e;
    public final /* synthetic */ d1 f;
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw0(String str, ow0 ow0Var, d1 d1Var, List list) {
        super(str, true);
        this.e = ow0Var;
        this.f = d1Var;
        this.g = list;
    }

    @Override // defpackage.i13
    public final long a() {
        try {
            ((hw0) this.f.j).h.b(this.e);
            return -1L;
        } catch (IOException e) {
            ox1 ox1Var = ox1.a;
            ox1 ox1Var2 = ox1.a;
            String str = "Http2Connection.Listener failure for " + ((hw0) this.f.j).j;
            ox1Var2.getClass();
            ox1.i(str, 4, e);
            try {
                this.e.c(2, e);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
