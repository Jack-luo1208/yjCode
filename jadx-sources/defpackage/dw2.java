package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dw2 extends ViewGroup implements UIManagerListener {
    public final v23 h;
    public final ArrayList i;
    public final qu2 j;
    public final dc1 k;
    public boolean l;

    public dw2(v23 v23Var) {
        super(v23Var);
        this.h = v23Var;
        this.i = new ArrayList();
        qu2 qu2Var = new qu2(v23Var, new WeakReference(this));
        this.j = qu2Var;
        this.k = new dc1(2);
        addView(qu2Var);
        UIManager E = a21.E(v23Var);
        if (E != null) {
            E.addUIManagerEventListener(this);
        } else {
            w82.r("[RNScreens] UIManager must not be null");
            throw null;
        }
    }

    public final void a(hw2 hw2Var) {
        if (hw2Var.getActivityMode() == fw2.i && !hw2Var.k) {
            dc1 dc1Var = this.k;
            dc1Var.getClass();
            dc1Var.b.add(new ny1(hw2Var));
        } else {
            Log.d("StackHost", "Ignoring pop operation of " + hw2Var.getScreenKey() + ", already not attached or natively dismissed");
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        dc1 dc1Var = this.k;
        ArrayList arrayList = dc1Var.b;
        qu2 qu2Var = this.j;
        qu2Var.getClass();
        ArrayList arrayList2 = this.i;
        arrayList2.getClass();
        ArrayList arrayList3 = dc1Var.a;
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ny1 ny1Var = (ny1) it.next();
            arrayList4.add(new Pair(Integer.valueOf(arrayList2.indexOf(ny1Var.h)), ny1Var));
        }
        Iterator it2 = new vj1(us.C0(arrayList4, new hl1(11))).iterator();
        while (true) {
            ListIterator listIterator = ((oj2) it2).i;
            if (!listIterator.hasPrevious()) {
                break;
            }
            hw2 hw2Var = ((ny1) ((Pair) listIterator.previous()).i).h;
            hw2Var.getClass();
            qu2Var.l.add(new ny1(hw2Var));
        }
        ArrayList arrayList5 = new ArrayList(ws.T(arrayList3));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            q32 q32Var = (q32) it3.next();
            arrayList5.add(new Pair(Integer.valueOf(arrayList2.indexOf(q32Var.h)), q32Var));
        }
        Iterator it4 = us.C0(arrayList5, new hl1(12)).iterator();
        while (it4.hasNext()) {
            hw2 hw2Var2 = ((q32) ((Pair) it4.next()).i).h;
            hw2Var2.getClass();
            qu2Var.m.add(new q32(hw2Var2));
        }
        qu2Var.c();
        arrayList.clear();
        arrayList3.clear();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final ArrayList<hw2> getRenderedScreens$react_native_screens_release() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getId();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.j.layout(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j.measure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (this.l) {
            return;
        }
        this.l = true;
        post(new ek1(17, this));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
    }
}
