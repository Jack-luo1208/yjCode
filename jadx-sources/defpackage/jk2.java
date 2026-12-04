package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jk2 extends ik2 {
    @Override // defpackage.ik2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        ir0.d0();
        if (!this.i) {
            super.draw(canvas);
            ir0.d0();
            return;
        }
        c();
        b();
        canvas.clipPath(this.j);
        super.draw(canvas);
        ir0.d0();
    }
}
