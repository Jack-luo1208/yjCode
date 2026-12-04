package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g03 extends FrameLayout implements yv, jt, t03, View.OnLayoutChangeListener {
    public static final /* synthetic */ v91[] B = {ah2.a.d(new cp1(g03.class, "tabBarHidden", "getTabBarHidden$react_native_screens_release()Z", 0))};
    public final li A;
    public n03 h;
    public n03 i;
    public final ArrayList j;
    public final oc0 k;
    public boolean l;
    public final h03 m;
    public q03 n;
    public boolean o;
    public up0 p;
    public final nw q;
    public final zy r;
    public final uz1 s;
    public final ht t;
    public final zi2 u;
    public boolean v;
    public final FrameLayout w;
    public final l x;
    public final qs2 y;
    public bl2 z;

    public g03(v23 v23Var) {
        super(v23Var);
        il0 il0Var = cd3.a;
        il0 il0Var2 = cd3.a;
        int i = il0Var2.h;
        int i2 = i + 2;
        il0Var2.h = i2;
        if (i2 % 10 == 1) {
            il0Var2.h = i + 4;
        }
        setId(i);
        n03 n03Var = n03.c;
        this.h = n03Var;
        this.i = n03Var;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = new oc0(25);
        h03 h03Var = new h03();
        h03Var.a = false;
        h03Var.b = false;
        h03Var.c = false;
        this.m = h03Var;
        nw nwVar = new nw(v23Var, R.style.Theme_Material3_DayNight_NoActionBar);
        this.q = nwVar;
        zy zyVar = new zy(nwVar, this);
        zyVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        this.r = zyVar;
        this.s = new uz1(19, this);
        this.t = new ht();
        this.u = new zi2(1);
        FrameLayout frameLayout = new FrameLayout(v23Var);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        int i3 = il0Var2.h;
        int i4 = i3 + 2;
        il0Var2.h = i4;
        if (i4 % 10 == 1) {
            il0Var2.h = i3 + 4;
        }
        frameLayout.setId(i3);
        this.w = frameLayout;
        this.x = new l(zyVar, arrayList);
        qs2 qs2Var = new qs2();
        qs2Var.h = zyVar;
        qs2Var.i = arrayList;
        this.y = qs2Var;
        this.A = new li(this);
        addView(frameLayout);
        addView(zyVar);
        zyVar.setOnItemSelectedListener(new ej(13, this));
        h03Var.a = true;
        h03Var.b = true;
        h03Var.c = true;
    }

    public static boolean d(g03 g03Var, MenuItem menuItem) {
        Object obj;
        final b03 b03Var;
        ViewGroup v;
        km2 km2Var;
        int i;
        zi2 zi2Var = g03Var.u;
        Objects.toString(menuItem);
        jn2 jn2Var = null;
        TabsScreenFragment selectedTab$react_native_screens_release = !g03Var.h.a() ? g03Var.getSelectedTab$react_native_screens_release() : null;
        int itemId = menuItem.getItemId();
        Iterator it = g03Var.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((TabsScreenFragment) obj).f0 == itemId) {
                break;
            }
        }
        TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) obj;
        final boolean z = false;
        if (tabsScreenFragment == null) {
            w82.d(st2.g("[RNScreens] Can not select item with id: ", menuItem.getItemId(), " - associated fragment does not exist"));
            return false;
        }
        s03 s03Var = tabsScreenFragment.e0;
        final boolean z2 = tabsScreenFragment == selectedTab$react_native_screens_release;
        boolean z3 = g03Var.o;
        b03 b03Var2 = b03.h;
        if (z3) {
            q03 q03Var = g03Var.n;
            if (q03Var == null) {
                w82.r("[RNScreens] Attempt to require nullish pendingStateUpdateRequest");
                return false;
            }
            b03Var = q03Var.c;
        } else {
            b03Var = b03Var2;
        }
        if (!z2 && b03Var == b03Var2 && s03Var.getPreventNativeSelection()) {
            n03 n03Var = g03Var.h;
            String requireScreenKey$react_native_screens_release = s03Var.getRequireScreenKey$react_native_screens_release();
            zi2Var.getClass();
            n03Var.getClass();
            requireScreenKey$react_native_screens_release.getClass();
            zi2Var.a(new mu0(n03Var, 4, requireScreenKey$react_native_screens_release));
            return false;
        }
        if (!g03Var.h.a()) {
            TabsScreenFragment selectedTab$react_native_screens_release2 = g03Var.getSelectedTab$react_native_screens_release();
            b03 b03Var3 = b03.i;
            if (tabsScreenFragment == selectedTab$react_native_screens_release2) {
                n03 n03Var2 = new n03(g03Var.h.a, g03Var.h.b + 1);
                g03Var.h = n03Var2;
                if (b03Var != b03Var3) {
                    g03Var.i = n03Var2;
                }
            } else {
                n03 n03Var3 = new n03(s03Var.getRequireScreenKey$react_native_screens_release(), g03Var.h.b + 1);
                g03Var.h = n03Var3;
                if (b03Var != b03Var3) {
                    g03Var.i = n03Var3;
                }
                up0 requireFragmentManager = g03Var.getRequireFragmentManager();
                requireFragmentManager.getClass();
                pe peVar = new pe(requireFragmentManager);
                peVar.p = true;
                peVar.g(selectedTab$react_native_screens_release2);
                peVar.b(new gq0(7, tabsScreenFragment));
                peVar.f();
            }
        } else {
            if (!g03Var.o || g03Var.n == null) {
                w82.r("Check failed.");
                return false;
            }
            String requireScreenKey$react_native_screens_release2 = s03Var.getRequireScreenKey$react_native_screens_release();
            if (!g03Var.h.a()) {
                w82.r("[RNScreens] Navigation state is already initialized!");
                return false;
            }
            g03Var.h = new n03(requireScreenKey$react_native_screens_release2, 0);
            g03Var.e(tabsScreenFragment);
        }
        if (z2) {
            s03 s03Var2 = ((g03) g03Var.s.i).getSelectedTab$react_native_screens_release().e0;
            if (s03Var2.getShouldUseRepeatedTabSelectionPopToRootSpecialEffect()) {
                KeyEvent.Callback callback = s03Var2;
                while (true) {
                    if (callback != null) {
                        if (!(callback instanceof jn2)) {
                            if (!(callback instanceof ViewGroup)) {
                                break;
                            }
                            ViewGroup viewGroup = (ViewGroup) callback;
                            if (viewGroup.getChildCount() == 0) {
                                break;
                            }
                            callback = viewGroup.getChildAt(0);
                        } else {
                            jn2Var = (jn2) callback;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (jn2Var != null) {
                    ArrayList arrayList = jn2Var.h;
                    Iterator it2 = arrayList.iterator();
                    int i2 = 0;
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        km2Var = km2.h;
                        i = -1;
                        if (!hasNext) {
                            i2 = -1;
                            break;
                        }
                        if (((ScreenFragment) ((en2) it2.next())).a0().getActivityState() != km2Var) {
                            break;
                        }
                        i2++;
                    }
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        if (((ScreenFragment) ((en2) listIterator.previous())).a0().getActivityState() != km2Var) {
                            i = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (i2 >= 0 && i > i2) {
                        int i3 = i2 + 1;
                        if (i3 <= i) {
                            while (true) {
                                pm2 a0 = ((ScreenFragment) ((en2) arrayList.get(i3))).a0();
                                if (jn2Var.getContext() instanceof ReactContext) {
                                    int C = a21.C(jn2Var.getContext());
                                    Context context = jn2Var.getContext();
                                    context.getClass();
                                    a0.getId();
                                    a21.x((ReactContext) context).a(new z90(C, a0.getId(), 15));
                                }
                                if (i3 == i) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        z = true;
                    }
                }
            }
            if (s03Var2.getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect() && (v = s03Var2.j.v(s03Var2)) != null && v.getScrollY() > 0) {
                if (v instanceof ScrollView) {
                    ScrollView scrollView = (ScrollView) v;
                    scrollView.smoothScrollTo(scrollView.getScrollX(), 0);
                } else if (v instanceof NestedScrollView) {
                    NestedScrollView nestedScrollView = (NestedScrollView) v;
                    nestedScrollView.C(nestedScrollView.getScrollX() - nestedScrollView.getScrollX(), 0 - nestedScrollView.getScrollY(), false);
                }
                z = true;
            }
        }
        if (!z2) {
            g03Var.m.b = true;
        }
        final n03 n03Var4 = g03Var.h;
        zi2Var.getClass();
        n03Var4.getClass();
        zi2Var.a(new Function1() { // from class: o03
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                i03 i03Var = (i03) obj2;
                i03Var.getClass();
                n03 n03Var5 = n03.this;
                n03Var5.getClass();
                j03 eventEmitter$react_native_screens_release = i03Var.getEventEmitter$react_native_screens_release();
                String str = n03Var5.a;
                int i4 = n03Var5.b;
                eventEmitter$react_native_screens_release.getClass();
                str.getClass();
                ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new k03(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, str, i4, z2, z, b03Var));
                return Unit.INSTANCE;
            }
        });
        return true;
    }

    private final up0 getRequireFragmentManager() {
        up0 up0Var = this.p;
        if (up0Var != null) {
            return up0Var;
        }
        w82.r("[RNScreens] Attempt to use nullish FragmentManager");
        return null;
    }

    private final Integer getSelectedTabsScreenFragmentId() {
        Iterator it = this.j.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (a21.h(((TabsScreenFragment) it.next()).e0.getRequireScreenKey$react_native_screens_release(), this.h.a)) {
                break;
            }
            i++;
        }
        Integer valueOf = Integer.valueOf(i);
        if (i != -1) {
            return valueOf;
        }
        return null;
    }

    @Override // defpackage.jt
    public final void a(ht htVar) {
        htVar.getClass();
        this.t.a(htVar);
    }

    @Override // defpackage.yv
    public final ViewGroup b() {
        s03 s03Var = getSelectedTab$react_native_screens_release().e0;
        return s03Var.j.v(s03Var);
    }

    @Override // defpackage.jt
    public final void c(ht htVar) {
        htVar.getClass();
        this.t.c(htVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets f;
        if (!(windowInsets != null ? windowInsets.isConsumed() : true)) {
            e0 e0Var = new e0(3, this);
            while (e0Var.hasNext()) {
                View view = (View) e0Var.next();
                if (view == this.r) {
                    if (this.v) {
                        f = windowInsets;
                    } else {
                        wh3 g = wh3.g(this, windowInsets);
                        int i = Build.VERSION.SDK_INT;
                        jh3 ih3Var = i >= 36 ? new ih3(g) : i >= 35 ? new hh3(g) : i >= 34 ? new gh3(g) : i >= 31 ? new fh3(g) : i >= 30 ? new eh3(g) : i >= 29 ? new dh3(g) : new bh3(g);
                        ih3Var.d(8, m01.e);
                        f = ih3Var.b().f();
                    }
                    ((zy) view).dispatchApplyWindowInsets(f);
                } else {
                    view.dispatchApplyWindowInsets(windowInsets);
                }
            }
        }
        return windowInsets;
    }

    public final void e(TabsScreenFragment tabsScreenFragment) {
        up0 requireFragmentManager = getRequireFragmentManager();
        requireFragmentManager.getClass();
        pe peVar = new pe(requireFragmentManager);
        peVar.p = true;
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            TabsScreenFragment tabsScreenFragment2 = (TabsScreenFragment) it.next();
            peVar.h(this.w.getId(), tabsScreenFragment2, null, 1);
            peVar.g(tabsScreenFragment2);
        }
        peVar.b(new gq0(7, tabsScreenFragment));
        peVar.f();
    }

    public final void f() {
        uz0 uz0Var;
        h03 h03Var = this.m;
        if ((h03Var.a || h03Var.b || h03Var.c) && isAttachedToWindow()) {
            boolean z = h03Var.c;
            ArrayList arrayList = this.j;
            zy zyVar = this.r;
            if (z) {
                h03Var.c = false;
                Menu menu = zyVar.getMenu();
                menu.getClass();
                if (menu.size() == arrayList.size()) {
                    Iterable L0 = us.L0(arrayList);
                    if (!(L0 instanceof Collection) || !((Collection) L0).isEmpty()) {
                        Iterator it = L0.iterator();
                        do {
                            pa0 pa0Var = (pa0) it;
                            if (!pa0Var.i.hasNext()) {
                                break;
                            }
                            uz0Var = (uz0) pa0Var.next();
                        } while (menu.getItem(uz0Var.a).getItemId() == ((TabsScreenFragment) uz0Var.b).f0);
                    }
                }
                menu.clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) it2.next();
                    tabsScreenFragment.getClass();
                    int i = tabsScreenFragment.f0;
                    if (menu.findItem(i) == null) {
                        menu.add(0, i, 0, tabsScreenFragment.e0.getTabTitle()).getClass();
                    }
                }
                l lVar = this.x;
                Iterator it3 = ((ArrayList) lVar.j).iterator();
                while (it3.hasNext()) {
                    ((TabsScreenFragment) it3.next()).e0.setMenuItemIconInvalidated$react_native_screens_release(true);
                }
                Iterator it4 = ((ArrayList) lVar.j).iterator();
                while (it4.hasNext()) {
                    s03 s03Var = ((TabsScreenFragment) it4.next()).e0;
                    s03Var.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(true);
                    s03Var.setAppliedActiveIndicatorWidthPx$react_native_screens_release(null);
                    s03Var.setAppliedActiveIndicatorHeightPx$react_native_screens_release(null);
                }
            }
            if (h03Var.a) {
                h03Var.a = false;
                q03 q03Var = this.n;
                if (q03Var != null) {
                    if (q03Var == null) {
                        w82.r("[RNScreens] Attempt to require nullish pendingStateUpdateRequest");
                        return;
                    }
                    String str = q03Var.a;
                    TabsScreenFragment g = g(str);
                    if (g == null) {
                        w82.d(jv1.g("[RNScreens] Requested fragment for key: ", str, " does not exist"));
                        return;
                    }
                    Integer valueOf = Integer.valueOf(g.f0);
                    if (arrayList == null || !arrayList.isEmpty()) {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            if (((TabsScreenFragment) it5.next()) == g) {
                                break;
                            }
                        }
                    }
                    valueOf = null;
                    if (valueOf == null) {
                        w82.d("[RNScreens] Failed to find Menu Item for screenKey: ".concat(str));
                        return;
                    }
                    int intValue = valueOf.intValue();
                    boolean z2 = this.l;
                    int i2 = 2;
                    zi2 zi2Var = this.u;
                    if (!z2 || this.h.a() || this.i.a() || q03Var.b >= this.i.b) {
                        if (zyVar.getSelectedItemId() != intValue || this.h.a()) {
                            this.o = true;
                            b03 b03Var = q03Var.c;
                            if (b03Var == b03.h) {
                                ya.i("[RNScreens] User-triggered actions should be processed via regular setSelectedItemId callback");
                                return;
                            }
                            zyVar.n = b03Var;
                            zyVar.setSelectedItemId(intValue);
                            zyVar.n = null;
                            this.o = false;
                        } else {
                            n03 n03Var = this.h;
                            zi2Var.getClass();
                            n03Var.getClass();
                            zi2Var.a(new j02(n03Var, q03Var, p03.i, i2));
                        }
                        this.n = null;
                    } else {
                        n03 n03Var2 = this.h;
                        zi2Var.getClass();
                        n03Var2.getClass();
                        zi2Var.a(new j02(n03Var2, q03Var, p03.h, i2));
                        this.n = null;
                    }
                }
            }
            h();
        }
    }

    public final TabsScreenFragment g(String str) {
        Object obj;
        Iterator it = this.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (a21.h(((TabsScreenFragment) obj).e0.getRequireScreenKey$react_native_screens_release(), str)) {
                break;
            }
        }
        return (TabsScreenFragment) obj;
    }

    public final zy getBottomNavigationView$react_native_screens_release() {
        return this.r;
    }

    public final gt getColorScheme$react_native_screens_release() {
        return this.t.d();
    }

    public lb0 getInterfaceInsets() {
        return new lb0(0.0f, 0.0f, 0.0f, this.r.getHeight());
    }

    public final h03 getInvalidationFlags$react_native_screens_release() {
        return this.m;
    }

    public final n03 getNavigationState() {
        return this.h;
    }

    public final boolean getRejectStaleNavigationStateUpdates$react_native_screens_release() {
        return this.l;
    }

    @Override // defpackage.jt
    public int getResolvedUiNightMode() {
        return this.t.getResolvedUiNightMode();
    }

    public final TabsScreenFragment getSelectedTab$react_native_screens_release() {
        TabsScreenFragment g = g(this.h.a);
        if (g != null) {
            return g;
        }
        w82.r("[RNScreens] No selected tab present");
        return null;
    }

    public final boolean getTabBarHidden$react_native_screens_release() {
        v91 v91Var = B[0];
        li liVar = this.A;
        liVar.getClass();
        v91Var.getClass();
        return ((Boolean) liVar.a).booleanValue();
    }

    public final boolean getTabBarRespectsIMEInsets$react_native_screens_release() {
        return this.v;
    }

    public final void h() {
        h03 h03Var = this.m;
        if (h03Var.b) {
            int i = 0;
            h03Var.b = false;
            this.x.I(this.q, this);
            post(new d03(this, 2));
            qs2 qs2Var = this.y;
            Iterator it = ((ArrayList) qs2Var.i).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    vs.S();
                    throw null;
                }
                Menu menu = ((zy) qs2Var.h).getMenu();
                menu.getClass();
                qs2Var.r(menu.getItem(i), ((TabsScreenFragment) next).e0);
                i = i2;
            }
        }
    }

    public final void i(Integer num) {
        int intValue = getTabBarHidden$react_native_screens_release() ? 0 : num != null ? num.intValue() : this.r.getHeight();
        bl2 bl2Var = this.z;
        if (bl2Var != null) {
            lb0 lb0Var = new lb0(0.0f, 0.0f, 0.0f, intValue);
            if (lb0Var.equals(bl2Var.E)) {
                return;
            }
            bl2Var.E = lb0Var;
            l01 l01Var = bl2Var.J;
            l01Var.getClass();
            if (l01Var == l01.h || l01Var == l01.j) {
                bl2Var.G = true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        jt jtVar;
        getId();
        super.onAttachedToWindow();
        this.k.E(this);
        up0 r = bq1.r(this);
        if (r == null) {
            w82.r("[RNScreens] Nullish fragment manager - can't run container operations");
            return;
        }
        this.p = r;
        if (!this.h.a() && !this.h.a()) {
            List u = getRequireFragmentManager().c.u();
            u.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : u) {
                if (obj instanceof TabsScreenFragment) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (this.j.contains((TabsScreenFragment) next)) {
                    arrayList2.add(next);
                }
            }
            List G0 = us.G0(arrayList2);
            if (G0.size() != 1 || us.i0(G0) != getSelectedTab$react_native_screens_release()) {
                if (!G0.isEmpty()) {
                    w82.r("[RNScreens] Unexpected fragment manager state.");
                    return;
                }
                e(getSelectedTab$react_native_screens_release());
            }
        }
        f();
        q qVar = new q(19, this);
        ht htVar = this.t;
        htVar.getClass();
        if (htVar.m) {
            w82.r("[RNScreens] ColorSchemeCoordinator's setup method must not be called again without calling teardown() first.");
            return;
        }
        htVar.j = getResources().getConfiguration().uiMode & 48;
        ViewParent parent = getParent();
        while (true) {
            if (parent == null) {
                jtVar = null;
                break;
            } else {
                if (parent instanceof jt) {
                    jtVar = (jt) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        htVar.i = jtVar;
        if (jtVar != null) {
            jtVar.c(htVar);
        }
        htVar.n = qVar;
        htVar.m = true;
        htVar.k = null;
        htVar.b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ht htVar = this.t;
        htVar.getClass();
        htVar.j = configuration != null ? configuration.uiMode & 48 : 0;
        htVar.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p = null;
        oc0 oc0Var = this.k;
        zv zvVar = (zv) oc0Var.i;
        if (zvVar != null) {
            zvVar.b(this);
        }
        oc0Var.i = null;
        ht htVar = this.t;
        jt jtVar = htVar.i;
        if (jtVar != null) {
            jtVar.a(htVar);
        }
        htVar.n = null;
        htVar.i = null;
        htVar.k = null;
        htVar.m = false;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (!(view instanceof vi)) {
            ka1.g(view, " instead", "[RNScreens] TabsContainer's onLayoutChange expects BottomNavigationView, received ");
            return;
        }
        int i9 = i4 - i2;
        if (i9 != i8 - i6) {
            i(Integer.valueOf(i9));
        }
    }

    public final void setColorScheme$react_native_screens_release(gt gtVar) {
        gtVar.getClass();
        ht htVar = this.t;
        htVar.getClass();
        htVar.h.c(ht.o[0], gtVar);
    }

    public void setOnInterfaceInsetsChangeListener(bl2 bl2Var) {
        bl2Var.getClass();
        if (this.z == null) {
            this.r.addOnLayoutChangeListener(this);
        }
        this.z = bl2Var;
    }

    public final void setPendingNavigationStateUpdate$react_native_screens_release(q03 q03Var) {
        this.n = q03Var;
        this.m.a = q03Var != null;
    }

    public final void setRejectStaleNavigationStateUpdates$react_native_screens_release(boolean z) {
        this.l = z;
    }

    public final void setTabBarHidden$react_native_screens_release(boolean z) {
        this.A.c(B[0], Boolean.valueOf(z));
    }

    public final void setTabBarRespectsIMEInsets$react_native_screens_release(boolean z) {
        this.v = z;
    }
}
