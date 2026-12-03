package defpackage;

import ai.workbuddy.mobile.R;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jk1 {
    public final MaterialButton a;
    public vq2 b;
    public jx2 c;
    public pu2 d;
    public ej e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public PorterDuff.Mode l;
    public ColorStateList m;
    public ColorStateList n;
    public ColorStateList o;
    public zk1 p;
    public boolean t;
    public RippleDrawable v;
    public int w;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public boolean u = true;

    public jk1(MaterialButton materialButton, vq2 vq2Var) {
        this.a = materialButton;
        this.b = vq2Var;
    }

    public final zk1 a(boolean z) {
        RippleDrawable rippleDrawable = this.v;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (zk1) ((LayerDrawable) ((InsetDrawable) this.v.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void b(int i, int i2) {
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.h;
        int i4 = this.i;
        this.i = i2;
        this.h = i;
        if (!this.r) {
            c();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void c() {
        zk1 zk1Var = new zk1(this.b);
        jx2 jx2Var = this.c;
        if (jx2Var != null) {
            zk1Var.p(jx2Var);
        }
        pu2 pu2Var = this.d;
        if (pu2Var != null) {
            zk1Var.m(pu2Var);
        }
        ej ejVar = this.e;
        if (ejVar != null) {
            zk1Var.L = ejVar;
        }
        MaterialButton materialButton = this.a;
        zk1Var.l(materialButton.getContext());
        zk1Var.setTintList(this.m);
        PorterDuff.Mode mode = this.l;
        if (mode != null) {
            zk1Var.setTintMode(mode);
        }
        float f = this.k;
        ColorStateList colorStateList = this.n;
        zk1Var.i.k = f;
        zk1Var.invalidateSelf();
        xk1 xk1Var = zk1Var.i;
        if (xk1Var.e != colorStateList) {
            xk1Var.e = colorStateList;
            zk1Var.onStateChange(zk1Var.getState());
        }
        zk1 zk1Var2 = new zk1(this.b);
        jx2 jx2Var2 = this.c;
        if (jx2Var2 != null) {
            zk1Var2.p(jx2Var2);
        }
        pu2 pu2Var2 = this.d;
        if (pu2Var2 != null) {
            zk1Var2.m(pu2Var2);
        }
        zk1Var2.setTint(0);
        float f2 = this.k;
        int q = this.q ? ij.q(materialButton, R.attr.colorSurface) : 0;
        zk1Var2.i.k = f2;
        zk1Var2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(q);
        xk1 xk1Var2 = zk1Var2.i;
        if (xk1Var2.e != valueOf) {
            xk1Var2.e = valueOf;
            zk1Var2.onStateChange(zk1Var2.getState());
        }
        zk1 zk1Var3 = new zk1(this.b);
        this.p = zk1Var3;
        jx2 jx2Var3 = this.c;
        if (jx2Var3 != null) {
            zk1Var3.p(jx2Var3);
        }
        pu2 pu2Var3 = this.d;
        if (pu2Var3 != null) {
            this.p.m(pu2Var3);
        }
        this.p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(rj2.b(this.o), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{zk1Var2, zk1Var}), this.f, this.h, this.g, this.i), this.p);
        this.v = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        zk1 a = a(false);
        if (a != null) {
            a.n(this.w);
            a.setState(materialButton.getDrawableState());
        }
    }

    public final void d() {
        gr2 gr2Var;
        zk1 a = a(false);
        if (a != null) {
            jx2 jx2Var = this.c;
            if (jx2Var != null) {
                a.p(jx2Var);
            } else {
                a.setShapeAppearanceModel(this.b);
            }
            pu2 pu2Var = this.d;
            if (pu2Var != null) {
                a.m(pu2Var);
            }
        }
        zk1 a2 = a(true);
        if (a2 != null) {
            jx2 jx2Var2 = this.c;
            if (jx2Var2 != null) {
                a2.p(jx2Var2);
            } else {
                a2.setShapeAppearanceModel(this.b);
            }
            pu2 pu2Var2 = this.d;
            if (pu2Var2 != null) {
                a2.m(pu2Var2);
            }
        }
        RippleDrawable rippleDrawable = this.v;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            gr2Var = null;
        } else {
            int numberOfLayers = this.v.getNumberOfLayers();
            RippleDrawable rippleDrawable2 = this.v;
            gr2Var = numberOfLayers > 2 ? (gr2) rippleDrawable2.getDrawable(2) : (gr2) rippleDrawable2.getDrawable(1);
        }
        if (gr2Var != null) {
            gr2Var.setShapeAppearanceModel(this.b);
            if (gr2Var instanceof zk1) {
                zk1 zk1Var = (zk1) gr2Var;
                jx2 jx2Var3 = this.c;
                if (jx2Var3 != null) {
                    zk1Var.p(jx2Var3);
                }
                pu2 pu2Var3 = this.d;
                if (pu2Var3 != null) {
                    zk1Var.m(pu2Var3);
                }
            }
        }
    }

    public final void e() {
        zk1 a = a(false);
        zk1 a2 = a(true);
        if (a != null) {
            float f = this.k;
            ColorStateList colorStateList = this.n;
            a.i.k = f;
            a.invalidateSelf();
            xk1 xk1Var = a.i;
            if (xk1Var.e != colorStateList) {
                xk1Var.e = colorStateList;
                a.onStateChange(a.getState());
            }
            if (a2 != null) {
                float f2 = this.k;
                int q = this.q ? ij.q(this.a, R.attr.colorSurface) : 0;
                a2.i.k = f2;
                a2.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(q);
                xk1 xk1Var2 = a2.i;
                if (xk1Var2.e != valueOf) {
                    xk1Var2.e = valueOf;
                    a2.onStateChange(a2.getState());
                }
            }
        }
    }
}
