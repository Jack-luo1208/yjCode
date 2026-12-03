package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wi3 {
    public static final ColorDrawable a = new ColorDrawable(0);

    public static Drawable a(Drawable drawable, kk2 kk2Var, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint = bitmapDrawable.getPaint();
            kk2Var.getClass();
            ck2 ck2Var = new ck2(resources, bitmap, paint);
            b(ck2Var, kk2Var);
            return ck2Var;
        }
        if (drawable instanceof NinePatchDrawable) {
            jk2 jk2Var = new jk2((NinePatchDrawable) drawable);
            b(jk2Var, kk2Var);
            return jk2Var;
        }
        if (!(drawable instanceof ColorDrawable)) {
            wg0.v("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        dk2 dk2Var = new dk2(((ColorDrawable) drawable).getColor());
        b(dk2Var, kk2Var);
        return dk2Var;
    }

    public static void b(bk2 bk2Var, kk2 kk2Var) {
        kk2Var.getClass();
        bk2Var.a();
        bk2Var.s(kk2Var.b);
        bk2Var.q();
        bk2Var.e();
        bk2Var.o();
        bk2Var.m(kk2Var.d);
        bk2Var.f();
    }

    public static Drawable c(Drawable drawable, kk2 kk2Var, Resources resources) {
        try {
            ir0.d0();
            if (drawable != null && kk2Var != null && kk2Var.a == 2) {
                if (!(drawable instanceof oo0)) {
                    return a(drawable, kk2Var, resources);
                }
                l90 l90Var = (oo0) drawable;
                while (true) {
                    Object n = l90Var.n();
                    if (n == l90Var || !(n instanceof l90)) {
                        break;
                    }
                    l90Var = (l90) n;
                }
                l90Var.c(a(l90Var.c(a), kk2Var, resources));
                return drawable;
            }
            return drawable;
        } finally {
            ir0.d0();
        }
    }

    public static Drawable d(Drawable drawable, kk2 kk2Var) {
        try {
            ir0.d0();
            if (drawable != null && kk2Var != null && kk2Var.a == 1) {
                hk2 hk2Var = new hk2(drawable);
                b(hk2Var, kk2Var);
                hk2Var.p = kk2Var.c;
                hk2Var.invalidateSelf();
                return hk2Var;
            }
            return drawable;
        } finally {
            ir0.d0();
        }
    }

    public static Drawable e(Drawable drawable, gm2 gm2Var) {
        ir0.d0();
        if (drawable == null || gm2Var == null) {
            ir0.d0();
            return drawable;
        }
        em2 em2Var = new em2(drawable, gm2Var);
        ir0.d0();
        return em2Var;
    }
}
