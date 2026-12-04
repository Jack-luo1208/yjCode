package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class is2 implements dz0, e5 {
    public boolean h;

    @Override // defpackage.e5
    public d5 a(k5 k5Var, Rect rect) {
        return new d5(new nb0(13), k5Var, rect, this.h);
    }

    @Override // defpackage.dz0
    public String b() {
        return "SimpleImageTranscoder";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100 A[Catch: all -> 0x010c, OutOfMemoryError -> 0x010e, TryCatch #1 {OutOfMemoryError -> 0x010e, blocks: (B:34:0x00d6, B:37:0x00e8, B:42:0x00f7, B:43:0x0102, B:47:0x00fa, B:48:0x00fd, B:49:0x0100), top: B:33:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.dz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.f4 c(defpackage.ed0 r19, defpackage.am1 r20, defpackage.ak2 r21, defpackage.ki2 r22, android.graphics.ColorSpace r23) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is2.c(ed0, am1, ak2, ki2, android.graphics.ColorSpace):f4");
    }

    @Override // defpackage.dz0
    public boolean d(gy0 gy0Var) {
        gy0Var.getClass();
        return gy0Var == z10.k || gy0Var == z10.a;
    }

    @Override // defpackage.dz0
    public void e(gy0 gy0Var) {
        gy0Var.getClass();
    }

    @Override // defpackage.dz0
    public boolean f(ed0 ed0Var, ak2 ak2Var, ki2 ki2Var) {
        ed0Var.getClass();
        if (ak2Var == null) {
            ak2Var = ak2.b;
        }
        return this.h && pa3.s(ak2Var, ki2Var, ed0Var, 2048) > 1;
    }
}
