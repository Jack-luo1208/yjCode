package defpackage;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class on2 extends xg0 implements oa2 {
    public static final is1 P;
    public static final /* synthetic */ v91[] Q;
    public float A;
    public int B;
    public Integer C;
    public boolean D;
    public boolean E;
    public boolean F;
    public pa3 G;
    public boolean H;
    public int I;
    public boolean J;
    public final int K;
    public final int L;
    public final fr M;
    public boolean N;
    public final qn2 O;
    public final h70 m;
    public final ArrayList n;
    public final iz o;
    public boolean p;
    public boolean q;
    public final nn2 r;
    public final nn2 s;
    public final nn2 t;
    public final nn2 u;
    public final nn2 v;
    public String w;
    public int x;
    public String y;
    public String z;

    static {
        cp1 cp1Var = new cp1(on2.class, "consumeTopInset", "getConsumeTopInset()Z", 0);
        bh2 bh2Var = ah2.a;
        Q = new v91[]{bh2Var.d(cp1Var), jv1.c(on2.class, "consumeLeftInset", "getConsumeLeftInset()Z", 0, bh2Var), jv1.c(on2.class, "consumeRightInset", "getConsumeRightInset()Z", 0, bh2Var), jv1.c(on2.class, "consumeBottomInset", "getConsumeBottomInset()Z", 0, bh2Var), jv1.c(on2.class, "legacyTopInsetBehavior", "getLegacyTopInsetBehavior()Z", 0, bh2Var)};
        P = new is1(28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on2(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        h70 h70Var = new h70();
        this.m = h70Var;
        this.n = new ArrayList(3);
        this.r = new nn2(this, 0);
        this.s = new nn2(this, 1);
        this.t = new nn2(this, 2);
        this.u = new nn2(this, 3);
        this.v = new nn2(this, 4);
        this.M = new fr(8, this);
        this.O = new qn2();
        setVisibility(8);
        iz izVar = new iz(v23Var, this);
        this.o = izVar;
        this.K = izVar.getContentInsetStart();
        this.L = izVar.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (v23Var.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            izVar.setBackgroundColor(typedValue.data);
        }
        izVar.setClipChildren(false);
    }

    public static void a(on2 on2Var) {
        ScreenStackFragment screenFragment = on2Var.getScreenFragment();
        if (screenFragment != null) {
            jn2 screenStack = on2Var.getScreenStack();
            if (screenStack == null || !a21.h(screenStack.getRootScreen(), screenFragment.a0())) {
                if (screenFragment.a0().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.e0();
                    return;
                } else {
                    screenFragment.W();
                    return;
                }
            }
            dp0 dp0Var = screenFragment.D;
            if (dp0Var instanceof ScreenStackFragment) {
                ScreenStackFragment screenStackFragment = (ScreenStackFragment) dp0Var;
                if (screenStackFragment.a0().getNativeBackButtonDismissalEnabled()) {
                    screenStackFragment.e0();
                } else {
                    screenStackFragment.W();
                }
            }
        }
    }

    private final pm2 getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof pm2) {
            return (pm2) parent;
        }
        return null;
    }

    private final jn2 getScreenStack() {
        pm2 screen = getScreen();
        tm2 container = screen != null ? screen.getContainer() : null;
        if (container instanceof jn2) {
            return (jn2) container;
        }
        return null;
    }

    public final void b() {
        pm2 screen;
        if (getParent() == null || this.F || (screen = getScreen()) == null || screen.y) {
            return;
        }
        d();
    }

    public final void c(iz izVar, boolean z) {
        int max;
        Object obj;
        if (z) {
            if (izVar.getNavigationIcon() != null) {
                max = izVar.getPaddingStart() + izVar.getCurrentContentInsetStart();
            } else {
                max = Math.max(izVar.getCurrentContentInsetStart(), izVar.getPaddingStart());
            }
            Iterator it = this.n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((sn2) obj).getType() == rn2.h) {
                        break;
                    }
                }
            }
            sn2 sn2Var = (sn2) obj;
            if (sn2Var != null) {
                max = sn2Var.getLeft();
            }
            int paddingEnd = izVar.getPaddingEnd() + izVar.getCurrentContentInsetEnd();
            this.O.a(this, getScreen());
            int width = izVar.getWidth();
            int height = izVar.getHeight();
            float G = wu1.G(this, width);
            float G2 = wu1.G(this, height);
            float G3 = wu1.G(this, max);
            float G4 = wu1.G(this, paddingEnd);
            if (Math.abs(this.i - G) >= 0.9f || Math.abs(this.j - G2) >= 0.9f || Math.abs(this.k - G3) >= 0.9f || Math.abs(this.l - G4) >= 0.9f) {
                this.i = G;
                this.j = G2;
                this.k = G3;
                this.l = G4;
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("frameWidth", G);
                writableNativeMap.putDouble("frameHeight", G2);
                writableNativeMap.putDouble("paddingStart", G3);
                writableNativeMap.putDouble("paddingEnd", G4);
                mx2 mx2Var = this.h;
                if (mx2Var != null) {
                    mx2Var.updateState(writableNativeMap);
                }
            }
        }
    }

    public final void d() {
        fz fzVar;
        Drawable navigationIcon;
        boolean z;
        boolean z2;
        ScreenStackFragment screenFragment;
        ScreenStackFragment screenFragment2;
        iz izVar;
        ReactContext c0;
        jn2 screenStack = getScreenStack();
        if (screenStack == null) {
            return;
        }
        boolean h = a21.h(screenStack.getTopScreen(), getParent());
        if (this.J && h && !this.F) {
            ScreenStackFragment screenFragment3 = getScreenFragment();
            x7 l = screenFragment3 != null ? screenFragment3.l() : null;
            if (l == null) {
                return;
            }
            String str = this.z;
            iz izVar2 = this.o;
            if (str != null) {
                if (str.equals("rtl")) {
                    izVar2.setLayoutDirection(1);
                } else if (a21.h(this.z, "ltr")) {
                    izVar2.setLayoutDirection(0);
                }
            }
            pm2 screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    context.getClass();
                    c0 = (ReactContext) context;
                } else {
                    en2 fragmentWrapper = screen.getFragmentWrapper();
                    c0 = fragmentWrapper != null ? ((ScreenFragment) fragmentWrapper).c0() : null;
                }
                aq1.A0(screen, l, c0);
            }
            boolean z3 = this.p;
            qn2 qn2Var = this.O;
            if (z3) {
                if (izVar2.getParent() != null && (screenFragment2 = getScreenFragment()) != null) {
                    u7 u7Var = screenFragment2.l0;
                    if (u7Var != null && (izVar = screenFragment2.m0) != null && izVar.getParent() == u7Var) {
                        u7Var.removeView(izVar);
                    }
                    screenFragment2.m0 = null;
                }
                qn2Var.a(this, getScreen());
                return;
            }
            if (izVar2.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                screenFragment.p0 = izVar2.getConfig();
                u7 u7Var2 = screenFragment.l0;
                if (u7Var2 != null) {
                    u7Var2.addView(izVar2);
                }
                s7 s7Var = new s7(-2);
                s7Var.a = 0;
                izVar2.setLayoutParams(s7Var);
                screenFragment.m0 = izVar2;
            }
            l.v(izVar2);
            pa3 n = l.n();
            if (n == null) {
                ya.i("Required value was null.");
                return;
            }
            this.G = n;
            ScreenStackFragment screenFragment4 = getScreenFragment();
            n.p0((screenFragment4 == null || !screenFragment4.d0() || this.D) ? false : true);
            n.t0(this.w);
            if (TextUtils.isEmpty(this.w)) {
                this.N = true;
            }
            on2 on2Var = izVar2.e0;
            izVar2.setContentInsetStartWithNavigation(on2Var.getPreferredContentInsetStartWithNavigation());
            int preferredContentInsetStart = on2Var.getPreferredContentInsetStart();
            int preferredContentInsetEnd = on2Var.getPreferredContentInsetEnd();
            izVar2.d();
            izVar2.A.a(preferredContentInsetStart, preferredContentInsetEnd);
            izVar2.setNavigationOnClickListener(this.M);
            ScreenStackFragment screenFragment5 = getScreenFragment();
            if (screenFragment5 != null && screenFragment5.n0 != (z2 = this.E)) {
                u7 u7Var3 = screenFragment5.l0;
                if (u7Var3 != null) {
                    u7Var3.setElevation(z2 ? 0.0f : jo0.c0(4.0f));
                }
                u7 u7Var4 = screenFragment5.l0;
                if (u7Var4 != null) {
                    u7Var4.setStateListAnimator(null);
                }
                screenFragment5.n0 = z2;
            }
            ScreenStackFragment screenFragment6 = getScreenFragment();
            if (screenFragment6 != null && screenFragment6.o0 != (z = this.q)) {
                if (!pa3.D0(screenFragment6.a0())) {
                    ViewGroup.LayoutParams layoutParams = screenFragment6.a0().getLayoutParams();
                    layoutParams.getClass();
                    ((bx) layoutParams).b(z ? null : new AppBarLayout$ScrollingViewBehavior());
                }
                screenFragment6.o0 = z;
            }
            P.getClass();
            TextView g = is1.g(izVar2);
            int i = this.x;
            if (i != 0) {
                izVar2.setTitleTextColor(i);
            }
            if (g != null) {
                String str2 = this.y;
                if (str2 != null || this.B > 0) {
                    int i2 = this.B;
                    AssetManager assets = getContext().getAssets();
                    assets.getClass();
                    g.setTypeface(m83.c(null, 0, i2, str2, assets));
                }
                float f = this.A;
                if (f > 0.0f) {
                    g.setTextSize(f);
                }
            }
            Integer num = this.C;
            if (num != null) {
                izVar2.setBackgroundColor(num.intValue());
            }
            if (this.I != 0 && (navigationIcon = izVar2.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.I, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = izVar2.getChildCount() - 1; -1 < childCount; childCount--) {
                if (izVar2.getChildAt(childCount) instanceof sn2) {
                    izVar2.removeViewAt(childCount);
                }
            }
            ScreenStackFragment screenFragment7 = getScreenFragment();
            boolean z4 = (screenFragment7 == null || (fzVar = screenFragment7.s0) == null || fzVar.W) ? false : true;
            ArrayList arrayList = this.n;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = arrayList.get(i3);
                obj.getClass();
                sn2 sn2Var = (sn2) obj;
                rn2 type = sn2Var.getType();
                if (type != rn2.l && sn2Var.q != z4) {
                    sn2Var.setHiddenBySearchBar$react_native_screens_release(z4);
                }
                if (type == rn2.k) {
                    View childAt = sn2Var.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        w82.g("Back button header config view should have Image as first child");
                        return;
                    }
                    n.r0(imageView.getDrawable());
                } else {
                    w33 w33Var = new w33(-1);
                    int ordinal = type.ordinal();
                    if (ordinal == 0) {
                        if (!this.H) {
                            izVar2.setNavigationIcon((Drawable) null);
                        }
                        izVar2.setTitle((CharSequence) null);
                        w33Var.a = 8388611;
                    } else if (ordinal == 1) {
                        ((ViewGroup.MarginLayoutParams) w33Var).width = -1;
                        w33Var.a = 1;
                        izVar2.setTitle((CharSequence) null);
                    } else if (ordinal == 2) {
                        w33Var.a = 8388613;
                    }
                    sn2Var.setLayoutParams(w33Var);
                    izVar2.addView(sn2Var);
                }
            }
            qn2Var.a(this, getScreen());
        }
    }

    public final int getConfigSubviewsCount() {
        return this.n.size();
    }

    public final boolean getConsumeBottomInset() {
        v91 v91Var = Q[3];
        nn2 nn2Var = this.u;
        nn2Var.getClass();
        v91Var.getClass();
        return ((Boolean) nn2Var.a).booleanValue();
    }

    public final boolean getConsumeLeftInset() {
        v91 v91Var = Q[1];
        nn2 nn2Var = this.s;
        nn2Var.getClass();
        v91Var.getClass();
        return ((Boolean) nn2Var.a).booleanValue();
    }

    public final boolean getConsumeRightInset() {
        v91 v91Var = Q[2];
        nn2 nn2Var = this.t;
        nn2Var.getClass();
        v91Var.getClass();
        return ((Boolean) nn2Var.a).booleanValue();
    }

    public final boolean getConsumeTopInset() {
        v91 v91Var = Q[0];
        nn2 nn2Var = this.r;
        nn2Var.getClass();
        v91Var.getClass();
        return ((Boolean) nn2Var.a).booleanValue();
    }

    public final qn2 getHeaderHeightUpdateProxy() {
        return this.O;
    }

    public final boolean getLegacyTopInsetBehavior() {
        v91 v91Var = Q[4];
        nn2 nn2Var = this.v;
        nn2Var.getClass();
        v91Var.getClass();
        return ((Boolean) nn2Var.a).booleanValue();
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return (ay1) this.m.i;
    }

    public final int getPreferredContentInsetEnd() {
        return this.K;
    }

    public final int getPreferredContentInsetStart() {
        return this.K;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.N) {
            return 0;
        }
        return this.L;
    }

    public final ScreenStackFragment getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof pm2)) {
            return null;
        }
        dp0 fragment = ((pm2) parent).getFragment();
        if (fragment instanceof ScreenStackFragment) {
            return (ScreenStackFragment) fragment;
        }
        return null;
    }

    public final iz getToolbar() {
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int D = a21.D(this);
        Context context = getContext();
        context.getClass();
        getId();
        a21.x((ReactContext) context).a(new z90(D, getId(), 8));
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        int D = a21.D(this);
        Context context = getContext();
        context.getClass();
        getId();
        a21.x((ReactContext) context).a(new z90(D, getId(), 10));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setBackButtonInCustomView(boolean z) {
        this.H = z;
    }

    public final void setBackgroundColor(Integer num) {
        this.C = num;
    }

    public final void setConsumeBottomInset(boolean z) {
        this.u.c(Q[3], Boolean.valueOf(z));
    }

    public final void setConsumeLeftInset(boolean z) {
        this.s.c(Q[1], Boolean.valueOf(z));
    }

    public final void setConsumeRightInset(boolean z) {
        this.t.c(Q[2], Boolean.valueOf(z));
    }

    public final void setConsumeTopInset(boolean z) {
        this.r.c(Q[0], Boolean.valueOf(z));
    }

    public final void setDirection(String str) {
        this.z = str;
    }

    public final void setHeaderHidden(boolean z) {
        this.p = z;
    }

    public final void setHeaderTranslucent(boolean z) {
        this.q = z;
    }

    public final void setHidden(boolean z) {
        this.p = z;
    }

    public final void setHideBackButton(boolean z) {
        this.D = z;
    }

    public final void setHideShadow(boolean z) {
        this.E = z;
    }

    public final void setLegacyTopInsetBehavior(boolean z) {
        this.v.c(Q[4], Boolean.valueOf(z));
    }

    public final void setTintColor(int i) {
        this.I = i;
    }

    public final void setTitle(String str) {
        this.w = str;
    }

    public final void setTitleColor(int i) {
        this.x = i;
    }

    public final void setTitleEmpty(boolean z) {
        this.N = z;
    }

    public final void setTitleFontFamily(String str) {
        this.y = str;
    }

    public final void setTitleFontSize(float f) {
        this.A = f;
    }

    public final void setTitleFontWeight(String str) {
        this.B = m83.Q(str);
    }

    public final void setTranslucent(boolean z) {
        this.q = z;
    }
}
