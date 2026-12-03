package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.an1;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.lm1;
import defpackage.rz;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements gm1, an1, AdapterView.OnItemClickListener {
    public static final int[] i = {R.attr.background, R.attr.divider};
    public hm1 h;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        rz O = rz.O(context, attributeSet, i, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) O.j;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(O.D(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(O.D(1));
        }
        O.R();
    }

    @Override // defpackage.gm1
    public final boolean a(lm1 lm1Var) {
        return this.h.q(lm1Var, null, 0);
    }

    @Override // defpackage.an1
    public final void b(hm1 hm1Var) {
        this.h = hm1Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        a((lm1) getAdapter().getItem(i2));
    }
}
