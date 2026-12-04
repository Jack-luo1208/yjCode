package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class l40 implements Function1 {
    public final /* synthetic */ int h;
    public final m40 i;

    public /* synthetic */ l40(m40 m40Var, int i) {
        this.h = i;
        this.i = m40Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        m40 m40Var = this.i;
        switch (i) {
            case 0:
                m73 m73Var = (m73) obj;
                m73Var.getClass();
                if (m73Var.c()) {
                    return "*";
                }
                ed1 b = m73Var.b();
                b.getClass();
                String W = m40Var.W(b);
                if (m73Var.a() == ib3.j) {
                    return W;
                }
                return m73Var.a() + ' ' + W;
            default:
                ed1 ed1Var = (ed1) obj;
                ed1Var.getClass();
                return m40Var.W(ed1Var);
        }
    }
}
