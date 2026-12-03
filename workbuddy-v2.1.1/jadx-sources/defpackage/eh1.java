package defpackage;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class eh1 implements oz1 {
    public final Executor a;
    public final jp0 b;

    public eh1(Executor executor, jp0 jp0Var) {
        this.a = executor;
        this.b = jp0Var;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        qz1 qz1Var = tfVar.c;
        xy0 xy0Var = tfVar.a;
        tfVar.j("local", "fetch");
        dh1 dh1Var = new dh1(this, lfVar, qz1Var, tfVar, e(), xy0Var, qz1Var, tfVar);
        tfVar.a(new w00(3, dh1Var));
        this.a.execute(dh1Var);
    }

    public final ed0 c(InputStream inputStream, int i) {
        am1 am1Var;
        j10 J;
        jp0 jp0Var = this.b;
        try {
            if (i > 0) {
                jp0Var.getClass();
                inputStream.getClass();
                am1Var = new am1((yl1) jp0Var.i, i);
                try {
                    ((ky1) jp0Var.j).a(inputStream, am1Var);
                    zl1 j = am1Var.j();
                    am1Var.close();
                    J = j10.J(j);
                    j10 j10Var = J;
                    ed0 ed0Var = new ed0(j10Var);
                    ks.a(inputStream);
                    j10Var.close();
                    return ed0Var;
                } finally {
                }
            }
            jp0Var.getClass();
            inputStream.getClass();
            yl1 yl1Var = (yl1) jp0Var.i;
            am1Var = new am1(yl1Var, yl1Var.q[0]);
            try {
                ((ky1) jp0Var.j).a(inputStream, am1Var);
                zl1 j2 = am1Var.j();
                am1Var.close();
                J = j10.J(j2);
                j10 j10Var2 = J;
                ed0 ed0Var2 = new ed0(j10Var2);
                ks.a(inputStream);
                j10Var2.close();
                return ed0Var2;
            } finally {
            }
        } catch (Throwable th) {
            ks.a(inputStream);
            j10.n(null);
            throw th;
        }
    }

    public abstract ed0 d(xy0 xy0Var);

    public abstract String e();
}
