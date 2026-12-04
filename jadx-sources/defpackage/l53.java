package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class l53 implements Cloneable {
    public static final Animator[] I = new Animator[0];
    public static final int[] J = {2, 1, 3, 4};
    public static final f53 K = new f53();
    public static final ThreadLocal L = new ThreadLocal();
    public il0 D;
    public long F;
    public j53 G;
    public long H;
    public ArrayList s;
    public ArrayList t;
    public k53[] u;
    public final String h = getClass().getName();
    public long i = -1;
    public long j = -1;
    public TimeInterpolator k = null;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public ArrayList n = null;
    public l o = new l(21, (byte) 0);
    public l p = new l(21, (byte) 0);
    public r53 q = null;
    public final int[] r = J;
    public final ArrayList v = new ArrayList();
    public Animator[] w = I;
    public int x = 0;
    public boolean y = false;
    public boolean z = false;
    public l53 A = null;
    public ArrayList B = null;
    public ArrayList C = new ArrayList();
    public f53 E = K;

    public static void c(l lVar, View view, t53 t53Var) {
        fc fcVar = (fc) lVar.i;
        fc fcVar2 = (fc) lVar.l;
        SparseArray sparseArray = (SparseArray) lVar.j;
        ti1 ti1Var = (ti1) lVar.k;
        fcVar.put(view, t53Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = tc3.a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (fcVar2.containsKey(transitionName)) {
                fcVar2.put(transitionName, null);
            } else {
                fcVar2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (ti1Var.h) {
                    int i = ti1Var.k;
                    long[] jArr = ti1Var.i;
                    Object[] objArr = ti1Var.j;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != wa2.d) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    ti1Var.h = false;
                    ti1Var.k = i2;
                }
                if (wu1.e(ti1Var.i, ti1Var.k, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    ti1Var.d(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ti1Var.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    ti1Var.d(itemIdAtPosition, null);
                }
            }
        }
    }

    public static fc r() {
        ThreadLocal threadLocal = L;
        fc fcVar = (fc) threadLocal.get();
        if (fcVar != null) {
            return fcVar;
        }
        fc fcVar2 = new fc(0);
        threadLocal.set(fcVar2);
        return fcVar2;
    }

    public static boolean y(t53 t53Var, t53 t53Var2, String str) {
        Object obj = t53Var.a.get(str);
        Object obj2 = t53Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.z) {
            return;
        }
        ArrayList arrayList = this.v;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.w);
        this.w = I;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.w = animatorArr;
        z(this, w82.l, false);
        this.y = true;
    }

    public void B() {
        fc r = r();
        this.F = 0L;
        int i = 0;
        while (true) {
            int size = this.C.size();
            ArrayList arrayList = this.C;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = (Animator) arrayList.get(i);
            h53 h53Var = (h53) r.get(animator);
            if (animator != null && h53Var != null) {
                Animator animator2 = h53Var.f;
                long j = this.j;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.i;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.k;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.v.add(animator);
                this.F = Math.max(this.F, animator.getTotalDuration());
            }
            i++;
        }
    }

    public l53 C(k53 k53Var) {
        l53 l53Var;
        ArrayList arrayList = this.B;
        if (arrayList != null) {
            if (!arrayList.remove(k53Var) && (l53Var = this.A) != null) {
                l53Var.C(k53Var);
            }
            if (this.B.size() == 0) {
                this.B = null;
            }
        }
        return this;
    }

    public void D(View view) {
        this.m.remove(view);
    }

    public void E(View view) {
        if (this.y) {
            if (!this.z) {
                ArrayList arrayList = this.v;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.w);
                this.w = I;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.w = animatorArr;
                z(this, w82.m, false);
            }
            this.y = false;
        }
    }

    public void F() {
        N();
        fc r = r();
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (r.containsKey(animator)) {
                N();
                if (animator != null) {
                    animator.addListener(new g53(this, r));
                    long j = this.j;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.i;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.k;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new o2(9, this));
                    animator.start();
                }
            }
        }
        this.C.clear();
        n();
    }

    public void G(long j, long j2) {
        long j3 = this.F;
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.z = false;
            z(this, w82.i, z);
        }
        ArrayList arrayList = this.v;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.w);
        this.w = I;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            ((AnimatorSet) animator).setCurrentPlayTime(Math.min(Math.max(0L, j), animator.getTotalDuration()));
            i++;
            j3 = j3;
        }
        long j4 = j3;
        this.w = animatorArr;
        if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j4) {
            this.z = true;
        }
        z(this, w82.j, z);
    }

    public void H(long j) {
        this.j = j;
    }

    public void I(n20 n20Var) {
    }

    public void J(TimeInterpolator timeInterpolator) {
        this.k = timeInterpolator;
    }

    public void K(f53 f53Var) {
        if (f53Var == null) {
            this.E = K;
        } else {
            this.E = f53Var;
        }
    }

    public void L(il0 il0Var) {
        this.D = il0Var;
    }

    public void M(long j) {
        this.i = j;
    }

    public final void N() {
        if (this.x == 0) {
            z(this, w82.i, false);
            this.z = false;
        }
        this.x++;
    }

    public String O(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.j != -1) {
            sb.append("dur(");
            sb.append(this.j);
            sb.append(") ");
        }
        if (this.i != -1) {
            sb.append("dly(");
            sb.append(this.i);
            sb.append(") ");
        }
        if (this.k != null) {
            sb.append("interp(");
            sb.append(this.k);
            sb.append(") ");
        }
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        ArrayList arrayList2 = this.m;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(k53 k53Var) {
        if (this.B == null) {
            this.B = new ArrayList();
        }
        this.B.add(k53Var);
    }

    public void b(View view) {
        this.m.add(view);
    }

    public void d() {
        ArrayList arrayList = this.v;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.w);
        this.w = I;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.w = animatorArr;
        z(this, w82.k, false);
    }

    public abstract void e(t53 t53Var);

    public final void f(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.n.get(i)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            t53 t53Var = new t53(view);
            if (z) {
                h(t53Var);
            } else {
                e(t53Var);
            }
            t53Var.c.add(this);
            g(t53Var);
            if (z) {
                c(this.o, view, t53Var);
            } else {
                c(this.p, view, t53Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), z);
            }
        }
    }

    public void g(t53 t53Var) {
        if (this.D != null) {
            HashMap hashMap = t53Var.a;
            if (hashMap.isEmpty()) {
                return;
            }
            this.D.getClass();
            for (int i = 0; i < 2; i++) {
                if (!hashMap.containsKey(il0.i[i])) {
                    this.D.getClass();
                    View view = t53Var.b;
                    Integer num = (Integer) hashMap.get("android:visibility:visibility");
                    if (num == null) {
                        num = Integer.valueOf(view.getVisibility());
                    }
                    hashMap.put("android:visibilityPropagation:visibility", num);
                    int[] iArr = {r4, 0};
                    view.getLocationOnScreen(iArr);
                    int round = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + round;
                    int round2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = round2;
                    iArr[1] = (view.getHeight() / 2) + round2;
                    hashMap.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void h(t53 t53Var);

    public final void i(ViewGroup viewGroup, boolean z) {
        j(z);
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        ArrayList arrayList2 = this.m;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (findViewById != null) {
                t53 t53Var = new t53(findViewById);
                if (z) {
                    h(t53Var);
                } else {
                    e(t53Var);
                }
                t53Var.c.add(this);
                g(t53Var);
                if (z) {
                    c(this.o, findViewById, t53Var);
                } else {
                    c(this.p, findViewById, t53Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            t53 t53Var2 = new t53(view);
            if (z) {
                h(t53Var2);
            } else {
                e(t53Var2);
            }
            t53Var2.c.add(this);
            g(t53Var2);
            if (z) {
                c(this.o, view, t53Var2);
            } else {
                c(this.p, view, t53Var2);
            }
        }
    }

    public final void j(boolean z) {
        if (z) {
            ((fc) this.o.i).clear();
            ((SparseArray) this.o.j).clear();
            ((ti1) this.o.k).a();
        } else {
            ((fc) this.p.i).clear();
            ((SparseArray) this.p.j).clear();
            ((ti1) this.p.k).a();
        }
    }

    @Override // 
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public l53 clone() {
        try {
            l53 l53Var = (l53) super.clone();
            l53Var.C = new ArrayList();
            l53Var.o = new l(21, (byte) 0);
            l53Var.p = new l(21, (byte) 0);
            l53Var.s = null;
            l53Var.t = null;
            l53Var.G = null;
            l53Var.A = this;
            l53Var.B = null;
            return l53Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator l(ViewGroup viewGroup, t53 t53Var, t53 t53Var2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0196, code lost:
    
        r11 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01a4, code lost:
    
        if (r30.getLayoutDirection() == r1) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0192, code lost:
    
        if (r30.getLayoutDirection() == r17) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0194, code lost:
    
        r11 = 5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e6  */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [cs2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(android.view.ViewGroup r30, defpackage.l r31, defpackage.l r32, java.util.ArrayList r33, java.util.ArrayList r34) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l53.m(android.view.ViewGroup, l, l, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void n() {
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            z(this, w82.j, false);
            for (int i2 = 0; i2 < ((ti1) this.o.k).e(); i2++) {
                View view = (View) ((ti1) this.o.k).f(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((ti1) this.p.k).e(); i3++) {
                View view2 = (View) ((ti1) this.p.k).f(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.z = true;
        }
    }

    public void o() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(TextView.class)) {
            arrayList.add(TextView.class);
        }
        this.n = arrayList;
    }

    public final t53 p(View view, boolean z) {
        r53 r53Var = this.q;
        if (r53Var != null) {
            return r53Var.p(view, z);
        }
        ArrayList arrayList = z ? this.s : this.t;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            t53 t53Var = (t53) arrayList.get(i);
            if (t53Var == null) {
                return null;
            }
            if (t53Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (t53) (z ? this.t : this.s).get(i);
        }
        return null;
    }

    public final l53 q() {
        r53 r53Var = this.q;
        return r53Var != null ? r53Var.q() : this;
    }

    public String[] s() {
        return null;
    }

    public final t53 t(View view, boolean z) {
        r53 r53Var = this.q;
        if (r53Var != null) {
            return r53Var.t(view, z);
        }
        return (t53) ((fc) (z ? this.o : this.p).i).get(view);
    }

    public final String toString() {
        return O("");
    }

    public boolean u() {
        return !this.v.isEmpty();
    }

    public boolean v() {
        return this instanceof wo;
    }

    public boolean w(t53 t53Var, t53 t53Var2) {
        if (t53Var != null && t53Var2 != null) {
            String[] s = s();
            if (s != null) {
                for (String str : s) {
                    if (y(t53Var, t53Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = t53Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (y(t53Var, t53Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean x(View view) {
        int id = view.getId();
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.n.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = this.l;
        int size2 = arrayList2.size();
        ArrayList arrayList3 = this.m;
        return (size2 == 0 && arrayList3.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || arrayList3.contains(view);
    }

    public final void z(l53 l53Var, w82 w82Var, boolean z) {
        l53 l53Var2 = this.A;
        if (l53Var2 != null) {
            l53Var2.z(l53Var, w82Var, z);
        }
        ArrayList arrayList = this.B;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.B.size();
        k53[] k53VarArr = this.u;
        if (k53VarArr == null) {
            k53VarArr = new k53[size];
        }
        this.u = null;
        k53[] k53VarArr2 = (k53[]) this.B.toArray(k53VarArr);
        for (int i = 0; i < size; i++) {
            k53 k53Var = k53VarArr2[i];
            switch (w82Var.h) {
                case 19:
                    k53Var.f(l53Var);
                    break;
                case 20:
                    k53Var.a(l53Var);
                    break;
                case 21:
                    k53Var.g(l53Var);
                    break;
                case 22:
                    k53Var.c();
                    break;
                default:
                    k53Var.d();
                    break;
            }
            k53VarArr2[i] = null;
        }
        this.u = k53VarArr2;
    }
}
