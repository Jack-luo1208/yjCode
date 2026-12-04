package defpackage;

import android.content.ContentResolver;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ch1 implements h33 {
    public final Executor a;
    public final jp0 b;
    public final ContentResolver c;

    public ch1(Executor executor, jp0 jp0Var, ContentResolver contentResolver) {
        this.a = executor;
        this.b = jp0Var;
        this.c = contentResolver;
    }

    @Override // defpackage.h33
    public final boolean a(ki2 ki2Var) {
        return tx2.J(512, 512, ki2Var);
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        qz1 qz1Var = tfVar.c;
        xy0 xy0Var = tfVar.a;
        tfVar.j("local", "exif");
        bh1 bh1Var = new bh1(this, lfVar, qz1Var, tfVar, xy0Var);
        tfVar.a(new w00(2, bh1Var));
        this.a.execute(bh1Var);
    }
}
