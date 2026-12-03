package defpackage;

import android.graphics.Insets;
import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class nh3 extends mh3 {
    public m01 s;
    public m01 t;
    public m01 u;

    public nh3(wh3 wh3Var, WindowInsets windowInsets) {
        super(wh3Var, windowInsets);
        this.s = null;
        this.t = null;
        this.u = null;
    }

    @Override // defpackage.sh3
    public m01 i() {
        Insets mandatorySystemGestureInsets;
        if (this.t == null) {
            mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
            this.t = m01.c(mandatorySystemGestureInsets);
        }
        return this.t;
    }

    @Override // defpackage.sh3
    public m01 k() {
        Insets systemGestureInsets;
        if (this.s == null) {
            systemGestureInsets = this.c.getSystemGestureInsets();
            this.s = m01.c(systemGestureInsets);
        }
        return this.s;
    }

    @Override // defpackage.sh3
    public m01 m() {
        Insets tappableElementInsets;
        if (this.u == null) {
            tappableElementInsets = this.c.getTappableElementInsets();
            this.u = m01.c(tappableElementInsets);
        }
        return this.u;
    }

    @Override // defpackage.kh3, defpackage.sh3
    public wh3 p(int i, int i2, int i3, int i4) {
        WindowInsets inset;
        inset = this.c.inset(i, i2, i3, i4);
        return wh3.g(null, inset);
    }

    @Override // defpackage.lh3, defpackage.sh3
    public void w(m01 m01Var) {
    }
}
