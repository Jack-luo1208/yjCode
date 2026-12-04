package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sj2 extends oo0 {
    public Drawable k;
    public g8 l;

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            g8 g8Var = this.l;
            if (g8Var != null && !g8Var.d) {
                wg0.r(w90.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(g8Var)), Integer.valueOf(System.identityHashCode((u90) g8Var.b)), g8Var.toString());
                g8Var.e = true;
                g8Var.f = true;
                g8Var.d();
            }
            super.draw(canvas);
            Drawable drawable = this.k;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.k.draw(canvas);
            }
        }
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        g8 g8Var = this.l;
        if (g8Var != null) {
            g8Var.j(z);
        }
        return super.setVisible(z, z2);
    }
}
