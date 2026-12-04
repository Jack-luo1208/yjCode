package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ma0 extends t90 {
    public boolean i;

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.i) {
            super.draw(canvas);
        }
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        if (this.i) {
            super.setHotspot(f, f2);
        }
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i, int i2, int i3, int i4) {
        if (this.i) {
            super.setHotspotBounds(i, i2, i3, i4);
        }
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (this.i) {
            return this.h.setState(iArr);
        }
        return false;
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        if (this.i) {
            return super.setVisible(z, z2);
        }
        return false;
    }
}
