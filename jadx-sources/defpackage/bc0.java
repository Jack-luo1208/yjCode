package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bc0 extends a21 {
    public final /* synthetic */ a21 d;
    public final /* synthetic */ ThreadPoolExecutor e;

    public bc0(a21 a21Var, ThreadPoolExecutor threadPoolExecutor) {
        this.d = a21Var;
        this.e = threadPoolExecutor;
    }

    @Override // defpackage.a21
    public final void S(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.e;
        try {
            this.d.S(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.a21
    public final void T(l lVar) {
        ThreadPoolExecutor threadPoolExecutor = this.e;
        try {
            this.d.T(lVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
