package defpackage;

import android.R;
import android.content.res.ColorStateList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vk1 extends n9 {
    public static final int[][] n = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList l;
    public boolean m;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.l == null) {
            int q = ij.q(this, ai.workbuddy.mobile.R.attr.colorControlActivated);
            int q2 = ij.q(this, ai.workbuddy.mobile.R.attr.colorOnSurface);
            int q3 = ij.q(this, ai.workbuddy.mobile.R.attr.colorSurface);
            this.l = new ColorStateList(n, new int[]{ij.B(q3, q, 1.0f), ij.B(q3, q2, 0.54f), ij.B(q3, q2, 0.38f), ij.B(q3, q2, 0.38f)});
        }
        return this.l;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.m && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.m = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
