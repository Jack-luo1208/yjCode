package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class m52 extends ConstraintLayout {
    public int A;
    public final zk1 B;
    public final ek1 z;

    public m52(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        zk1 zk1Var = new zk1();
        this.B = zk1Var;
        ih2 ih2Var = new ih2(0.5f);
        uq2 g = zk1Var.i.a.g();
        g.e = ih2Var;
        g.f = ih2Var;
        g.g = ih2Var;
        g.h = ih2Var;
        zk1Var.setShapeAppearanceModel(g.a());
        this.B.o(ColorStateList.valueOf(-1));
        setBackground(this.B);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.E, R.attr.materialClockStyle, 0);
        this.A = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.z = new ek1(8, this);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            ek1 ek1Var = this.z;
            handler.removeCallbacks(ek1Var);
            handler.post(ek1Var);
        }
    }

    public abstract void k();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        k();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            ek1 ek1Var = this.z;
            handler.removeCallbacks(ek1Var);
            handler.post(ek1Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.B.o(ColorStateList.valueOf(i));
    }
}
