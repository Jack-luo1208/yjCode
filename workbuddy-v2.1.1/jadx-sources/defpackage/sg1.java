package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sg1 implements View.OnTouchListener {
    public static final int y = ViewConfiguration.getTapTimeout();
    public final me h;
    public final AccelerateInterpolator i;
    public final oa0 j;
    public a5 k;
    public final float[] l;
    public final float[] m;
    public final int n;
    public final int o;
    public final float[] p;
    public final float[] q;
    public final float[] r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final oa0 x;

    public sg1(oa0 oa0Var) {
        me meVar = new me();
        meVar.e = Long.MIN_VALUE;
        meVar.g = -1L;
        meVar.f = 0L;
        this.h = meVar;
        this.i = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.l = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.m = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.p = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.q = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.r = fArr5;
        this.j = oa0Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.n = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.o = y;
        meVar.a = 500;
        meVar.b = 500;
        this.x = oa0Var;
    }

    public static float b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.l
            r0 = r0[r7]
            float[] r1 = r3.m
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.c(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.i
            if (r5 >= 0) goto L25
            float r4 = -r4
            float r4 = r0.getInterpolation(r4)
            float r4 = -r4
            goto L2d
        L25:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L36
            float r4 = r0.getInterpolation(r4)
        L2d:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = b(r4, r5, r0)
            goto L37
        L36:
            r4 = r2
        L37:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.p
            r0 = r0[r7]
            float[] r1 = r3.q
            r1 = r1[r7]
            float[] r3 = r3.r
            r3 = r3[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L51
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            return r3
        L51:
            float r4 = -r4
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            float r3 = -r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg1.a(float, float, float, int):float");
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.n;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.v && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.t) {
            this.v = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        me meVar = this.h;
        int i2 = (int) (currentAnimationTimeMillis - meVar.e);
        int i3 = meVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        meVar.i = i;
        meVar.h = meVar.a(currentAnimationTimeMillis);
        meVar.g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        oa0 oa0Var;
        int count;
        me meVar = this.h;
        float f = meVar.d;
        int abs = (int) (f / Math.abs(f));
        Math.abs(meVar.c);
        if (abs != 0 && (count = (oa0Var = this.x).getCount()) != 0) {
            int childCount = oa0Var.getChildCount();
            int firstVisiblePosition = oa0Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && oa0Var.getChildAt(0).getTop() >= 0)) : !(i >= count && oa0Var.getChildAt(childCount - 1).getBottom() <= oa0Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.w
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r10.getActionMasked()
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 == r2) goto L1f
            r9 = 3
            if (r0 == r9) goto L17
            goto L7c
        L17:
            r8.d()
            return r1
        L1b:
            r8.u = r3
            r8.s = r1
        L1f:
            float r0 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            oa0 r5 = r8.j
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r0 = r8.a(r0, r4, r6, r1)
            float r10 = r10.getY()
            int r9 = r9.getHeight()
            float r9 = (float) r9
            int r4 = r5.getHeight()
            float r4 = (float) r4
            float r9 = r8.a(r10, r9, r4, r3)
            me r10 = r8.h
            r10.c = r0
            r10.d = r9
            boolean r9 = r8.v
            if (r9 != 0) goto L7c
            boolean r9 = r8.e()
            if (r9 == 0) goto L7c
            a5 r9 = r8.k
            if (r9 != 0) goto L60
            a5 r9 = new a5
            r9.<init>(r2, r8)
            r8.k = r9
        L60:
            r8.v = r3
            r8.t = r3
            boolean r9 = r8.s
            if (r9 != 0) goto L75
            int r9 = r8.o
            if (r9 <= 0) goto L75
            a5 r10 = r8.k
            long r6 = (long) r9
            java.util.WeakHashMap r9 = defpackage.tc3.a
            r5.postOnAnimationDelayed(r10, r6)
            goto L7a
        L75:
            a5 r9 = r8.k
            r9.run()
        L7a:
            r8.s = r3
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
