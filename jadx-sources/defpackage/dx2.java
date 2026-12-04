package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dx2 extends m63 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dx2(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // defpackage.p73
    public boolean a() {
        switch (this.c) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    @Override // defpackage.p73
    public boolean e() {
        switch (this.c) {
            case 1:
                return ((Map) this.d).isEmpty();
            default:
                return super.e();
        }
    }

    @Override // defpackage.m63
    public final m73 g(k63 k63Var) {
        int i = this.c;
        Object obj = this.d;
        k63Var.getClass();
        switch (i) {
            case 0:
                if (!((ArrayList) obj).contains(k63Var)) {
                    return null;
                }
                cr c = k63Var.c();
                c.getClass();
                return u73.j((h73) c);
            default:
                return (m73) ((Map) obj).get(k63Var);
        }
    }
}
