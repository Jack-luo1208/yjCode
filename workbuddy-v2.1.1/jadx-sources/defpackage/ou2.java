package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ou2 {
    public static final db0 p = new db0(1);
    public static final db0 q = new db0(2);
    public static final db0 r = new db0(3);
    public static final db0 s = new db0(4);
    public static final db0 t = new db0(5);
    public static final db0 u = new db0(0);
    public float a;
    public float b;
    public boolean c;
    public final gr2 d;
    public final pa3 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public pu2 m;
    public float n;
    public boolean o;

    public ou2(gr2 gr2Var, pa3 pa3Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = gr2Var;
        this.e = pa3Var;
        if (pa3Var == r || pa3Var == s || pa3Var == t) {
            this.j = 0.1f;
        } else if (pa3Var == u) {
            this.j = 0.00390625f;
        } else if (pa3Var == p || pa3Var == q) {
            this.j = 0.002f;
        } else {
            this.j = 1.0f;
        }
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.o = false;
    }

    public ou2(hm0 hm0Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new eb0(hm0Var);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.o = false;
    }

    public static z5 b() {
        ThreadLocal threadLocal = z5.i;
        if (threadLocal.get() == null) {
            threadLocal.set(new z5(new m9(3)));
        }
        return (z5) threadLocal.get();
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object, x5] */
    public final void a(float f) {
        float durationScale;
        if (this.f) {
            this.n = f;
            return;
        }
        if (this.m == null) {
            this.m = new pu2(f);
        }
        pu2 pu2Var = this.m;
        double d = f;
        pu2Var.i = d;
        double d2 = (float) d;
        if (d2 > this.g) {
            w82.t("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d2 < this.h) {
            w82.t("Final position of the spring cannot be less than the min value.");
            return;
        }
        double abs = Math.abs(this.j * 0.75f);
        pu2Var.d = abs;
        pu2Var.e = abs * 62.5d;
        m9 m9Var = b().e;
        m9Var.getClass();
        if (Thread.currentThread() != ((Looper) m9Var.j).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.M(this.d);
        }
        float f2 = this.b;
        if (f2 > this.g || f2 < this.h) {
            ya.i("Starting value need to be in between min value and max value");
            return;
        }
        z5 b = b();
        ArrayList arrayList = b.b;
        if (arrayList.size() == 0) {
            ((Choreographer) b.e.i).postFrameCallback(new y5(b.d, 0));
            if (Build.VERSION.SDK_INT >= 33) {
                durationScale = ValueAnimator.getDurationScale();
                b.g = durationScale;
                if (b.h == null) {
                    b.h = new m9(2, b);
                }
                final m9 m9Var2 = b.h;
                if (((x5) m9Var2.i) == null) {
                    ?? r1 = new ValueAnimator.DurationScaleChangeListener() { // from class: x5
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f3) {
                            ((z5) m9.this.j).g = f3;
                        }
                    };
                    m9Var2.i = r1;
                    ValueAnimator.registerDurationScaleChangeListener(r1);
                }
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void c(float f) {
        ArrayList arrayList;
        this.e.u0(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                j53 j53Var = (j53) arrayList.get(i);
                float f2 = this.b;
                r53 r53Var = j53Var.h;
                long max = Math.max(-1L, Math.min(r53Var.F + 1, Math.round(f2)));
                r53Var.G(max, j53Var.a);
                j53Var.a = max;
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void d() {
        if (this.m.b <= 0.0d) {
            w82.t("Spring animations can only come to an end when there is damping");
            return;
        }
        m9 m9Var = b().e;
        m9Var.getClass();
        if (Thread.currentThread() != ((Looper) m9Var.j).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f) {
            this.o = true;
        }
    }
}
