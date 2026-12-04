package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import com.swmansion.rnscreens.ScreenFragment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class tm2 extends ViewGroup {
    public final ArrayList h;
    public up0 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final hz m;
    public en2 n;

    public tm2(Context context) {
        super(context);
        this.h = new ArrayList();
        this.m = new hz(2, this);
    }

    private final void setFragmentManager(up0 up0Var) {
        this.i = up0Var;
        this.k = true;
        g();
    }

    public en2 a(pm2 pm2Var) {
        pm2Var.getClass();
        return new ScreenFragment(pm2Var);
    }

    public final pe b() {
        up0 up0Var = this.i;
        if (up0Var == null) {
            ya.i("fragment manager is null when creating transaction");
            return null;
        }
        pe peVar = new pe(up0Var);
        peVar.p = true;
        return peVar;
    }

    public boolean c(en2 en2Var) {
        return us.d0(this.h, en2Var);
    }

    public void d() {
        en2 fragmentWrapper;
        pm2 topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.d();
    }

    public final void e() {
        this.k = true;
        Context context = getContext();
        context.getClass();
        ((v23) context).a.runOnUiQueueThread(new ek1(13, this));
    }

    public void f() {
        km2 km2Var;
        pe b = b();
        up0 up0Var = this.i;
        if (up0Var == null) {
            ya.i("fragment manager is null when performing update in ScreenContainer");
            return;
        }
        HashSet hashSet = new HashSet(up0Var.c.u());
        ArrayList arrayList = this.h;
        Iterator it = arrayList.iterator();
        it.getClass();
        while (true) {
            boolean hasNext = it.hasNext();
            km2Var = km2.h;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            next.getClass();
            ScreenFragment screenFragment = (ScreenFragment) ((en2) next);
            if (screenFragment.a0().getActivityState() == km2Var && screenFragment.t()) {
                b.j(screenFragment);
            }
            hashSet.remove(screenFragment);
        }
        boolean z = false;
        if (!hashSet.isEmpty()) {
            for (dp0 dp0Var : (dp0[]) hashSet.toArray(new dp0[0])) {
                if ((dp0Var instanceof ScreenFragment) && ((ScreenFragment) dp0Var).a0().getContainer() == null) {
                    b.j(dp0Var);
                }
            }
        }
        boolean z2 = getTopScreen() == null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            next2.getClass();
            en2 en2Var = (en2) next2;
            ScreenFragment screenFragment2 = (ScreenFragment) en2Var;
            screenFragment2.a0().setTransitioning(z2);
            if (screenFragment2.a0().getActivityState() != km2Var) {
                if (screenFragment2.t()) {
                    if (z) {
                        b.j(screenFragment2);
                        arrayList2.add(en2Var);
                    }
                } else if (z) {
                    arrayList2.add(en2Var);
                } else {
                    b.h(getId(), screenFragment2, null, 1);
                    z = true;
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        it3.getClass();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            next3.getClass();
            b.h(getId(), (ScreenFragment) ((en2) next3), null, 1);
        }
        b.f();
    }

    public final void g() {
        up0 up0Var;
        if (!this.k || !this.j || (up0Var = this.i) == null || up0Var.J) {
            return;
        }
        this.k = false;
        f();
        d();
    }

    public final int getScreenCount() {
        return this.h.size();
    }

    public pm2 getTopScreen() {
        Object obj;
        Iterator it = this.h.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ScreenFragment) ((en2) obj)).a0().getActivityState() == km2.j) {
                break;
            }
        }
        en2 en2Var = (en2) obj;
        if (en2Var != null) {
            return ((ScreenFragment) en2Var).a0();
        }
        return null;
    }

    public void h() {
        ArrayList arrayList = this.h;
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ((ScreenFragment) ((en2) next)).a0().setContainer(null);
        }
        arrayList.clear();
        e();
    }

    public void i(int i) {
        ArrayList arrayList = this.h;
        ((ScreenFragment) ((en2) arrayList.get(i))).a0().setContainer(null);
        arrayList.remove(i);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        boolean z2;
        up0 o;
        Unit unit;
        super.onAttachedToWindow();
        this.j = true;
        ViewParent viewParent = this;
        while (true) {
            z = viewParent instanceof va2;
            if (z || (viewParent instanceof aq0) || viewParent.getParent() == null) {
                break;
            }
            viewParent = viewParent.getParent();
            viewParent.getClass();
        }
        if (viewParent instanceof pm2) {
            en2 fragmentWrapper = ((pm2) viewParent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.n = fragmentWrapper;
                ScreenFragment screenFragment = (ScreenFragment) fragmentWrapper;
                screenFragment.f0.add(this);
                up0 m = screenFragment.m();
                m.getClass();
                setFragmentManager(m);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
            w82.r("Parent Screen does not have its Fragment attached");
            return;
        }
        if (viewParent instanceof aq0) {
            dp0 associatedFragment = ((aq0) viewParent).getAssociatedFragment();
            if (associatedFragment == null) {
                w82.f(viewParent, " returned nullish fragment", "[RNScreens] Parent ");
                return;
            }
            up0 m2 = associatedFragment.m();
            m2.getClass();
            setFragmentManager(m2);
            return;
        }
        if (!z) {
            w82.r("ScreenContainer is not attached under ReactRootView");
            return;
        }
        va2 va2Var = (va2) viewParent;
        Context context = va2Var.getContext();
        while (true) {
            z2 = context instanceof x7;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (!z2) {
            w82.r("In order to use RNScreens components your app's activity need to extend ReactActivity");
            return;
        }
        x7 x7Var = (x7) context;
        if (x7Var.o().c.u().isEmpty()) {
            o = x7Var.o();
            o.getClass();
        } else {
            try {
                o = up0.B(va2Var).m();
                o.getClass();
            } catch (IllegalStateException unused) {
                o = x7Var.o();
                o.getClass();
            }
        }
        setFragmentManager(o);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        up0 up0Var = this.i;
        if (up0Var != null && !up0Var.J) {
            pe peVar = new pe(up0Var);
            boolean z = false;
            for (dp0 dp0Var : up0Var.c.u()) {
                if (dp0Var instanceof ScreenFragment) {
                    ScreenFragment screenFragment = (ScreenFragment) dp0Var;
                    if (screenFragment.a0().getContainer() == this || (screenFragment.a0().getContainer() == null && screenFragment.E == getId())) {
                        peVar.j(dp0Var);
                        z = true;
                    }
                }
            }
            if (z) {
                peVar.f();
            }
            up0Var.z(true);
            up0Var.F();
        }
        en2 en2Var = this.n;
        if (en2Var != null) {
            ((ScreenFragment) en2Var).f0.remove(this);
        }
        this.n = null;
        super.onDetachedFromWindow();
        this.j = false;
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            removeViewAt(childCount);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            systemService.getClass();
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        hz hzVar;
        super.requestLayout();
        if (this.l || (hzVar = this.m) == null) {
            return;
        }
        this.l = true;
        v62 v62Var = v62.f;
        if (v62Var != null) {
            v62Var.b(u62.j, hzVar);
        } else {
            w82.r("ReactChoreographer needs to be initialized.");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
