package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wq1 extends FrameLayout implements cr1 {
    public boolean h;
    public boolean i;
    public boolean j;

    public final void a() {
        setVisibility((!this.j || (!this.h && this.i)) ? 8 : 0);
    }

    @Override // defpackage.zm1
    public final void c(lm1 lm1Var) {
        a();
    }

    @Override // defpackage.zm1
    public lm1 getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setDividersEnabled(boolean z) {
        this.j = z;
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    @Override // defpackage.cr1
    public void setExpanded(boolean z) {
        this.h = z;
        a();
    }

    public void setIcon(Drawable drawable) {
    }

    @Override // defpackage.cr1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.i = z;
        a();
    }

    public void setTitle(CharSequence charSequence) {
    }
}
