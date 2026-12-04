package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import defpackage.ak2;
import defpackage.am1;
import defpackage.aq1;
import defpackage.dz0;
import defpackage.ed0;
import defpackage.f4;
import defpackage.f51;
import defpackage.fz0;
import defpackage.gy0;
import defpackage.ki2;
import defpackage.ks;
import defpackage.pa3;
import defpackage.z10;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class NativeJpegTranscoder implements dz0 {
    public boolean h;
    public int i;
    public boolean j;

    public static void a(InputStream inputStream, am1 am1Var, int i, int i2, int i3) {
        aq1.v();
        aq1.l(Boolean.valueOf(i2 >= 1));
        aq1.l(Boolean.valueOf(i2 <= 16));
        aq1.l(Boolean.valueOf(i3 >= 0));
        aq1.l(Boolean.valueOf(i3 <= 100));
        fz0 fz0Var = f51.a;
        aq1.l(Boolean.valueOf(i >= 0 && i <= 270 && i % 90 == 0));
        aq1.m("no transformation requested", (i2 == 8 && i == 0) ? false : true);
        nativeTranscodeJpeg(inputStream, am1Var, i, i2, i3);
    }

    public static void g(InputStream inputStream, am1 am1Var, int i, int i2, int i3) {
        boolean z;
        aq1.v();
        aq1.l(Boolean.valueOf(i2 >= 1));
        aq1.l(Boolean.valueOf(i2 <= 16));
        aq1.l(Boolean.valueOf(i3 >= 0));
        aq1.l(Boolean.valueOf(i3 <= 100));
        fz0 fz0Var = f51.a;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        aq1.l(Boolean.valueOf(z));
        aq1.m("no transformation requested", (i2 == 8 && i == 1) ? false : true);
        nativeTranscodeJpegWithExifOrientation(inputStream, am1Var, i, i2, i3);
    }

    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3);

    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3);

    @Override // defpackage.dz0
    public final String b() {
        return "NativeJpegTranscoder";
    }

    @Override // defpackage.dz0
    public final f4 c(ed0 ed0Var, am1 am1Var, ak2 ak2Var, ki2 ki2Var, ColorSpace colorSpace) {
        Integer num = 85;
        if (ak2Var == null) {
            ak2Var = ak2.b;
        }
        int s = pa3.s(ak2Var, ki2Var, ed0Var, this.i);
        try {
            int c = f51.c(ak2Var, ki2Var, ed0Var, this.h);
            int max = Math.max(1, 8 / s);
            if (this.j) {
                c = max;
            }
            InputStream r = ed0Var.r();
            fz0 fz0Var = f51.a;
            ed0Var.L();
            if (fz0Var.contains(Integer.valueOf(ed0Var.k))) {
                int a = f51.a(ak2Var, ed0Var);
                aq1.o("Cannot transcode from null input stream!", r);
                g(r, am1Var, a, c, num.intValue());
            } else {
                int b = f51.b(ak2Var, ed0Var);
                aq1.o("Cannot transcode from null input stream!", r);
                a(r, am1Var, b, c, num.intValue());
            }
            ks.a(r);
            return new f4(s != 1 ? 0 : 1, z10.a);
        } catch (Throwable th) {
            ks.a(null);
            throw th;
        }
    }

    @Override // defpackage.dz0
    public final boolean d(gy0 gy0Var) {
        return gy0Var == z10.a;
    }

    @Override // defpackage.dz0
    public final void e(gy0 gy0Var) {
    }

    @Override // defpackage.dz0
    public final boolean f(ed0 ed0Var, ak2 ak2Var, ki2 ki2Var) {
        if (ak2Var == null) {
            ak2Var = ak2.b;
        }
        return f51.c(ak2Var, ki2Var, ed0Var, this.h) < 8;
    }
}
