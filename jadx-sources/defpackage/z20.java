package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z20 extends cu2 {
    public final ArrayList c;
    public final du2 d;
    public final du2 e;
    public final nq0 f;
    public final ArrayList g;
    public final ArrayList h;
    public final fc i;
    public final tn j = new tn();
    public Object k;
    public boolean l;

    public z20(ArrayList arrayList, du2 du2Var, du2 du2Var2, nq0 nq0Var, ArrayList arrayList2, ArrayList arrayList3, fc fcVar, ArrayList arrayList4, ArrayList arrayList5, fc fcVar2, fc fcVar3, boolean z) {
        this.c = arrayList;
        this.d = du2Var;
        this.e = du2Var2;
        this.f = nq0Var;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = fcVar;
    }

    public static void f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = ad3.a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                f(childAt, arrayList);
            }
        }
    }

    @Override // defpackage.cu2
    public final boolean a() {
        Object obj;
        nq0 nq0Var = this.f;
        if (!nq0Var.j()) {
            return false;
        }
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a30 a30Var = (a30) it.next();
            if (Build.VERSION.SDK_INT < 34 || (obj = a30Var.i) == null || !nq0Var.k(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.cu2
    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.j.a();
    }

    @Override // defpackage.cu2
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        boolean isLaidOut = viewGroup.isLaidOut();
        int i = 0;
        ArrayList arrayList = this.c;
        if (!isLaidOut || this.l) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a30 a30Var = (a30) it.next();
                du2 du2Var = (du2) a30Var.h;
                if (up0.L(2)) {
                    if (this.l) {
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + du2Var);
                    } else {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + du2Var);
                    }
                }
                ((du2) a30Var.h).c(this);
            }
            this.l = false;
            return;
        }
        Object obj = this.k;
        nq0 nq0Var = this.f;
        du2 du2Var2 = this.e;
        du2 du2Var3 = this.d;
        if (obj != null) {
            nq0Var.c(obj);
            if (up0.L(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + du2Var3 + " to " + du2Var2);
                return;
            }
            return;
        }
        Pair g = g(viewGroup);
        ArrayList arrayList2 = (ArrayList) g.h;
        Object obj2 = g.i;
        ArrayList arrayList3 = new ArrayList(ws.T(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((du2) ((a30) it2.next()).h);
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            du2 du2Var4 = (du2) it3.next();
            nq0Var.r(du2Var4.c, obj2, this.j, new w20(du2Var4, this, 1));
        }
        i(arrayList2, viewGroup, new x20(this, viewGroup, obj2, i));
        if (up0.L(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + du2Var3 + " to " + du2Var2);
        }
    }

    @Override // defpackage.cu2
    public final void d(oe oeVar, ViewGroup viewGroup) {
        oeVar.getClass();
        viewGroup.getClass();
        Object obj = this.k;
        if (obj != null) {
            this.f.p(obj, oeVar.c);
        }
    }

    @Override // defpackage.cu2
    public final void e(ViewGroup viewGroup) {
        viewGroup.getClass();
        boolean isLaidOut = viewGroup.isLaidOut();
        ArrayList arrayList = this.c;
        if (!isLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                du2 du2Var = (du2) ((a30) it.next()).h;
                if (up0.L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + du2Var);
                }
            }
            return;
        }
        h();
        if (a() && h()) {
            qf2 qf2Var = new qf2();
            Pair g = g(viewGroup);
            ArrayList arrayList2 = (ArrayList) g.h;
            Object obj = g.i;
            ArrayList arrayList3 = new ArrayList(ws.T(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add((du2) ((a30) it2.next()).h);
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                du2 du2Var2 = (du2) it3.next();
                x4 x4Var = new x4(9, qf2Var);
                dp0 dp0Var = du2Var2.c;
                this.f.s(obj, this.j, x4Var, new w20(du2Var2, this, 0));
            }
            i(arrayList2, viewGroup, new y20(this, viewGroup, obj, qf2Var));
        }
    }

    public final Pair g(ViewGroup viewGroup) {
        nq0 nq0Var;
        View view = new View(viewGroup.getContext());
        new Rect();
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a30) it.next()).getClass();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        Object obj = null;
        Object obj2 = null;
        while (true) {
            boolean hasNext = it2.hasNext();
            nq0Var = this.f;
            if (!hasNext) {
                break;
            }
            a30 a30Var = (a30) it2.next();
            du2 du2Var = (du2) a30Var.h;
            Object g = nq0Var.g(a30Var.i);
            if (g != null) {
                ArrayList arrayList3 = new ArrayList();
                dp0 dp0Var = du2Var.c;
                View view2 = dp0Var.O;
                view2.getClass();
                f(view2, arrayList3);
                if (arrayList3.isEmpty()) {
                    nq0Var.a(view, g);
                } else {
                    nq0Var.b(g, arrayList3);
                    nq0Var.o(g, g, arrayList3);
                    if (du2Var.a == 3) {
                        du2Var.i = false;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList4.remove(dp0Var.O);
                        nq0Var.n(g, dp0Var.O, arrayList4);
                        vu1.a(viewGroup, new x4(10, arrayList3));
                    }
                }
                if (du2Var.a == 2) {
                    arrayList2.addAll(arrayList3);
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + g);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            next.getClass();
                            Log.v("FragmentManager", "View: " + ((View) next));
                        }
                    }
                } else {
                    nq0Var.q(g);
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + g);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Object next2 = it4.next();
                            next2.getClass();
                            Log.v("FragmentManager", "View: " + ((View) next2));
                        }
                    }
                }
                if (a30Var.j) {
                    obj = nq0Var.m(obj, g);
                } else {
                    obj2 = nq0Var.m(obj2, g);
                }
            }
        }
        Object l = nq0Var.l(obj, obj2);
        if (up0.L(2)) {
            Log.v("FragmentManager", "Final merged transition: " + l + " for container " + viewGroup);
        }
        return new Pair(arrayList2, l);
    }

    public final boolean h() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((du2) ((a30) it.next()).h).c.t) {
                return false;
            }
        }
        return true;
    }

    public final void i(ArrayList arrayList, ViewGroup viewGroup, jr0 jr0Var) {
        hq0.a(arrayList, 4);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.h;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayList3.get(i);
            WeakHashMap weakHashMap = tc3.a;
            arrayList2.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        boolean L = up0.L(2);
        ArrayList arrayList4 = this.g;
        if (L) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                View view2 = (View) next;
                StringBuilder sb = new StringBuilder("View: ");
                sb.append(view2);
                sb.append(" Name: ");
                WeakHashMap weakHashMap2 = tc3.a;
                sb.append(view2.getTransitionName());
                Log.v("FragmentManager", sb.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                next2.getClass();
                View view3 = (View) next2;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view3);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap3 = tc3.a;
                sb2.append(view3.getTransitionName());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        jr0Var.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < size2; i2++) {
            View view4 = (View) arrayList4.get(i2);
            WeakHashMap weakHashMap4 = tc3.a;
            String transitionName = view4.getTransitionName();
            arrayList5.add(transitionName);
            if (transitionName != null) {
                view4.setTransitionName(null);
                String str = (String) this.i.get(transitionName);
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    if (str.equals(arrayList2.get(i3))) {
                        ((View) arrayList3.get(i3)).setTransitionName(transitionName);
                        break;
                    }
                    i3++;
                }
            }
        }
        vu1.a(viewGroup, new mq0(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        hq0.a(arrayList, 0);
        this.f.t(arrayList4, arrayList3);
    }
}
