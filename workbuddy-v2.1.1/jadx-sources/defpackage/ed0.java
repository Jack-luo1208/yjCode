package defpackage;

import android.graphics.ColorSpace;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.HeifExifUtil;
import com.facebook.imageutils.ImageMetaData;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.WebpUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ed0 implements Closeable {
    public final j10 h;
    public ql p;
    public ColorSpace q;
    public String r;
    public gy0 i = gy0.c;
    public int j = -1;
    public int k = 0;
    public int l = -1;
    public int m = -1;
    public int n = 1;
    public int o = -1;
    public final HashMap s = new HashMap();

    public ed0(j10 j10Var) {
        if (j10.D(j10Var)) {
            this.h = j10Var.clone();
        } else {
            w82.a();
            throw null;
        }
    }

    public static boolean D(ed0 ed0Var) {
        return ed0Var.j >= 0 && ed0Var.l >= 0 && ed0Var.m >= 0;
    }

    public static boolean K(ed0 ed0Var) {
        return ed0Var != null && ed0Var.J();
    }

    public static ed0 b(ed0 ed0Var) {
        ed0 ed0Var2 = null;
        if (ed0Var == null) {
            return null;
        }
        j10 m = j10.m(ed0Var.h);
        if (m != null) {
            try {
                ed0Var2 = new ed0(m);
            } catch (Throwable th) {
                m.close();
                throw th;
            }
        }
        j10.n(m);
        if (ed0Var2 != null) {
            ed0Var2.m(ed0Var);
        }
        return ed0Var2;
    }

    public static void j(ed0 ed0Var) {
        if (ed0Var != null) {
            ed0Var.close();
        }
    }

    public final synchronized boolean J() {
        return j10.D(this.h);
    }

    public final void L() {
        if (this.l < 0 || this.m < 0) {
            y();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        j10.n(this.h);
    }

    public final void m(ed0 ed0Var) {
        ed0Var.L();
        this.i = ed0Var.i;
        ed0Var.L();
        this.l = ed0Var.l;
        ed0Var.L();
        this.m = ed0Var.m;
        ed0Var.L();
        this.j = ed0Var.j;
        ed0Var.L();
        this.k = ed0Var.k;
        this.n = ed0Var.n;
        this.o = ed0Var.u();
        this.p = ed0Var.p;
        ed0Var.L();
        this.q = ed0Var.q;
        HashMap hashMap = ed0Var.s;
        if (hashMap == null) {
            return;
        }
        this.s.putAll(hashMap);
    }

    public final String n() {
        j10 m = j10.m(this.h);
        if (m == null) {
            return "";
        }
        int min = Math.min(u(), 10);
        byte[] bArr = new byte[min];
        try {
            ((zl1) m.u()).m(0, 0, min, bArr);
            m.close();
            StringBuilder sb = new StringBuilder(min * 2);
            for (int i = 0; i < min; i++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i])));
            }
            return sb.toString();
        } catch (Throwable th) {
            m.close();
            throw th;
        }
    }

    public final InputStream r() {
        j10 m = j10.m(this.h);
        if (m == null) {
            return null;
        }
        try {
            return new jy1((zl1) m.u());
        } finally {
            m.close();
        }
    }

    public final int u() {
        j10 j10Var = this.h;
        if (j10Var == null) {
            return this.o;
        }
        j10Var.u();
        return ((zl1) j10Var.u()).n();
    }

    public final void y() {
        InputStream r = r();
        Lazy lazy = hy0.d;
        r.getClass();
        Pair<Integer, Integer> pair = null;
        InputStream inputStream = null;
        try {
            gy0 p = zk2.p(r);
            this.i = p;
            gy0 gy0Var = z10.a;
            p.getClass();
            if (p == z10.f || p == z10.g || p == z10.h || p == z10.i || p == z10.j) {
                InputStream r2 = r();
                if (r2 != null && (pair = WebpUtil.getSize(r2)) != null) {
                    this.l = ((Integer) pair.h).intValue();
                    this.m = ((Integer) pair.i).intValue();
                }
            } else {
                try {
                    inputStream = r();
                    ImageMetaData decodeDimensionsAndColorSpace = BitmapUtil.decodeDimensionsAndColorSpace(inputStream);
                    this.q = decodeDimensionsAndColorSpace.getColorSpace();
                    Pair<Integer, Integer> dimensions = decodeDimensionsAndColorSpace.getDimensions();
                    if (dimensions != null) {
                        this.l = ((Integer) dimensions.h).intValue();
                        this.m = ((Integer) dimensions.i).intValue();
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    pair = decodeDimensionsAndColorSpace.getDimensions();
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            }
            if (p == z10.a && this.j == -1) {
                if (pair != null) {
                    int orientation = JfifUtil.getOrientation(r());
                    this.k = orientation;
                    this.j = JfifUtil.getAutoRotateAngleFromOrientation(orientation);
                    return;
                }
                return;
            }
            if (p == z10.k && this.j == -1) {
                int orientation2 = HeifExifUtil.getOrientation(r());
                this.k = orientation2;
                this.j = JfifUtil.getAutoRotateAngleFromOrientation(orientation2);
            } else if (this.j == -1) {
                this.j = 0;
            }
        } catch (IOException e) {
            zk2.B(e);
            throw null;
        }
    }
}
