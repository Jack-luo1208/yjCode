package okhttp3.internal.publicsuffix;

import defpackage.a21;
import defpackage.bq2;
import defpackage.f00;
import defpackage.ls1;
import defpackage.lu0;
import defpackage.ox1;
import defpackage.pc;
import defpackage.rd2;
import defpackage.us;
import defpackage.w82;
import defpackage.ya;
import defpackage.yx2;
import defpackage.zc0;
import defpackage.zk2;
import defpackage.zp2;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "ls1", "okhttp"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = zk2.w("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List Y0 = yx2.Y0(str, new char[]{'.'}, 6);
        return a21.h((String) us.q0(Y0), "") ? us.f0(Y0) : Y0;
    }

    public final String a(String str) {
        String str2;
        String str3;
        String str4;
        List list;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List c = c(unicode);
        List list2 = zc0.h;
        int i = 0;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        ox1 ox1Var = ox1.a;
                        ox1.a.getClass();
                        ox1.i("Failed to read public suffix list", 5, e2);
                        if (z) {
                        }
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.c == null) {
            w82.r("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size3 = c.size();
        byte[][] bArr = new byte[size3][];
        for (int i2 = 0; i2 < size3; i2++) {
            String str5 = (String) c.get(i2);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            if (str5 == null) {
                ya.v("null cannot be cast to non-null type java.lang.String");
                return null;
            }
            byte[] bytes = str5.getBytes(charset);
            bytes.getClass();
            bArr[i2] = bytes;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                str2 = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                a21.Z("publicSuffixListBytes");
                throw null;
            }
            str2 = ls1.k(bArr2, bArr, i3);
            if (str2 != null) {
                break;
            }
            i3++;
        }
        if (size3 > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i4 = 0; i4 < length; i4++) {
                bArr3[i4] = e;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    a21.Z("publicSuffixListBytes");
                    throw null;
                }
                str3 = ls1.k(bArr4, bArr3, i4);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            int i5 = size3 - 1;
            for (int i6 = 0; i6 < i5; i6++) {
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    a21.Z("publicSuffixExceptionListBytes");
                    throw null;
                }
                str4 = ls1.k(bArr5, bArr, i6);
                if (str4 != null) {
                    break;
                }
            }
        }
        str4 = null;
        if (str4 != null) {
            list = yx2.Y0("!".concat(str4), new char[]{'.'}, 6);
        } else if (str2 == null && str3 == null) {
            list = f;
        } else {
            List Y0 = str2 != null ? yx2.Y0(str2, new char[]{'.'}, 6) : list2;
            if (str3 != null) {
                list2 = yx2.Y0(str3, new char[]{'.'}, 6);
            }
            list = Y0.size() > list2.size() ? Y0 : list2;
        }
        if (c.size() == list.size() && ((String) list.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) list.get(0)).charAt(0) == '!') {
            size = c.size();
            size2 = list.size();
        } else {
            size = c.size();
            size2 = list.size() + 1;
        }
        zp2 P = bq2.P(new pc(1, c(str)), size - size2);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : P) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            f00.f(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public final void b() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        rd2 rd2Var = new rd2(new lu0(zk2.I(resourceAsStream)));
        try {
            long readInt = rd2Var.readInt();
            rd2Var.A(readInt);
            byte[] y = rd2Var.i.y(readInt);
            long readInt2 = rd2Var.readInt();
            rd2Var.A(readInt2);
            byte[] y2 = rd2Var.i.y(readInt2);
            rd2Var.close();
            synchronized (this) {
                this.c = y;
                this.d = y2;
            }
            this.b.countDown();
        } finally {
        }
    }
}
