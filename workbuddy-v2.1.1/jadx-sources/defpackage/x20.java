package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x20 extends md1 implements jr0 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x20(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.i = i;
        this.j = obj;
        this.l = obj2;
        this.k = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(z20 z20Var, Object obj, ViewGroup viewGroup) {
        super(0);
        this.i = 1;
        this.j = z20Var;
        this.k = obj;
        this.l = viewGroup;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.i;
        Object obj = this.k;
        Object obj2 = this.l;
        Object obj3 = this.j;
        switch (i) {
            case 0:
                ((z20) obj3).f.e((ViewGroup) obj2, obj);
                return Unit.INSTANCE;
            case 1:
                z20 z20Var = (z20) obj3;
                ArrayList arrayList = z20Var.c;
                nq0 nq0Var = z20Var.f;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((du2) ((a30) it.next()).h).g) {
                            if (up0.L(2)) {
                                Log.v("FragmentManager", "Completing animating immediately");
                            }
                            tn tnVar = new tn();
                            nq0Var.r(((du2) ((a30) arrayList.get(0)).h).c, obj, tnVar, new x4(11, z20Var));
                            tnVar.a();
                            return Unit.INSTANCE;
                        }
                    }
                }
                if (up0.L(2)) {
                    Log.v("FragmentManager", "Animating to start");
                }
                Object obj4 = z20Var.k;
                obj4.getClass();
                nq0Var.d(obj4, new z7(z20Var, 3, (ViewGroup) obj2));
                return Unit.INSTANCE;
            default:
                tx2 tx2Var = ((oo) obj3).b;
                tx2Var.getClass();
                return tx2Var.q(((ru0) obj2).a(), ((y3) obj).a.e);
        }
    }
}
