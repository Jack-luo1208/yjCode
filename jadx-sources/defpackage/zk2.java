package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.security.identity.IdentityCredential;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class zk2 implements ReactNativeFeatureFlagsProvider {
    public static final int[] a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    public static final int[] d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};
    public static final int[] e = {R.attr.theme, ai.workbuddy.mobile.R.attr.theme};
    public static final int[] f = {ai.workbuddy.mobile.R.attr.materialThemeOverlay};
    public static final Object g = new Object();

    public static void B(Throwable th) {
        if (Error.class.isInstance(th)) {
            throw ((Throwable) Error.class.cast(th));
        }
        if (!RuntimeException.class.isInstance(th)) {
            throw new RuntimeException(th);
        }
        throw ((Throwable) RuntimeException.class.cast(th));
    }

    public static al C(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        z01 z01Var = new z01(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(ws.T(z01Var));
        Iterator it = z01Var.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                int[] F0 = us.F0(arrayList);
                int[] copyOf = Arrays.copyOf(F0, F0.length);
                return new al(Arrays.copyOf(copyOf, copyOf.length));
            }
            y01Var.nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
    }

    public static void D(int i, int[] iArr, int i2, oh ohVar) {
        int i3;
        int i4;
        int i5;
        oh.e(ohVar);
        int[] iArr2 = new int[i];
        int d2 = oh.d(ohVar, 2);
        char c2 = 3;
        boolean z = true;
        if (d2 == 1) {
            int i6 = i - 1;
            int[] iArr3 = new int[4];
            int d3 = oh.d(ohVar, 2) + 1;
            int i7 = 0;
            while (i6 != 0) {
                i6 >>= 1;
                i7++;
            }
            for (int i8 = 0; i8 < d3; i8++) {
                int d4 = oh.d(ohVar, i7) % i;
                iArr3[i8] = d4;
                iArr2[d4] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (d3 != 1) {
                if (d3 == 2) {
                    int i9 = iArr3[0];
                    int i10 = iArr3[1];
                    r7 = i9 != i10;
                    iArr2[i10] = 1;
                } else if (d3 != 3) {
                    int i11 = iArr3[0];
                    int i12 = iArr3[1];
                    boolean z2 = (i11 == i12 || i11 == (i4 = iArr3[2]) || i11 == (i5 = iArr3[3]) || i12 == i4 || i12 == i5 || i4 == i5) ? false : true;
                    if (oh.d(ohVar, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z = z2;
                } else {
                    int i13 = iArr3[0];
                    int i14 = iArr3[1];
                    if (i13 != i14 && i13 != (i3 = iArr3[2]) && i14 != i3) {
                        r7 = true;
                    }
                }
                z = r7;
            }
        } else {
            int[] iArr4 = new int[18];
            int i15 = 0;
            int i16 = 32;
            while (d2 < 18 && i16 > 0) {
                int i17 = a[d2];
                oh.b(ohVar);
                long j = ohVar.f;
                char c3 = c2;
                int i18 = ohVar.g;
                int i19 = d[((int) (j >>> i18)) & 15];
                ohVar.g = i18 + (i19 >> 16);
                int i20 = i19 & WorkletsWebSocket.MAX_16_BIT_LENGTH;
                iArr4[i17] = i20;
                if (i20 != 0) {
                    i16 -= 32 >> i20;
                    i15++;
                }
                d2++;
                c2 = c3;
            }
            if (i15 != 1 && i16 != 0) {
                z = false;
            }
            int[] iArr5 = new int[32];
            bq1.d(0, 5, 18, iArr5, iArr4);
            int i21 = 8;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 32768;
            while (i22 < i && i25 > 0) {
                oh.e(ohVar);
                oh.b(ohVar);
                long j2 = ohVar.f;
                int i26 = ohVar.g;
                int i27 = iArr5[((int) (j2 >>> i26)) & 31];
                ohVar.g = i26 + (i27 >> 16);
                int i28 = i27 & WorkletsWebSocket.MAX_16_BIT_LENGTH;
                if (i28 < 16) {
                    int i29 = i22 + 1;
                    iArr2[i22] = i28;
                    if (i28 != 0) {
                        i25 -= 32768 >> i28;
                        i21 = i28;
                    }
                    i22 = i29;
                    i24 = 0;
                } else {
                    int i30 = i28 - 14;
                    int i31 = i28 == 16 ? i21 : 0;
                    if (i23 != i31) {
                        i23 = i31;
                        i24 = 0;
                    }
                    int d5 = oh.d(ohVar, i30) + 3 + (i24 > 0 ? (i24 - 2) << i30 : i24);
                    int i32 = d5 - i24;
                    if (i22 + i32 > i) {
                        w82.n("symbol + repeatDelta > numSymbols");
                        return;
                    }
                    int i33 = 0;
                    while (i33 < i32) {
                        iArr2[i22] = i23;
                        i33++;
                        i22++;
                    }
                    if (i23 != 0) {
                        i25 -= i32 << (15 - i23);
                    }
                    i24 = d5;
                }
            }
            if (i25 != 0) {
                w82.n("Unused space");
                return;
            }
            int i34 = i - i22;
            int i35 = 0;
            while (i35 < i34) {
                int min = Math.min(i35 + IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, i34) - i35;
                System.arraycopy(n20.j, 0, iArr2, i22 + i35, min);
                i35 += min;
            }
        }
        if (z) {
            bq1.d(i2, 8, i, iArr, iArr2);
        } else {
            w82.n("Can't readHuffmanCode");
        }
    }

    public static int E(int[] iArr, int i, oh ohVar) {
        long j = ohVar.f;
        int i2 = ohVar.g;
        int i3 = (int) (j >>> i2);
        int i4 = i + (i3 & 255);
        int i5 = iArr[i4];
        int i6 = i5 >> 16;
        int i7 = i5 & WorkletsWebSocket.MAX_16_BIT_LENGTH;
        if (i6 <= 8) {
            ohVar.g = i2 + i6;
            return i7;
        }
        int i8 = iArr[i4 + i7 + ((i3 & ((1 << i6) - 1)) >>> 8)];
        ohVar.g = (i8 >> 16) + 8 + i2;
        return i8 & WorkletsWebSocket.MAX_16_BIT_LENGTH;
    }

    public static final void F(sn snVar, pw pwVar, boolean z) {
        Object t = snVar.t();
        Throwable f2 = snVar.f(t);
        Object cj2Var = f2 != null ? new cj2(f2) : snVar.h(t);
        if (!z) {
            pwVar.resumeWith(cj2Var);
            return;
        }
        pwVar.getClass();
        g80 g80Var = (g80) pwVar;
        pw pwVar2 = g80Var.l;
        Object obj = g80Var.n;
        vx context = pwVar2.getContext();
        Object d0 = ij.d0(context, obj);
        j93 e0 = d0 != ij.f ? a21.e0(pwVar2, context, d0) : null;
        try {
            pwVar2.resumeWith(cj2Var);
            if (e0 == null || e0.W()) {
                ij.X(context, d0);
            }
        } catch (Throwable th) {
            if (e0 == null || e0.W()) {
                ij.X(context, d0);
            }
            throw th;
        }
    }

    public static void G(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            v1.d(window, z);
        } else {
            if (i >= 30) {
                v1.c(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static id H(File file) {
        file.getClass();
        return new id(new FileOutputStream(file, false), 1, new k33());
    }

    public static final jd I(InputStream inputStream) {
        inputStream.getClass();
        return new jd(inputStream, new k33());
    }

    public static final xh0 J(File file) {
        int length;
        List list;
        int J0;
        String path = file.getPath();
        path.getClass();
        char c2 = File.separatorChar;
        int J02 = yx2.J0(path, c2, 0, 4);
        if (J02 != 0) {
            length = (J02 <= 0 || path.charAt(J02 + (-1)) != ':') ? (J02 == -1 && yx2.H0(path, ':')) ? path.length() : 0 : J02 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c2 || (J0 = yx2.J0(path, c2, 2, 4)) < 0) {
            length = 1;
        } else {
            int J03 = yx2.J0(path, c2, J0 + 1, 4);
            length = J03 >= 0 ? J03 + 1 : path.length();
        }
        String substring = path.substring(0, length);
        String substring2 = path.substring(length);
        if (substring2.length() == 0) {
            list = zc0.h;
        } else {
            List Y0 = yx2.Y0(substring2, new char[]{c2}, 6);
            ArrayList arrayList = new ArrayList(ws.T(Y0));
            Iterator it = Y0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new xh0(new File(substring), list);
    }

    public static Context K(Context context, AttributeSet attributeSet, int i, int i2) {
        return L(context, attributeSet, i, i2, new int[0]);
    }

    public static Context L(Context context, AttributeSet attributeSet, int i, int i2, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f, i, i2);
        int[] iArr2 = {obtainStyledAttributes.getResourceId(0, 0)};
        obtainStyledAttributes.recycle();
        int i3 = iArr2[0];
        boolean z = (context instanceof nw) && ((nw) context).a == i3;
        if (i3 == 0 || z) {
            return context;
        }
        nw nwVar = new nw(context, i3);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr3[i4] = obtainStyledAttributes2.getResourceId(i4, 0);
            }
            obtainStyledAttributes2.recycle();
        }
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr3[i5];
            if (i6 != 0) {
                nwVar.getTheme().applyStyle(i6, true);
            }
        }
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, e);
        int resourceId = obtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes3.getResourceId(1, 0);
        obtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            nwVar.getTheme().applyStyle(resourceId, true);
        }
        return nwVar;
    }

    public static BiometricPrompt.CryptoObject M(l lVar) {
        IdentityCredential identityCredential;
        if (lVar == null) {
            return null;
        }
        Cipher cipher = (Cipher) lVar.j;
        if (cipher != null) {
            return uy.b(cipher);
        }
        Signature signature = (Signature) lVar.i;
        if (signature != null) {
            return uy.a(signature);
        }
        Mac mac = (Mac) lVar.k;
        if (mac != null) {
            return uy.c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = (IdentityCredential) lVar.l) == null) {
            return null;
        }
        return vy.a(identityCredential);
    }

    public static p73 N(p73 p73Var) {
        int i = 0;
        if (!(p73Var instanceof tz0)) {
            return new co(p73Var, i);
        }
        tz0 tz0Var = (tz0) p73Var;
        h73[] h73VarArr = tz0Var.b;
        m73[] m73VarArr = tz0Var.c;
        m73VarArr.getClass();
        h73VarArr.getClass();
        int min = Math.min(m73VarArr.length, h73VarArr.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i2 = 0; i2 < min; i2++) {
            arrayList.add(new Pair(m73VarArr[i2], h73VarArr[i2]));
        }
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList2.add(f((m73) pair.h, (h73) pair.i));
        }
        return new tz0(h73VarArr, (m73[]) arrayList2.toArray(new m73[0]), true);
    }

    public static final void a(bu2 bu2Var) {
        int i = bu2Var.k;
        int[] iArr = bu2Var.i;
        Object[] objArr = bu2Var.j;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != g) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        bu2Var.h = false;
        bu2Var.k = i2;
    }

    public static hg1 b(hg1 hg1Var) {
        hg1Var.n();
        hg1Var.j = true;
        return hg1Var.i > 0 ? hg1Var : hg1.k;
    }

    public static final ArrayList d(ArrayList arrayList, List list, ms0 ms0Var) {
        ed1 ed1Var;
        list.getClass();
        arrayList.size();
        list.size();
        ArrayList M0 = us.M0(arrayList, list);
        ArrayList arrayList2 = new ArrayList(ws.T(M0));
        Iterator it = M0.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ed1 ed1Var2 = (ed1) pair.h;
            eb3 eb3Var = (eb3) pair.i;
            int i = eb3Var.m;
            w6 annotations = eb3Var.getAnnotations();
            gp1 name = eb3Var.getName();
            name.getClass();
            boolean J0 = eb3Var.J0();
            boolean z = eb3Var.o;
            boolean z2 = eb3Var.p;
            if (eb3Var.q != null) {
                int i2 = t40.a;
                vn1 d2 = r40.d(ms0Var);
                d2.getClass();
                ed1Var = d2.h().f(ed1Var2);
            } else {
                ed1Var = null;
            }
            ed1 ed1Var3 = ed1Var;
            xt2 d3 = eb3Var.d();
            d3.getClass();
            arrayList2.add(new eb3(ms0Var, null, i, annotations, name, ed1Var2, J0, z, z2, ed1Var3, d3));
        }
        return arrayList2;
    }

    public static sl1 e(String str, Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(ws.T(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((ed1) it.next()).c0());
        }
        dt2 N = a21.N(arrayList);
        int i = N.h;
        sl1 roVar = i != 0 ? i != 1 ? new ro(str, (sl1[]) N.toArray(new sl1[0])) : (sl1) N.get(0) : rl1.b;
        return N.h <= 1 ? roVar : new se1(roVar);
    }

    public static final m73 f(m73 m73Var, h73 h73Var) {
        if (h73Var == null || m73Var.a() == ib3.j) {
            return m73Var;
        }
        if (h73Var.R() != m73Var.a()) {
            bo boVar = new bo(m73Var);
            f63.i.getClass();
            return new cx2(new yn(m73Var, boVar, false, f63.j));
        }
        if (!m73Var.c()) {
            return new cx2(m73Var.b());
        }
        kh1 kh1Var = sh1.e;
        kh1Var.getClass();
        return new cx2(new ye1(kh1Var, new y0(5, m73Var)));
    }

    public static hg1 g() {
        return new hg1(10);
    }

    public static void h(gx2 gx2Var, int i) {
        oh ohVar = gx2Var.c;
        int[] iArr = gx2Var.p;
        int i2 = i * 2;
        oh.b(ohVar);
        int i3 = i * 1080;
        int E = E(gx2Var.e, i3, ohVar);
        int[] iArr2 = gx2Var.n;
        int[] iArr3 = gx2Var.f;
        oh.b(ohVar);
        int E2 = E(iArr3, i3, ohVar);
        iArr2[i] = oh.d(ohVar, f00.e[E2]) + f00.d[E2];
        int i4 = E == 1 ? iArr[i2 + 1] + 1 : E == 0 ? iArr[i2] : E - 2;
        int i5 = gx2Var.o[i];
        if (i4 >= i5) {
            i4 -= i5;
        }
        int i6 = i2 + 1;
        iArr[i2] = iArr[i6];
        iArr[i6] = i4;
    }

    public static int i(int i, byte[] bArr, oh ohVar) {
        int i2;
        oh.e(ohVar);
        if (oh.d(ohVar, 1) != 0) {
            int d2 = oh.d(ohVar, 3);
            i2 = d2 == 0 ? 1 : oh.d(ohVar, d2) + (1 << d2);
        } else {
            i2 = 0;
        }
        int i3 = i2 + 1;
        if (i3 == 1) {
            int i4 = 0;
            while (i4 < i) {
                int min = Math.min(i4 + IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, i) - i4;
                System.arraycopy(n20.i, 0, bArr, i4, min);
                i4 += min;
            }
        } else {
            int d3 = oh.d(ohVar, 1) == 1 ? oh.d(ohVar, 4) + 1 : 0;
            int[] iArr = new int[1080];
            D(i3 + d3, iArr, 0, ohVar);
            int i5 = 0;
            while (i5 < i) {
                oh.e(ohVar);
                oh.b(ohVar);
                int E = E(iArr, 0, ohVar);
                if (E == 0) {
                    bArr[i5] = 0;
                } else if (E <= d3) {
                    for (int d4 = oh.d(ohVar, E) + (1 << E); d4 != 0; d4--) {
                        if (i5 >= i) {
                            w82.n("Corrupted context map");
                            return 0;
                        }
                        bArr[i5] = 0;
                        i5++;
                    }
                } else {
                    bArr[i5] = (byte) (E - d3);
                }
                i5++;
            }
            if (oh.d(ohVar, 1) == 1) {
                int[] iArr2 = new int[256];
                for (int i6 = 0; i6 < 256; i6++) {
                    iArr2[i6] = i6;
                }
                for (int i7 = 0; i7 < i; i7++) {
                    int i8 = bArr[i7] & 255;
                    int i9 = iArr2[i8];
                    bArr[i7] = (byte) i9;
                    if (i8 != 0) {
                        while (i8 > 0) {
                            iArr2[i8] = iArr2[i8 - 1];
                            i8--;
                        }
                        iArr2[0] = i9;
                    }
                }
            }
        }
        return i3;
    }

    public static void j(gx2 gx2Var) {
        h(gx2Var, 0);
        int i = gx2Var.p[1];
        int i2 = i << 6;
        gx2Var.A = i2;
        gx2Var.v = ((int[]) gx2Var.k.d)[gx2Var.z[i2] & 255];
        byte b2 = gx2Var.y[i];
        int[] iArr = wa2.c;
        gx2Var.C = iArr[b2];
        gx2Var.D = iArr[b2 + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0149, code lost:
    
        defpackage.w82.n("Invalid backward reference");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0603 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0435 A[LOOP:7: B:108:0x0435->B:115:0x047e, LOOP_START, PHI: r8
  0x0435: PHI (r8v113 char) = (r8v70 char), (r8v121 char) binds: [B:107:0x0433, B:115:0x047e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x060b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(defpackage.gx2 r30) {
        /*
            Method dump skipped, instructions count: 2116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk2.k(gx2):void");
    }

    public static boolean l(mm mmVar, mm mmVar2) {
        mmVar.getClass();
        mmVar2.getClass();
        if (!(mmVar2 instanceof r31) || !(mmVar instanceof ms0)) {
            return false;
        }
        r31 r31Var = (r31) mmVar2;
        r31Var.f0().size();
        ms0 ms0Var = (ms0) mmVar;
        ms0Var.f0().size();
        List f0 = r31Var.H0().f0();
        f0.getClass();
        List f02 = ms0Var.a().f0();
        f02.getClass();
        Iterator it = us.M0(f0, f02).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            eb3 eb3Var = (eb3) pair.h;
            eb3 eb3Var2 = (eb3) pair.i;
            eb3Var.getClass();
            boolean z = y((ms0) mmVar2, eb3Var) instanceof f71;
            eb3Var2.getClass();
            if (z != (y(ms0Var, eb3Var2) instanceof f71)) {
                return true;
            }
        }
        return false;
    }

    public static final Object m(gt0 gt0Var, it0 it0Var) {
        gt0Var.getClass();
        it0Var.getClass();
        if (gt0Var.l(it0Var)) {
            return gt0Var.k(it0Var);
        }
        return null;
    }

    public static final Object n(gt0 gt0Var, it0 it0Var, int i) {
        gt0Var.getClass();
        it0Var.getClass();
        gt0Var.o(it0Var);
        sh0 sh0Var = gt0Var.h;
        ht0 ht0Var = it0Var.d;
        sh0Var.getClass();
        xs2 xs2Var = sh0Var.a;
        if (!ht0Var.j) {
            ya.i("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object obj = xs2Var.get(ht0Var);
        if (i < (obj == null ? 0 : ((List) obj).size())) {
            gt0Var.o(it0Var);
            if (ht0Var.j) {
                Object obj2 = xs2Var.get(ht0Var);
                if (obj2 != null) {
                    return it0Var.a(((List) obj2).get(i));
                }
                throw new IndexOutOfBoundsException();
            }
            ya.i("getRepeatedField() can only be called on repeated fields.");
        }
        return null;
    }

    public static String o(Context context, int i) {
        if (context == null) {
            return "";
        }
        if (i == 1) {
            return context.getString(ai.workbuddy.mobile.R.string.fingerprint_error_hw_not_available);
        }
        if (i != 7) {
            switch (i) {
                case 9:
                    break;
                case 10:
                    return context.getString(ai.workbuddy.mobile.R.string.fingerprint_error_user_canceled);
                case 11:
                    return context.getString(ai.workbuddy.mobile.R.string.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(ai.workbuddy.mobile.R.string.fingerprint_error_hw_not_present);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i);
                    return context.getString(ai.workbuddy.mobile.R.string.default_error_msg);
            }
        }
        return context.getString(ai.workbuddy.mobile.R.string.fingerprint_error_lockout);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.gy0 p(java.io.InputStream r12) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk2.p(java.io.InputStream):gy0");
    }

    public static final me1 q(rn1 rn1Var) {
        rn1 rn1Var2;
        cr c2;
        rn1Var.getClass();
        int i = t40.a;
        Iterator it = rn1Var.J().h0().d().iterator();
        while (true) {
            if (!it.hasNext()) {
                rn1Var2 = null;
                break;
            }
            ed1 ed1Var = (ed1) it.next();
            if (!vc1.x(ed1Var)) {
                c2 = ed1Var.h0().c();
                if (r40.m(c2, nq.h) || r40.m(c2, nq.j)) {
                    break;
                }
            }
        }
        c2.getClass();
        rn1Var2 = (rn1) c2;
        if (rn1Var2 == null) {
            return null;
        }
        sl1 h0 = rn1Var2.h0();
        me1 me1Var = h0 instanceof me1 ? (me1) h0 : null;
        return me1Var == null ? q(rn1Var2) : me1Var;
    }

    public static final float r(ReadableArray readableArray, int i) {
        if (readableArray.isNull(i)) {
            return Float.NaN;
        }
        return jo0.c0((float) readableArray.getDouble(i));
    }

    public static boolean s(i63 i63Var, qj2 qj2Var, aq1 aq1Var) {
        h63 h63Var = h63.w;
        i63Var.getClass();
        qj2Var.getClass();
        br brVar = i63Var.c;
        if ((brVar.G(qj2Var) && !brVar.p0(qj2Var)) || brVar.g0(qj2Var)) {
            return true;
        }
        i63Var.b();
        ArrayDeque arrayDeque = i63Var.g;
        arrayDeque.getClass();
        ft2 ft2Var = i63Var.h;
        ft2Var.getClass();
        arrayDeque.push(qj2Var);
        while (!arrayDeque.isEmpty()) {
            qj2 qj2Var2 = (qj2) arrayDeque.pop();
            qj2Var2.getClass();
            if (ft2Var.add(qj2Var2)) {
                aq1 aq1Var2 = brVar.p0(qj2Var2) ? h63Var : aq1Var;
                if (aq1Var2.equals(h63Var)) {
                    aq1Var2 = null;
                }
                if (aq1Var2 == null) {
                    continue;
                } else {
                    Iterator it = brVar.S(brVar.V(qj2Var2)).iterator();
                    while (it.hasNext()) {
                        qj2 z0 = aq1Var2.z0(i63Var, (id1) it.next());
                        if ((brVar.G(z0) && !brVar.p0(z0)) || brVar.g0(z0)) {
                            i63Var.a();
                            return true;
                        }
                        arrayDeque.add(z0);
                    }
                }
            }
        }
        i63Var.a();
        return false;
    }

    public static final int t(jc jcVar, Object obj, int i) {
        int i2 = jcVar.j;
        if (i2 == 0) {
            return -1;
        }
        try {
            int d2 = wu1.d(i2, i, jcVar.h);
            if (d2 < 0 || a21.h(obj, jcVar.i[d2])) {
                return d2;
            }
            int i3 = d2 + 1;
            while (i3 < i2 && jcVar.h[i3] == i) {
                if (a21.h(obj, jcVar.i[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = d2 - 1; i4 >= 0 && jcVar.h[i4] == i; i4--) {
                if (a21.h(obj, jcVar.i[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static void u(String str) {
        throw new IllegalArgumentException(st2.j("Unknown library: ", str));
    }

    public static boolean v(i63 i63Var, qj2 qj2Var, l63 l63Var) {
        br brVar = i63Var.c;
        if (brVar.E(qj2Var)) {
            return true;
        }
        if (brVar.p0(qj2Var)) {
            return false;
        }
        if (i63Var.b) {
            brVar.e(qj2Var);
        }
        return brVar.D(brVar.V(qj2Var), l63Var);
    }

    public static List w(Object obj) {
        List singletonList = Collections.singletonList(obj);
        singletonList.getClass();
        return singletonList;
    }

    public static final String x(Throwable th) {
        th.getClass();
        String localizedMessage = th.getLocalizedMessage();
        Throwable cause = th.getCause();
        return us.o0(mc.n0(new String[]{localizedMessage, cause != null ? x(cause) : null}), ": ", null, null, null, 62);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b6, code lost:
    
        if (((defpackage.e71) r4).i.equals("java/lang/Object") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x010a, code lost:
    
        r6 = r7.getType();
        r6.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x011d, code lost:
    
        return (defpackage.g71) defpackage.f00.U(defpackage.ij.C(r6), defpackage.g73.k, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0108, code lost:
    
        if (defpackage.t40.g(r0).equals(defpackage.t40.g(r2)) == false) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.g71 y(defpackage.ms0 r6, defpackage.eb3 r7) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk2.y(ms0, eb3):g71");
    }

    public abstract void A(Typeface typeface);

    public void c(int i) {
        new Handler(Looper.getMainLooper()).post(new g00(i, 3, this));
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cdpInteractionMetricsEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean commonTestFlag() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean defaultTextToOverflowHidden() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableEarlyViewCommandExecution() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableImageViewPreallocationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableMountItemReorderingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableSubviewClippingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableTextLayoutManagerCacheAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableViewPreallocationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccessibilityOrder() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAndroidTextMeasurementOptimizations() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBridgelessArchitecture() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBufferedCallInvoker() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCppPropsIteratorSetter() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDestroyShadowTreeRevisionAsync() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDoubleMeasurementFixAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableEagerRootViewAttachment() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableExclusivePropsUpdateAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricCommitBranching() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricLogs() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFlexboxAutoMinSizeInStrictMode() {
        return this instanceof x92;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFontScaleChangesUpdatingLayout() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSCompressedTextFrameAdjustment() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSTextBaselineOffsetPerLine() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSViewClipToPaddingBox() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImagePrefetchingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImageTransparentTintColor() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImmediateUpdateModeForContentOffsetChanges() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeEvents() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeFocus() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIntersectionObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableKeyEvents() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnIOS() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableModuleArgumentNSNullConversionIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMountingCoordinatorPullModelAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMutationObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNativeCSSParsing() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePreparedTextLayout() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePropsUpdateReconciliationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableResizeObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableSwiftUIBasedFilters() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewCulling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecycling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForImage() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForScrollView() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForText() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForView() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewContainerStateExperimental() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixDifferentiatorParentTagForUnflattenCase() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixYogaFlexBasisFitContentInMainAxis() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxAssertSingleHostState() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxEnabledRelease() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxFrameRecordingEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxScreenshotCaptureEnabled() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxWebSocketEventsEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean optimizedAnimatedPropUpdates() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean overrideBySynchronousMountPropsAtMountingAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfIssuesEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfMonitorV2Enabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double preparedTextCacheSize() {
        return 200.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean preventShadowTreeCommitExhaustion() {
        return this instanceof x92;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2Android() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2IOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldPressibilityUseW3CPointerEventsForHover() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldTriggerResponderTransferOnScrollAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean skipActivityIdentityAssertionOnHostPause() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean syncAndroidClipBoundsWithOverflow() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean traceTurboModulePromiseRejectionsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommit() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommitThread() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useAlwaysAvailableJSErrorHandling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useFabricInterop() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNestedScrollViewAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useSharedAnimatedBackend() {
        return this instanceof x92;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTraitHiddenOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double viewCullingOutsetRatio() {
        return 0.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean viewTransitionEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean viewTransitionUseHardwareBitmapAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double virtualViewPrerenderRatio() {
        return 5.0d;
    }

    public abstract void z(int i);
}
