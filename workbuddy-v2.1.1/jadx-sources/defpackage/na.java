package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class na extends TextView {
    public final b8 h;
    public final ja i;
    public final m9 j;
    public g9 k;
    public boolean l;
    public tw2 m;
    public Future n;

    public na(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m33.a(context);
        this.l = false;
        this.m = null;
        u23.a(this, getContext());
        b8 b8Var = new b8(this);
        this.h = b8Var;
        b8Var.e(attributeSet, i);
        ja jaVar = new ja(this);
        this.i = jaVar;
        jaVar.f(attributeSet, i);
        jaVar.b();
        m9 m9Var = new m9(10, false);
        m9Var.i = this;
        this.j = m9Var;
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private g9 getEmojiTextViewHelper() {
        if (this.k == null) {
            this.k = new g9(this);
        }
        return this.k;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ka getSuperCaller() {
        if (this.m == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.m = new ma(this);
            } else if (i >= 28) {
                this.m = new la(this);
            } else if (i >= 26) {
                this.m = new tw2(11, this);
            }
        }
        return this.m;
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

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.n;
        if (future != null) {
            try {
                this.n = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                wa2.y(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        m9 m9Var;
        if (Build.VERSION.SDK_INT >= 28 || (m9Var = this.j) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) m9Var.j;
        return textClassifier == null ? da.a((TextView) m9Var.i) : textClassifier;
    }

    public ty1 getTextMetricsParamsCompat() {
        return wa2.y(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.i.getClass();
        ja.h(editorInfo, onCreateInputConnection, this);
        aq1.Q(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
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

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.n;
        if (future != null) {
            try {
                this.n = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                wa2.y(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? bq1.v(context, i) : null, i2 != 0 ? bq1.v(context, i2) : null, i3 != 0 ? bq1.v(context, i3) : null, i4 != 0 ? bq1.v(context, i4) : null);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? bq1.v(context, i) : null, i2 != 0 ? bq1.v(context, i2) : null, i3 != 0 ? bq1.v(context, i3) : null, i4 != 0 ? bq1.v(context, i4) : null);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().n(i);
        } else {
            wa2.b0(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().g(i);
        } else {
            wa2.d0(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        wa2.e0(this, i);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().q(i, f);
        } else if (i2 >= 34) {
            x1.h(this, i, f);
        } else {
            wa2.e0(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(uy1 uy1Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        wa2.y(this);
        throw null;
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
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ja jaVar = this.i;
        if (jaVar != null) {
            jaVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        m9 m9Var;
        if (Build.VERSION.SDK_INT >= 28 || (m9Var = this.j) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            m9Var.j = textClassifier;
        }
    }

    public void setTextFuture(Future<uy1> future) {
        this.n = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(ty1 ty1Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = ty1Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(ty1Var.a);
        setBreakStrategy(ty1Var.c);
        setHyphenationFrequency(ty1Var.d);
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

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (this.l) {
            return;
        }
        if (typeface == null || i <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            jo0 jo0Var = b83.a;
            if (context == null) {
                ya.i("Context cannot be null");
                return;
            }
            typeface2 = Typeface.create(typeface, i);
        }
        this.l = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.l = false;
        }
    }
}
