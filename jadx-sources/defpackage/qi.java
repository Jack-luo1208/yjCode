package defpackage;

import ai.workbuddy.mobile.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qi implements View.OnLayoutChangeListener {
    public final /* synthetic */ int h;
    public Object i;

    public /* synthetic */ qi() {
        this.h = 1;
    }

    public /* synthetic */ qi(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ad2 ad2Var;
        switch (this.h) {
            case 0:
                throw null;
            case 1:
                view.getClass();
                ad2 ad2Var2 = (ad2) this.i;
                if (ad2Var2 == null || !ad2Var2.getRemoveClippedSubviews() || (ad2Var = (ad2) this.i) == null || !ad2Var.j || ad2Var.getParent() == null) {
                    return;
                }
                Rect rect = ad2Var.n;
                if (rect == null) {
                    w82.r("Required value was null.");
                    return;
                }
                View[] viewArr = ad2Var.l;
                if (viewArr == null) {
                    w82.r("Required value was null.");
                    return;
                }
                if (rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) != (!ad2Var.i(view, null))) {
                    ad2Var.k = true;
                    int i9 = ad2Var.m;
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        if (i10 < i9) {
                            View view2 = viewArr[i10];
                            if (view2 == view) {
                                ad2Var.p(rect, i10, i11, null);
                            } else {
                                if (ad2Var.i(view2, Integer.valueOf(i10))) {
                                    i11++;
                                }
                                i10++;
                            }
                        }
                    }
                    ad2Var.k = false;
                    return;
                }
                return;
            default:
                fz fzVar = (fz) this.i;
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = fzVar.w;
                View view3 = fzVar.E;
                if (view3.getWidth() > 1) {
                    Resources resources = fzVar.getContext().getResources();
                    int paddingLeft = fzVar.y.getPaddingLeft();
                    Rect rect2 = new Rect();
                    boolean z = te3.a;
                    boolean z2 = fzVar.getLayoutDirection() == 1;
                    int dimensionPixelSize = fzVar.V ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                    searchView$SearchAutoComplete.getDropDownBackground().getPadding(rect2);
                    int i12 = rect2.left;
                    searchView$SearchAutoComplete.setDropDownHorizontalOffset(z2 ? -i12 : paddingLeft - (i12 + dimensionPixelSize));
                    searchView$SearchAutoComplete.setDropDownWidth((((view3.getWidth() + rect2.left) + rect2.right) + dimensionPixelSize) - paddingLeft);
                    return;
                }
                return;
        }
    }
}
