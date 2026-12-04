package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jn2 extends tm2 {
    public final ArrayList o;
    public final HashSet p;
    public List q;
    public final ArrayList r;
    public ArrayList s;
    public ScreenStackFragment t;
    public boolean u;
    public en2 v;
    public cp w;
    public final ArrayList x;
    public boolean y;

    public jn2(v23 v23Var) {
        super(v23Var);
        this.o = new ArrayList();
        this.p = new HashSet();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new ArrayList();
    }

    public static void j(pm2 pm2Var, boolean z) {
        iz toolbar;
        iz toolbar2;
        iz toolbar3;
        iz toolbar4;
        int i = z ? 262144 : 393216;
        if (Build.VERSION.SDK_INT < 26) {
            pm2Var.setFocusable(z);
            on2 headerConfig = pm2Var.getHeaderConfig();
            if (headerConfig != null && (toolbar2 = headerConfig.getToolbar()) != null) {
                toolbar2.setFocusable(z);
            }
            pm2Var.setDescendantFocusability(i);
            on2 headerConfig2 = pm2Var.getHeaderConfig();
            if (headerConfig2 == null || (toolbar = headerConfig2.getToolbar()) == null) {
                return;
            }
            toolbar.setDescendantFocusability(i);
            return;
        }
        int i2 = z ? 16 : 0;
        pm2Var.setFocusable(i2);
        on2 headerConfig3 = pm2Var.getHeaderConfig();
        if (headerConfig3 != null && (toolbar4 = headerConfig3.getToolbar()) != null) {
            toolbar4.setFocusable(i2);
        }
        pm2Var.setDescendantFocusability(i);
        on2 headerConfig4 = pm2Var.getHeaderConfig();
        if (headerConfig4 == null || (toolbar3 = headerConfig4.getToolbar()) == null) {
            return;
        }
        toolbar3.setDescendantFocusability(i);
    }

    @Override // defpackage.tm2
    public final en2 a(pm2 pm2Var) {
        pm2Var.getClass();
        return in2.a[pm2Var.getStackPresentation().ordinal()] == 1 ? new ScreenStackFragment(pm2Var) : new ScreenStackFragment(pm2Var);
    }

    @Override // defpackage.tm2
    public final boolean c(en2 en2Var) {
        return us.d0(this.h, en2Var) && !us.d0(this.p, en2Var);
    }

    @Override // defpackage.tm2
    public final void d() {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((ScreenStackFragment) it.next()).d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        cp cpVar = this.w;
        if (cpVar != null) {
            cpVar.a(this.s);
        }
        ArrayList arrayList = this.s;
        this.s = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hn2 hn2Var = (hn2) it.next();
            jn2 jn2Var = hn2Var.d;
            Canvas canvas2 = hn2Var.a;
            canvas2.getClass();
            super.drawChild(canvas2, hn2Var.b, hn2Var.c);
            hn2Var.a = null;
            hn2Var.b = null;
            hn2Var.c = 0L;
            this.r.add(hn2Var);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = this.r;
        hn2 hn2Var = arrayList2.isEmpty() ? new hn2(this) : (hn2) arrayList2.remove(vs.O(arrayList2));
        hn2Var.a = canvas;
        hn2Var.b = view;
        hn2Var.c = j;
        arrayList.add(hn2Var);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        cp cpVar;
        view.getClass();
        if (!(view instanceof zn2)) {
            ya.f("[RNScreens] Expected children of type: ".concat(zn2.class.getSimpleName()));
            return;
        }
        if (((zn2) view).getBlockFrameworkTransitionFinalization$react_native_screens_release()) {
            return;
        }
        super.endViewTransition(view);
        ArrayList arrayList = this.x;
        arrayList.remove(view);
        if (arrayList.isEmpty() && (cpVar = this.w) != null) {
            cpVar.a = false;
        }
        if (this.u) {
            this.u = false;
            k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0317 A[LOOP:3: B:105:0x0311->B:107:0x0317, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021a A[LOOP:0: B:82:0x0214->B:84:0x021a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024d A[LOOP:1: B:87:0x0247->B:89:0x024d, LOOP_END] */
    @Override // defpackage.tm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn2.f():void");
    }

    public final ArrayList<ScreenStackFragment> getFragments() {
        return this.o;
    }

    public final boolean getGoingForward() {
        return this.y;
    }

    public final pm2 getRootScreen() {
        Object obj;
        Iterator it = this.h.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!us.d0(this.p, (en2) obj)) {
                break;
            }
        }
        en2 en2Var = (en2) obj;
        if (en2Var != null) {
            return ((ScreenFragment) en2Var).a0();
        }
        w82.r("[RNScreens] Stack has no root screen set");
        return null;
    }

    public final List<String> getScreenIds() {
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ScreenFragment) ((en2) it.next())).a0().getScreenId());
        }
        return arrayList2;
    }

    @Override // defpackage.tm2
    public pm2 getTopScreen() {
        ScreenStackFragment screenStackFragment = this.t;
        if (screenStackFragment != null) {
            return screenStackFragment.a0();
        }
        return null;
    }

    @Override // defpackage.tm2
    public final void h() {
        this.p.clear();
        super.h();
    }

    @Override // defpackage.tm2
    public final void i(int i) {
        Object obj = this.h.get(i);
        obj.getClass();
        HashSet hashSet = this.p;
        f73.d(hashSet);
        hashSet.remove((en2) obj);
        super.i(i);
    }

    public final void k() {
        int D = a21.D(this);
        Context context = getContext();
        context.getClass();
        getId();
        a21.x((ReactContext) context).a(new z90(D, getId(), 23));
    }

    public final void l() {
        iz toolbar;
        ScreenStackFragment screenStackFragment;
        boolean c;
        ScreenFragment screenFragment;
        iz toolbar2;
        SheetDelegate sheetDelegate;
        ArrayList arrayList = this.h;
        if (arrayList.size() > 1 && this.v != null && (screenStackFragment = this.t) != null) {
            if (pa3.D0(screenStackFragment.a0())) {
                pm2 a0 = screenStackFragment.a0();
                dp0 fragment = a0.getFragment();
                c = ((fragment == null || (sheetDelegate = ((ScreenStackFragment) fragment).w0) == null) ? a0.getSheetInitialDetentIndex() : sheetDelegate.l) > a0.getSheetLargestUndimmedDetentIndex();
            } else {
                c = screenStackFragment.c();
            }
            Iterator it = new vj1(us.A0(arrayList, a21.d0(0, arrayList.size() - 1))).iterator();
            do {
                ListIterator listIterator = ((oj2) it).i;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                en2 en2Var = (en2) listIterator.previous();
                int i = c ? 4 : 0;
                screenFragment = (ScreenFragment) en2Var;
                pm2 a02 = screenFragment.a0();
                a02.setImportantForAccessibility(i);
                on2 headerConfig = a02.getHeaderConfig();
                if (headerConfig != null && (toolbar2 = headerConfig.getToolbar()) != null) {
                    toolbar2.setImportantForAccessibility(i);
                }
                j(screenFragment.a0(), !c);
            } while (!screenFragment.equals(this.v));
        }
        pm2 topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.setImportantForAccessibility(0);
            on2 headerConfig2 = topScreen.getHeaderConfig();
            if (headerConfig2 != null && (toolbar = headerConfig2.getToolbar()) != null) {
                toolbar.setImportantForAccessibility(0);
            }
        }
        pm2 topScreen2 = getTopScreen();
        if (topScreen2 != null) {
            j(topScreen2, true);
        }
    }

    public final void setGoingForward(boolean z) {
        this.y = z;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        cp cpVar;
        view.getClass();
        if (!(view instanceof zn2)) {
            w82.d(jv1.f("[RNScreens] Unexpected type of ScreenStack direct subview ", view.getClass()));
            return;
        }
        super.startViewTransition(view);
        boolean z = ((zn2) view).getFragment$react_native_screens_release().s;
        ArrayList arrayList = this.x;
        if (z) {
            arrayList.add(view);
        }
        if (!arrayList.isEmpty() && (cpVar = this.w) != null) {
            cpVar.a = true;
        }
        this.u = true;
    }
}
