package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mz extends zk1 {
    public static final /* synthetic */ int P = 0;
    public lz O;

    @Override // defpackage.zk1
    public final void g(Canvas canvas) {
        if (this.O.r.isEmpty()) {
            super.g(canvas);
            return;
        }
        canvas.save();
        int i = Build.VERSION.SDK_INT;
        lz lzVar = this.O;
        if (i >= 26) {
            canvas.clipOutRect(lzVar.r);
        } else {
            canvas.clipRect(lzVar.r, Region.Op.DIFFERENCE);
        }
        super.g(canvas);
        canvas.restore();
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.O = new lz(this.O);
        return this;
    }

    public final void u(float f, float f2, float f3, float f4) {
        RectF rectF = this.O.r;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
