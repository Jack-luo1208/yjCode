package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wb0 extends a21 {
    public final /* synthetic */ xb0 d;

    public wb0(xb0 xb0Var) {
        this.d = xb0Var;
    }

    @Override // defpackage.a21
    public final void S(Throwable th) {
        this.d.a.d(th);
    }

    @Override // defpackage.a21
    public final void T(l lVar) {
        xb0 xb0Var = this.d;
        xb0Var.c = lVar;
        l lVar2 = xb0Var.c;
        ac0 ac0Var = xb0Var.a;
        xb0Var.b = new rz(lVar2, ac0Var.g, ac0Var.i, Build.VERSION.SDK_INT >= 34 ? ec0.a() : aq1.B());
        ac0 ac0Var2 = xb0Var.a;
        ArrayList arrayList = new ArrayList();
        ac0Var2.a.writeLock().lock();
        try {
            ac0Var2.c = 1;
            arrayList.addAll(ac0Var2.b);
            ac0Var2.b.clear();
            ac0Var2.a.writeLock().unlock();
            ac0Var2.d.post(new sm(arrayList, ac0Var2.c, (Throwable) null));
        } catch (Throwable th) {
            ac0Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
