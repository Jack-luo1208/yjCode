package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gr1 extends FrameLayout implements cr1 {
    public final TextView h;
    public boolean i;
    public boolean j;
    public lm1 k;
    public ColorStateList l;

    public gr1(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.m3_navigation_menu_subheader, (ViewGroup) this, true);
        this.h = (TextView) findViewById(R.id.navigation_menu_subheader_label);
    }

    public final void a() {
        lm1 lm1Var = this.k;
        if (lm1Var != null) {
            setVisibility((!lm1Var.isVisible() || (!this.i && this.j)) ? 8 : 0);
        }
    }

    @Override // defpackage.zm1
    public final void c(lm1 lm1Var) {
        this.k = lm1Var;
        lm1Var.setCheckable(false);
        this.h.setText(lm1Var.e);
        a();
    }

    @Override // defpackage.zm1
    public lm1 getItemData() {
        return this.k;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    @Override // defpackage.cr1
    public void setExpanded(boolean z) {
        this.i = z;
        a();
    }

    public void setIcon(Drawable drawable) {
    }

    @Override // defpackage.cr1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.j = z;
        a();
    }

    public void setTextAppearance(int i) {
        TextView textView = this.h;
        textView.setTextAppearance(i);
        ColorStateList colorStateList = this.l;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        if (colorStateList != null) {
            this.h.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
    }
}
