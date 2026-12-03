package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class nb0 implements x3, pj, a31, sx1, js, he2 {
    public static final nb0 i = new nb0(1);
    public static final nb0 j = new nb0(2);
    public static final nb0 k = new nb0(3);
    public static final nb0 l = new nb0(4);
    public static final nb0 m = new nb0(5);
    public static final nb0 n = new nb0(6);
    public static final nb0 o = new nb0(7);
    public static final nb0 p = new nb0(8);
    public static final nb0 q = new nb0(9);
    public static final nb0 r = new nb0(10);
    public static final nb0 s = new nb0(11);
    public static final nb0 t = new nb0(12);
    public final /* synthetic */ int h;

    public /* synthetic */ nb0(int i2) {
        this.h = i2;
    }

    public nb0(RecyclerView recyclerView) {
        this.h = 27;
    }

    public nb0(vt1 vt1Var) {
        this.h = 24;
        vt1Var.getClass();
    }

    public static final String e(Uri uri) {
        String uri2 = uri.toString();
        uri2.getClass();
        return uri2.length() > 30 ? uri2.substring(0, 30).concat("...") : uri2;
    }

    public static String h(String str, int i2, int i3, String str2, int i4) {
        int i5 = (i4 & 1) != 0 ? 0 : i2;
        int length = (i4 & 2) != 0 ? str.length() : i3;
        boolean z = (i4 & 8) == 0;
        boolean z2 = (i4 & 16) == 0;
        boolean z3 = (i4 & 32) == 0;
        boolean z4 = (i4 & 64) == 0;
        str.getClass();
        int i6 = i5;
        while (i6 < length) {
            int codePointAt = str.codePointAt(i6);
            int i7 = 128;
            int i8 = 32;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z4) || yx2.E0(str2, (char) codePointAt) || ((codePointAt == 37 && (!z || (z2 && !p(i6, length, str)))) || (codePointAt == 43 && z3)))) {
                ik ikVar = new ik();
                ikVar.T(i5, i6, str);
                ik ikVar2 = null;
                while (i6 < length) {
                    int codePointAt2 = str.codePointAt(i6);
                    if (!z || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z3) {
                            ikVar.U(z ? "+" : "%2B");
                        } else if (codePointAt2 < i8 || codePointAt2 == 127 || ((codePointAt2 >= i7 && !z4) || yx2.E0(str2, (char) codePointAt2) || (codePointAt2 == 37 && (!z || (z2 && !p(i6, length, str)))))) {
                            if (ikVar2 == null) {
                                ikVar2 = new ik();
                            }
                            ikVar2.V(codePointAt2);
                            while (!ikVar2.q()) {
                                byte readByte = ikVar2.readByte();
                                ikVar.O(37);
                                char[] cArr = sw0.j;
                                ikVar.O(cArr[((readByte & 255) >> 4) & 15]);
                                ikVar.O(cArr[readByte & 15]);
                            }
                        } else {
                            ikVar.V(codePointAt2);
                        }
                    }
                    i6 += Character.charCount(codePointAt2);
                    i7 = 128;
                    i8 = 32;
                }
                return ikVar.K();
            }
            i6 += Character.charCount(codePointAt);
        }
        return str.substring(i5, length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x007a, code lost:
    
        r6 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.nl i(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb0.i(java.lang.String):nl");
    }

    public static nl j(String str) {
        if (str.length() % 2 != 0) {
            ya.f("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (a21.c(str.charAt(i3 + 1)) + (a21.c(str.charAt(i3)) << 4));
        }
        return new nl(bArr);
    }

    public static int l(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode == 3213448) {
            return str.equals("http") ? 80 : -1;
        }
        if (hashCode == 99617003 && str.equals("https")) {
            return WorkletsWebSocket.DEFAULT_TLS_PORT;
        }
        return -1;
    }

    public static nl m(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(zo.a);
        bytes.getClass();
        nl nlVar = new nl(bytes);
        nlVar.j = str;
        return nlVar;
    }

    public static qi1 n(int i2) {
        switch (i2) {
            case 0:
                return qi1.j;
            case 1:
                return qi1.l;
            case 2:
                return qi1.k;
            case 3:
                return qi1.m;
            case 4:
                return qi1.n;
            case BinaryTag.DOUBLE /* 5 */:
                return qi1.o;
            case BinaryTag.LIST /* 6 */:
                return qi1.p;
            case BinaryTag.MAP /* 7 */:
                return qi1.q;
            case 8:
                return qi1.i;
            case 9:
                return qi1.t;
            case 10:
                return qi1.s;
            case 11:
                return qi1.r;
            default:
                ya.i(jv1.d(i2, "Unknown spacing type: "));
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean o(defpackage.fc0 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb0.o(fc0, android.text.Editable, int, int, boolean):boolean");
    }

    public static boolean p(int i2, int i3, String str) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && ka3.q(str.charAt(i2 + 1)) != -1 && ka3.q(str.charAt(i4)) != -1;
    }

    public static nl q(byte[] bArr) {
        nl nlVar = nl.k;
        int length = bArr.length;
        f00.m(bArr.length, 0L, length);
        tx2.s(length, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, length);
        copyOfRange.getClass();
        return new nl(copyOfRange);
    }

    public static String r(int i2, int i3, int i4, String str) {
        int i5;
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        boolean z = (i4 & 4) == 0;
        str.getClass();
        int i6 = i2;
        while (i6 < i3) {
            char charAt = str.charAt(i6);
            if (charAt == '%' || (charAt == '+' && z)) {
                ik ikVar = new ik();
                ikVar.T(i2, i6, str);
                while (i6 < i3) {
                    int codePointAt = str.codePointAt(i6);
                    if (codePointAt != 37 || (i5 = i6 + 2) >= i3) {
                        if (codePointAt == 43 && z) {
                            ikVar.O(32);
                            i6++;
                        }
                        ikVar.V(codePointAt);
                        i6 += Character.charCount(codePointAt);
                    } else {
                        int q2 = ka3.q(str.charAt(i6 + 1));
                        int q3 = ka3.q(str.charAt(i5));
                        if (q2 != -1 && q3 != -1) {
                            ikVar.O((q2 << 4) + q3);
                            i6 = Character.charCount(codePointAt) + i5;
                        }
                        ikVar.V(codePointAt);
                        i6 += Character.charCount(codePointAt);
                    }
                }
                return ikVar.K();
            }
            i6++;
        }
        return str.substring(i2, i3);
    }

    public static ArrayList t(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int J0 = yx2.J0(str, '&', i2, 4);
            if (J0 == -1) {
                J0 = str.length();
            }
            int J02 = yx2.J0(str, '=', i2, 4);
            if (J02 == -1 || J02 > J0) {
                arrayList.add(str.substring(i2, J0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i2, J02));
                arrayList.add(str.substring(J02 + 1, J0));
            }
            i2 = J0 + 1;
        }
        return arrayList;
    }

    public static void u(StringBuilder sb, List list) {
        list.getClass();
        x01 Y = a21.Y(a21.d0(0, list.size()), 2);
        int i2 = Y.h;
        int i3 = Y.i;
        int i4 = Y.j;
        if (i4 >= 0) {
            if (i2 > i3) {
                return;
            }
        } else if (i2 < i3) {
            return;
        }
        while (true) {
            String str = (String) list.get(i2);
            String str2 = (String) list.get(i2 + 1);
            if (i2 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i2 == i3) {
                return;
            } else {
                i2 += i4;
            }
        }
    }

    @Override // defpackage.x3
    public Collection a(rn1 rn1Var) {
        return zc0.h;
    }

    @Override // defpackage.x3
    public Collection b(gp1 gp1Var, rn1 rn1Var) {
        gp1Var.getClass();
        rn1Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.x3
    public Collection c(rn1 rn1Var) {
        return zc0.h;
    }

    @Override // defpackage.x3
    public Collection d(rn1 rn1Var) {
        rn1Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.js
    public void f() {
    }

    public float g(float f) {
        return 1.0f;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.STRING;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.DOUBLE_ARRAY;
            case BinaryTag.LIST /* 6 */:
                return gj2.LONG;
            default:
                return gj2.STRING;
        }
    }

    @Override // defpackage.he2, defpackage.wa3
    public ed1 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // defpackage.js
    public void k(mr2 mr2Var, Throwable th) {
        Object a = mr2Var.a();
        wg0.r(j10.class, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(mr2Var)), a == null ? null : a.getClass().getName());
    }

    @Override // defpackage.sx1
    public boolean l0(rn1 rn1Var, t50 t50Var) {
        rn1Var.getClass();
        return !t50Var.getAnnotations().b(tx1.a);
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        WritableArray writableArray = null;
        switch (this.h) {
            case 4:
                Uri uri = (Uri) obj;
                if (uri == null) {
                    return null;
                }
                String uri2 = uri.toString();
                uri2.getClass();
                return uri2;
            case BinaryTag.DOUBLE /* 5 */:
                double[] dArr = (double[]) obj;
                if (dArr != null) {
                    writableArray = Arguments.createArray();
                    for (double d : dArr) {
                        writableArray.pushDouble(d);
                    }
                }
                return writableArray;
            case BinaryTag.LIST /* 6 */:
                if (((Long) obj) != null) {
                    return Double.valueOf(r5.longValue());
                }
                return null;
            default:
                URL url = (URL) obj;
                if (url == null) {
                    return null;
                }
                String url2 = url.toString();
                url2.getClass();
                return url2;
        }
    }

    @Override // defpackage.pj
    public Rect z(Activity activity) {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            invoke.getClass();
            return new Rect((Rect) invoke);
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            pj.a.getClass();
            Log.w(oj.b, e);
            return h10.k.z(activity);
        }
    }
}
