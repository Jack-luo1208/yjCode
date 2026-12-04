package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.swmansion.rnscreens.gamma.stack.screen.PreventNativeDismissCallback;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qu2 extends FrameLayout implements yv {
    public final WeakReference h;
    public up0 i;
    public final oc0 j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final js1 n;
    public final ArrayList o;

    public qu2(v23 v23Var, WeakReference weakReference) {
        super(v23Var);
        this.h = weakReference;
        this.j = new oc0(25);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new js1(19);
        this.o = new ArrayList();
        il0 il0Var = cd3.a;
        il0 il0Var2 = cd3.a;
        int i = il0Var2.h;
        int i2 = i + 2;
        il0Var2.h = i2;
        if (i2 % 10 == 1) {
            il0Var2.h = i + 4;
        }
        setId(i);
    }

    private final boolean getHasPendingOperations() {
        return (this.m.isEmpty() && this.l.isEmpty()) ? false : true;
    }

    public final void a(dp0 dp0Var) {
        dp0Var.getClass();
        if (!(dp0Var instanceof StackScreenFragment)) {
            Log.w("StackContainer", "[RNScreens] Unexpected type of fragment: ".concat(dp0Var.getClass().getSimpleName()));
            return;
        }
        StackScreenFragment stackScreenFragment = (StackScreenFragment) dp0Var;
        if (stackScreenFragment.s) {
            if (((dw2) this.h.get()) != null) {
                hw2 hw2Var = stackScreenFragment.e0;
                hw2Var.getClass();
                if (hw2Var.getActivityMode() == fw2.i) {
                    hw2Var.setNativelyDismissed$react_native_screens_release(true);
                }
            }
            ArrayList arrayList = this.k;
            if (arrayList.contains(dp0Var)) {
                if (!arrayList.remove(stackScreenFragment)) {
                    ya.i("[RNScreens] onNativeFragmentPop must be called with the fragment present in stack model");
                    return;
                }
                if (arrayList.isEmpty()) {
                    w82.r("[RNScreens] Stack model should not be empty after a native pop");
                } else if (d().z != stackScreenFragment) {
                    e();
                } else {
                    w82.r("[RNScreens] Primary navigation fragment not updated by native pop");
                }
            }
        }
    }

    @Override // defpackage.yv
    public final ViewGroup b() {
        hw2 hw2Var;
        List u = d().c.u();
        u.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : u) {
            if (obj instanceof StackScreenFragment) {
                arrayList.add(obj);
            }
        }
        StackScreenFragment stackScreenFragment = (StackScreenFragment) us.r0(arrayList);
        if (stackScreenFragment == null || (hw2Var = stackScreenFragment.e0) == null) {
            return null;
        }
        return hw2Var.i.v(hw2Var);
    }

    public final void c() {
        ArrayList arrayList;
        Object obj;
        StackScreenFragment stackScreenFragment;
        if (getHasPendingOperations() && isAttachedToWindow()) {
            up0 d = d();
            ArrayList arrayList2 = this.o;
            arrayList2.clear();
            if (getHasPendingOperations()) {
                arrayList2.add(new ku1(0, new ek1(16, this)));
            }
            ArrayList arrayList3 = this.l;
            Iterator it = arrayList3.iterator();
            do {
                boolean hasNext = it.hasNext();
                int i = 1;
                arrayList = this.k;
                if (!hasNext) {
                    ArrayList arrayList4 = this.m;
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        hw2 hw2Var = ((q32) it2.next()).h;
                        StackScreenFragment stackScreenFragment2 = new StackScreenFragment(hw2Var, !arrayList.isEmpty());
                        Log.d("StackContainer", "Created Fragment " + stackScreenFragment2 + " for screen " + hw2Var.getScreenKey());
                        arrayList2.add(new s3(stackScreenFragment2, getId(), arrayList.isEmpty() ^ true));
                        arrayList.add(stackScreenFragment2);
                    }
                    if (arrayList.isEmpty()) {
                        w82.r("[RNScreens] Stack should never be empty after updates");
                        return;
                    }
                    arrayList3.clear();
                    arrayList4.clear();
                    js1 js1Var = this.n;
                    js1Var.getClass();
                    arrayList2.getClass();
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((zp0) it3.next()).a(d, js1Var);
                    }
                    Log.d("StackContainer", "StackContainer [" + getId() + "] MODEL BEGIN");
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        Log.d("StackContainer", String.valueOf(((StackScreenFragment) it4.next()).e0.getScreenKey()));
                    }
                    return;
                }
                ny1 ny1Var = (ny1) it.next();
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it5.next();
                        if (((StackScreenFragment) obj).e0 == ny1Var.h) {
                            break;
                        }
                    }
                }
                if (obj == null) {
                    w82.r("[RNScreens] Unable to find a fragment to pop");
                    return;
                }
                stackScreenFragment = (StackScreenFragment) obj;
                if (arrayList.size() <= 1) {
                    w82.r("[RNScreens] Attempt to pop last screen from the stack");
                    return;
                }
                arrayList2.add(new ku1(i, stackScreenFragment));
            } while (arrayList.remove(arrayList.size() - 1) == stackScreenFragment);
            w82.r("[RNScreens] Attempt to pop non-top screen");
        }
    }

    public final up0 d() {
        up0 up0Var = this.i;
        if (up0Var != null) {
            return up0Var;
        }
        w82.r("[RNScreens] Attempt to use nullish FragmentManager");
        return null;
    }

    public final void e() {
        up0 d = d();
        List u = d.c.u();
        u.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : u) {
            if (obj instanceof StackScreenFragment) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            w82.r("[RNScreens] Empty fragment manager while attempting to update top fragment");
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StackScreenFragment stackScreenFragment = (StackScreenFragment) it.next();
            if (stackScreenFragment.h0) {
                stackScreenFragment.h0 = false;
                PreventNativeDismissCallback preventNativeDismissCallback = stackScreenFragment.g0;
                if (preventNativeDismissCallback == null) {
                    w82.r("[RNScreens] Attempt to require nullish OnBackPressedCallback");
                    return;
                } else {
                    preventNativeDismissCallback.l = false;
                    preventNativeDismissCallback.i();
                }
            }
        }
        StackScreenFragment stackScreenFragment2 = (StackScreenFragment) us.q0(arrayList);
        if (!stackScreenFragment2.h0) {
            stackScreenFragment2.h0 = true;
            PreventNativeDismissCallback preventNativeDismissCallback2 = stackScreenFragment2.g0;
            if (preventNativeDismissCallback2 == null) {
                w82.r("[RNScreens] Attempt to require nullish OnBackPressedCallback");
                return;
            } else {
                preventNativeDismissCallback2.l = true;
                preventNativeDismissCallback2.i();
            }
        }
        if (d.z == us.q0(arrayList)) {
            return;
        }
        w82.r("[RNScreens] Top fragment different from primary navigation fragment");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        dw2 dw2Var;
        getId();
        super.onAttachedToWindow();
        this.j.E(this);
        up0 r = bq1.r(this);
        if (r == null) {
            w82.r("[RNScreens] Nullish fragment manager - can't run container operations");
            return;
        }
        r.n.add(this);
        this.i = r;
        if (isAttachedToWindow() && ((getMeasuredWidth() != 0 || getMeasuredHeight() != 0 || isLaidOut()) && !isLaidOut() && !isInLayout() && (dw2Var = (dw2) getParent()) != null)) {
            int measuredWidth = dw2Var.getMeasuredWidth();
            qu2 qu2Var = dw2Var.j;
            if (measuredWidth != qu2Var.getMeasuredWidth() || dw2Var.getMeasuredHeight() != qu2Var.getMeasuredHeight()) {
                qu2Var.measure(View.MeasureSpec.makeMeasureSpec(dw2Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(dw2Var.getMeasuredHeight(), 1073741824));
            }
            qu2Var.layout(dw2Var.getLeft(), dw2Var.getTop(), dw2Var.getRight(), dw2Var.getBottom());
        }
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d().n.remove(this);
        this.i = null;
        oc0 oc0Var = this.j;
        zv zvVar = (zv) oc0Var.i;
        if (zvVar != null) {
            zvVar.b(this);
        }
        oc0Var.i = null;
    }
}
