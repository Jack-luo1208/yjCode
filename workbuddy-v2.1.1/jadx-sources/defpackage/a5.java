package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a5 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ a5(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    private final void a() {
        j10 j10Var;
        int i;
        boolean n;
        qy1 qy1Var = (qy1) this.i;
        synchronized (qy1Var) {
            j10Var = qy1Var.g;
            i = qy1Var.h;
            qy1Var.g = null;
            qy1Var.i = false;
        }
        if (j10.D(j10Var)) {
            try {
                ((qy1) this.i).k(i, j10Var);
                j10Var.close();
            } catch (Throwable th) {
                j10.n(j10Var);
                throw th;
            }
        }
        qy1 qy1Var2 = (qy1) this.i;
        synchronized (qy1Var2) {
            qy1Var2.j = false;
            n = qy1Var2.n();
        }
        if (n) {
            ((Executor) qy1Var2.k.d).execute(new a5(17, qy1Var2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5.run():void");
    }
}
