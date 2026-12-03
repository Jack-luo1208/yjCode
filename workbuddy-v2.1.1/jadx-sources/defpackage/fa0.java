package defpackage;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fa0 extends n20 {
    public final int k;
    public xc3 l;
    public final a5 m = new a5(10, this);
    public final /* synthetic */ ga0 n;

    public fa0(ga0 ga0Var, int i) {
        this.n = ga0Var;
        this.k = i;
    }

    @Override // defpackage.n20
    public final int I(View view) {
        if (ga0.k(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // defpackage.n20
    public final void S(int i, int i2) {
        int i3 = i & 1;
        ga0 ga0Var = this.n;
        View d = i3 == 1 ? ga0Var.d(3) : ga0Var.d(5);
        if (d == null || ga0Var.f(d) != 0) {
            return;
        }
        this.l.b(d, i2);
    }

    @Override // defpackage.n20
    public final void T() {
        this.n.postDelayed(this.m, 160L);
    }

    @Override // defpackage.n20
    public final void W(View view, int i) {
        ((da0) view.getLayoutParams()).c = false;
        int i2 = this.k == 3 ? 5 : 3;
        ga0 ga0Var = this.n;
        View d = ga0Var.d(i2);
        if (d != null) {
            ga0Var.b(d);
        }
    }

    @Override // defpackage.n20
    public final void X(int i) {
        int i2;
        View rootView;
        View view = this.l.t;
        ga0 ga0Var = this.n;
        int i3 = ga0Var.m.a;
        int i4 = ga0Var.n.a;
        if (i3 == 1 || i4 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (i3 != 2 && i4 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((da0) view.getLayoutParams()).b;
            if (f == 0.0f) {
                da0 da0Var = (da0) view.getLayoutParams();
                if ((da0Var.d & 1) == 1) {
                    da0Var.d = 0;
                    ArrayList arrayList = ga0Var.z;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            l72 l72Var = (l72) ((ca0) ga0Var.z.get(size));
                            l72Var.getClass();
                            EventDispatcher eventDispatcher = l72Var.b;
                            ga0 ga0Var2 = l72Var.a;
                            eventDispatcher.a(new z90(a21.D(ga0Var2), ga0Var2.getId(), 0));
                        }
                    }
                    ga0Var.p(view, false);
                    ga0Var.o(view);
                    if (ga0Var.hasWindowFocus() && (rootView = ga0Var.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                da0 da0Var2 = (da0) view.getLayoutParams();
                if ((da0Var2.d & 1) == 0) {
                    da0Var2.d = 1;
                    ArrayList arrayList2 = ga0Var.z;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            l72 l72Var2 = (l72) ((ca0) ga0Var.z.get(size2));
                            l72Var2.getClass();
                            EventDispatcher eventDispatcher2 = l72Var2.b;
                            ga0 ga0Var3 = l72Var2.a;
                            eventDispatcher2.a(new z90(a21.D(ga0Var3), ga0Var3.getId(), 1));
                        }
                    }
                    ga0Var.p(view, true);
                    ga0Var.o(view);
                    if (ga0Var.hasWindowFocus()) {
                        ga0Var.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i2 != ga0Var.q) {
            ga0Var.q = i2;
            ArrayList arrayList3 = ga0Var.z;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    l72 l72Var3 = (l72) ((ca0) ga0Var.z.get(size3));
                    EventDispatcher eventDispatcher3 = l72Var3.b;
                    ga0 ga0Var4 = l72Var3.a;
                    eventDispatcher3.a(new ia0(a21.D(ga0Var4), ga0Var4.getId(), i2, 0));
                }
            }
        }
    }

    @Override // defpackage.n20
    public final void Y(View view, int i, int i2) {
        int width = view.getWidth();
        ga0 ga0Var = this.n;
        float width2 = (ga0Var.a(view, 3) ? i + width : ga0Var.getWidth() - i) / width;
        ga0Var.n(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        ga0Var.invalidate();
    }

    @Override // defpackage.n20
    public final void Z(View view, float f, float f2) {
        int i;
        float f3 = ((da0) view.getLayoutParams()).b;
        int width = view.getWidth();
        ga0 ga0Var = this.n;
        if (ga0Var.a(view, 3)) {
            i = (f > 0.0f || (f == 0.0f && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = ga0Var.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.l.q(i, view.getTop());
        ga0Var.invalidate();
    }

    @Override // defpackage.n20
    public final int h(View view, int i) {
        ga0 ga0Var = this.n;
        if (ga0Var.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = ga0Var.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    @Override // defpackage.n20
    public final int i(View view, int i) {
        return view.getTop();
    }

    @Override // defpackage.n20
    public final boolean m0(View view, int i) {
        if (!ga0.k(view)) {
            return false;
        }
        int i2 = this.k;
        ga0 ga0Var = this.n;
        return ga0Var.a(view, i2) && ga0Var.f(view) == 0;
    }
}
