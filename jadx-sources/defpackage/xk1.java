package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class xk1 extends Drawable.ConstantState {
    public vq2 a;
    public jx2 b;
    public sb0 c;
    public ColorStateList d;
    public ColorStateList e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public Rect h;
    public final float i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public int o;
    public int p;
    public final Paint.Style q;

    public xk1(vq2 vq2Var) {
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0;
        this.p = 0;
        this.q = Paint.Style.FILL_AND_STROKE;
        this.a = vq2Var;
        this.c = null;
    }

    public xk1(xk1 xk1Var) {
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0;
        this.p = 0;
        this.q = Paint.Style.FILL_AND_STROKE;
        this.a = xk1Var.a;
        this.b = xk1Var.b;
        this.c = xk1Var.c;
        this.k = xk1Var.k;
        this.d = xk1Var.d;
        this.e = xk1Var.e;
        this.g = xk1Var.g;
        this.f = xk1Var.f;
        this.l = xk1Var.l;
        this.i = xk1Var.i;
        this.p = xk1Var.p;
        this.j = xk1Var.j;
        this.m = xk1Var.m;
        this.n = xk1Var.n;
        this.o = xk1Var.o;
        this.q = xk1Var.q;
        if (xk1Var.h != null) {
            this.h = new Rect(xk1Var.h);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        zk1 zk1Var = new zk1(this);
        zk1Var.m = true;
        zk1Var.n = true;
        return zk1Var;
    }
}
