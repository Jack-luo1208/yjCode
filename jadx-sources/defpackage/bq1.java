package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.SavedStateHandleAttacher;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class bq1 {
    public static cq1 a = null;
    public static final kc0 f;
    public static final kc0 g;
    public static final kc0 h;
    public static final kc0 i;
    public static final kc0 j;
    public static final h10 m;
    public static final nb0 n;
    public static Method p = null;
    public static Method q = null;
    public static boolean r = false;
    public static b31 s = null;
    public static final int t = 63;
    public static final String[] b = {"best fit", "lookup"};
    public static final String[] c = {"base", "accent", "case", "variant"};
    public static final String[] d = {"upper", "lower", "false"};
    public static final String[] e = {"sort", "search"};
    public static final sc0 k = new sc0(false);
    public static final sc0 l = new sc0(true);
    public static final ms1 o = new ms1(27);

    static {
        int i2 = 2;
        f = new kc0("COMPLETING_ALREADY", i2);
        g = new kc0("COMPLETING_WAITING_CHILDREN", i2);
        h = new kc0("COMPLETING_RETRY", i2);
        i = new kc0("TOO_LATE_TO_CANCEL", i2);
        j = new kc0("SEALED", i2);
        int i3 = 28;
        m = new h10(i3);
        n = new nb0(i3);
    }

    public static wg2 A(h32 h32Var, boolean z, boolean z2, Boolean bool, boolean z3, fg2 fg2Var, kn1 kn1Var) {
        f32 f32Var;
        h12 h12Var;
        h32Var.getClass();
        xt2 xt2Var = h32Var.c;
        kn1Var.getClass();
        h12 h12Var2 = h12.INTERFACE;
        if (z) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + h32Var + ')').toString());
            }
            if (h32Var instanceof f32) {
                f32 f32Var2 = (f32) h32Var;
                if (f32Var2.g == h12Var2) {
                    return f73.y(fg2Var, f32Var2.f.d(gp1.e("DefaultImpls")), kn1Var);
                }
            }
            if (bool.booleanValue() && (h32Var instanceof g32)) {
                i61 i61Var = xt2Var instanceof i61 ? (i61) xt2Var : null;
                v51 v51Var = i61Var != null ? i61Var.i : null;
                if (v51Var != null) {
                    String d2 = v51Var.d();
                    d2.getClass();
                    String replace = d2.replace('/', '.');
                    replace.getClass();
                    xo0 xo0Var = new xo0(replace);
                    xo0 b2 = xo0Var.b();
                    gp1 f2 = xo0Var.a.f();
                    xo0 xo0Var2 = xo0.c;
                    yo0 yo0Var = fr0.L(f2).a;
                    yo0Var.c();
                    String A0 = gy2.A0(yo0Var.a, '.', '$');
                    if (!b2.a.c()) {
                        A0 = b2 + '.' + A0;
                    }
                    oc0 a2 = fg2Var.a(A0);
                    if (a2 != null) {
                        return (wg2) a2.i;
                    }
                    return null;
                }
            }
        }
        if (z2 && (h32Var instanceof f32)) {
            f32 f32Var3 = (f32) h32Var;
            if (f32Var3.g == h12.COMPANION_OBJECT && (f32Var = f32Var3.e) != null && ((h12Var = f32Var.g) == h12.CLASS || h12Var == h12.ENUM_CLASS || (z3 && (h12Var == h12Var2 || h12Var == h12.ANNOTATION_CLASS)))) {
                xt2 xt2Var2 = f32Var.c;
                bd1 bd1Var = xt2Var2 instanceof bd1 ? (bd1) xt2Var2 : null;
                if (bd1Var != null) {
                    return bd1Var.h;
                }
                return null;
            }
        }
        if ((h32Var instanceof g32) && (xt2Var instanceof i61)) {
            i61 i61Var2 = (i61) xt2Var;
            wg2 wg2Var = i61Var2.j;
            return wg2Var == null ? f73.y(fg2Var, i61Var2.a(), kn1Var) : wg2Var;
        }
        return null;
    }

    public static final void B(vx vxVar, Throwable th) {
        if (th instanceof f80) {
            th = ((f80) th).h;
        }
        try {
            o4 o4Var = (o4) vxVar.get(js1.k);
            if (o4Var != null) {
                o4Var.y(th);
            } else {
                aq1.H(vxVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                f73.b(runtimeException, th);
                th = runtimeException;
            }
            aq1.H(vxVar, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0049, code lost:
    
        if (r11 == r2) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(com.facebook.react.bridge.ReactApplicationContext r8, android.net.Uri r9, expo.modules.clipboard.GetImageOptions r10, defpackage.rw r11) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq1.C(com.facebook.react.bridge.ReactApplicationContext, android.net.Uri, expo.modules.clipboard.GetImageOptions, rw):java.lang.Object");
    }

    public static void D(cq1 cq1Var) {
        boolean z;
        synchronized (bq1.class) {
            z = a != null;
        }
        if (z) {
            return;
        }
        synchronized (bq1.class) {
            try {
                if (a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                a = cq1Var;
            } finally {
            }
        }
    }

    public static ja1 E(da1 da1Var) {
        da1Var.getClass();
        return new ja1(la1.h, da1Var);
    }

    public static final boolean F(Context context) {
        context.getClass();
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static boolean H(String str) {
        cq1 cq1Var;
        synchronized (bq1.class) {
            cq1Var = a;
            if (cq1Var == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return cq1Var.f(str);
    }

    public static byte[] I(InputStream inputStream) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
            int read = inputStream.read(bArr, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            while (read > -1) {
                messageDigest.update(bArr, 0, read);
                read = inputStream.read(bArr, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            }
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static bo2 J(int i2, int i3, co2 co2Var, float f2, float f3, float f4, float f5, int i4, int i5, int i6, int i7) {
        bo2 bo2Var = (bo2) bo2.o.b();
        if (bo2Var == null) {
            bo2Var = new bo2();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        bo2Var.a = i2;
        bo2Var.b = i3;
        bo2Var.c = uptimeMillis;
        bo2Var.m = co2Var;
        bo2Var.e = f2;
        bo2Var.f = f3;
        bo2Var.g = f4;
        bo2Var.h = f5;
        bo2Var.i = i4;
        bo2Var.j = i5;
        bo2Var.k = i6;
        bo2Var.l = i7;
        bo2Var.n = uptimeMillis;
        return bo2Var;
    }

    public static sj K(Context context, ReadableMap readableMap) {
        Integer num;
        Integer valueOf;
        if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
            return null;
        }
        float f2 = (float) readableMap.getDouble("offsetX");
        float f3 = (float) readableMap.getDouble("offsetY");
        if (readableMap.hasKey("color")) {
            ReadableType type = readableMap.getType("color");
            int i2 = rj.a[type.ordinal()];
            if (i2 == 1) {
                valueOf = Integer.valueOf(readableMap.getInt("color"));
            } else {
                if (i2 != 2) {
                    throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                }
                valueOf = ColorPropConverter.getColor(readableMap.getMap("color"), context);
            }
            num = valueOf;
        } else {
            num = null;
        }
        return new sj(f2, f3, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
    }

    public static final boolean L(Rect rect, Rect rect2) {
        rect.getClass();
        rect2.getClass();
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    public static final void M(View view) {
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                M(childAt);
            }
        }
    }

    public static final r63 Q(da1 da1Var) {
        t52 q52Var;
        r63 Q;
        da1Var.getClass();
        b81 i2 = da1Var.i();
        p71 p71Var = i2 instanceof p71 ? (p71) i2 : null;
        if (p71Var == null) {
            ya.w("Unsupported type: ", da1Var);
            return null;
        }
        boolean h2 = da1Var.h();
        List<ja1> g2 = da1Var.g();
        ArrayList arrayList = new ArrayList(ws.T(g2));
        for (ja1 ja1Var : g2) {
            if (ja1Var.a == null) {
                Q = new r63(s52.a, new s5(19));
            } else {
                da1 da1Var2 = ja1Var.b;
                if (da1Var2 == null) {
                    ya.w("Type argument is missing for ", da1Var);
                    return null;
                }
                Q = Q(da1Var2);
            }
            arrayList.add(Q);
        }
        if (arrayList.isEmpty()) {
            q52Var = new r52(pa3.F(p71Var), h2, null);
        } else {
            Class F = pa3.F(p71Var);
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((r63) it.next()).a);
            }
            q52Var = new q52(F, h2, null, arrayList2);
        }
        return new r63(q52Var, new c7(27, da1Var));
    }

    public static final Object R(Object obj) {
        nz0 nz0Var;
        oz0 oz0Var = obj instanceof oz0 ? (oz0) obj : null;
        return (oz0Var == null || (nz0Var = oz0Var.a) == null) ? obj : nz0Var;
    }

    public static void S(File file, jk0 jk0Var) {
        jk0Var.k(file);
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    S(file2, jk0Var);
                } else {
                    jk0Var.n(file2);
                }
            }
        }
        jk0Var.l(file);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(android.content.Context r5, android.net.Uri r6, defpackage.rw r7) {
        /*
            boolean r0 = r7 instanceof defpackage.or
            if (r0 == 0) goto L13
            r0 = r7
            or r0 = (defpackage.or) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            or r0 = new or
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.h
            int r1 = r0.i
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.f73.f0(r7)
            goto L4a
        L26:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r5)
            return r2
        L2c:
            defpackage.f73.f0(r7)
            l20 r7 = defpackage.k80.a
            a20 r7 = defpackage.a20.h
            wa r1 = new wa
            r4 = 2
            r1.<init>(r5, r4, r6)
            r0.i = r3
            ej0 r5 = new ej0
            r6 = 4
            r5.<init>(r6, r2, r1)
            java.lang.Object r7 = defpackage.wa2.i0(r7, r5, r0)
            fy r5 = defpackage.fy.h
            if (r7 != r5) goto L4a
            return r5
        L4a:
            r7.getClass()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq1.b(android.content.Context, android.net.Uri, rw):java.lang.Object");
    }

    public static void c(View view, ad2 ad2Var, List list, View[] viewArr) {
        int indexOf;
        list.getClass();
        Object tag = view.getTag(R.id.view_tag_native_id);
        view.setTag(R.id.accessibility_order_parent, ad2Var);
        if (us.d0(list, tag) && (indexOf = list.indexOf(tag)) != -1) {
            viewArr[indexOf] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                c(childAt, ad2Var, list, viewArr);
            }
        }
    }

    public static void d(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        int i5;
        int i6;
        int i7;
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            int i10 = iArr2[i9];
            iArr4[i10] = iArr4[i10] + 1;
        }
        iArr5[1] = 0;
        int i11 = 1;
        while (i11 < 15) {
            int i12 = i11 + 1;
            iArr5[i12] = iArr5[i11] + iArr4[i11];
            i11 = i12;
        }
        for (int i13 = 0; i13 < i4; i13++) {
            int i14 = iArr2[i13];
            if (i14 != 0) {
                int i15 = iArr5[i14];
                iArr5[i14] = i15 + 1;
                iArr3[i15] = i13;
            }
        }
        int i16 = 1 << i3;
        if (iArr5[15] == 1) {
            for (int i17 = 0; i17 < i16; i17++) {
                iArr[i2 + i17] = iArr3[0];
            }
            return;
        }
        int i18 = 2;
        int i19 = 2;
        int i20 = 0;
        int i21 = 1;
        while (i21 <= i3) {
            while (iArr4[i21] > 0) {
                int i22 = i2 + i8;
                int i23 = i20 + 1;
                int i24 = (i21 << 16) | iArr3[i20];
                int i25 = i16;
                do {
                    i25 -= i19;
                    iArr[i22 + i25] = i24;
                } while (i25 > 0);
                int i26 = 1 << (i21 - 1);
                while ((i8 & i26) != 0) {
                    i26 >>= 1;
                }
                i8 = (i8 & (i26 - 1)) + i26;
                iArr4[i21] = iArr4[i21] - 1;
                i20 = i23;
            }
            i21++;
            i19 <<= 1;
        }
        int i27 = i16 - 1;
        int i28 = i3 + 1;
        int i29 = -1;
        int i30 = i2;
        while (i28 <= 15) {
            while (iArr4[i28] > 0) {
                int i31 = i8 & i27;
                if (i31 != i29) {
                    int i32 = i30 + i16;
                    int i33 = 1 << (i28 - i3);
                    int i34 = i28;
                    while (i34 < 15) {
                        int i35 = i33 - iArr4[i34];
                        if (i35 <= 0) {
                            break;
                        }
                        i34++;
                        i33 = i35 << 1;
                    }
                    int i36 = i34 - i3;
                    iArr[i2 + i31] = ((i36 + i3) << 16) | ((i32 - i2) - i31);
                    i5 = i31;
                    i7 = i32;
                    i6 = 1 << i36;
                } else {
                    i5 = i29;
                    i6 = i16;
                    i7 = i30;
                }
                int i37 = i7 + (i8 >> i3);
                int i38 = i20 + 1;
                int i39 = ((i28 - i3) << 16) | iArr3[i20];
                int i40 = i6;
                do {
                    i40 -= i18;
                    iArr[i37 + i40] = i39;
                } while (i40 > 0);
                int i41 = 1 << (i28 - 1);
                while ((i8 & i41) != 0) {
                    i41 >>= 1;
                }
                i8 = (i8 & (i41 - 1)) + i41;
                iArr4[i28] = iArr4[i28] - 1;
                i16 = i6;
                i30 = i7;
                i29 = i5;
                i20 = i38;
            }
            i28++;
            i18 <<= 1;
        }
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        ya.i(str);
    }

    public static void f(int i2) {
        if (i2 >= 0) {
            return;
        }
        w82.a();
    }

    public static void g(String str, Object obj) {
        if (obj != null) {
            return;
        }
        ya.v(str);
    }

    public static final void h(View view) {
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(R.id.accessibility_order_parent)) != null) {
            view.setTag(R.id.accessibility_order_parent, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                h(childAt);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b5, code lost:
    
        if (r0 != r12) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(com.facebook.react.bridge.ReactApplicationContext r18, java.lang.String r19, java.io.File r20, defpackage.rw r21) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq1.i(com.facebook.react.bridge.ReactApplicationContext, java.lang.String, java.io.File, rw):java.lang.Object");
    }

    public static final boolean k(int i2, int i3) {
        return (i3 == 0 || (i2 & i3) == 0) ? false : true;
    }

    public static jh1 l(String str) {
        jh1 jh1Var = new jh1();
        jh1Var.a = null;
        jh1Var.b = null;
        jh1Var.c = false;
        ULocale.Builder builder = new ULocale.Builder();
        jh1Var.b = builder;
        try {
            builder.setLanguageTag(str);
            jh1Var.c = true;
            return jh1Var;
        } catch (RuntimeException e2) {
            throw new n70(e2.getMessage(), 4);
        }
    }

    public static final ul2 m(ap1 ap1Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) ap1Var.h;
        am2 am2Var = (am2) linkedHashMap.get(m);
        if (am2Var == null) {
            ya.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ee3 ee3Var = (ee3) linkedHashMap.get(n);
        if (ee3Var == null) {
            ya.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) linkedHashMap.get(o);
        String str = (String) linkedHashMap.get(jj1.p);
        if (str == null) {
            ya.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        zl2 g2 = am2Var.b().g();
        vl2 vl2Var = g2 instanceof vl2 ? (vl2) g2 : null;
        if (vl2Var == null) {
            w82.r("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = z(ee3Var).d;
        ul2 ul2Var = (ul2) linkedHashMap2.get(str);
        if (ul2Var != null) {
            return ul2Var;
        }
        Class[] clsArr = ul2.f;
        vl2Var.b();
        Bundle bundle2 = vl2Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = vl2Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = vl2Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            vl2Var.c = null;
        }
        ul2 h2 = fr0.h(bundle3, bundle);
        linkedHashMap2.put(str, h2);
        return h2;
    }

    public static boolean n(File file) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                n(file2);
            }
        }
        return file.delete();
    }

    public static void o(View view, List list) {
        if (!us.d0(list, view.getTag(R.id.view_tag_native_id))) {
            if (view.getTag(R.id.original_focusability) == null) {
                view.setTag(R.id.original_focusability, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                o(childAt, list);
            }
        }
    }

    public static final void p(am2 am2Var) {
        if1 if1Var = am2Var.h().d;
        if (if1Var != if1.i && if1Var != if1.j) {
            ya.i("Failed requirement.");
        } else if (am2Var.b().g() == null) {
            vl2 vl2Var = new vl2(am2Var.b(), (ee3) am2Var);
            am2Var.b().k("androidx.lifecycle.internal.SavedStateHandlesProvider", vl2Var);
            am2Var.h().a(new SavedStateHandleAttacher(vl2Var));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        r0 = defpackage.bq1.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0082, code lost:
    
        r0.invoke(r11, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(android.graphics.Canvas r11, boolean r12) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L10
            if (r12 == 0) goto Lc
            defpackage.k1.e(r11)
            return
        Lc:
            defpackage.k1.n(r11)
            return
        L10:
            boolean r1 = defpackage.bq1.r
            r2 = 0
            if (r1 != 0) goto L7c
            r1 = 28
            java.lang.String r3 = "insertInorderBarrier"
            java.lang.String r4 = "insertReorderBarrier"
            java.lang.Class<android.graphics.Canvas> r5 = android.graphics.Canvas.class
            r6 = 1
            if (r0 != r1) goto L5b
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            java.lang.String r1 = "getDeclaredMethod"
            r7 = 2
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L7a
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r10 = 0
            r8[r10] = r9     // Catch: java.lang.Throwable -> L7a
            java.lang.Class<java.lang.Object[]> r9 = java.lang.Object[].class
            r8[r6] = r9     // Catch: java.lang.Throwable -> L7a
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r8)     // Catch: java.lang.Throwable -> L7a
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L7a
            r1[r10] = r4     // Catch: java.lang.Throwable -> L7a
            java.lang.Class[] r4 = new java.lang.Class[r10]     // Catch: java.lang.Throwable -> L7a
            r1[r6] = r4     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = r0.invoke(r5, r1)     // Catch: java.lang.Throwable -> L7a
            r1.getClass()     // Catch: java.lang.Throwable -> L7a
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch: java.lang.Throwable -> L7a
            defpackage.bq1.p = r1     // Catch: java.lang.Throwable -> L7a
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L7a
            r1[r10] = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Class[] r3 = new java.lang.Class[r10]     // Catch: java.lang.Throwable -> L7a
            r1[r6] = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r0 = r0.invoke(r5, r1)     // Catch: java.lang.Throwable -> L7a
            r0.getClass()     // Catch: java.lang.Throwable -> L7a
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Throwable -> L7a
            defpackage.bq1.q = r0     // Catch: java.lang.Throwable -> L7a
            goto L67
        L5b:
            java.lang.reflect.Method r0 = r5.getDeclaredMethod(r4, r2)     // Catch: java.lang.Throwable -> L7a
            defpackage.bq1.p = r0     // Catch: java.lang.Throwable -> L7a
            java.lang.reflect.Method r0 = r5.getDeclaredMethod(r3, r2)     // Catch: java.lang.Throwable -> L7a
            defpackage.bq1.q = r0     // Catch: java.lang.Throwable -> L7a
        L67:
            java.lang.reflect.Method r0 = defpackage.bq1.p     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L7c
            java.lang.reflect.Method r1 = defpackage.bq1.q     // Catch: java.lang.Throwable -> L7a
            if (r1 != 0) goto L70
            goto L7c
        L70:
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> L7a
            java.lang.reflect.Method r0 = defpackage.bq1.q     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L7a
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> L7a
        L7a:
            defpackage.bq1.r = r6
        L7c:
            if (r12 == 0) goto L85
            java.lang.reflect.Method r0 = defpackage.bq1.p     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L85
            r0.invoke(r11, r2)     // Catch: java.lang.Throwable -> L8e
        L85:
            if (r12 != 0) goto L8e
            java.lang.reflect.Method r12 = defpackage.bq1.q     // Catch: java.lang.Throwable -> L8e
            if (r12 == 0) goto L8e
            r12.invoke(r11, r2)     // Catch: java.lang.Throwable -> L8e
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq1.q(android.graphics.Canvas, boolean):void");
    }

    public static up0 r(FrameLayout frameLayout) {
        boolean z;
        boolean z2;
        FrameLayout frameLayout2 = frameLayout;
        while (true) {
            z = frameLayout2 instanceof va2;
            if (z || (frameLayout2 instanceof aq0) || frameLayout2.getParent() == null) {
                break;
            }
            ViewParent parent = frameLayout2.getParent();
            parent.getClass();
            frameLayout2 = parent;
        }
        if (frameLayout2 instanceof aq0) {
            dp0 associatedFragment = ((aq0) frameLayout2).getAssociatedFragment();
            if (associatedFragment != null) {
                return associatedFragment.m();
            }
            w82.f(frameLayout2, " returned nullish fragment", "[RNScreens] Parent fragment providing view ");
            return null;
        }
        if (!z) {
            w82.d("[RNScreens] Expected parent to be a ReactRootView, instead found: ".concat(frameLayout2.getClass().getName()));
            return null;
        }
        va2 va2Var = (va2) frameLayout2;
        Context context = va2Var.getContext();
        while (true) {
            z2 = context instanceof x7;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z2) {
            w82.r("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity");
            return null;
        }
        x7 x7Var = (x7) context;
        if (x7Var.o().c.u().isEmpty()) {
            return x7Var.o();
        }
        try {
            return up0.B(va2Var).m();
        } catch (IllegalStateException unused) {
            return x7Var.o();
        }
    }

    public static final HashSet s(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set g2 = ((sl1) it.next()).g();
            if (g2 == null) {
                return null;
            }
            at.W(hashSet, g2);
        }
        return hashSet;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0113, code lost:
    
        if (r8.equals("none") == false) goto L50;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.v13 t(defpackage.mj1 r20) {
        /*
            Method dump skipped, instructions count: 1556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq1.t(mj1):v13");
    }

    public static FileInputStream u(ReactApplicationContext reactApplicationContext, Uri uri) {
        File createTempFile = File.createTempFile("RequestBodyUtil", "temp", reactApplicationContext.getApplicationContext().getCacheDir());
        createTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
        try {
            InputStream openStream = url.openStream();
            try {
                ReadableByteChannel newChannel = Channels.newChannel(openStream);
                try {
                    fileOutputStream.getChannel().transferFrom(newChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(createTempFile);
                    wu1.h(newChannel, null);
                    wu1.h(openStream, null);
                    fileOutputStream.close();
                    return fileInputStream;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static Drawable v(Context context, int i2) {
        return qi2.b().c(context, i2);
    }

    public static final my w(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        Object obj = null;
        if (hashCode == 79599 ? !str.equals("PUT") : !(hashCode == 2461856 ? str.equals("POST") : hashCode == 75900968 && str.equals("PATCH"))) {
            return null;
        }
        yh2 yh2Var = zh2.Companion;
        nl nlVar = nl.k;
        yh2Var.getClass();
        nlVar.getClass();
        return new my(nlVar, 2, obj);
    }

    public static final InputStream x(ReactApplicationContext reactApplicationContext, String str) {
        List list;
        Collection collection;
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (scheme != null && gy2.D0(scheme, "http", false)) {
                return u(reactApplicationContext, parse);
            }
            if (!gy2.D0(str, "data:", false)) {
                return reactApplicationContext.getContentResolver().openInputStream(parse);
            }
            Pattern compile = Pattern.compile(",");
            compile.getClass();
            yx2.V0(0);
            Matcher matcher = compile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i2 = 0;
                do {
                    arrayList.add(str.subSequence(i2, matcher.start()).toString());
                    i2 = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(i2, str.length()).toString());
                list = arrayList;
            } else {
                list = zk2.w(str.toString());
            }
            if (!list.isEmpty()) {
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collection = us.D0(listIterator.nextIndex() + 1, list);
                        break;
                    }
                }
            }
            collection = zc0.h;
            return new ByteArrayInputStream(Base64.decode(((String[]) collection.toArray(new String[0]))[1], 0));
        } catch (Exception e2) {
            wg0.h("ReactNative", "Could not retrieve file for contentUri ".concat(str), e2);
            return null;
        }
    }

    public static final wl2 z(ee3 ee3Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ae3(pa3.F(ah2.a.b(wl2.class))));
        ae3[] ae3VarArr = (ae3[]) arrayList.toArray(new ae3[0]);
        return (wl2) new z53(ee3Var.g(), new oc0(8, (ae3[]) Arrays.copyOf(ae3VarArr, ae3VarArr.length)), ee3Var instanceof su0 ? ((su0) ee3Var).f() : sy.i).b("androidx.lifecycle.internal.SavedStateHandlesVM", wl2.class);
    }

    public abstract boolean G();

    public abstract void N(boolean z);

    public abstract void O(boolean z);

    public void P(om omVar, Collection collection) {
        omVar.getClass();
        omVar.V(collection);
    }

    public abstract TransformationMethod T(TransformationMethod transformationMethod);

    public abstract void a(om omVar);

    public abstract void j(om omVar, om omVar2);

    public abstract InputFilter[] y(InputFilter[] inputFilterArr);
}
