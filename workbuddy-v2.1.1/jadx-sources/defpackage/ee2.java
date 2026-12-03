package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ee2 extends i13 {
    public final /* synthetic */ long e;
    public final /* synthetic */ fe2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee2(String str, long j, fe2 fe2Var) {
        super(str, true);
        this.e = j;
        this.f = fe2Var;
    }

    @Override // defpackage.i13
    public final long a() {
        fe2 fe2Var = this.f;
        synchronized (fe2Var) {
            try {
                if (!fe2Var.o) {
                    hg3 hg3Var = fe2Var.e;
                    if (hg3Var != null) {
                        int i = fe2Var.q ? fe2Var.p : -1;
                        fe2Var.p++;
                        fe2Var.q = true;
                        if (i != -1) {
                            StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                            sb.append(fe2Var.t);
                            sb.append("ms (after ");
                            fe2Var.c(new SocketTimeoutException(st2.m(sb, i - 1, " successful ping/pongs)")), null);
                        } else {
                            try {
                                nl nlVar = nl.k;
                                nlVar.getClass();
                                hg3Var.b(nlVar, 9);
                            } catch (IOException e) {
                                fe2Var.c(e, null);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.e;
    }
}
