package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.yw;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends yw {
    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }

    @Override // defpackage.yw
    public abstract boolean f(View view, View view2);

    @Override // defpackage.yw
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        view2.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.yw
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (!view.isLaidOut()) {
            List g = coordinatorLayout.g(view);
            int size = g.size();
            for (int i2 = 0; i2 < size; i2++) {
                f(view, (View) g.get(i2));
            }
        }
        return false;
    }
}
