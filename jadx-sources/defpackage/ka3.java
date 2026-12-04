package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ka3 {
    public static final byte[] a;
    public static final xu0 b = f00.W(new String[0]);
    public static final ae2 c;
    public static final bv1 d;
    public static final TimeZone e;
    public static final gh2 f;
    public static final String g;

    /* JADX WARN: Code restructure failed: missing block: B:63:0x012f, code lost:
    
        continue;
     */
    static {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka3.<clinit>():void");
    }

    public static final boolean a(sw0 sw0Var, sw0 sw0Var2) {
        sw0Var.getClass();
        sw0Var2.getClass();
        return a21.h(sw0Var.e, sw0Var2.e) && sw0Var.f == sw0Var2.f && a21.h(sw0Var.b, sw0Var2.b);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            w82.d("timeout".concat(" < 0"));
            return 0;
        }
        if (timeUnit == null) {
            w82.r("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            ya.f("timeout".concat(" too large."));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        ya.f("timeout".concat(" too small."));
        return 0;
    }

    public static final void c(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!a21.h(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (yx2.E0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(String str, char c2, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int g(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return f(str, c2, i, i2);
    }

    public static final String h(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(xi2 xi2Var) {
        String c2 = xi2Var.n.c("Content-Length");
        if (c2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(c2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(vs.P(Arrays.copyOf(objArr2, objArr2.length)));
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (a21.o(charAt, 31) <= 0 || a21.o(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(int i, int i2, String str) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(int i, int i2, String str) {
        int i3 = i2 - 1;
        if (i3 >= i) {
            while (true) {
                char charAt = str.charAt(i3);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        return null;
    }

    public static final boolean p(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        if ('a' <= c2 && 'f' >= c2) {
            return c2 - 'W';
        }
        if ('A' <= c2 && 'F' >= c2) {
            return c2 - '7';
        }
        return -1;
    }

    public static final Charset r(uk ukVar, Charset charset) {
        ukVar.getClass();
        charset.getClass();
        int x = ukVar.x(d);
        if (x == -1) {
            return charset;
        }
        if (x == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (x == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (x == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (x == 3) {
            Charset charset5 = zo.a;
            Charset charset6 = zo.e;
            if (charset6 != null) {
                return charset6;
            }
            Charset forName = Charset.forName("UTF-32BE");
            forName.getClass();
            zo.e = forName;
            return forName;
        }
        if (x != 4) {
            throw new AssertionError();
        }
        Charset charset7 = zo.a;
        Charset charset8 = zo.d;
        if (charset8 != null) {
            return charset8;
        }
        Charset forName2 = Charset.forName("UTF-32LE");
        forName2.getClass();
        zo.d = forName2;
        return forName2;
    }

    public static final int s(uk ukVar) {
        ukVar.getClass();
        return (ukVar.readByte() & 255) | ((ukVar.readByte() & 255) << 16) | ((ukVar.readByte() & 255) << 8);
    }

    public static final boolean t(vt2 vt2Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long nanoTime = System.nanoTime();
        long c2 = vt2Var.timeout().e() ? vt2Var.timeout().c() - nanoTime : Long.MAX_VALUE;
        vt2Var.timeout().d(Math.min(c2, timeUnit.toNanos(i)) + nanoTime);
        try {
            ik ikVar = new ik();
            while (vt2Var.read(ikVar, 8192L) != -1) {
                ikVar.b();
            }
            if (c2 == Long.MAX_VALUE) {
                vt2Var.timeout().a();
                return true;
            }
            vt2Var.timeout().d(nanoTime + c2);
            return true;
        } catch (InterruptedIOException unused) {
            if (c2 == Long.MAX_VALUE) {
                vt2Var.timeout().a();
                return false;
            }
            vt2Var.timeout().d(nanoTime + c2);
            return false;
        } catch (Throwable th) {
            if (c2 == Long.MAX_VALUE) {
                vt2Var.timeout().a();
            } else {
                vt2Var.timeout().d(nanoTime + c2);
            }
            throw th;
        }
    }

    public static final xu0 u(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tu0 tu0Var = (tu0) it.next();
            nl nlVar = tu0Var.b;
            nl nlVar2 = tu0Var.c;
            String k = nlVar.k();
            String k2 = nlVar2.k();
            arrayList.add(k);
            arrayList.add(yx2.f1(k2).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new xu0((String[]) array);
        }
        ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String v(defpackage.sw0 r4, boolean r5) {
        /*
            r4.getClass()
            int r0 = r4.f
            java.lang.String r1 = r4.e
            java.lang.String r2 = ":"
            boolean r2 = defpackage.yx2.F0(r1, r2)
            if (r2 == 0) goto L22
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "["
            r2.<init>(r3)
            r2.append(r1)
            r1 = 93
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L22:
            if (r5 != 0) goto L53
            java.lang.String r4 = r4.b
            r4.getClass()
            int r5 = r4.hashCode()
            r2 = 3213448(0x310888, float:4.503E-39)
            if (r5 == r2) goto L43
            r2 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r5 == r2) goto L38
            goto L4e
        L38:
            java.lang.String r5 = "https"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4e
            r4 = 443(0x1bb, float:6.21E-43)
            goto L4f
        L43:
            java.lang.String r5 = "http"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4e
            r4 = 80
            goto L4f
        L4e:
            r4 = -1
        L4f:
            if (r0 == r4) goto L52
            goto L53
        L52:
            return r1
        L53:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            r5 = 58
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka3.v(sw0, boolean):java.lang.String");
    }

    public static final List w(List list) {
        list.getClass();
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    public static final int x(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final void y(IOException iOException, List list) {
        iOException.getClass();
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f73.b(iOException, (Exception) it.next());
        }
    }
}
