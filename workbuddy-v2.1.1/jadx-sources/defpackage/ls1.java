package defpackage;

import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.soloader.SoLoader;
import com.swmansion.reanimated.NodesManager;
import expo.modules.securestore.SecureStoreOptions;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.UnrecoverableEntryException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.KeyGenerator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ls1 implements dm1, EventDispatcher, ai2, a31, xl0, ra1, qe3, je2, xa3, cq1 {
    public static ls1 i;
    public static final ls1 j = new ls1(1);
    public static final ls1 k = new ls1(2);
    public static final ls1 l = new ls1(3);
    public static final ls1 m = new ls1(4);
    public static final ls1 n = new ls1(5);
    public static final ls1 o = new ls1(6);
    public static final ls1 p = new ls1(7);
    public static final ls1 q = new ls1(9);
    public static final ls1 r = new ls1(11);
    public final /* synthetic */ int h;

    public /* synthetic */ ls1(int i2) {
        this.h = i2;
    }

    public ls1(ms1 ms1Var) {
        this.h = 28;
    }

    public ls1(sh1 sh1Var) {
        this.h = 27;
        String str = sh1.d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public static hv1 C(String str, hv1 hv1Var) {
        String str2;
        if (str != null) {
            str2 = str.toLowerCase(Locale.ROOT);
            str2.getClass();
        } else {
            str2 = null;
        }
        if (str2 != null) {
            int hashCode = str2.hashCode();
            if (hashCode != -1217487446) {
                if (hashCode != -907680051) {
                    if (hashCode == 466743410 && str2.equals("visible")) {
                        return hv1.i;
                    }
                } else if (str2.equals("scroll")) {
                    return hv1.k;
                }
            } else if (str2.equals("hidden")) {
                return hv1.j;
            }
        }
        return hv1Var;
    }

    public static /* synthetic */ hv1 D(ls1 ls1Var, String str) {
        ls1Var.getClass();
        return C(str, hv1.i);
    }

    public static synchronized ls1 E() {
        ls1 ls1Var;
        synchronized (ls1.class) {
            try {
                if (i == null) {
                    i = new ls1(0);
                }
                ls1Var = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ls1Var;
    }

    public static LinkedHashSet F(String str, String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + '.' + str2);
        }
        return linkedHashSet;
    }

    public static LinkedHashSet G(String str, String... strArr) {
        return F("java/lang/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static LinkedHashSet H(String str, String... strArr) {
        return F("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static m30 I(ea3 ea3Var, boolean z) {
        boolean z2;
        ea3Var.getClass();
        if (ea3Var instanceof m30) {
            return (m30) ea3Var;
        }
        ea3Var.h0();
        if ((ea3Var.h0().c() instanceof h73) || (ea3Var instanceof bs1)) {
            cr c = ea3Var.h0().c();
            i73 i73Var = c instanceof i73 ? (i73) c : null;
            z2 = true;
            if (i73Var == null || i73Var.s) {
                z2 = (z && (ea3Var.h0().c() instanceof h73)) ? u73.e(ea3Var) : true ^ zk2.s(h10.s.N0(), m83.O(ea3Var), h63.v);
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            return null;
        }
        if (ea3Var instanceof wl0) {
            wl0 wl0Var = (wl0) ea3Var;
            a21.h(wl0Var.i.h0(), wl0Var.j.h0());
        }
        return new m30(m83.O(ea3Var).n0(false), z);
    }

    public static ay1 J(String str) {
        if (str == null) {
            return ay1.l;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        return ay1.valueOf(gy2.B0(upperCase, "-", "_"));
    }

    public static xt2 K(mm mmVar) {
        while (mmVar instanceof om) {
            om omVar = (om) mmVar;
            if (omVar.B() != 2) {
                break;
            }
            Collection j2 = omVar.j();
            j2.getClass();
            mmVar = (om) us.y0(j2);
            if (mmVar == null) {
                return null;
            }
        }
        return mmVar.d();
    }

    public static String L(g71 g71Var) {
        g71Var.getClass();
        if (g71Var instanceof d71) {
            return "[".concat(L(((d71) g71Var).i));
        }
        if (g71Var instanceof f71) {
            k61 k61Var = ((f71) g71Var).i;
            return k61Var != null ? k61Var.j : "V";
        }
        if (g71Var instanceof e71) {
            return st2.n(new StringBuilder("L"), ((e71) g71Var).i, ';');
        }
        ka1.a();
        return null;
    }

    public static final String k(byte[] bArr, byte[][] bArr2, int i2) {
        int i3;
        boolean z;
        int i4;
        int i5;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = (i6 + length) / 2;
            while (i7 > -1 && bArr[i7] != 10) {
                i7--;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i3 = i8 + i9;
                if (bArr[i3] == 10) {
                    break;
                }
                i9++;
            }
            int i10 = i3 - i8;
            int i11 = i2;
            boolean z2 = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z2) {
                    i4 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i11][i12];
                    byte[] bArr4 = ka3.a;
                    int i14 = b & 255;
                    z = z2;
                    i4 = i14;
                }
                byte b2 = bArr[i8 + i13];
                byte[] bArr5 = ka3.a;
                i5 = i4 - (b2 & 255);
                if (i5 != 0) {
                    break;
                }
                i13++;
                i12++;
                if (i13 == i10) {
                    break;
                }
                if (bArr2[i11].length != i12) {
                    z2 = z;
                } else {
                    if (i11 == bArr2.length - 1) {
                        break;
                    }
                    i11++;
                    i12 = -1;
                    z2 = true;
                }
            }
            if (i5 >= 0) {
                if (i5 <= 0) {
                    int i15 = i10 - i13;
                    int length2 = bArr2[i11].length - i12;
                    int length3 = bArr2.length;
                    for (int i16 = i11 + 1; i16 < length3; i16++) {
                        length2 += bArr2[i16].length;
                    }
                    if (length2 >= i15) {
                        if (length2 <= i15) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i8, i10, charset);
                        }
                    }
                }
                i6 = i3 + 1;
            }
            length = i7;
        }
        return null;
    }

    public static final void l(String str, xx1 xx1Var, MotionEvent motionEvent, ArrayList arrayList, EventDispatcher eventDispatcher) {
        int[] iArr = w21.j;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i2 = ((o43) it.next()).a;
            my1 my1Var = yx1.l;
            eventDispatcher.a(ir0.n0(str, i2, xx1Var, motionEvent, null));
        }
    }

    public static final ArrayList m(List list, zx1 zx1Var, zx1 zx1Var2, boolean z) {
        int[] iArr = w21.j;
        ArrayList arrayList = new ArrayList(list);
        if (!z) {
            boolean z2 = false;
            for (int size = list.size() - 1; -1 < size; size--) {
                View view = ((o43) list.get(size)).b;
                if (!z2 && !a21.K(view, zx1Var2) && !a21.K(view, zx1Var)) {
                    arrayList.remove(size);
                } else if (!z2 && a21.K(view, zx1Var2)) {
                    z2 = true;
                }
            }
        }
        return arrayList;
    }

    public static final boolean n(List list, zx1 zx1Var, zx1 zx1Var2) {
        int[] iArr = w21.j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o43 o43Var = (o43) it.next();
            if (a21.K(o43Var.b, zx1Var) || a21.K(o43Var.b, zx1Var2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(ay1 ay1Var) {
        ay1Var.getClass();
        return ay1Var == ay1.l || ay1Var == ay1.k;
    }

    public static boolean r(ay1 ay1Var) {
        ay1Var.getClass();
        return ay1Var == ay1.l || ay1Var == ay1.j;
    }

    public static String[] t(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static g71 v(String str) {
        k61 k61Var;
        char charAt = str.charAt(0);
        k61[] values = k61.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                k61Var = null;
                break;
            }
            k61Var = values[i2];
            if (k61Var.j.charAt(0) == charAt) {
                break;
            }
            i2++;
        }
        if (k61Var != null) {
            return new f71(k61Var);
        }
        if (charAt == 'V') {
            return new f71(null);
        }
        if (charAt == '[') {
            return new d71(v(str.substring(1)));
        }
        if (charAt == 'L') {
            yx2.H0(str, ';');
        }
        return new e71(str.substring(1, str.length() - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x0273, code lost:
    
        if (r14 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0278, code lost:
    
        if (r14 == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0286, code lost:
    
        if (r9.compareTo(r11) <= 0) goto L176;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0380  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ed1 A(defpackage.bs2 r31, defpackage.ed1 r32, java.util.List r33, defpackage.v63 r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1155
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls1.A(bs2, ed1, java.util.List, v63, boolean):ed1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0251  */
    /* JADX WARN: Type inference failed for: r24v0, types: [ls1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [k00, mm, om] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [g31] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList B(defpackage.l r25, java.util.Collection r26) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls1.B(l, java.util.Collection):java.util.ArrayList");
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void a(me0 me0Var) {
        me0Var.getClass();
        wg0.a("BlackHoleEventDispatcher", "Trying to emit event to JS, but the React instance isn't ready. Event: " + me0Var.i());
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void b(ne0 ne0Var) {
    }

    @Override // defpackage.ra1
    public String c(SecureStoreOptions secureStoreOptions) {
        secureStoreOptions.getClass();
        return st2.j("AES/GCM/NoPadding:", secureStoreOptions.getKeychainService());
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void d(NodesManager nodesManager) {
    }

    @Override // defpackage.ai2
    public zh2 e(my myVar) {
        return myVar;
    }

    @Override // defpackage.cq1
    public boolean f(String str) {
        return SoLoader.l(0, str);
    }

    @Override // defpackage.qe3
    public wh3 g(View view, wh3 wh3Var, re3 re3Var) {
        re3Var.d = wh3Var.a() + re3Var.d;
        boolean z = view.getLayoutDirection() == 1;
        int b = wh3Var.b();
        int c = wh3Var.c();
        int i2 = re3Var.a + (z ? c : b);
        re3Var.a = i2;
        int i3 = re3Var.c;
        if (!z) {
            b = c;
        }
        int i4 = i3 + b;
        re3Var.c = i4;
        view.setPaddingRelative(i2, re3Var.b, i4, re3Var.d);
        return wh3Var;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.WRITEABLE_MAP;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.MAP;
            default:
                return gj2.JS_TYPED_ARRAY;
        }
    }

    @Override // defpackage.xl0
    public ed1 h(q22 q22Var, String str, ks2 ks2Var, ks2 ks2Var2) {
        q22Var.getClass();
        str.getClass();
        ks2Var.getClass();
        ks2Var2.getClass();
        if (!str.equals("kotlin.jvm.PlatformType")) {
            return he0.c(ge0.t, str, ks2Var.toString(), ks2Var2.toString());
        }
        if (!q22Var.l(b71.g)) {
            return m83.r(ks2Var, ks2Var2);
        }
        u52 u52Var = new u52(ks2Var, ks2Var2);
        gd1.a.b(ks2Var, ks2Var2);
        return u52Var;
    }

    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        if (!(unsatisfiedLinkError instanceof lt2)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/data missing libraries.");
        boolean z = false;
        for (mt2 mt2Var : mt2VarArr) {
            if ((mt2Var instanceof v93) && !(mt2Var instanceof cf)) {
                v93 v93Var = (v93) mt2Var;
                try {
                    u93[] f = v93Var.f();
                    int length = f.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            u93 u93Var = f[i2];
                            File file = new File(v93Var.a, u93Var.h);
                            if (!file.exists()) {
                                file = null;
                            }
                            if (file == null) {
                                Log.e("SoLoader", "Missing " + u93Var.h + " from " + v93Var.b() + ", will force prepare.");
                                v93Var.d(2);
                                z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                } catch (Exception e) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/data failure ", e);
                    return false;
                }
            }
        }
        if (z) {
            Log.e("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        Log.e("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }

    @Override // defpackage.xa3
    public int j(Object obj) {
        return ((hs) obj).z();
    }

    public boolean o(k00 k00Var, k00 k00Var2, boolean z) {
        if ((k00Var instanceof rn1) && (k00Var2 instanceof rn1)) {
            return a21.h(((rn1) k00Var).s(), ((rn1) k00Var2).s());
        }
        if ((k00Var instanceof h73) && (k00Var2 instanceof h73)) {
            return p((h73) k00Var, (h73) k00Var2, z, k.k);
        }
        if (!(k00Var instanceof mm) || !(k00Var2 instanceof mm)) {
            return ((k00Var instanceof zv1) && (k00Var2 instanceof zv1)) ? a21.h(((aw1) ((zv1) k00Var)).l, ((aw1) ((zv1) k00Var2)).l) : a21.h(k00Var, k00Var2);
        }
        mm mmVar = (mm) k00Var;
        mm mmVar2 = (mm) k00Var2;
        if (!mmVar.equals(mmVar2)) {
            if (a21.h(mmVar.getName(), mmVar2.getName()) && ((!(mmVar instanceof il1) || !(mmVar2 instanceof il1) || ((il1) mmVar).O() == ((il1) mmVar2).O()) && ((!a21.h(mmVar.i(), mmVar2.i()) || (z && a21.h(K(mmVar), K(mmVar2)))) && !r40.n(mmVar) && !r40.n(mmVar2)))) {
                k00 i2 = mmVar.i();
                k00 i3 = mmVar2.i();
                if (((i2 instanceof om) || (i3 instanceof om)) ? false : o(i2, i3, z)) {
                    lv1 lv1Var = new lv1(new ie(mmVar, mmVar2, z));
                    if (lv1Var.m(mmVar, mmVar2, null, true).b() != 1 || lv1Var.m(mmVar2, mmVar, null, true).b() != 1) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean p(h73 h73Var, h73 h73Var2, boolean z, Function2 function2) {
        h73Var.getClass();
        h73Var2.getClass();
        if (h73Var.equals(h73Var2)) {
            return true;
        }
        if (a21.h(h73Var.i(), h73Var2.i())) {
            return false;
        }
        k00 i2 = h73Var.i();
        k00 i3 = h73Var2.i();
        return (((i2 instanceof om) || (i3 instanceof om)) ? ((Boolean) function2.invoke(i2, i3)).booleanValue() : o(i2, i3, z)) && h73Var.getIndex() == h73Var2.getIndex();
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        switch (this.h) {
            case 4:
                Bundle bundle = (Bundle) obj;
                if (bundle != null) {
                    return aq1.s0(bundle, jj1.n);
                }
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                if (obj != null) {
                    ya.a();
                }
                return null;
            default:
                v52 v52Var = (v52) obj;
                if (v52Var != null) {
                    return v52Var.h();
                }
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(java.lang.String r6, java.security.KeyStore.SecretKeyEntry r7, expo.modules.securestore.SecureStoreOptions r8, defpackage.ie r9, defpackage.rw r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof defpackage.c
            if (r0 == 0) goto L13
            r0 = r10
            c r0 = (defpackage.c) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            c r0 = new c
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r5 = r0.j
            int r10 = r0.l
            r1 = 1
            if (r10 == 0) goto L33
            if (r10 != r1) goto L2c
            javax.crypto.spec.GCMParameterSpec r6 = r0.i
            java.lang.String r7 = r0.h
            defpackage.f73.f0(r5)
            r4 = r7
            r7 = r6
            r6 = r4
            goto L72
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r5)
            r5 = 0
            return r5
        L33:
            defpackage.f73.f0(r5)
            javax.crypto.SecretKey r5 = r7.getSecretKey()
            java.lang.String r7 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r7 = javax.crypto.Cipher.getInstance(r7)
            r7.init(r1, r5)
            java.security.AlgorithmParameters r5 = r7.getParameters()
            java.lang.Class<javax.crypto.spec.GCMParameterSpec> r10 = javax.crypto.spec.GCMParameterSpec.class
            java.security.spec.AlgorithmParameterSpec r5 = r5.getParameterSpec(r10)
            javax.crypto.spec.GCMParameterSpec r5 = (javax.crypto.spec.GCMParameterSpec) r5
            boolean r10 = r8.getRequireAuthentication()
            ke r2 = new ke
            java.lang.String r3 = r8.getAuthenticationPrompt()
            boolean r8 = r8.getRequireConfirmation()
            r2.<init>(r3, r10, r8)
            r0.h = r6
            r0.i = r5
            r0.l = r1
            java.lang.Object r7 = r9.b(r7, r2, r0)
            fy r8 = defpackage.fy.h
            if (r7 != r8) goto L6f
            return r8
        L6f:
            r4 = r7
            r7 = r5
            r5 = r4
        L72:
            javax.crypto.Cipher r5 = (javax.crypto.Cipher) r5
            r7.getClass()
            r6.getClass()
            r5.getClass()
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            r8.getClass()
            byte[] r6 = r6.getBytes(r8)
            r6.getClass()
            byte[] r5 = r5.doFinal(r6)
            r6 = 2
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r6)
            byte[] r8 = r7.getIV()
            java.lang.String r6 = android.util.Base64.encodeToString(r8, r6)
            int r7 = r7.getTLen()
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r9 = "ct"
            org.json.JSONObject r5 = r8.put(r9, r5)
            java.lang.String r8 = "iv"
            org.json.JSONObject r5 = r5.put(r8, r6)
            java.lang.String r6 = "tlen"
            org.json.JSONObject r5 = r5.put(r6, r7)
            r5.getClass()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls1.u(java.lang.String, java.security.KeyStore$SecretKeyEntry, expo.modules.securestore.SecureStoreOptions, ie, rw):java.lang.Object");
    }

    @Override // defpackage.ra1
    public KeyStore.Entry w(KeyStore keyStore, SecureStoreOptions secureStoreOptions) {
        keyStore.getClass();
        secureStoreOptions.getClass();
        String z = z(secureStoreOptions, secureStoreOptions.getRequireAuthentication());
        KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(z, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(secureStoreOptions.getRequireAuthentication()).build();
        build.getClass();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", keyStore.getProvider());
        keyGenerator.init(build);
        keyGenerator.generateKey();
        KeyStore.Entry entry = keyStore.getEntry(z, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            return secretKeyEntry;
        }
        throw new UnrecoverableEntryException("Could not retrieve the newly generated secret key entry");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(java.lang.String r8, org.json.JSONObject r9, java.security.KeyStore.SecretKeyEntry r10, expo.modules.securestore.SecureStoreOptions r11, defpackage.ie r12, defpackage.rw r13) {
        /*
            r7 = this;
            boolean r0 = r13 instanceof defpackage.d
            if (r0 == 0) goto L13
            r0 = r13
            d r0 = (defpackage.d) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            d r0 = new d
            r0.<init>(r7, r13)
        L18:
            java.lang.Object r7 = r0.i
            int r13 = r0.k
            r1 = 1
            if (r13 == 0) goto L2e
            if (r13 != r1) goto L27
            byte[] r8 = r0.h
            defpackage.f73.f0(r7)
            goto L89
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.f73.f0(r7)
            java.lang.String r7 = "ct"
            java.lang.String r7 = r9.getString(r7)
            java.lang.String r13 = "iv"
            java.lang.String r13 = r9.getString(r13)
            java.lang.String r2 = "tlen"
            int r2 = r9.getInt(r2)
            r3 = 0
            byte[] r7 = android.util.Base64.decode(r7, r3)
            byte[] r13 = android.util.Base64.decode(r13, r3)
            javax.crypto.spec.GCMParameterSpec r3 = new javax.crypto.spec.GCMParameterSpec
            r3.<init>(r2, r13)
            java.lang.String r13 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r13 = javax.crypto.Cipher.getInstance(r13)
            java.lang.String r4 = "requireAuthentication"
            boolean r9 = r9.optBoolean(r4)
            r4 = 96
            if (r2 < r4) goto L9d
            r8 = 2
            javax.crypto.SecretKey r10 = r10.getSecretKey()
            r13.init(r8, r10, r3)
            r11.getClass()
            ke r8 = new ke
            java.lang.String r10 = r11.getAuthenticationPrompt()
            boolean r11 = r11.getRequireConfirmation()
            r8.<init>(r10, r9, r11)
            r0.h = r7
            r0.k = r1
            java.lang.Object r8 = r12.b(r13, r8, r0)
            fy r9 = defpackage.fy.h
            if (r8 != r9) goto L86
            return r9
        L86:
            r6 = r8
            r8 = r7
            r7 = r6
        L89:
            javax.crypto.Cipher r7 = (javax.crypto.Cipher) r7
            byte[] r7 = r7.doFinal(r8)
            r7.getClass()
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            r8.getClass()
            java.lang.String r9 = new java.lang.String
            r9.<init>(r7, r8)
            return r9
        L9d:
            bs r0 = new bs
            java.lang.String r3 = r11.getKeychainService()
            r4 = 0
            r5 = 3
            java.lang.String r1 = "Authentication tag length must be at least 96 bits long"
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls1.x(java.lang.String, org.json.JSONObject, java.security.KeyStore$SecretKeyEntry, expo.modules.securestore.SecureStoreOptions, ie, rw):java.lang.Object");
    }

    public ed1 y(g31 g31Var, mm mmVar, boolean z, l lVar, p6 p6Var, v63 v63Var, boolean z2, Function1 function1) {
        bs2 bs2Var = new bs2(mmVar, z, lVar, p6Var, false);
        ed1 ed1Var = (ed1) function1.invoke(g31Var);
        Collection<om> j2 = g31Var.j();
        j2.getClass();
        ArrayList arrayList = new ArrayList(ws.T(j2));
        for (om omVar : j2) {
            omVar.getClass();
            arrayList.add((ed1) function1.invoke(omVar));
        }
        return A(bs2Var, ed1Var, arrayList, v63Var, z2);
    }

    @Override // defpackage.ra1
    public String z(SecureStoreOptions secureStoreOptions, boolean z) {
        secureStoreOptions.getClass();
        return st2.k(c(secureStoreOptions), ":", z ? "keystoreAuthenticated" : "keystoreUnauthenticated");
    }
}
