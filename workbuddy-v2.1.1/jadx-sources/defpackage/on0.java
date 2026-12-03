package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class on0 {
    public final FrameLayout a;
    public float b = -1.0f;
    public Integer c;
    public boolean d;
    public boolean e;
    public vq2 f;
    public ColorStateList g;
    public final boolean h;

    public on0(FrameLayout frameLayout) {
        this.a = frameLayout;
        this.h = Build.VERSION.SDK_INT >= 33;
    }

    public final void a(zk1 zk1Var) {
        if (this.g == null) {
            this.g = zk1Var.i.d;
        }
        Integer num = this.c;
        if (num == null) {
            zk1Var.o(this.g);
        } else {
            zk1Var.o(ColorStateList.valueOf(num.intValue()));
        }
    }

    public final void b(zk1 zk1Var) {
        FrameLayout frameLayout = this.a;
        if (frameLayout == null) {
            return;
        }
        if (this.f == null) {
            this.f = zk1Var.i.a;
        }
        float f = this.b;
        if (f == -1.0f) {
            vq2 vq2Var = this.f;
            if (vq2Var != null) {
                zk1Var.setShapeAppearanceModel(vq2Var);
                return;
            }
            return;
        }
        float r = wu1.r(frameLayout, f);
        vq2 vq2Var2 = this.f;
        if (vq2Var2 == null) {
            vq2Var2 = zk1Var.i.a;
            vq2Var2.getClass();
        }
        uq2 g = vq2Var2.g();
        g.a = n20.n(0);
        g.e = new i(r);
        g.b = n20.n(0);
        g.f = new i(r);
        zk1Var.setShapeAppearanceModel(g.a());
    }
}
