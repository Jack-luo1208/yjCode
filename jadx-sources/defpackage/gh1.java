package defpackage;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gh1 implements oz1 {
    public final Executor a;
    public final ContentResolver b;
    public final Boolean c;
    public final Boolean d;

    public gh1(Executor executor, ContentResolver contentResolver, Boolean bool, Boolean bool2) {
        this.a = executor;
        this.b = contentResolver;
        this.c = bool;
        this.d = bool2;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        qz1 qz1Var = tfVar.c;
        xy0 xy0Var = tfVar.a;
        tfVar.j("local", "thumbnail_bitmap");
        fh1 fh1Var = new fh1(this, lfVar, qz1Var, tfVar, qz1Var, tfVar, xy0Var, new CancellationSignal());
        tfVar.a(new w00(4, fh1Var));
        this.a.execute(fh1Var);
    }
}
