package defpackage;

import android.content.Context;
import android.view.View;
import com.swmansion.rnscreens.ScreenStackFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fz extends fp2 {
    public ap2 r0;
    public View.OnClickListener s0;
    public final ru t0;

    public fz(Context context, ScreenStackFragment screenStackFragment) {
        super(context);
        ez ezVar = new ez(0, this);
        ru ruVar = new ru();
        ruVar.c = screenStackFragment;
        ruVar.d = ezVar;
        ruVar.b = true;
        this.t0 = ruVar;
        super.setOnSearchClickListener(new fr(1, this));
        super.setOnCloseListener(new ej(2, this));
        setMaxWidth(Integer.MAX_VALUE);
    }

    public final boolean getOverrideBackAction() {
        return this.t0.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.W) {
            return;
        }
        this.t0.d();
    }

    @Override // defpackage.fp2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru ruVar = this.t0;
        if (ruVar.a) {
            ((ez) ruVar.d).g();
            ruVar.a = false;
        }
    }

    @Override // defpackage.fp2
    public void setOnCloseListener(ap2 ap2Var) {
        this.r0 = ap2Var;
    }

    @Override // defpackage.fp2
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.s0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z) {
        this.t0.b = z;
    }

    public final void setText(String str) {
        str.getClass();
        r(str);
    }
}
