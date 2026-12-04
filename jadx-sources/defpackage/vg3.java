package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vg3 implements View.OnApplyWindowInsetsListener {
    public final tg3 a;
    public wh3 b;

    public vg3(View view, tg3 tg3Var) {
        wh3 wh3Var;
        this.a = tg3Var;
        WeakHashMap weakHashMap = tc3.a;
        wh3 a = mc3.a(view);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            wh3Var = (i >= 36 ? new ih3(a) : i >= 35 ? new hh3(a) : i >= 34 ? new gh3(a) : i >= 31 ? new fh3(a) : i >= 30 ? new eh3(a) : i >= 29 ? new dh3(a) : new bh3(a)).b();
        } else {
            wh3Var = null;
        }
        this.b = wh3Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = wh3.g(view, windowInsets);
            return wg3.i(view, windowInsets);
        }
        wh3 g = wh3.g(view, windowInsets);
        sh3 sh3Var = g.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = tc3.a;
            this.b = mc3.a(view);
        }
        if (this.b == null) {
            this.b = g;
            return wg3.i(view, windowInsets);
        }
        tg3 j = wg3.j(view);
        if (j != null && Objects.equals(j.mDispachedInsets, g)) {
            return wg3.i(view, windowInsets);
        }
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        wh3 wh3Var = this.b;
        int i = 1;
        while (i <= 512) {
            m01 h = sh3Var.h(i);
            m01 h2 = wh3Var.a.h(i);
            int i2 = h.a;
            int i3 = h.d;
            int i4 = h.c;
            int i5 = h.b;
            int i6 = h2.a;
            int i7 = h2.d;
            int i8 = h2.c;
            int i9 = h2.b;
            if (i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7) {
                iArr = iArr2;
                z = true;
            } else {
                iArr = iArr2;
                z = false;
            }
            if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                if (z) {
                    iArr[0] = iArr[0] | i;
                } else {
                    iArr3[0] = iArr3[0] | i;
                }
            }
            i <<= 1;
            iArr2 = iArr;
        }
        int i10 = iArr2[0];
        int i11 = iArr3[0];
        int i12 = i10 | i11;
        if (i12 == 0) {
            this.b = g;
            return wg3.i(view, windowInsets);
        }
        wh3 wh3Var2 = this.b;
        ah3 ah3Var = new ah3(i12, (i10 & 8) != 0 ? wg3.e : (i11 & 8) != 0 ? wg3.f : (i10 & 519) != 0 ? wg3.g : (i11 & 519) != 0 ? wg3.h : null, (i12 & 8) != 0 ? 160L : 250L);
        ah3Var.a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(ah3Var.a.a());
        m01 h3 = sh3Var.h(i12);
        m01 h4 = wh3Var2.a.h(i12);
        int min = Math.min(h3.a, h4.a);
        int i13 = h3.b;
        int i14 = h4.b;
        int min2 = Math.min(i13, i14);
        int i15 = h3.c;
        int i16 = h4.c;
        int min3 = Math.min(i15, i16);
        int i17 = h3.d;
        int i18 = h4.d;
        sg3 sg3Var = new sg3(m01.b(min, min2, min3, Math.min(i17, i18)), m01.b(Math.max(h3.a, h4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)));
        wg3.f(view, ah3Var, g, false);
        duration.addUpdateListener(new ug3(ah3Var, g, wh3Var2, i12, view));
        duration.addListener(new g53(ah3Var, view, 2));
        vu1.a(view, new lo(view, ah3Var, sg3Var, duration));
        this.b = g;
        return wg3.i(view, windowInsets);
    }
}
