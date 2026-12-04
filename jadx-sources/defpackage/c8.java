package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class c8 extends Button {
    public final b8 h;
    public final ja i;
    public g9 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m33.a(context);
        u23.a(this, getContext());
        b8 b8Var = new b8(this);
        this.h = b8Var;
        b8Var.e(attributeSet, i);
        ja jaVar = new ja(this);
        this.i = jaVar;
        jaVar.f(attributeSet, i);
        jaVar.b();
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private g9 getEmojiTextViewHelper() {
        if (this.j == null) {
            this.j = new g9(this);
        }
        return this.j;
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
    public int getAutoSizeMaxTextSize() {
        if (te3.c) {
            return super.getAutoSizeMaxTextSize();
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            return Math.round(jaVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (te3.c) {
            return super.getAutoSizeMinTextSize();
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            return Math.round(jaVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (te3.c) {
            return super.getAutoSizeStepGranularity();
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            return Math.round(jaVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (te3.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        ja jaVar = this.i;
        return jaVar != null ? jaVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (te3.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            return jaVar.i.a;
        }
        return 0;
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

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ja jaVar = this.i;
        if (jaVar == null || te3.c) {
            return;
        }
        jaVar.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ja jaVar = this.i;
        if (jaVar != null) {
            sa saVar = jaVar.i;
            if (te3.c || !saVar.f()) {
                return;
            }
            saVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (te3.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (te3.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (te3.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.k(i);
        }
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(wa2.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.a.setAllCaps(z);
        }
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

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = te3.c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        ja jaVar = this.i;
        if (jaVar != null) {
            sa saVar = jaVar.i;
            if (z || saVar.f()) {
                return;
            }
            saVar.g(i, f);
        }
    }
}
