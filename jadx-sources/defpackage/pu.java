package defpackage;

import com.squareup.zstd.okio.OkioZstd;
import java.io.IOException;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pu implements i11 {
    public static final pu b = new pu(0);
    public static final pu c = new pu(1);
    public final /* synthetic */ int a;

    public /* synthetic */ pu(int i) {
        this.a = i;
    }

    @Override // defpackage.i11
    public final xi2 a(zd2 zd2Var) {
        yi2 yi2Var;
        rd2 rd2Var;
        switch (this.a) {
            case 0:
                vd2 vd2Var = zd2Var.b;
                synchronized (vd2Var) {
                    try {
                        if (!vd2Var.r) {
                            throw new IllegalStateException("released");
                        }
                        if (vd2Var.q) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (vd2Var.p) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hf0 hf0Var = vd2Var.l;
                hf0Var.getClass();
                vt1 vt1Var = vd2Var.v;
                vt1Var.getClass();
                try {
                    c5 c5Var = new c5(vd2Var, hf0Var, hf0Var.a(zd2Var.g, zd2Var.h, zd2Var.i, vt1Var.m, !a21.h((String) zd2Var.f.k, "GET")).j(vt1Var, zd2Var));
                    vd2Var.o = c5Var;
                    vd2Var.t = c5Var;
                    synchronized (vd2Var) {
                        vd2Var.p = true;
                        vd2Var.q = true;
                    }
                    if (!vd2Var.s) {
                        return zd2.a(zd2Var, 0, c5Var, null, 61).b(zd2Var.f);
                    }
                    ya.t("Canceled");
                    return null;
                } catch (IOException e) {
                    hf0Var.b(e);
                    throw new mk2(e);
                } catch (mk2 e2) {
                    hf0Var.b(e2.h);
                    throw e2;
                }
            default:
                c9 c9Var = zd2Var.f;
                if (((xu0) c9Var.l).c("Accept-Encoding") == null) {
                    i30 x = c9Var.x();
                    x.j("Accept-Encoding", "zstd, br, gzip");
                    c9Var = x.b();
                }
                xi2 b2 = zd2Var.b(c9Var);
                if (!qw0.a(b2) || (yi2Var = b2.o) == null) {
                    return b2;
                }
                String c2 = b2.n.c("Content-Encoding");
                String str = c2 != null ? c2 : null;
                if (str == null) {
                    return b2;
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int hashCode = lowerCase.hashCode();
                if (hashCode != 3152) {
                    if (hashCode != 3189082) {
                        if (hashCode != 3748713 || !lowerCase.equals("zstd")) {
                            return b2;
                        }
                        vt2 zstdDecompress = OkioZstd.zstdDecompress(yi2Var.r());
                        zstdDecompress.getClass();
                        rd2Var = new rd2(zstdDecompress);
                    } else {
                        if (!lowerCase.equals("gzip")) {
                            return b2;
                        }
                        rd2Var = new rd2(new lu0(yi2Var.r()));
                    }
                } else {
                    if (!lowerCase.equals("br")) {
                        return b2;
                    }
                    rd2Var = new rd2(zk2.I(new ak(yi2Var.r().e())));
                }
                wi2 m = b2.m();
                m.f.h("Content-Encoding");
                m.f.h("Content-Length");
                m.g = new ae2(rd2Var, yi2Var.n(), -1L);
                return m.a();
        }
    }
}
