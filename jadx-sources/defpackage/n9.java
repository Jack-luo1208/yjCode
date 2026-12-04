package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class n9 extends RadioButton implements o33 {
    public final g8 h;
    public final b8 i;
    public final ja j;
    public g9 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        m33.a(context);
        u23.a(this, getContext());
        g8 g8Var = new g8(this, 1);
        this.h = g8Var;
        g8Var.i(attributeSet, R.attr.radioButtonStyle);
        b8 b8Var = new b8(this);
        this.i = b8Var;
        b8Var.e(attributeSet, R.attr.radioButtonStyle);
        ja jaVar = new ja(this);
        this.j = jaVar;
        jaVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private g9 getEmojiTextViewHelper() {
        if (this.k == null) {
            this.k = new g9(this);
        }
        return this.k;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.a();
        }
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        b8 b8Var = this.i;
        if (b8Var != null) {
            return b8Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b8 b8Var = this.i;
        if (b8Var != null) {
            return b8Var.c();
        }
        return null;
    }

    @Override // defpackage.o33
    public ColorStateList getSupportButtonTintList() {
        g8 g8Var = this.h;
        if (g8Var != null) {
            return (ColorStateList) g8Var.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        g8 g8Var = this.h;
        if (g8Var != null) {
            return (PorterDuff.Mode) g8Var.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.j.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.j.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(bq1.v(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        g8 g8Var = this.h;
        if (g8Var != null) {
            if (g8Var.f) {
                g8Var.f = false;
            } else {
                g8Var.f = true;
                g8Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.j(mode);
        }
    }

    @Override // defpackage.o33
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        g8 g8Var = this.h;
        if (g8Var != null) {
            g8Var.b = colorStateList;
            g8Var.d = true;
            g8Var.a();
        }
    }

    @Override // defpackage.o33
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        g8 g8Var = this.h;
        if (g8Var != null) {
            g8Var.c = mode;
            g8Var.e = true;
            g8Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ja jaVar = this.j;
        jaVar.l(colorStateList);
        jaVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ja jaVar = this.j;
        jaVar.m(mode);
        jaVar.b();
    }
}
