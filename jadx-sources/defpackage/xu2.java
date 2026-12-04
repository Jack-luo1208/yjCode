package defpackage;

import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xu2 extends ad2 implements UIManagerListener {
    public static final /* synthetic */ v91[] n0;
    public final v23 D;
    public av2 E;
    public int F;
    public final wu2 G;
    public final wu2 H;
    public final wu2 I;
    public final wu2 J;
    public final wu2 K;
    public final wu2 L;
    public final wu2 M;
    public final wu2 N;
    public final wu2 O;
    public final wu2 P;
    public final wu2 Q;
    public final wu2 R;
    public final wu2 S;
    public final wu2 T;
    public final wu2 U;
    public final wu2 V;
    public String W;
    public String a0;
    public final k02 b0;
    public Map c0;
    public Map d0;
    public Map e0;
    public final wu2 f0;
    public final wu2 g0;
    public final wu2 h0;
    public final wu2 i0;
    public final sq2 j0;
    public yu2 k0;
    public final bs2 l0;
    public boolean m0;

    static {
        cp1 cp1Var = new cp1(xu2.class, "type", "getType()Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", 0);
        bh2 bh2Var = ah2.a;
        n0 = new v91[]{bh2Var.d(cp1Var), jv1.c(xu2.class, "title", "getTitle()Ljava/lang/String;", 0, bh2Var), jv1.c(xu2.class, "hidden", "getHidden()Z", 0, bh2Var), jv1.c(xu2.class, "transparent", "getTransparent()Z", 0, bh2Var), jv1.c(xu2.class, "backButtonHidden", "getBackButtonHidden()Z", 0, bh2Var), jv1.c(xu2.class, "backButtonTintColorNormal", "getBackButtonTintColorNormal()Ljava/lang/Integer;", 0, bh2Var), jv1.c(xu2.class, "backButtonTintColorPressed", "getBackButtonTintColorPressed()Ljava/lang/Integer;", 0, bh2Var), jv1.c(xu2.class, "backButtonTintColorFocused", "getBackButtonTintColorFocused()Ljava/lang/Integer;", 0, bh2Var), jv1.c(xu2.class, "backButtonIcon", "getBackButtonIcon()Landroid/graphics/drawable/Drawable;", 0, bh2Var), jv1.c(xu2.class, "scrollFlagScroll", "getScrollFlagScroll()Z", 0, bh2Var), jv1.c(xu2.class, "scrollFlagEnterAlways", "getScrollFlagEnterAlways()Z", 0, bh2Var), jv1.c(xu2.class, "scrollFlagEnterAlwaysCollapsed", "getScrollFlagEnterAlwaysCollapsed()Z", 0, bh2Var), jv1.c(xu2.class, "scrollFlagExitUntilCollapsed", "getScrollFlagExitUntilCollapsed()Z", 0, bh2Var), jv1.c(xu2.class, "scrollFlagSnap", "getScrollFlagSnap()Z", 0, bh2Var), jv1.c(xu2.class, "toolbarMenu", "getToolbarMenu()Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuConfig;", 0, bh2Var), jv1.c(xu2.class, "toolbarMenuGroupDividerEnabled", "getToolbarMenuGroupDividerEnabled()Z", 0, bh2Var), jv1.c(xu2.class, "backgroundSubview", "getBackgroundSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, bh2Var), jv1.c(xu2.class, "leadingSubview", "getLeadingSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, bh2Var), jv1.c(xu2.class, "centerSubview", "getCenterSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, bh2Var), jv1.c(xu2.class, "trailingSubview", "getTrailingSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, bh2Var)};
    }

    public xu2(v23 v23Var) {
        super(v23Var);
        this.D = v23Var;
        UIManager E = a21.E(v23Var);
        if (E == null) {
            w82.r("[RNScreens] UIManager must not be null");
            throw null;
        }
        E.addUIManagerEventListener(this);
        int i = bq1.t;
        this.F = 63;
        this.G = new wu2(this, 10);
        this.H = new wu2(this, 12);
        this.I = new wu2(this, 13);
        this.J = new wu2(this, 14);
        this.K = new wu2(this, 15);
        boolean z = false;
        this.L = new wu2(this, 16, z);
        this.M = new wu2(this, 17, z);
        this.N = new wu2(this, 18, z);
        this.O = new wu2(this, 19, z);
        this.P = new wu2(this, 0);
        this.Q = new wu2(this, 1);
        this.R = new wu2(this, 2);
        this.S = new wu2(this, 3);
        this.T = new wu2(this, 4);
        zc0 zc0Var = zc0.h;
        this.U = new wu2(new nv2(zc0Var, zc0Var), this);
        this.V = new wu2(this, 6);
        this.b0 = new k02();
        ad0 ad0Var = ad0.h;
        this.c0 = ad0Var;
        this.d0 = ad0Var;
        this.e0 = ad0Var;
        this.f0 = new wu2(this, 7, z);
        this.g0 = new wu2(this, 8, z);
        this.h0 = new wu2(this, 9, z);
        this.i0 = new wu2(this, 11, z);
        this.j0 = new sq2(true);
        this.l0 = new bs2(new vu2(this), new vu2(this));
    }

    private final List<fv2> getListOfSubviews() {
        return mc.n0(new fv2[]{getBackgroundSubview(), getLeadingSubview(), getCenterSubview(), getTrailingSubview()});
    }

    private void setBackgroundSubview(fv2 fv2Var) {
        this.f0.c(n0[16], fv2Var);
    }

    private void setCenterSubview(fv2 fv2Var) {
        this.h0.c(n0[18], fv2Var);
    }

    private void setLeadingSubview(fv2 fv2Var) {
        this.g0.c(n0[17], fv2Var);
    }

    private void setTrailingSubview(fv2 fv2Var) {
        this.i0.c(n0[19], fv2Var);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.m0 = false;
        s();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final String getBackButtonDrawableIconResourceName$react_native_screens_release() {
        return this.W;
    }

    public boolean getBackButtonHidden() {
        v91 v91Var = n0[4];
        wu2 wu2Var = this.K;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public Drawable getBackButtonIcon() {
        v91 v91Var = n0[8];
        wu2 wu2Var = this.O;
        wu2Var.getClass();
        v91Var.getClass();
        return (Drawable) wu2Var.a;
    }

    public final String getBackButtonImageIconUri$react_native_screens_release() {
        return this.a0;
    }

    public Integer getBackButtonTintColorFocused() {
        v91 v91Var = n0[7];
        wu2 wu2Var = this.N;
        wu2Var.getClass();
        v91Var.getClass();
        return (Integer) wu2Var.a;
    }

    public Integer getBackButtonTintColorNormal() {
        v91 v91Var = n0[5];
        wu2 wu2Var = this.L;
        wu2Var.getClass();
        v91Var.getClass();
        return (Integer) wu2Var.a;
    }

    public Integer getBackButtonTintColorPressed() {
        v91 v91Var = n0[6];
        wu2 wu2Var = this.M;
        wu2Var.getClass();
        v91Var.getClass();
        return (Integer) wu2Var.a;
    }

    public fv2 getBackgroundSubview() {
        v91 v91Var = n0[16];
        wu2 wu2Var = this.f0;
        wu2Var.getClass();
        v91Var.getClass();
        return (fv2) wu2Var.a;
    }

    /* renamed from: getBackgroundSubview, reason: collision with other method in class */
    public /* bridge */ hv2 m260getBackgroundSubview() {
        return getBackgroundSubview();
    }

    public fv2 getCenterSubview() {
        v91 v91Var = n0[18];
        wu2 wu2Var = this.h0;
        wu2Var.getClass();
        v91Var.getClass();
        return (fv2) wu2Var.a;
    }

    /* renamed from: getCenterSubview, reason: collision with other method in class */
    public /* bridge */ hv2 m261getCenterSubview() {
        return getCenterSubview();
    }

    public final int getConfigSubviewsCount$react_native_screens_release() {
        return getListOfSubviews().size();
    }

    public final yu2 getEventEmitter$react_native_screens_release() {
        yu2 yu2Var = this.k0;
        if (yu2Var != null) {
            return yu2Var;
        }
        a21.Z("eventEmitter");
        throw null;
    }

    public boolean getHidden() {
        v91 v91Var = n0[2];
        wu2 wu2Var = this.I;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    /* renamed from: getInvalidationFlags-2a6ZA60, reason: not valid java name */
    public int m258getInvalidationFlags2a6ZA60() {
        return this.F;
    }

    public fv2 getLeadingSubview() {
        v91 v91Var = n0[17];
        wu2 wu2Var = this.g0;
        wu2Var.getClass();
        v91Var.getClass();
        return (fv2) wu2Var.a;
    }

    /* renamed from: getLeadingSubview, reason: collision with other method in class */
    public /* bridge */ hv2 m262getLeadingSubview() {
        return getLeadingSubview();
    }

    public final v23 getReactContext() {
        return this.D;
    }

    public boolean getScrollFlagEnterAlways() {
        v91 v91Var = n0[10];
        wu2 wu2Var = this.Q;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public boolean getScrollFlagEnterAlwaysCollapsed() {
        v91 v91Var = n0[11];
        wu2 wu2Var = this.R;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public boolean getScrollFlagExitUntilCollapsed() {
        v91 v91Var = n0[12];
        wu2 wu2Var = this.S;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public boolean getScrollFlagScroll() {
        v91 v91Var = n0[9];
        wu2 wu2Var = this.P;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public boolean getScrollFlagSnap() {
        v91 v91Var = n0[13];
        wu2 wu2Var = this.T;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public final mx2 getStateWrapper$react_native_screens_release() {
        return (mx2) this.j0.g;
    }

    public String getTitle() {
        v91 v91Var = n0[1];
        wu2 wu2Var = this.H;
        wu2Var.getClass();
        v91Var.getClass();
        return (String) wu2Var.a;
    }

    public nv2 getToolbarMenu() {
        v91 v91Var = n0[14];
        wu2 wu2Var = this.U;
        wu2Var.getClass();
        v91Var.getClass();
        return (nv2) wu2Var.a;
    }

    public boolean getToolbarMenuGroupDividerEnabled() {
        v91 v91Var = n0[15];
        wu2 wu2Var = this.V;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public final Map<String, yv2> getToolbarMenuItemIconSourceMap$react_native_screens_release() {
        return this.c0;
    }

    public fv2 getTrailingSubview() {
        v91 v91Var = n0[19];
        wu2 wu2Var = this.i0;
        wu2Var.getClass();
        v91Var.getClass();
        return (fv2) wu2Var.a;
    }

    /* renamed from: getTrailingSubview, reason: collision with other method in class */
    public /* bridge */ hv2 m263getTrailingSubview() {
        return getTrailingSubview();
    }

    public boolean getTransparent() {
        v91 v91Var = n0[3];
        wu2 wu2Var = this.J;
        wu2Var.getClass();
        v91Var.getClass();
        return ((Boolean) wu2Var.a).booleanValue();
    }

    public cw2 getType() {
        v91 v91Var = n0[0];
        wu2 wu2Var = this.G;
        wu2Var.getClass();
        v91Var.getClass();
        return (cw2) wu2Var.a;
    }

    public final void q(fv2 fv2Var) {
        fv2Var.getClass();
        int ordinal = fv2Var.getType().ordinal();
        if (ordinal == 0) {
            setBackgroundSubview(fv2Var);
        } else if (ordinal == 1) {
            setLeadingSubview(fv2Var);
        } else if (ordinal == 2) {
            setCenterSubview(fv2Var);
        } else {
            if (ordinal != 3) {
                ka1.a();
                return;
            }
            setTrailingSubview(fv2Var);
        }
        fv2Var.setOnStackHeaderSubviewChangeListener$react_native_screens_release(new WeakReference<>(this));
    }

    public final void r(int i) {
        m259setInvalidationFlagsgLpVZxs((~i) & m258getInvalidationFlags2a6ZA60());
    }

    public final void s() {
        av2 av2Var;
        if (this.E == null || m258getInvalidationFlags2a6ZA60() == 0 || (av2Var = this.E) == null) {
            return;
        }
        ((ev2) ((uz1) av2Var).i).C(this);
    }

    public final void setBackButtonDrawableIconResourceName$react_native_screens_release(String str) {
        this.W = str;
    }

    public void setBackButtonHidden$react_native_screens_release(boolean z) {
        this.K.c(n0[4], Boolean.valueOf(z));
    }

    public void setBackButtonIcon$react_native_screens_release(Drawable drawable) {
        this.O.c(n0[8], drawable);
    }

    public final void setBackButtonImageIconUri$react_native_screens_release(String str) {
        this.a0 = str;
    }

    public void setBackButtonTintColorFocused$react_native_screens_release(Integer num) {
        this.N.c(n0[7], num);
    }

    public void setBackButtonTintColorNormal$react_native_screens_release(Integer num) {
        this.L.c(n0[5], num);
    }

    public void setBackButtonTintColorPressed$react_native_screens_release(Integer num) {
        this.M.c(n0[6], num);
    }

    public void setConfigurationObserver(av2 av2Var) {
        this.E = av2Var;
    }

    public final void setEventEmitter$react_native_screens_release(yu2 yu2Var) {
        yu2Var.getClass();
        this.k0 = yu2Var;
    }

    public void setHidden$react_native_screens_release(boolean z) {
        this.I.c(n0[2], Boolean.valueOf(z));
    }

    /* renamed from: setInvalidationFlags-gLpVZxs, reason: not valid java name */
    public void m259setInvalidationFlagsgLpVZxs(int i) {
        this.F = i;
    }

    public void setScrollFlagEnterAlways$react_native_screens_release(boolean z) {
        this.Q.c(n0[10], Boolean.valueOf(z));
    }

    public void setScrollFlagEnterAlwaysCollapsed$react_native_screens_release(boolean z) {
        this.R.c(n0[11], Boolean.valueOf(z));
    }

    public void setScrollFlagExitUntilCollapsed$react_native_screens_release(boolean z) {
        this.S.c(n0[12], Boolean.valueOf(z));
    }

    public void setScrollFlagScroll$react_native_screens_release(boolean z) {
        this.P.c(n0[9], Boolean.valueOf(z));
    }

    public void setScrollFlagSnap$react_native_screens_release(boolean z) {
        this.T.c(n0[13], Boolean.valueOf(z));
    }

    public final void setStateWrapper$react_native_screens_release(mx2 mx2Var) {
        this.j0.g = mx2Var;
    }

    public void setTitle$react_native_screens_release(String str) {
        str.getClass();
        this.H.c(n0[1], str);
    }

    public void setToolbarMenu$react_native_screens_release(nv2 nv2Var) {
        nv2Var.getClass();
        this.U.c(n0[14], nv2Var);
    }

    public void setToolbarMenuGroupDividerEnabled$react_native_screens_release(boolean z) {
        this.V.c(n0[15], Boolean.valueOf(z));
    }

    public final void setToolbarMenuItemIconSourceMap$react_native_screens_release(Map<String, yv2> map) {
        map.getClass();
        this.c0 = map;
    }

    public void setTransparent$react_native_screens_release(boolean z) {
        this.J.c(n0[3], Boolean.valueOf(z));
    }

    public void setType$react_native_screens_release(cw2 cw2Var) {
        cw2Var.getClass();
        this.G.c(n0[0], cw2Var);
    }

    public final fv2 t(int i) {
        return (fv2) us.l0(i, getListOfSubviews());
    }

    public final void u(int i) {
        m259setInvalidationFlagsgLpVZxs(i | m258getInvalidationFlags2a6ZA60());
    }

    public final void v(fv2 fv2Var) {
        fv2Var.getClass();
        fv2Var.setOnStackHeaderSubviewChangeListener$react_native_screens_release(null);
        int ordinal = fv2Var.getType().ordinal();
        if (ordinal == 0) {
            setBackgroundSubview(null);
            return;
        }
        if (ordinal == 1) {
            setLeadingSubview(null);
            return;
        }
        if (ordinal == 2) {
            setCenterSubview(null);
        } else if (ordinal == 3) {
            setTrailingSubview(null);
        } else {
            ka1.a();
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.m0 = true;
    }
}
