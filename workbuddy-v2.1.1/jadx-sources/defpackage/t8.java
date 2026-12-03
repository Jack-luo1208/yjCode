package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t8 implements Window.Callback {
    public final Window.Callback h;
    public z33 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final /* synthetic */ z8 m;

    public t8(z8 z8Var, Window.Callback callback) {
        this.m = z8Var;
        if (callback != null) {
            this.h = callback;
        } else {
            ya.i("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.j = true;
            callback.onContentChanged();
        } finally {
            this.j = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.h.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.h.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        ng3.a(this.h, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.h.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        Window.Callback callback = this.h;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.m.u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.h.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            z8 z8Var = this.m;
            z8Var.B();
            pa3 pa3Var = z8Var.u;
            if (pa3Var == null || !pa3Var.c0(keyCode, keyEvent)) {
                y8 y8Var = z8Var.T;
                if (y8Var == null || !z8Var.G(y8Var, keyEvent.getKeyCode(), keyEvent)) {
                    if (z8Var.T == null) {
                        y8 A = z8Var.A(0);
                        z8Var.H(A, keyEvent);
                        boolean G = z8Var.G(A, keyEvent.getKeyCode(), keyEvent);
                        A.k = false;
                        if (G) {
                        }
                    }
                    return false;
                }
                y8 y8Var2 = z8Var.T;
                if (y8Var2 != null) {
                    y8Var2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.h.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.h.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.h.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.h.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.h.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.j) {
            this.h.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof hm1)) {
            return this.h.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        z33 z33Var = this.i;
        if (z33Var != null) {
            View view = i == 0 ? new View(z33Var.h.f.a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.h.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.h.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.h.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            z8 z8Var = this.m;
            z8Var.B();
            pa3 pa3Var = z8Var.u;
            if (pa3Var != null) {
                pa3Var.t(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.l) {
            this.h.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        z8 z8Var = this.m;
        if (i == 108) {
            z8Var.B();
            pa3 pa3Var = z8Var.u;
            if (pa3Var != null) {
                pa3Var.t(false);
                return;
            }
            return;
        }
        if (i == 0) {
            y8 A = z8Var.A(i);
            if (A.m) {
                z8Var.s(A, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        og3.a(this.h, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        hm1 hm1Var = menu instanceof hm1 ? (hm1) menu : null;
        if (i == 0 && hm1Var == null) {
            return false;
        }
        if (hm1Var != null) {
            hm1Var.x = true;
        }
        z33 z33Var = this.i;
        if (z33Var != null && i == 0) {
            a43 a43Var = z33Var.h;
            if (!a43Var.i) {
                a43Var.f.l = true;
                a43Var.i = true;
            }
        }
        boolean onPreparePanel = this.h.onPreparePanel(i, view, menu);
        if (hm1Var != null) {
            hm1Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        hm1 hm1Var = this.m.A(0).h;
        if (hm1Var != null) {
            d(list, hm1Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.h.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return mg3.a(this.h, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.h.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.h.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        z8 z8Var = this.m;
        Context context = z8Var.r;
        if (!z8Var.F || i != 0) {
            return mg3.b(this.h, callback, i);
        }
        l lVar = new l(context, callback);
        ra3 ra3Var = z8Var.A;
        if (ra3Var != null) {
            ra3Var.b();
        }
        m9 m9Var = new m9(z8Var, 8, lVar);
        z8Var.B();
        pa3 pa3Var = z8Var.u;
        if (pa3Var != null) {
            z8Var.A = pa3Var.A0(m9Var);
        }
        if (z8Var.A == null) {
            he3 he3Var = z8Var.E;
            if (he3Var != null) {
                he3Var.b();
            }
            ra3 ra3Var2 = z8Var.A;
            if (ra3Var2 != null) {
                ra3Var2.b();
            }
            int i2 = 1;
            if (z8Var.B == null) {
                if (z8Var.P) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        nw nwVar = new nw(context, 0);
                        nwVar.getTheme().setTo(newTheme);
                        context = nwVar;
                    }
                    z8Var.B = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    z8Var.C = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    z8Var.C.setContentView(z8Var.B);
                    z8Var.C.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    z8Var.B.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    z8Var.C.setHeight(-2);
                    z8Var.D = new m8(z8Var, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) z8Var.H.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        z8Var.B();
                        pa3 pa3Var2 = z8Var.u;
                        Context L = pa3Var2 != null ? pa3Var2.L() : null;
                        if (L != null) {
                            context = L;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        z8Var.B = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (z8Var.B != null) {
                he3 he3Var2 = z8Var.E;
                if (he3Var2 != null) {
                    he3Var2.b();
                }
                z8Var.B.e();
                Context context2 = z8Var.B.getContext();
                ActionBarContextView actionBarContextView = z8Var.B;
                uw2 uw2Var = new uw2();
                uw2Var.k = context2;
                uw2Var.l = actionBarContextView;
                uw2Var.m = m9Var;
                hm1 hm1Var = new hm1(actionBarContextView.getContext());
                hm1Var.l = 1;
                uw2Var.p = hm1Var;
                hm1Var.e = uw2Var;
                if (((l) m9Var.i).C(uw2Var, hm1Var)) {
                    uw2Var.j();
                    z8Var.B.c(uw2Var);
                    z8Var.A = uw2Var;
                    boolean z = z8Var.G && (viewGroup = z8Var.H) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = z8Var.B;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        he3 b = tc3.b(z8Var.B);
                        b.a(1.0f);
                        z8Var.E = b;
                        b.d(new o8(i2, z8Var));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        z8Var.B.setVisibility(0);
                        if (z8Var.B.getParent() instanceof View) {
                            View view = (View) z8Var.B.getParent();
                            WeakHashMap weakHashMap = tc3.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (z8Var.C != null) {
                        z8Var.s.getDecorView().post(z8Var.D);
                    }
                } else {
                    z8Var.A = null;
                }
            }
            z8Var.J();
            z8Var.A = z8Var.A;
        }
        z8Var.J();
        ra3 ra3Var3 = z8Var.A;
        if (ra3Var3 != null) {
            return lVar.f(ra3Var3);
        }
        return null;
    }
}
