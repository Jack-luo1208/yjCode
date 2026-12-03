package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class sm1 {
    public final Context a;
    public final hm1 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public xm1 h;
    public qm1 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final rm1 k = new rm1(this);

    public sm1(Context context, hm1 hm1Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = hm1Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final qm1 a() {
        qm1 yw2Var;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                yw2Var = new no(context2, this.e, this.d, this.c);
            } else {
                yw2Var = new yw2(context2, this.b, this.e, this.d, this.c);
            }
            yw2Var.n(this.b);
            yw2Var.t(this.k);
            yw2Var.p(this.e);
            yw2Var.f(this.h);
            yw2Var.q(this.g);
            yw2Var.r(this.f);
            this.i = yw2Var;
        }
        return this.i;
    }

    public final boolean b() {
        qm1 qm1Var = this.i;
        return qm1Var != null && qm1Var.c();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        qm1 a = a();
        a.u(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.s(i);
            a.v(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.h = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        a.a();
    }
}
