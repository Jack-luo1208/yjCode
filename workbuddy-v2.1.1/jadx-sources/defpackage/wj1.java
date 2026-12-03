package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wj1 extends ArrayAdapter {
    public ColorStateList h;
    public ColorStateList i;
    public final /* synthetic */ xj1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj1(xj1 xj1Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.j = xj1Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        xj1 xj1Var = this.j;
        ColorStateList colorStateList2 = xj1Var.s;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.i = colorStateList;
        if (xj1Var.r != 0 && xj1Var.s != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{ot.c(xj1Var.s.getColorForState(iArr3, 0), xj1Var.r), ot.c(xj1Var.s.getColorForState(iArr2, 0), xj1Var.r), xj1Var.r});
        }
        this.h = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            xj1 xj1Var = this.j;
            Drawable drawable = null;
            if (xj1Var.getText().toString().contentEquals(textView.getText()) && xj1Var.r != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(xj1Var.r);
                if (this.i != null) {
                    colorDrawable.setTintList(this.h);
                    drawable = new RippleDrawable(this.i, colorDrawable, null);
                } else {
                    drawable = colorDrawable;
                }
            }
            textView.setBackground(drawable);
        }
        return view2;
    }
}
