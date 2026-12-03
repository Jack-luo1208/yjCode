package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class no extends qm1 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public int A;
    public boolean C;
    public xm1 D;
    public ViewTreeObserver E;
    public PopupWindow.OnDismissListener F;
    public boolean G;
    public final Context i;
    public final int j;
    public final int k;
    public final boolean l;
    public final Handler m;
    public View u;
    public View v;
    public int w;
    public boolean x;
    public boolean y;
    public int z;
    public final ArrayList n = new ArrayList();
    public final ArrayList o = new ArrayList();
    public final t9 p = new t9(2, this);
    public final ko q = new ko(0, this);
    public final tw2 r = new tw2(14, this);
    public int s = 0;
    public int t = 0;
    public boolean B = false;

    public no(Context context, View view, int i, boolean z) {
        this.i = context;
        this.u = view;
        this.k = i;
        this.l = z;
        this.w = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.m = new Handler();
    }

    @Override // defpackage.xr2
    public final void a() {
        if (c()) {
            return;
        }
        ArrayList arrayList = this.n;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w((hm1) it.next());
        }
        arrayList.clear();
        View view = this.u;
        this.v = view;
        if (view != null) {
            boolean z = this.E == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.E = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.p);
            }
            this.v.addOnAttachStateChangeListener(this.q);
        }
    }

    @Override // defpackage.ym1
    public final void b(hm1 hm1Var, boolean z) {
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (hm1Var == ((mo) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((mo) arrayList.get(i2)).b.c(false);
        }
        mo moVar = (mo) arrayList.remove(i);
        hm1 hm1Var2 = moVar.b;
        wm1 wm1Var = moVar.a;
        l9 l9Var = wm1Var.G;
        hm1Var2.r(this);
        if (this.G) {
            tm1.b(l9Var, null);
            l9Var.setAnimationStyle(0);
        }
        wm1Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.w = ((mo) arrayList.get(size2 - 1)).c;
        } else {
            this.w = this.u.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((mo) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        xm1 xm1Var = this.D;
        if (xm1Var != null) {
            xm1Var.b(hm1Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.E;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.E.removeGlobalOnLayoutListener(this.p);
            }
            this.E = null;
        }
        this.v.removeOnAttachStateChangeListener(this.q);
        this.F.onDismiss();
    }

    @Override // defpackage.xr2
    public final boolean c() {
        ArrayList arrayList = this.o;
        return arrayList.size() > 0 && ((mo) arrayList.get(0)).a.G.isShowing();
    }

    @Override // defpackage.xr2
    public final void dismiss() {
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        if (size > 0) {
            mo[] moVarArr = (mo[]) arrayList.toArray(new mo[size]);
            for (int i = size - 1; i >= 0; i--) {
                mo moVar = moVarArr[i];
                if (moVar.a.G.isShowing()) {
                    moVar.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.ym1
    public final void e(Parcelable parcelable) {
    }

    @Override // defpackage.ym1
    public final void f(xm1 xm1Var) {
        this.D = xm1Var;
    }

    @Override // defpackage.xr2
    public final oa0 h() {
        ArrayList arrayList = this.o;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((mo) arrayList.get(arrayList.size() - 1)).a.j;
    }

    @Override // defpackage.ym1
    public final void j(boolean z) {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((mo) it.next()).a.j.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((em1) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.ym1
    public final boolean k(jy2 jy2Var) {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            mo moVar = (mo) it.next();
            if (jy2Var == moVar.b) {
                moVar.a.j.requestFocus();
                return true;
            }
        }
        if (!jy2Var.hasVisibleItems()) {
            return false;
        }
        n(jy2Var);
        xm1 xm1Var = this.D;
        if (xm1Var != null) {
            xm1Var.r(jy2Var);
        }
        return true;
    }

    @Override // defpackage.ym1
    public final boolean l() {
        return false;
    }

    @Override // defpackage.ym1
    public final Parcelable m() {
        return null;
    }

    @Override // defpackage.qm1
    public final void n(hm1 hm1Var) {
        hm1Var.b(this, this.i);
        if (c()) {
            w(hm1Var);
        } else {
            this.n.add(hm1Var);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        mo moVar;
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                moVar = null;
                break;
            }
            moVar = (mo) arrayList.get(i);
            if (!moVar.a.G.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (moVar != null) {
            moVar.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.qm1
    public final void p(View view) {
        if (this.u != view) {
            this.u = view;
            this.t = Gravity.getAbsoluteGravity(this.s, view.getLayoutDirection());
        }
    }

    @Override // defpackage.qm1
    public final void q(boolean z) {
        this.B = z;
    }

    @Override // defpackage.qm1
    public final void r(int i) {
        if (this.s != i) {
            this.s = i;
            this.t = Gravity.getAbsoluteGravity(i, this.u.getLayoutDirection());
        }
    }

    @Override // defpackage.qm1
    public final void s(int i) {
        this.x = true;
        this.z = i;
    }

    @Override // defpackage.qm1
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.F = onDismissListener;
    }

    @Override // defpackage.qm1
    public final void u(boolean z) {
        this.C = z;
    }

    @Override // defpackage.qm1
    public final void v(int i) {
        this.y = true;
        this.A = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0178  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(defpackage.hm1 r20) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no.w(hm1):void");
    }
}
