package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b3 implements ym1 {
    public w2 A;
    public w2 B;
    public u C;
    public x2 D;
    public int F;
    public final Context h;
    public Context i;
    public hm1 j;
    public final LayoutInflater k;
    public xm1 l;
    public an1 o;
    public int p;
    public y2 q;
    public Drawable r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public final int m = R.layout.abc_action_menu_layout;
    public final int n = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray z = new SparseBooleanArray();
    public final tw2 E = new tw2(3, this);

    public b3(Context context) {
        this.h = context;
        this.k = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [zm1] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(lm1 lm1Var, View view, ViewGroup viewGroup) {
        View actionView = lm1Var.getActionView();
        if (actionView == null || lm1Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof zm1 ? (zm1) view : (zm1) this.k.inflate(this.n, viewGroup, false);
            actionMenuItemView.c(lm1Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.o);
            if (this.D == null) {
                this.D = new x2(this);
            }
            actionMenuItemView2.setPopupCallback(this.D);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(lm1Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof d3)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.ym1
    public final void b(hm1 hm1Var, boolean z) {
        c();
        w2 w2Var = this.B;
        if (w2Var != null && w2Var.b()) {
            w2Var.i.dismiss();
        }
        xm1 xm1Var = this.l;
        if (xm1Var != null) {
            xm1Var.b(hm1Var, z);
        }
    }

    public final boolean c() {
        Object obj;
        u uVar = this.C;
        if (uVar != null && (obj = this.o) != null) {
            ((View) obj).removeCallbacks(uVar);
            this.C = null;
            return true;
        }
        w2 w2Var = this.A;
        if (w2Var == null) {
            return false;
        }
        if (w2Var.b()) {
            w2Var.i.dismiss();
        }
        return true;
    }

    @Override // defpackage.ym1
    public final boolean d(lm1 lm1Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final void e(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof a3) && (i = ((a3) parcelable).h) > 0 && (findItem = this.j.findItem(i)) != null) {
            k((jy2) findItem.getSubMenu());
        }
    }

    @Override // defpackage.ym1
    public final void f(xm1 xm1Var) {
        throw null;
    }

    @Override // defpackage.ym1
    public final boolean g(lm1 lm1Var) {
        return false;
    }

    @Override // defpackage.ym1
    public final int getId() {
        return this.p;
    }

    public final boolean h() {
        w2 w2Var = this.A;
        return w2Var != null && w2Var.b();
    }

    @Override // defpackage.ym1
    public final void i(Context context, hm1 hm1Var) {
        this.i = context;
        LayoutInflater.from(context);
        this.j = hm1Var;
        Resources resources = context.getResources();
        if (!this.u) {
            this.t = true;
        }
        int i = 2;
        this.v = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.x = i;
        int i4 = this.v;
        if (this.t) {
            if (this.q == null) {
                y2 y2Var = new y2(this, this.h);
                this.q = y2Var;
                if (this.s) {
                    y2Var.setImageDrawable(this.r);
                    this.r = null;
                    this.s = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.q.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.q.getMeasuredWidth();
        } else {
            this.q = null;
        }
        this.w = i4;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ym1
    public final void j(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.o;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            hm1 hm1Var = this.j;
            if (hm1Var != null) {
                hm1Var.i();
                ArrayList l = this.j.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    lm1 lm1Var = (lm1) l.get(i2);
                    if ((lm1Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        lm1 itemData = childAt instanceof zm1 ? ((zm1) childAt).getItemData() : null;
                        View a = a(lm1Var, childAt, viewGroup);
                        if (lm1Var != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            ((ViewGroup) this.o).addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.q) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.o).requestLayout();
        hm1 hm1Var2 = this.j;
        if (hm1Var2 != null) {
            hm1Var2.i();
            ArrayList arrayList2 = hm1Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                mm1 mm1Var = ((lm1) arrayList2.get(i3)).A;
            }
        }
        hm1 hm1Var3 = this.j;
        if (hm1Var3 != null) {
            hm1Var3.i();
            arrayList = hm1Var3.j;
        }
        if (this.t && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((lm1) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        y2 y2Var = this.q;
        if (z2) {
            if (y2Var == null) {
                this.q = new y2(this, this.h);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.q.getParent();
            if (viewGroup3 != this.o) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.q);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.o;
                y2 y2Var2 = this.q;
                actionMenuView.getClass();
                d3 j = ActionMenuView.j();
                j.a = true;
                actionMenuView.addView(y2Var2, j);
            }
        } else if (y2Var != null) {
            Object parent = y2Var.getParent();
            Object obj = this.o;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.q);
            }
        }
        ((ActionMenuView) this.o).setOverflowReserved(this.t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ym1
    public final boolean k(jy2 jy2Var) {
        boolean z;
        if (jy2Var.hasVisibleItems()) {
            jy2 jy2Var2 = jy2Var;
            while (true) {
                hm1 hm1Var = jy2Var2.z;
                if (hm1Var == this.j) {
                    break;
                }
                jy2Var2 = (jy2) hm1Var;
            }
            lm1 lm1Var = jy2Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.o;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof zm1) && ((zm1) childAt).getItemData() == lm1Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                this.F = jy2Var.A.a;
                int size = jy2Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = jy2Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                w2 w2Var = new w2(this, this.i, jy2Var, view);
                this.B = w2Var;
                w2Var.g = z;
                qm1 qm1Var = w2Var.i;
                if (qm1Var != null) {
                    qm1Var.q(z);
                }
                w2 w2Var2 = this.B;
                if (!w2Var2.b()) {
                    if (w2Var2.e == null) {
                        w82.r("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    w2Var2.d(0, 0, false, false);
                }
                xm1 xm1Var = this.l;
                if (xm1Var != null) {
                    xm1Var.r(jy2Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ym1
    public final boolean l() {
        int i;
        ArrayList arrayList;
        int i2;
        boolean z;
        b3 b3Var = this;
        hm1 hm1Var = b3Var.j;
        if (hm1Var != null) {
            arrayList = hm1Var.l();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = b3Var.x;
        int i4 = b3Var.w;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) b3Var.o;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            lm1 lm1Var = (lm1) arrayList.get(i5);
            int i8 = lm1Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (b3Var.y && lm1Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (b3Var.t && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = b3Var.z;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            lm1 lm1Var2 = (lm1) arrayList.get(i10);
            int i12 = lm1Var2.y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = lm1Var2.b;
            if (z3) {
                View a = b3Var.a(lm1Var2, null, viewGroup);
                a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                lm1Var2.f(z);
            } else if ((i12 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i13);
                boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                if (z5) {
                    View a2 = b3Var.a(lm1Var2, null, viewGroup);
                    a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z5 &= i4 + i11 > 0;
                }
                if (z5 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z4) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        lm1 lm1Var3 = (lm1) arrayList.get(i14);
                        if (lm1Var3.b == i13) {
                            if ((lm1Var3.x & 32) == 32) {
                                i9++;
                            }
                            lm1Var3.f(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                lm1Var2.f(z5);
            } else {
                lm1Var2.f(false);
                i10++;
                i2 = 2;
                b3Var = this;
                z = true;
            }
            i10++;
            i2 = 2;
            b3Var = this;
            z = true;
        }
        return z;
    }

    @Override // defpackage.ym1
    public final Parcelable m() {
        a3 a3Var = new a3();
        a3Var.h = this.F;
        return a3Var;
    }

    public final boolean n() {
        hm1 hm1Var;
        if (!this.t || h() || (hm1Var = this.j) == null || this.o == null || this.C != null) {
            return false;
        }
        hm1Var.i();
        if (hm1Var.j.isEmpty()) {
            return false;
        }
        u uVar = new u(this, 1, new w2(this, this.i, this.j, this.q));
        this.C = uVar;
        ((View) this.o).post(uVar);
        return true;
    }
}
