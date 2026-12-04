package defpackage;

import android.view.ViewGroup;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hw2 extends ViewGroup implements aq0, jo2, zv {
    public static final /* synthetic */ v91[] t;
    public final v23 h;
    public final m9 i;
    public final gw2 j;
    public boolean k;
    public WeakReference l;
    public final gw2 m;
    public String n;
    public final sq2 o;
    public xu2 p;
    public WeakReference q;
    public lw2 r;
    public ez1 s;

    static {
        cp1 cp1Var = new cp1(hw2.class, "isPreventNativeDismissEnabled", "isPreventNativeDismissEnabled$react_native_screens_release()Z", 0);
        bh2 bh2Var = ah2.a;
        t = new v91[]{bh2Var.d(cp1Var), jv1.c(hw2.class, "activityMode", "getActivityMode()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", 0, bh2Var)};
    }

    public hw2(v23 v23Var) {
        super(v23Var);
        this.h = v23Var;
        this.i = new m9(22);
        this.j = new gw2(this, 0);
        this.l = new WeakReference(null);
        this.m = new gw2(this, 1);
        this.o = new sq2(true);
    }

    @Override // defpackage.jo2
    public final void a(ho2 ho2Var, ViewGroup viewGroup) {
        m9 m9Var = this.i;
        m9Var.getClass();
        m9Var.j = new WeakReference(viewGroup);
    }

    @Override // defpackage.zv
    public final void b(yv yvVar) {
        this.i.L(yvVar);
    }

    @Override // defpackage.zv
    public final void c(yv yvVar) {
        m9 m9Var = this.i;
        m9Var.getClass();
        m9Var.i = new WeakReference(yvVar);
    }

    public final fw2 getActivityMode() {
        v91 v91Var = t[1];
        gw2 gw2Var = this.m;
        gw2Var.getClass();
        v91Var.getClass();
        return (fw2) gw2Var.a;
    }

    @Override // defpackage.aq0
    public dp0 getAssociatedFragment() {
        dp0 dp0Var;
        try {
            dp0Var = up0.B(this);
        } catch (IllegalStateException unused) {
            dp0Var = null;
        }
        if (dp0Var == null) {
            return null;
        }
        if (dp0Var instanceof StackScreenFragment) {
            return dp0Var;
        }
        w82.d("[RNScreens] Unexpected fragment type: ".concat(dp0Var.getClass().getSimpleName()));
        return null;
    }

    public final lw2 getEventEmitter$react_native_screens_release() {
        lw2 lw2Var = this.r;
        if (lw2Var != null) {
            return lw2Var;
        }
        a21.Z("eventEmitter");
        throw null;
    }

    public final xu2 getHeaderConfig$react_native_screens_release() {
        return this.p;
    }

    public final ez1 getPreventNativeDismissChangeObserver$react_native_screens_release() {
        return this.s;
    }

    public final String getScreenKey() {
        return this.n;
    }

    public final WeakReference<dw2> getStackHost$react_native_screens_release() {
        return this.l;
    }

    public final mx2 getStateWrapper$react_native_screens_release() {
        return (mx2) this.o.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sq2.e(this.o, getResources().getDisplayMetrics().density, Integer.valueOf(i3 - i), Integer.valueOf(i4 - i2), null, null, 24);
    }

    public final void setActivityMode(fw2 fw2Var) {
        fw2Var.getClass();
        this.m.c(t[1], fw2Var);
    }

    public final void setEventEmitter$react_native_screens_release(lw2 lw2Var) {
        lw2Var.getClass();
        this.r = lw2Var;
    }

    public final void setNativelyDismissed$react_native_screens_release(boolean z) {
        if (z) {
            this.k = true;
        } else {
            ya.i("[RNScreens] Natively dismissed StackScreen must remain dismissed.");
        }
    }

    public final void setPreventNativeDismissChangeObserver$react_native_screens_release(ez1 ez1Var) {
        this.s = ez1Var;
    }

    public final void setPreventNativeDismissEnabled$react_native_screens_release(boolean z) {
        this.j.c(t[0], Boolean.valueOf(z));
    }

    public final void setScreenKey(String str) {
        if (this.n == null) {
            this.n = str;
        } else {
            ya.i("[RNScreens] StackScreen can't change its screenKey.");
        }
    }

    public final void setStackHost$react_native_screens_release(WeakReference<dw2> weakReference) {
        weakReference.getClass();
        this.l = weakReference;
    }

    public final void setStateWrapper$react_native_screens_release(mx2 mx2Var) {
        this.o.g = mx2Var;
    }
}
