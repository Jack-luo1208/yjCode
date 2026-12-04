package defpackage;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pf0 extends j1 {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final ls1 o;
    public static final ms1 p;
    public final AccessibilityManager h;
    public final View i;
    public of0 j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    static {
        int i = 18;
        o = new ls1(i);
        p = new ms1(i);
    }

    public pf0(View view) {
        if (view == null) {
            ya.i("View may not be null");
            throw null;
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = tc3.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // defpackage.j1
    public tw2 b(View view) {
        if (this.j == null) {
            this.j = new of0(this);
        }
        return this.j;
    }

    @Override // defpackage.j1
    public void d(View view, b2 b2Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, b2Var.a);
        t(b2Var);
    }

    public final boolean j(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        v(i, false);
        x(i, 8);
        return true;
    }

    public final b2 k(int i) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        b2 b2Var = new b2(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        b2Var.k("android.view.View");
        Rect rect = n;
        b2Var.j(rect);
        obtain.setBoundsInScreen(rect);
        View view = this.i;
        obtain.setParent(view);
        u(i, b2Var);
        if (b2Var.h() == null && obtain.getContentDescription() == null) {
            ka1.d("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        Rect rect2 = this.e;
        b2Var.g(rect2);
        if (rect2.equals(rect)) {
            ka1.d("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            ka1.d("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((actions & 128) != 0) {
            ka1.d("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        obtain.setPackageName(view.getContext().getPackageName());
        b2Var.b = i;
        obtain.setSource(view, i);
        if (this.k == i) {
            obtain.setAccessibilityFocused(true);
            b2Var.a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            b2Var.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            b2Var.a(2);
        } else if (obtain.isFocusable()) {
            b2Var.a(1);
        }
        obtain.setFocused(z);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            b2Var.g(rect3);
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                obtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view2 = (View) parent;
                            if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                break;
                            }
                            parent = view2.getParent();
                        } else if (parent != null) {
                            b2Var.a.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return b2Var;
    }

    public final boolean l(MotionEvent motionEvent) {
        int i;
        AccessibilityManager accessibilityManager = this.h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int n2 = n(motionEvent.getX(), motionEvent.getY());
            int i2 = this.m;
            if (i2 != n2) {
                this.m = n2;
                x(n2, 128);
                x(i2, 256);
            }
            if (n2 == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i = this.m) == Integer.MIN_VALUE) {
                return false;
            }
            if (i != Integer.MIN_VALUE) {
                this.m = Integer.MIN_VALUE;
                x(Integer.MIN_VALUE, 128);
                x(i, 256);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean m(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i2 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i2 = 33;
                                } else if (keyCode == 21) {
                                    i2 = 17;
                                } else if (keyCode != 22) {
                                    i2 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i < repeatCount && p(i2, null)) {
                                    i++;
                                    z = true;
                                }
                                return z;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i3 = this.l;
                    if (i3 != Integer.MIN_VALUE) {
                        s(i3, 16);
                    }
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return p(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return p(1, null);
                }
            }
        }
        return false;
    }

    public abstract int n(float f, float f2);

    public abstract void o(ArrayList arrayList);

    public final boolean p(int i, Rect rect) {
        int i2;
        Object obj;
        b2 b2Var;
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        bu2 bu2Var = new bu2(0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bu2Var.d(((Integer) arrayList.get(i3)).intValue(), k(((Integer) arrayList.get(i3)).intValue()));
        }
        int i4 = this.l;
        int i5 = Integer.MIN_VALUE;
        b2 b2Var2 = i4 == Integer.MIN_VALUE ? null : (b2) bu2Var.c(i4);
        ls1 ls1Var = o;
        ms1 ms1Var = p;
        View view = this.i;
        int i6 = -1;
        if (i == 1 || i == 2) {
            WeakHashMap weakHashMap = tc3.a;
            boolean z = view.getLayoutDirection() == 1;
            ms1Var.getClass();
            int e = bu2Var.e();
            ArrayList arrayList2 = new ArrayList(e);
            for (int i7 = 0; i7 < e; i7++) {
                arrayList2.add((b2) bu2Var.f(i7));
            }
            Collections.sort(arrayList2, new km0(z, ls1Var));
            if (i == 1) {
                i2 = 0;
                int size = arrayList2.size();
                if (b2Var2 != null) {
                    size = arrayList2.indexOf(b2Var2);
                }
                int i8 = size - 1;
                obj = i8 >= 0 ? arrayList2.get(i8) : null;
            } else {
                if (i != 2) {
                    ya.i("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                    return false;
                }
                int size2 = arrayList2.size();
                int lastIndexOf = (b2Var2 == null ? -1 : arrayList2.lastIndexOf(b2Var2)) + 1;
                i2 = 0;
                obj = lastIndexOf < size2 ? arrayList2.get(lastIndexOf) : null;
            }
            b2Var = (b2) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                ya.i("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            Rect rect2 = new Rect();
            int i9 = this.l;
            if (i9 != Integer.MIN_VALUE) {
                q(i9).g(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i == 33) {
                    rect2.set(0, height, width, height);
                } else if (i == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        ya.i("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i != 130) {
                    ya.i("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    return false;
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            ms1Var.getClass();
            int e2 = bu2Var.e();
            Rect rect4 = new Rect();
            b2Var = null;
            for (int i10 = 0; i10 < e2; i10++) {
                b2 b2Var3 = (b2) bu2Var.f(i10);
                if (b2Var3 != b2Var2) {
                    ls1Var.getClass();
                    b2Var3.g(rect4);
                    if (f00.Q(i, rect2, rect4)) {
                        if (f00.Q(i, rect2, rect3) && !f00.h(i, rect2, rect4, rect3)) {
                            if (!f00.h(i, rect2, rect3, rect4)) {
                                int T = f00.T(i, rect2, rect4);
                                int V = f00.V(i, rect2, rect4);
                                int i11 = (V * V) + (T * 13 * T);
                                int T2 = f00.T(i, rect2, rect3);
                                int V2 = f00.V(i, rect2, rect3);
                                if (i11 >= (V2 * V2) + (T2 * 13 * T2)) {
                                }
                            }
                        }
                        rect3.set(rect4);
                        b2Var = b2Var3;
                    }
                }
            }
            i2 = 0;
        }
        b2 b2Var4 = b2Var;
        if (b2Var4 != null) {
            if (bu2Var.h) {
                zk2.a(bu2Var);
            }
            int i12 = bu2Var.k;
            int i13 = i2;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                if (bu2Var.j[i13] == b2Var4) {
                    i6 = i13;
                    break;
                }
                i13++;
            }
            if (bu2Var.h) {
                zk2.a(bu2Var);
            }
            i5 = bu2Var.i[i6];
        }
        return w(i5);
    }

    public final b2 q(int i) {
        if (i != -1) {
            return k(i);
        }
        View view = this.i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
        b2 b2Var = new b2(obtain);
        WeakHashMap weakHashMap = tc3.a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            ka1.d("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b2Var.a.addChild(view, ((Integer) arrayList.get(i2)).intValue());
        }
        return b2Var;
    }

    public final void r(boolean z, int i, Rect rect) {
        int i2 = this.l;
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (z) {
            p(i, rect);
        }
    }

    public abstract boolean s(int i, int i2);

    public void t(b2 b2Var) {
    }

    public abstract void u(int i, b2 b2Var);

    public void v(int i, boolean z) {
    }

    public final boolean w(int i) {
        int i2;
        View view = this.i;
        if ((!view.isFocused() && !view.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        v(i, true);
        x(i, 8);
        return true;
    }

    public final void x(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            obtain = AccessibilityEvent.obtain(i2);
            b2 q = q(i);
            obtain.getText().add(q.h());
            AccessibilityNodeInfo accessibilityNodeInfo = q.a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                ka1.d("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                return;
            } else {
                obtain.setClassName(accessibilityNodeInfo.getClassName());
                obtain.setSource(view, i);
                obtain.setPackageName(view.getContext().getPackageName());
            }
        } else {
            obtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
