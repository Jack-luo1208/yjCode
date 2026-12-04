package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z9 extends rg1 implements ba {
    public CharSequence J;
    public w9 K;
    public final Rect L;
    public int M;
    public final /* synthetic */ ca N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(ca caVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.N = caVar;
        this.L = new Rect();
        this.v = caVar;
        this.F = true;
        this.G.setFocusable(true);
        this.w = new x9(0, this);
    }

    @Override // defpackage.ba
    public final void f(CharSequence charSequence) {
        this.J = charSequence;
    }

    @Override // defpackage.ba
    public final void l(int i) {
        this.M = i;
    }

    @Override // defpackage.ba
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        l9 l9Var = this.G;
        boolean isShowing = l9Var.isShowing();
        s();
        l9Var.setInputMethodMode(2);
        a();
        oa0 oa0Var = this.j;
        oa0Var.setChoiceMode(1);
        oa0Var.setTextDirection(i);
        oa0Var.setTextAlignment(i2);
        ca caVar = this.N;
        int selectedItemPosition = caVar.getSelectedItemPosition();
        oa0 oa0Var2 = this.j;
        if (l9Var.isShowing() && oa0Var2 != null) {
            oa0Var2.setListSelectionHidden(false);
            oa0Var2.setSelection(selectedItemPosition);
            if (oa0Var2.getChoiceMode() != 0) {
                oa0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = caVar.getViewTreeObserver()) == null) {
            return;
        }
        t9 t9Var = new t9(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(t9Var);
        l9Var.setOnDismissListener(new y9(this, t9Var));
    }

    @Override // defpackage.ba
    public final CharSequence p() {
        return this.J;
    }

    @Override // defpackage.rg1, defpackage.ba
    public final void q(ListAdapter listAdapter) {
        super.q(listAdapter);
        this.K = (w9) listAdapter;
    }

    public final void s() {
        int i;
        l9 l9Var = this.G;
        Drawable background = l9Var.getBackground();
        ca caVar = this.N;
        Rect rect = caVar.o;
        if (background != null) {
            background.getPadding(rect);
            boolean z = te3.a;
            i = caVar.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = caVar.getPaddingLeft();
        int paddingRight = caVar.getPaddingRight();
        int width = caVar.getWidth();
        int i2 = caVar.n;
        if (i2 == -2) {
            int a = caVar.a(this.K, l9Var.getBackground());
            int i3 = (caVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        boolean z2 = te3.a;
        this.m = caVar.getLayoutDirection() == 1 ? (((width - paddingRight) - this.l) - this.M) + i : paddingLeft + this.M + i;
    }
}
