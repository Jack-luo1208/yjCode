package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ek extends rf implements yh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(ls1 ls1Var, gy1 gy1Var, ms1 ms1Var) {
        super(ls1Var, gy1Var, ms1Var);
        ls1Var.getClass();
        gy1Var.getClass();
        ms1Var.getClass();
        this.p.getClass();
    }

    @Override // defpackage.rf
    public final Object b(int i) {
        Bitmap createBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
        createBitmap.getClass();
        return createBitmap;
    }

    @Override // defpackage.rf
    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        bitmap.recycle();
    }

    @Override // defpackage.rf
    public final int e(int i) {
        return i;
    }

    @Override // defpackage.rf
    public final int f(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return bitmap.getAllocationByteCount();
    }

    @Override // defpackage.rf
    public final int g(int i) {
        return i;
    }

    @Override // defpackage.rf
    public final Object h(ck ckVar) {
        Bitmap bitmap = (Bitmap) super.h(ckVar);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // defpackage.rf
    public final boolean i(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return !bitmap.isRecycled() && bitmap.isMutable();
    }
}
