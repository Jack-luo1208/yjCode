package defpackage;

import android.view.MenuItem;
import android.view.ViewGroup;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s03 extends ViewGroup implements aq0, jo2, zv {
    public static final /* synthetic */ v91[] A;
    public final v23 h;
    public WeakReference i;
    public final m9 j;
    public u03 k;
    public String l;
    public final r03 m;
    public final r03 n;
    public final r03 o;
    public final r03 p;
    public final r03 q;
    public final w03 r;
    public final w03 s;
    public boolean t;
    public boolean u;
    public Integer v;
    public Integer w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        cp1 cp1Var = new cp1(s03.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0);
        bh2 bh2Var = ah2.a;
        A = new v91[]{bh2Var.d(cp1Var), jv1.c(s03.class, "appearance", "getAppearance$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", 0, bh2Var), jv1.c(s03.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0, bh2Var), jv1.c(s03.class, "tabBarItemTestID", "getTabBarItemTestID()Ljava/lang/String;", 0, bh2Var), jv1.c(s03.class, "tabBarItemAccessibilityLabel", "getTabBarItemAccessibilityLabel()Ljava/lang/String;", 0, bh2Var)};
    }

    public s03(v23 v23Var) {
        super(v23Var);
        this.h = v23Var;
        this.i = new WeakReference(null);
        this.j = new m9(22);
        this.m = new r03(this, 0);
        this.n = new r03(this, 1);
        this.o = new r03(this, 2);
        this.p = new r03(this, 3);
        this.q = new r03(this, 4);
        this.r = new w03(v23Var, new iu1(0, this, s03.class, "onIconChange", "onIconChange()V", 0, 3));
        this.s = new w03(v23Var, new iu1(0, this, s03.class, "onIconChange", "onIconChange()V", 0, 4));
        this.t = true;
        this.u = true;
        this.x = true;
        this.y = true;
    }

    public static final void d(s03 s03Var, Object obj, Object obj2) {
        if (a21.h(obj2, obj)) {
            return;
        }
        s03Var.e();
    }

    @Override // defpackage.jo2
    public final void a(ho2 ho2Var, ViewGroup viewGroup) {
        m9 m9Var = this.j;
        m9Var.getClass();
        m9Var.j = new WeakReference(viewGroup);
    }

    @Override // defpackage.zv
    public final void b(yv yvVar) {
        this.j.L(yvVar);
    }

    @Override // defpackage.zv
    public final void c(yv yvVar) {
        m9 m9Var = this.j;
        m9Var.getClass();
        m9Var.i = new WeakReference(yvVar);
    }

    public final void e() {
        Object obj;
        t03 t03Var = (t03) this.i.get();
        if (t03Var != null) {
            g03 g03Var = (g03) t03Var;
            Iterator it = g03Var.j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((TabsScreenFragment) obj).e0 == this) {
                        break;
                    }
                }
            }
            TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) obj;
            MenuItem findItem = tabsScreenFragment != null ? g03Var.r.getMenu().findItem(tabsScreenFragment.f0) : null;
            if (findItem != null) {
                c03 appearance$react_native_screens_release = g03Var.getSelectedTab$react_native_screens_release().e0.getAppearance$react_native_screens_release();
                l lVar = g03Var.x;
                lVar.H(g03Var.q, findItem, this, appearance$react_native_screens_release, lVar.F());
                g03Var.y.r(findItem, this);
            }
        }
    }

    public final c03 getAppearance$react_native_screens_release() {
        v91 v91Var = A[1];
        r03 r03Var = this.n;
        r03Var.getClass();
        v91Var.getClass();
        return (c03) r03Var.a;
    }

    public final Integer getAppliedActiveIndicatorHeightPx$react_native_screens_release() {
        return this.w;
    }

    public final Integer getAppliedActiveIndicatorWidthPx$react_native_screens_release() {
        return this.v;
    }

    @Override // defpackage.aq0
    public dp0 getAssociatedFragment() {
        t03 t03Var = (t03) this.i.get();
        Object obj = null;
        if (t03Var == null) {
            return null;
        }
        Iterator it = ((g03) t03Var).j.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((TabsScreenFragment) next).e0 == this) {
                obj = next;
                break;
            }
        }
        return (TabsScreenFragment) obj;
    }

    public final String getBadgeValue() {
        v91 v91Var = A[2];
        r03 r03Var = this.o;
        r03Var.getClass();
        v91Var.getClass();
        return (String) r03Var.a;
    }

    public final u03 getEventEmitter$react_native_screens_release() {
        u03 u03Var = this.k;
        if (u03Var != null) {
            return u03Var;
        }
        a21.Z("eventEmitter");
        throw null;
    }

    public final w03 getIcon$react_native_screens_release() {
        return this.r;
    }

    public final boolean getPreventNativeSelection() {
        return this.z;
    }

    public final v23 getReactContext() {
        return this.h;
    }

    public final String getRequireScreenKey$react_native_screens_release() {
        String str = this.l;
        if (str != null) {
            return str;
        }
        w82.r("[RNScreens] screenKey MUST NOT be null");
        return null;
    }

    public final String getScreenKey() {
        return this.l;
    }

    public final w03 getSelectedIcon$react_native_screens_release() {
        return this.s;
    }

    public final boolean getShouldUseRepeatedTabSelectionPopToRootSpecialEffect() {
        return this.y;
    }

    public final boolean getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect() {
        return this.x;
    }

    public final String getTabBarItemAccessibilityLabel() {
        v91 v91Var = A[4];
        r03 r03Var = this.q;
        r03Var.getClass();
        v91Var.getClass();
        return (String) r03Var.a;
    }

    public final String getTabBarItemTestID() {
        v91 v91Var = A[3];
        r03 r03Var = this.p;
        r03Var.getClass();
        v91Var.getClass();
        return (String) r03Var.a;
    }

    public final String getTabTitle() {
        v91 v91Var = A[0];
        r03 r03Var = this.m;
        r03Var.getClass();
        v91Var.getClass();
        return (String) r03Var.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getId();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setAppearance$react_native_screens_release(c03 c03Var) {
        this.n.c(A[1], c03Var);
    }

    public final void setAppliedActiveIndicatorHeightPx$react_native_screens_release(Integer num) {
        this.w = num;
    }

    public final void setAppliedActiveIndicatorWidthPx$react_native_screens_release(Integer num) {
        this.v = num;
    }

    public final void setBadgeValue(String str) {
        this.o.c(A[2], str);
    }

    public final void setEventEmitter$react_native_screens_release(u03 u03Var) {
        u03Var.getClass();
        this.k = u03Var;
    }

    public final void setMenuItemActiveIndicatorInvalidated$react_native_screens_release(boolean z) {
        this.u = z;
    }

    public final void setMenuItemIconInvalidated$react_native_screens_release(boolean z) {
        this.t = z;
    }

    public final void setPreventNativeSelection(boolean z) {
        this.z = z;
    }

    public final void setScreenKey(String str) {
        if (str != null && yx2.M0(str)) {
            str = null;
        }
        this.l = str;
    }

    public final void setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(boolean z) {
        this.y = z;
    }

    public final void setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(boolean z) {
        this.x = z;
    }

    public final void setTabBarItemAccessibilityLabel(String str) {
        this.q.c(A[4], str);
    }

    public final void setTabBarItemTestID(String str) {
        this.p.c(A[3], str);
    }

    public final void setTabTitle(String str) {
        this.m.c(A[0], str);
    }

    public final void setTabsScreenDelegate$react_native_screens_release(t03 t03Var) {
        this.i = new WeakReference(t03Var);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
