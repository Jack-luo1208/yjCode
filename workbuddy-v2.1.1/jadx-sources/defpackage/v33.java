package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v33 implements ym1 {
    public hm1 h;
    public lm1 i;
    public final /* synthetic */ Toolbar j;

    public v33(Toolbar toolbar) {
        this.j = toolbar;
    }

    @Override // defpackage.ym1
    public final void b(hm1 hm1Var, boolean z) {
    }

    @Override // defpackage.ym1
    public final boolean d(lm1 lm1Var) {
        Toolbar toolbar = this.j;
        KeyEvent.Callback callback = toolbar.p;
        if (callback instanceof ns) {
            ((ns) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.p);
        toolbar.removeView(toolbar.o);
        toolbar.p = null;
        ArrayList arrayList = toolbar.L;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.i = null;
        toolbar.requestLayout();
        lm1Var.C = false;
        lm1Var.n.p(false);
        toolbar.v();
        return true;
    }

    @Override // defpackage.ym1
    public final void e(Parcelable parcelable) {
    }

    @Override // defpackage.ym1
    public final boolean g(lm1 lm1Var) {
        Toolbar toolbar = this.j;
        toolbar.c();
        ViewParent parent = toolbar.o.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.o);
            }
            toolbar.addView(toolbar.o);
        }
        View actionView = lm1Var.getActionView();
        toolbar.p = actionView;
        this.i = lm1Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.p);
            }
            w33 h = Toolbar.h();
            h.a = (toolbar.u & WorkletsWebSocket.RSV_BITS) | 8388611;
            h.b = 2;
            toolbar.p.setLayoutParams(h);
            toolbar.addView(toolbar.p);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((w33) childAt.getLayoutParams()).b != 2 && childAt != toolbar.h) {
                toolbar.removeViewAt(childCount);
                toolbar.L.add(childAt);
            }
        }
        toolbar.requestLayout();
        lm1Var.C = true;
        lm1Var.n.p(false);
        KeyEvent.Callback callback = toolbar.p;
        if (callback instanceof ns) {
            ((ns) callback).onActionViewExpanded();
        }
        toolbar.v();
        return true;
    }

    @Override // defpackage.ym1
    public final int getId() {
        return 0;
    }

    @Override // defpackage.ym1
    public final void i(Context context, hm1 hm1Var) {
        lm1 lm1Var;
        hm1 hm1Var2 = this.h;
        if (hm1Var2 != null && (lm1Var = this.i) != null) {
            hm1Var2.d(lm1Var);
        }
        this.h = hm1Var;
    }

    @Override // defpackage.ym1
    public final void j(boolean z) {
        if (this.i != null) {
            hm1 hm1Var = this.h;
            if (hm1Var != null) {
                int size = hm1Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.h.getItem(i) == this.i) {
                        return;
                    }
                }
            }
            d(this.i);
        }
    }

    @Override // defpackage.ym1
    public final boolean k(jy2 jy2Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final boolean l() {
        return false;
    }

    @Override // defpackage.ym1
    public final Parcelable m() {
        return null;
    }
}
