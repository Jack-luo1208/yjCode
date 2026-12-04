package defpackage;

import ai.workbuddy.mobile.MainActivity;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ez extends bu1 {
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ez(int i, Object obj) {
        super(true);
        this.k = i;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(up0 up0Var) {
        super(false);
        this.k = 1;
        this.l = up0Var;
    }

    @Override // defpackage.bu1
    public void a() {
        switch (this.k) {
            case 1:
                up0 up0Var = (up0) this.l;
                if (up0.L(3)) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + up0Var);
                }
                if (up0.L(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + up0Var.h);
                }
                pe peVar = up0Var.h;
                if (peVar != null) {
                    peVar.s = false;
                    peVar.d();
                    up0Var.h.k(true, new x4(24, up0Var));
                    up0Var.h.e(false, true);
                    up0Var.i = true;
                    up0Var.z(true);
                    up0Var.F();
                    up0Var.i = false;
                    up0Var.h = null;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.bu1
    public final void c() {
        int i = this.k;
        Object obj = this.l;
        switch (i) {
            case 0:
                ((fz) obj).setIconified(true);
                break;
            case 1:
                up0 up0Var = (up0) obj;
                if (up0.L(3)) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + up0Var);
                }
                ez ezVar = up0Var.j;
                ArrayList arrayList = up0Var.n;
                up0Var.i = true;
                up0Var.z(true);
                up0Var.i = false;
                if (up0Var.h == null) {
                    if (!ezVar.h) {
                        if (up0.L(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        up0Var.g.c();
                        break;
                    } else {
                        if (up0.L(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        up0Var.T();
                        break;
                    }
                } else {
                    if (!arrayList.isEmpty()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(up0.G(up0Var.h));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            qu2 qu2Var = (qu2) it.next();
                            Iterator it2 = linkedHashSet.iterator();
                            while (it2.hasNext()) {
                                qu2Var.a((dp0) it2.next());
                            }
                        }
                    }
                    Iterator it3 = up0Var.h.a.iterator();
                    while (it3.hasNext()) {
                        dp0 dp0Var = ((gq0) it3.next()).b;
                        if (dp0Var != null) {
                            dp0Var.t = false;
                        }
                    }
                    Iterator it4 = up0Var.f(new ArrayList(Collections.singletonList(up0Var.h)), 0, 1).iterator();
                    while (it4.hasNext()) {
                        b30 b30Var = (b30) it4.next();
                        ArrayList arrayList2 = b30Var.c;
                        if (up0.L(3)) {
                            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                        }
                        b30Var.l(arrayList2);
                        b30Var.c(arrayList2);
                    }
                    Iterator it5 = up0Var.h.a.iterator();
                    while (it5.hasNext()) {
                        dp0 dp0Var2 = ((gq0) it5.next()).b;
                        if (dp0Var2 != null && dp0Var2.N == null) {
                            up0Var.g(dp0Var2).k();
                        }
                    }
                    up0Var.h = null;
                    up0Var.i0();
                    if (up0.L(3)) {
                        Log.d("FragmentManager", "Op is being set to null");
                        Log.d("FragmentManager", "OnBackPressedCallback enabled=" + ezVar.h + " for  FragmentManager " + up0Var);
                        break;
                    }
                }
                break;
            case 2:
                h(false);
                ((MainActivity) obj).onBackPressed();
                h(true);
                break;
            default:
                ((wa) obj).invoke();
                break;
        }
    }

    @Override // defpackage.bu1
    public void e(oe oeVar) {
        switch (this.k) {
            case 1:
                up0 up0Var = (up0) this.l;
                if (up0.L(2)) {
                    Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + up0Var);
                }
                if (up0Var.h != null) {
                    Iterator it = up0Var.f(new ArrayList(Collections.singletonList(up0Var.h)), 0, 1).iterator();
                    while (it.hasNext()) {
                        b30 b30Var = (b30) it.next();
                        b30Var.getClass();
                        oeVar.getClass();
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + oeVar.c);
                        }
                        ArrayList arrayList = b30Var.c;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            at.W(arrayList2, ((du2) it2.next()).k);
                        }
                        List G0 = us.G0(us.K0(arrayList2));
                        int size = G0.size();
                        for (int i = 0; i < size; i++) {
                            ((cu2) G0.get(i)).d(oeVar, b30Var.a);
                        }
                    }
                    Iterator it3 = up0Var.n.iterator();
                    while (it3.hasNext()) {
                        ((qu2) it3.next()).getClass();
                    }
                    break;
                }
                break;
            default:
                super.e(oeVar);
                break;
        }
    }

    @Override // defpackage.bu1
    public void f(oe oeVar) {
        switch (this.k) {
            case 1:
                up0 up0Var = (up0) this.l;
                if (up0.L(3)) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + up0Var);
                }
                up0Var.w();
                up0Var.x(new tp0(up0Var), false);
                break;
            default:
                super.f(oeVar);
                break;
        }
    }
}
