package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerModule;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class al2 extends ad2 implements ViewTreeObserver.OnPreDrawListener {
    public il2 D;
    public kb0 E;
    public dl2 F;
    public qx G;
    public kb0 H;
    public ke2 I;
    public ArrayList J;
    public View K;
    public mx2 L;
    public final m9 M;

    public al2(v23 v23Var) {
        super(v23Var);
        this.D = il2.h;
        this.G = qx.h;
        this.M = new m9(25, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        m9 m9Var = this.M;
        m9Var.i = windowInsets;
        m9Var.j = getRootWindowInsets();
        WindowInsets dispatchApplyWindowInsets = super.dispatchApplyWindowInsets(windowInsets);
        dispatchApplyWindowInsets.getClass();
        return dispatchApplyWindowInsets;
    }

    public final mx2 getStateWrapper() {
        return this.L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        super.onAttachedToWindow();
        ViewParent viewParent = getParent();
        while (true) {
            if (viewParent == 0) {
                view = this;
                break;
            } else {
                if (viewParent instanceof wk2) {
                    view = (View) viewParent;
                    break;
                }
                viewParent = viewParent.getParent();
            }
        }
        this.K = view;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        if (this.K == this) {
            requestApplyInsets();
        }
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.K;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.K = null;
        this.H = null;
        m9 m9Var = this.M;
        m9Var.i = null;
        m9Var.j = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        return !q();
    }

    public final boolean q() {
        WindowInsets windowInsets;
        View view = this.K;
        if (view == null) {
            return false;
        }
        if (view instanceof wk2) {
            windowInsets = ((wk2) view).getDispatchedWindowInsets$react_native_safe_area_context_release();
        } else {
            m9 m9Var = this.M;
            WindowInsets windowInsets2 = (WindowInsets) m9Var.i;
            windowInsets = (windowInsets2 != null && a21.h(getRootWindowInsets(), (WindowInsets) m9Var.j)) ? windowInsets2 : null;
        }
        kb0 z = jo0.z(view, windowInsets);
        if (z == null) {
            return false;
        }
        if (this.G != qx.h) {
            View rootView = view.getRootView();
            rootView.getClass();
            ke2 w = jo0.w((ViewGroup) rootView, view);
            if (w == null) {
                return false;
            }
            ArrayList c = vk2.c(view);
            if (a21.h(this.H, z) && a21.h(this.I, w) && a21.h(this.J, c)) {
                return false;
            }
            this.H = z;
            this.I = w;
            this.J = c;
            z = vk2.a(view, z, c, this.G);
        }
        if (a21.h(this.E, z)) {
            return false;
        }
        this.E = z;
        r();
        return true;
    }

    public final void r() {
        kb0 kb0Var = this.E;
        if (kb0Var != null) {
            dl2 dl2Var = this.F;
            if (dl2Var == null) {
                cl2 cl2Var = cl2.i;
                dl2Var = new dl2(cl2Var, cl2Var, cl2Var, cl2Var);
            }
            mx2 stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap createMap = Arguments.createMap();
                createMap.putMap("insets", tx2.y(kb0Var));
                stateWrapper.updateState(createMap);
            } else {
                fl2 fl2Var = new fl2(kb0Var, this.D, dl2Var);
                UIManagerModule uIManagerModule = (UIManagerModule) a21.B(this).getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    uIManagerModule.setViewLocalData(getId(), fl2Var);
                }
            }
        }
    }

    public final void setCornerAdaptation(qx qxVar) {
        qxVar.getClass();
        this.G = qxVar;
        this.H = null;
        q();
    }

    public final void setEdges(dl2 dl2Var) {
        dl2Var.getClass();
        this.F = dl2Var;
        r();
    }

    public final void setMode(il2 il2Var) {
        il2Var.getClass();
        this.D = il2Var;
        r();
    }

    public final void setStateWrapper(mx2 mx2Var) {
        this.L = mx2Var;
    }
}
