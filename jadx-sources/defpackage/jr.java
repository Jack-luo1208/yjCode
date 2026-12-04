package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jr extends kd0 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public final TimeInterpolator h;
    public EditText i;
    public final fr j;
    public final gr k;
    public AnimatorSet l;
    public ValueAnimator m;

    public jr(jd0 jd0Var) {
        super(jd0Var);
        this.j = new fr(0, this);
        this.k = new gr(0, this);
        this.e = ij.V(jd0Var.getContext(), R.attr.motionDurationShort3, 100);
        this.f = ij.V(jd0Var.getContext(), R.attr.motionDurationShort3, 150);
        this.g = ij.W(jd0Var.getContext(), R.attr.motionEasingLinearInterpolator, c6.a);
        this.h = ij.W(jd0Var.getContext(), R.attr.motionEasingEmphasizedInterpolator, c6.d);
    }

    @Override // defpackage.kd0
    public final void a() {
        if (this.b.w != null) {
            return;
        }
        s(t());
    }

    @Override // defpackage.kd0
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // defpackage.kd0
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // defpackage.kd0
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // defpackage.kd0
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // defpackage.kd0
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // defpackage.kd0
    public final void l(EditText editText) {
        this.i = editText;
        this.a.setEndIconVisible(t());
    }

    @Override // defpackage.kd0
    public final void o(boolean z) {
        if (this.b.w == null) {
            return;
        }
        s(z);
    }

    @Override // defpackage.kd0
    public final void q() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.h);
        ofFloat.setDuration(this.f);
        final int i = 1;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr
            public final /* synthetic */ jr b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                jr jrVar = this.b;
                switch (i2) {
                    case 0:
                        jrVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = jrVar.d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i2 = this.e;
        ofFloat2.setDuration(i2);
        final int i3 = 0;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr
            public final /* synthetic */ jr b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                jr jrVar = this.b;
                switch (i22) {
                    case 0:
                        jrVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = jrVar.d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.l.addListener(new ir(this, i3));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i2);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr
            public final /* synthetic */ jr b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                jr jrVar = this.b;
                switch (i22) {
                    case 0:
                        jrVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = jrVar.d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        this.m = ofFloat3;
        ofFloat3.addListener(new ir(this, i));
    }

    @Override // defpackage.kd0
    public final void r() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new x4(5, this));
        }
    }

    public final void s(boolean z) {
        boolean z2 = this.b.d() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.i;
        if (editText != null) {
            return (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
        }
        return false;
    }
}
