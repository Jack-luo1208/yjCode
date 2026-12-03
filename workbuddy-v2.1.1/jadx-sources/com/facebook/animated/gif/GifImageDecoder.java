package com.facebook.animated.gif;

import android.graphics.Bitmap;
import defpackage.dy0;
import defpackage.ed0;
import defpackage.ey0;
import defpackage.fr0;
import defpackage.gs;
import defpackage.hs;
import defpackage.hz0;
import defpackage.is2;
import defpackage.j10;
import defpackage.k5;
import defpackage.px1;
import defpackage.ra3;
import defpackage.wg0;
import defpackage.xl1;
import defpackage.zl1;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/animated/gif/GifImageDecoder;", "Ley0;", "Lpx1;", "platformBitmapFactory", "", "isNewRenderImplementation", "downscaleFrameToDrawableDimensions", "treatAnimatedImagesAsStateful", "<init>", "(Lpx1;ZZZ)V", "animated-gif_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GifImageDecoder implements ey0 {
    public final boolean a;

    public GifImageDecoder(px1 px1Var, boolean z, boolean z2, boolean z3) {
        px1Var.getClass();
        this.a = z3;
        new is2(z2);
    }

    public /* synthetic */ GifImageDecoder(px1 px1Var, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(px1Var, z, z2, (i & 8) != 0 ? true : z3);
    }

    @Override // defpackage.ey0
    public final hs a(ed0 ed0Var, int i, hz0 hz0Var, dy0 dy0Var) {
        ByteBuffer j;
        long y;
        GifImage b;
        ed0Var.getClass();
        dy0Var.getClass();
        j10 m = j10.m(ed0Var.h);
        m.getClass();
        try {
            ra3 O = fr0.O(ed0Var);
            if (!O.j) {
                wg0.t("GifImageDecoder", "Image validation failed: " + ((String) O.i));
                throw new UnsupportedOperationException("Invalid image: " + ((String) O.i));
            }
            zl1 zl1Var = (zl1) m.u();
            synchronized (zl1Var) {
                zl1Var.i.getClass();
                j10 j10Var = zl1Var.i;
                j10Var.getClass();
                j = ((xl1) j10Var.u()).j();
            }
            if (j != null) {
                b = GifImage.a(j, dy0Var);
            } else {
                synchronized (zl1Var) {
                    zl1Var.b();
                    zl1Var.i.getClass();
                    j10 j10Var2 = zl1Var.i;
                    j10Var2.getClass();
                    y = ((xl1) j10Var2.u()).y();
                }
                b = GifImage.b(y, zl1Var.n(), dy0Var);
            }
            String str = ed0Var.r;
            Bitmap.Config config = dy0Var.b;
            config.getClass();
            gs b2 = b(str, dy0Var, b, config);
            m.close();
            return b2;
        } finally {
        }
    }

    public final gs b(String str, dy0 dy0Var, GifImage gifImage, Bitmap.Config config) {
        dy0Var.getClass();
        config.getClass();
        if (str == null) {
            System.identityHashCode(gifImage);
        }
        System.nanoTime();
        k5 k5Var = new k5(gifImage);
        k5Var.b = null;
        k5Var.c = null;
        k5Var.d = str;
        try {
            k5 k5Var2 = new k5(k5Var);
            j10.n(k5Var.b);
            k5Var.b = null;
            j10.r(k5Var.c);
            k5Var.c = null;
            gs gsVar = new gs();
            gsVar.k = k5Var2;
            gsVar.l = this.a;
            System.nanoTime();
            return gsVar;
        } catch (Throwable th) {
            j10.n(k5Var.b);
            k5Var.b = null;
            j10.r(k5Var.c);
            k5Var.c = null;
            throw th;
        }
    }
}
