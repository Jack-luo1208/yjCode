package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.AnimatorSet;
import android.content.Context;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b30 {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;

    public b30(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static final b30 i(ViewGroup viewGroup, up0 up0Var) {
        viewGroup.getClass();
        up0Var.getClass();
        up0Var.J().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof b30) {
            return (b30) tag;
        }
        b30 b30Var = new b30(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, b30Var);
        return b30Var;
    }

    public static boolean j(ArrayList arrayList) {
        boolean z;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z = true;
            while (it.hasNext()) {
                du2 du2Var = (du2) it.next();
                if (!du2Var.k.isEmpty()) {
                    ArrayList arrayList2 = du2Var.k;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((cu2) it2.next()).a()) {
                                break;
                            }
                        }
                    }
                }
                z = false;
            }
            break loop0;
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                at.W(arrayList3, ((du2) it3.next()).k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(du2 du2Var) {
        du2Var.getClass();
        if (du2Var.i) {
            jv1.a(du2Var.a, du2Var.c.S(), this.a);
            du2Var.i = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [nq0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24, types: [java.lang.Object] */
    public final void b(ArrayList arrayList, boolean z) {
        Object obj;
        du2 du2Var;
        ArrayList arrayList2;
        boolean z2;
        nq0 nq0Var;
        lq0 lq0Var;
        int i;
        int i2 = 2;
        if (up0.L(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            du2 du2Var2 = (du2) obj;
            View view = du2Var2.c.O;
            view.getClass();
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility != 0) {
                    if (visibility != 4 && visibility != 8) {
                        ya.i(jv1.d(visibility, "Unknown visibility "));
                        return;
                    }
                } else if (du2Var2.a != 2) {
                    break;
                }
            }
        }
        du2 du2Var3 = (du2) obj;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                du2Var = 0;
                break;
            }
            du2Var = listIterator.previous();
            du2 du2Var4 = (du2) du2Var;
            View view2 = du2Var4.c.O;
            view2.getClass();
            if (view2.getAlpha() != 0.0f || view2.getVisibility() != 0) {
                int visibility2 = view2.getVisibility();
                if (visibility2 == 0) {
                    continue;
                } else if (visibility2 != 4 && visibility2 != 8) {
                    ya.i(jv1.d(visibility2, "Unknown visibility "));
                    return;
                }
            }
            if (du2Var4.a == 2) {
                break;
            }
        }
        du2 du2Var5 = du2Var;
        if (up0.L(2)) {
            Log.v("FragmentManager", "Executing operations from " + du2Var3 + " to " + du2Var5);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        dp0 dp0Var = ((du2) us.q0(arrayList)).c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            cp0 cp0Var = ((du2) it2.next()).c.R;
            cp0 cp0Var2 = dp0Var.R;
            cp0Var.b = cp0Var2.b;
            cp0Var.c = cp0Var2.c;
            cp0Var.d = cp0Var2.d;
            cp0Var.e = cp0Var2.e;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            int i3 = 0;
            if (!it3.hasNext()) {
                break;
            }
            du2 du2Var6 = (du2) it3.next();
            arrayList3.add(new r20(du2Var6, z));
            arrayList4.add(new a30(du2Var6, z, !z ? du2Var6 != du2Var5 : du2Var6 != du2Var3));
            du2Var6.d.add(new o20(this, du2Var6, i3));
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            if (!((a30) next).B0()) {
                arrayList5.add(next);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            a30 a30Var = (a30) next2;
            Object obj2 = a30Var.i;
            if (obj2 == null) {
                i = i2;
                lq0Var = null;
            } else {
                lq0Var = hq0.a;
                i = i2;
                if (!(obj2 instanceof Transition)) {
                    ?? r14 = hq0.b;
                    if (r14 == 0 || !r14.f(obj2)) {
                        StringBuilder sb = new StringBuilder("Transition ");
                        sb.append(obj2);
                        dp0 dp0Var2 = ((du2) a30Var.h).c;
                        sb.append(" for fragment ");
                        sb.append(dp0Var2);
                        sb.append(" is not a valid framework Transition or AndroidX Transition");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    lq0Var = r14;
                }
            }
            if (lq0Var == null) {
                lq0Var = null;
            }
            if (lq0Var != null) {
                arrayList6.add(next2);
            }
            i2 = i;
        }
        int i4 = i2;
        Iterator it6 = arrayList6.iterator();
        nq0 nq0Var2 = null;
        while (it6.hasNext()) {
            a30 a30Var2 = (a30) it6.next();
            Object obj3 = a30Var2.i;
            du2 du2Var7 = (du2) a30Var2.h;
            if (obj3 == null) {
                nq0Var = null;
            } else {
                nq0Var = hq0.a;
                if (!(obj3 instanceof Transition)) {
                    nq0 nq0Var3 = hq0.b;
                    if (nq0Var3 == null || !nq0Var3.f(obj3)) {
                        StringBuilder sb2 = new StringBuilder("Transition ");
                        sb2.append(obj3);
                        dp0 dp0Var3 = du2Var7.c;
                        sb2.append(" for fragment ");
                        sb2.append(dp0Var3);
                        sb2.append(" is not a valid framework Transition or AndroidX Transition");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    nq0Var = nq0Var3;
                }
            }
            nq0 nq0Var4 = nq0Var == null ? null : nq0Var;
            if (nq0Var2 != null && nq0Var4 != nq0Var2) {
                StringBuilder sb3 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb3.append(du2Var7.c);
                Object obj4 = a30Var2.i;
                sb3.append(" returned Transition ");
                sb3.append(obj4);
                sb3.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            nq0Var2 = nq0Var4;
        }
        if (nq0Var2 == null) {
            arrayList2 = arrayList3;
            z2 = false;
        } else {
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            boolean z3 = false;
            fc fcVar = new fc(0);
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            fc fcVar2 = new fc(0);
            fc fcVar3 = new fc(0);
            Iterator it7 = arrayList6.iterator();
            while (it7.hasNext()) {
                ((a30) it7.next()).getClass();
            }
            if (!arrayList6.isEmpty()) {
                Iterator it8 = arrayList6.iterator();
                while (it8.hasNext()) {
                    if (((a30) it8.next()).i == null) {
                        z3 = false;
                    } else {
                        arrayList2 = arrayList3;
                        z2 = false;
                        z20 z20Var = new z20(arrayList6, du2Var3, du2Var5, nq0Var2, arrayList7, arrayList8, fcVar, arrayList9, arrayList10, fcVar2, fcVar3, z);
                        Iterator it9 = arrayList6.iterator();
                        while (it9.hasNext()) {
                            ((du2) ((a30) it9.next()).h).j.add(z20Var);
                        }
                    }
                }
            }
            arrayList2 = arrayList3;
            z2 = z3;
        }
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator it10 = arrayList2.iterator();
        while (it10.hasNext()) {
            at.W(arrayList12, ((du2) ((r20) it10.next()).h).k);
        }
        boolean isEmpty = arrayList12.isEmpty();
        Iterator it11 = arrayList2.iterator();
        boolean z4 = z2;
        while (it11.hasNext()) {
            r20 r20Var = (r20) it11.next();
            Context context = this.a.getContext();
            du2 du2Var8 = (du2) r20Var.h;
            context.getClass();
            m9 G0 = r20Var.G0(context);
            if (G0 != null) {
                if (((AnimatorSet) G0.j) == null) {
                    arrayList11.add(r20Var);
                } else {
                    dp0 dp0Var4 = du2Var8.c;
                    if (du2Var8.k.isEmpty()) {
                        if (du2Var8.a == 3) {
                            du2Var8.i = z2;
                        }
                        du2Var8.j.add(new t20(r20Var));
                        z4 = true;
                    } else if (up0.L(i4)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + dp0Var4 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        Iterator it12 = arrayList11.iterator();
        while (it12.hasNext()) {
            r20 r20Var2 = (r20) it12.next();
            du2 du2Var9 = (du2) r20Var2.h;
            dp0 dp0Var5 = du2Var9.c;
            if (isEmpty) {
                if (!z4) {
                    du2Var9.j.add(new q20(r20Var2));
                } else if (up0.L(i4)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + dp0Var5 + " as Animations cannot run alongside Animators.");
                }
            } else if (up0.L(i4)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + dp0Var5 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    public final void c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            at.W(arrayList, ((du2) it.next()).k);
        }
        List G0 = us.G0(us.K0(arrayList));
        int size = G0.size();
        for (int i = 0; i < size; i++) {
            ((cu2) G0.get(i)).c(this.a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a((du2) list.get(i2));
        }
        List G02 = us.G0(list);
        int size3 = G02.size();
        for (int i3 = 0; i3 < size3; i3++) {
            du2 du2Var = (du2) G02.get(i3);
            if (du2Var.k.isEmpty()) {
                du2Var.b();
            }
        }
    }

    public final void d(int i, int i2, a aVar) {
        synchronized (this.b) {
            try {
                dp0 dp0Var = aVar.c;
                dp0Var.getClass();
                du2 f = f(dp0Var);
                if (f == null) {
                    dp0 dp0Var2 = aVar.c;
                    if (!dp0Var2.t && !dp0Var2.s) {
                        f = null;
                    }
                    f = g(dp0Var2);
                }
                if (f != null) {
                    f.d(i, i2);
                    return;
                }
                du2 du2Var = new du2(i, i2, aVar);
                this.b.add(du2Var);
                du2Var.d.add(new o20(this, du2Var, 1));
                du2Var.d.add(new o20(this, du2Var, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        boolean z;
        if (this.f) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            h();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            try {
                ArrayList H0 = us.H0(this.c);
                this.c.clear();
                Iterator it = H0.iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    du2 du2Var = (du2) it.next();
                    if (this.b.isEmpty() || !du2Var.c.t) {
                        z = false;
                    }
                    du2Var.g = z;
                }
                Iterator it2 = H0.iterator();
                while (it2.hasNext()) {
                    du2 du2Var2 = (du2) it2.next();
                    if (this.d) {
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + du2Var2);
                        }
                        du2Var2.b();
                    } else {
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + du2Var2);
                        }
                        du2Var2.a(this.a);
                    }
                    this.d = false;
                    if (!du2Var2.f) {
                        this.c.add(du2Var2);
                    }
                }
                if (!this.b.isEmpty()) {
                    m();
                    ArrayList H02 = us.H0(this.b);
                    if (H02.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(H02);
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(H02, this.e);
                    boolean j = j(H02);
                    Iterator it3 = H02.iterator();
                    boolean z2 = true;
                    while (it3.hasNext()) {
                        if (!((du2) it3.next()).c.t) {
                            z2 = false;
                        }
                    }
                    if (!z2 || j) {
                        z = false;
                    }
                    this.d = z;
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + j + " \ntransition = " + z2);
                    }
                    if (!z2) {
                        l(H02);
                        c(H02);
                    } else if (j) {
                        l(H02);
                        int size = H02.size();
                        for (int i = 0; i < size; i++) {
                            a((du2) H02.get(i));
                        }
                    }
                    this.e = false;
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final du2 f(dp0 dp0Var) {
        Object obj;
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            du2 du2Var = (du2) obj;
            if (a21.h(du2Var.c, dp0Var) && !du2Var.e) {
                break;
            }
        }
        return (du2) obj;
    }

    public final du2 g(dp0 dp0Var) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            du2 du2Var = (du2) obj;
            if (a21.h(du2Var.c, dp0Var) && !du2Var.e) {
                break;
            }
        }
        return (du2) obj;
    }

    public final void h() {
        String str;
        String str2;
        if (up0.L(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                m();
                l(this.b);
                ArrayList H0 = us.H0(this.c);
                Iterator it = H0.iterator();
                while (it.hasNext()) {
                    ((du2) it.next()).g = false;
                }
                Iterator it2 = H0.iterator();
                while (it2.hasNext()) {
                    du2 du2Var = (du2) it2.next();
                    if (up0.L(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + du2Var);
                    }
                    du2Var.a(this.a);
                }
                ArrayList H02 = us.H0(this.b);
                Iterator it3 = H02.iterator();
                while (it3.hasNext()) {
                    ((du2) it3.next()).g = false;
                }
                Iterator it4 = H02.iterator();
                while (it4.hasNext()) {
                    du2 du2Var2 = (du2) it4.next();
                    if (up0.L(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + du2Var2);
                    }
                    du2Var2.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        Object obj;
        cp0 cp0Var;
        synchronized (this.b) {
            try {
                m();
                ArrayList arrayList = this.b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    du2 du2Var = (du2) obj;
                    View view = du2Var.c.O;
                    view.getClass();
                    char c = 4;
                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c = 2;
                        } else if (visibility != 4) {
                            if (visibility != 8) {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                            c = 3;
                        }
                    }
                    if (du2Var.a == 2 && c != 2) {
                        break;
                    }
                }
                du2 du2Var2 = (du2) obj;
                dp0 dp0Var = du2Var2 != null ? du2Var2.c : null;
                boolean z = false;
                if (dp0Var != null && (cp0Var = dp0Var.R) != null) {
                    z = cp0Var.p;
                }
                this.f = z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            du2 du2Var = (du2) list.get(i);
            a aVar = du2Var.l;
            if (!du2Var.h) {
                du2Var.h = true;
                int i2 = du2Var.b;
                if (i2 == 2) {
                    dp0 dp0Var = aVar.c;
                    dp0Var.getClass();
                    View findFocus = dp0Var.O.findFocus();
                    if (findFocus != null) {
                        dp0Var.k().o = findFocus;
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + dp0Var);
                        }
                    }
                    View S = du2Var.c.S();
                    if (S.getParent() == null) {
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "Adding fragment " + dp0Var + " view " + S + " to container in onStart");
                        }
                        aVar.b();
                        S.setAlpha(0.0f);
                    }
                    if (S.getAlpha() == 0.0f && S.getVisibility() == 0) {
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "Making view " + S + " INVISIBLE in onStart");
                        }
                        S.setVisibility(4);
                    }
                    cp0 cp0Var = dp0Var.R;
                    S.setAlpha(cp0Var == null ? 1.0f : cp0Var.n);
                    if (up0.L(2)) {
                        StringBuilder sb = new StringBuilder("Setting view alpha to ");
                        cp0 cp0Var2 = dp0Var.R;
                        sb.append(cp0Var2 != null ? cp0Var2.n : 1.0f);
                        sb.append(" in onStart");
                        Log.v("FragmentManager", sb.toString());
                    }
                } else if (i2 == 3) {
                    dp0 dp0Var2 = aVar.c;
                    dp0Var2.getClass();
                    View S2 = dp0Var2.S();
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "Clearing focus " + S2.findFocus() + " on view " + S2 + " for Fragment " + dp0Var2);
                    }
                    S2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            at.W(arrayList, ((du2) it.next()).k);
        }
        List G0 = us.G0(us.K0(arrayList));
        int size2 = G0.size();
        for (int i3 = 0; i3 < size2; i3++) {
            cu2 cu2Var = (cu2) G0.get(i3);
            cu2Var.getClass();
            ViewGroup viewGroup = this.a;
            viewGroup.getClass();
            if (!cu2Var.a) {
                cu2Var.e(viewGroup);
            }
            cu2Var.a = true;
        }
    }

    public final void m() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            du2 du2Var = (du2) it.next();
            int i = 2;
            if (du2Var.b == 2) {
                int visibility = du2Var.c.S().getVisibility();
                if (visibility != 0) {
                    i = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            ya.i(jv1.d(visibility, "Unknown visibility "));
                            return;
                        }
                        i = 3;
                    }
                }
                du2Var.d(i, 1);
            }
        }
    }
}
