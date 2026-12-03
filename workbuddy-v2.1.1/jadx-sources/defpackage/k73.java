package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class k73 implements jr0 {
    public final /* synthetic */ int h;
    public final Object i;

    public /* synthetic */ k73(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                return he0.c(ge0.F, ((qs2) obj).toString());
            default:
                return (List) ((db3) obj).s.getValue();
        }
    }
}
