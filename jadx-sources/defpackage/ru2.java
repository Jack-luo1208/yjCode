package defpackage;

import android.R;
import android.content.Context;
import com.google.android.material.appbar.MaterialToolbar;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ru2 extends tu2 {
    public final cw2 J;
    public final MaterialToolbar K;
    public final ts L;

    public ru2(Context context, cw2 cw2Var) {
        super(context);
        Pair pair;
        this.J = cw2Var;
        MaterialToolbar materialToolbar = new MaterialToolbar(context, null);
        materialToolbar.setElevation(0.0f);
        qs qsVar = new qs(wu1.L(context, R.attr.actionBarSize));
        qsVar.a = 1;
        materialToolbar.setLayoutParams(qsVar);
        this.K = materialToolbar;
        int ordinal = cw2Var.ordinal();
        if (ordinal == 1) {
            pair = new Pair(Integer.valueOf(ai.workbuddy.mobile.R.attr.collapsingToolbarLayoutMediumStyle), Integer.valueOf(ai.workbuddy.mobile.R.attr.collapsingToolbarLayoutMediumSize));
        } else {
            if (ordinal != 2) {
                w82.r("[RNScreens] Invalid header mode.");
                throw null;
            }
            pair = new Pair(Integer.valueOf(ai.workbuddy.mobile.R.attr.collapsingToolbarLayoutLargeStyle), Integer.valueOf(ai.workbuddy.mobile.R.attr.collapsingToolbarLayoutLargeSize));
        }
        int intValue = ((Number) pair.h).intValue();
        int intValue2 = ((Number) pair.i).intValue();
        ts tsVar = new ts(context, intValue);
        tsVar.setLayoutParams(new s7(wu1.L(context, intValue2)));
        tsVar.addView(getToolbar());
        this.L = tsVar;
        if (cw2Var == cw2.i || cw2Var == cw2.j) {
            addView(tsVar);
        } else {
            ya.i("[RNScreens] Collapsing StackHeaderAppBarLayout must be MEDIUM or LARGE type.");
            throw null;
        }
    }

    public final ts getCollapsingToolbarLayout$react_native_screens_release() {
        return this.L;
    }

    @Override // defpackage.tu2
    public MaterialToolbar getToolbar() {
        return this.K;
    }

    public final cw2 getType() {
        return this.J;
    }
}
