package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.animated.gif.GifImage;
import com.facebook.common.time.RealtimeSinceBootClock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b10 implements k90 {
    public final e5 h;
    public final y83 i;
    public final gq2 j;
    public final RealtimeSinceBootClock k;
    public final px1 l;
    public final ky m;
    public final e10 n;
    public final e10 o;
    public final e10 p;
    public final e10 q;
    public final boolean r;
    public final boolean s;

    public b10(tw2 tw2Var, y83 y83Var, gq2 gq2Var, RealtimeSinceBootClock realtimeSinceBootClock, px1 px1Var, ky kyVar, h5 h5Var, h5 h5Var2, e10 e10Var, e10 e10Var2, e10 e10Var3, e10 e10Var4, boolean z, boolean z2) {
        tw2Var.getClass();
        this.h = tw2Var;
        this.i = y83Var;
        this.j = gq2Var;
        this.k = realtimeSinceBootClock;
        this.l = px1Var;
        this.m = kyVar;
        this.n = e10Var;
        this.o = e10Var2;
        this.p = e10Var3;
        this.q = e10Var4;
        this.r = z;
        this.s = z2;
    }

    public final l a(k5 k5Var) {
        return new l(new w5(k5Var.hashCode(), false), this.m);
    }

    @Override // defpackage.k90
    public final boolean e(hs hsVar) {
        return hsVar instanceof gs;
    }

    @Override // defpackage.k90
    public final Drawable f(hs hsVar) {
        GifImage gifImage;
        k5 k5Var;
        qh qhVar;
        d10 d10Var;
        rh rhVar = null;
        if (!(hsVar instanceof gs)) {
            return null;
        }
        gs gsVar = (gs) hsVar;
        synchronized (gsVar) {
            k5 k5Var2 = gsVar.k;
            gifImage = k5Var2 == null ? null : k5Var2.a;
        }
        synchronized (gsVar) {
            k5Var = gsVar.k;
        }
        k5Var.getClass();
        Bitmap.Config config = gifImage != null ? gifImage.a : null;
        e10 e10Var = this.n;
        GifImage gifImage2 = k5Var.a;
        gifImage2.getClass();
        d5 a = this.h.a(k5Var, new Rect(0, 0, gifImage2.k(), gifImage2.h()));
        tw2 tw2Var = new tw2(6, a);
        Integer num = 2;
        int intValue = num.intValue();
        int i = 23;
        if (intValue == 0) {
            qhVar = new jj1(i);
        } else if (intValue == 1) {
            qhVar = new gr0(a(k5Var), true);
        } else if (intValue == 2) {
            qhVar = new gr0(a(k5Var), false);
        } else if (intValue != 3) {
            qhVar = new jj1(i);
        } else {
            f4 f4Var = new f4(7, false);
            f4Var.i = -1;
            qhVar = f4Var;
        }
        c5 c5Var = new c5(qhVar, a, ((Boolean) e10Var.b).booleanValue());
        Integer num2 = 3;
        int intValue2 = num2.intValue();
        if (intValue2 > 0) {
            rhVar = new il0(intValue2);
            px1 px1Var = this.l;
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            d10Var = new d10(px1Var, c5Var, config, this.j);
        } else {
            d10Var = null;
        }
        ph phVar = new ph(this.l, qhVar, tw2Var, c5Var, ((Boolean) e10Var.b).booleanValue(), ((Boolean) e10Var.b).booleanValue() ? new xq0(k5Var.d, tw2Var, c5Var, new uq0(this.l, ((Number) this.p.b).intValue(), ((Number) this.q.b).intValue(), this.r, this.s), ((Boolean) this.o.b).booleanValue()) : rhVar, d10Var);
        return new b5(new q5(phVar, phVar, this.k, this.i));
    }
}
