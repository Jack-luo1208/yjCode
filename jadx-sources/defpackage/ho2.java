package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ho2 extends ad2 {
    public boolean D;

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        jo2 jo2Var;
        View view;
        super.onAttachedToWindow();
        if (this.D) {
            return;
        }
        int i = 0;
        while (true) {
            jo2Var = null;
            if (i >= getChildCount()) {
                view = null;
                break;
            }
            int i2 = i + 1;
            view = getChildAt(i);
            if (view == null) {
                throw new IndexOutOfBoundsException();
            }
            if ((view instanceof ScrollView) || (view instanceof NestedScrollView)) {
                break;
            } else {
                i = i2;
            }
        }
        if (view == null) {
            w82.r("[RNScreens] Failed to find supported type of ScrollView in children of ScrollViewMarker");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ViewParent parent = getParent();
        while (true) {
            if (parent == null) {
                break;
            }
            if (parent instanceof jo2) {
                jo2Var = (jo2) parent;
                break;
            }
            parent = parent.getParent();
        }
        if (jo2Var != null) {
            jo2Var.a(this, viewGroup);
        }
        this.D = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.D = false;
        super.onDetachedFromWindow();
    }
}
