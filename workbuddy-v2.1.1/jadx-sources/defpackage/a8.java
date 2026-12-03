package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class a8 extends AutoCompleteTextView {
    public static final int[] k = {R.attr.popupBackground};
    public final b8 h;
    public final ja i;
    public final m9 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, ai.workbuddy.mobile.R.attr.autoCompleteTextViewStyle);
        m33.a(context);
        u23.a(this, getContext());
        rz O = rz.O(getContext(), attributeSet, k, ai.workbuddy.mobile.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) O.j).hasValue(0)) {
            setDropDownBackgroundDrawable(O.D(0));
        }
        O.R();
        b8 b8Var = new b8(this);
        this.h = b8Var;
        b8Var.e(attributeSet, ai.workbuddy.mobile.R.attr.autoCompleteTextViewStyle);
        ja jaVar = new ja(this);
        this.i = jaVar;
        jaVar.f(attributeSet, ai.workbuddy.mobile.R.attr.autoCompleteTextViewStyle);
        jaVar.b();
        m9 m9Var = new m9(this, 9);
        this.j = m9Var;
        m9Var.B(attributeSet, ai.workbuddy.mobile.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener y = m9Var.y(keyListener);
        if (y == keyListener) {
            return;
        }
        super.setKeyListener(y);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.a();
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return wa2.g0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        b8 b8Var = this.h;
        if (b8Var != null) {
            return b8Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b8 b8Var = this.h;
        if (b8Var != null) {
            return b8Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.i.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.i.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        aq1.Q(editorInfo, onCreateInputConnection, this);
        return this.j.C(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.g(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(wa2.j0(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(bq1.v(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.j.J(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.j.y(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ja jaVar = this.i;
        jaVar.l(colorStateList);
        jaVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ja jaVar = this.i;
        jaVar.m(mode);
        jaVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.g(context, i);
        }
    }
}
