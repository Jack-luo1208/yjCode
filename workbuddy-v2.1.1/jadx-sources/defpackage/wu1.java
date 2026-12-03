package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.icu.util.ULocale;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import expo.modules.adapters.react.NativeModulesProxy;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wu1 {
    public static final int[] a = new int[0];
    public static final Object[] b = new Object[0];
    public static final kc0 c = new kc0("KotlinTypeRefiner", 1);
    public static final long[] d;
    public static ArrayList e;
    public static l f;

    static {
        long[] jArr = {-9187201950435737345L, -1};
        d = jArr;
        jArr[0] = (jArr[0] & (-256)) | 255;
    }

    public static final NativeModulesProxy B(ReactContext reactContext) {
        NativeModule nativeModule;
        Object obj;
        if (reactContext.isBridgeless()) {
            Collection<NativeModule> nativeModules = ((v23) reactContext).a.getNativeModules();
            if (nativeModules != null) {
                Iterator<T> it = nativeModules.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((NativeModule) obj) instanceof NativeModulesProxy) {
                        break;
                    }
                }
                nativeModule = (NativeModule) obj;
            } else {
                nativeModule = null;
            }
            if (nativeModule instanceof NativeModulesProxy) {
                return (NativeModulesProxy) nativeModule;
            }
        } else {
            CatalystInstance catalystInstance = reactContext.getCatalystInstance();
            NativeModule nativeModule2 = catalystInstance != null ? catalystInstance.getNativeModule("NativeUnimoduleProxy") : null;
            if (nativeModule2 instanceof NativeModulesProxy) {
                return (NativeModulesProxy) nativeModule2;
            }
        }
        return null;
    }

    public static l C() {
        l lVar;
        l lVar2 = f;
        if (lVar2 != null) {
            return lVar2;
        }
        Object obj = null;
        try {
            lVar = new l(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 11);
        } catch (NoSuchMethodException unused) {
            lVar = new l(obj, obj, obj, obj, 11);
        }
        f = lVar;
        return lVar;
    }

    public static boolean D(Context context) {
        context.getClass();
        return (context.getApplicationInfo().flags & 4194304) != 0 && (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_forceRTL", false) || gy2.x0(System.getProperty("FORCE_RTL_FOR_TESTING", "false"), "true") || (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_allowRTL", true) && TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().getLocales().get(0)) == 1));
    }

    public static final boolean E(int i, String str) {
        char charAt = str.charAt(i);
        return 'A' <= charAt && charAt < '[';
    }

    public static final float F(float f2, float f3) {
        return f3 > 0.0f ? f2 / f3 : jo0.b0(f2);
    }

    public static final float G(View view, float f2) {
        view.getClass();
        return F(f2, view.getResources().getDisplayMetrics().density);
    }

    public static byte[] H(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read < 0) {
                w82.r(jv1.d(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += read;
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] I(java.io.FileInputStream r8, int r9, int r10) {
        /*
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: java.lang.Throwable -> L2e
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            boolean r6 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            boolean r6 = r0.needsDictionary()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            if (r4 >= r9) goto L57
            int r6 = r8.read(r2)     // Catch: java.lang.Throwable -> L2e
            if (r6 < 0) goto L3b
            r0.setInput(r2, r3, r6)     // Catch: java.lang.Throwable -> L2e
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: java.lang.Throwable -> L2e java.util.zip.DataFormatException -> L30
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto Le
        L2e:
            r8 = move-exception
            goto L8a
        L30:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L3b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L57:
            if (r4 != r9) goto L6b
            boolean r8 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L63
            r0.end()
            return r1
        L63:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            r8.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L8a:
            r0.end()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.I(java.io.FileInputStream, int, int):byte[]");
    }

    public static final String J(BufferedReader bufferedReader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = bufferedReader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = bufferedReader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        stringWriter2.getClass();
        return stringWriter2;
    }

    public static long K(InputStream inputStream, int i) {
        byte[] H = H(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (H[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static final int L(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        ya.i("[RNScreens] Unable to resolve Material theme dimension.");
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.HashMap, java.util.Map] */
    public static HashMap M(List list, HashMap hashMap, List list2) {
        jp0 j;
        u21 u21Var;
        HashMap hashMap2 = new HashMap();
        if (((String) aq1.e("localeMatcher", hashMap)).equals("lookup")) {
            String[] strArr = (String[]) list.toArray(new String[list.size()]);
            String[] A = aq1.A();
            j = new jp0(12);
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    j.i = new jh1(ULocale.getDefault(ULocale.Category.FORMAT));
                    break;
                }
                jh1 l = bq1.l(strArr[i]);
                l.a();
                ULocale.Builder builder = new ULocale.Builder();
                builder.setLocale(l.a);
                builder.clearExtensions();
                String d2 = aq1.d(builder.build().toLanguageTag(), A);
                if (!d2.isEmpty()) {
                    j.i = bq1.l(d2);
                    j.j = l.b();
                    break;
                }
                i++;
            }
        } else {
            j = aq1.j((String[]) list.toArray(new String[list.size()]));
        }
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            u21 u21Var2 = aq1.k;
            if (((HashMap) j.j).isEmpty() || !((HashMap) j.j).containsKey(str)) {
                u21Var = u21Var2;
            } else {
                ?? r4 = (String) ((HashMap) j.j).get(str);
                boolean isEmpty = r4.isEmpty();
                u21 u21Var3 = r4;
                if (isEmpty) {
                    u21Var3 = "true";
                }
                hashSet.add(str);
                u21Var = u21Var3;
            }
            u21 u21Var4 = u21Var;
            if (hashMap.containsKey(str)) {
                ?? e2 = aq1.e(str, hashMap);
                boolean z = e2 instanceof String;
                u21 u21Var5 = e2;
                if (z) {
                    boolean isEmpty2 = ((String) e2).isEmpty();
                    u21Var5 = e2;
                    if (isEmpty2) {
                        u21Var5 = Boolean.TRUE;
                    }
                }
                u21Var4 = u21Var;
                if (!(u21Var5 instanceof v21)) {
                    boolean equals = u21Var5.equals(u21Var);
                    u21Var4 = u21Var;
                    if (!equals) {
                        hashSet.remove(str);
                        u21Var4 = u21Var5;
                    }
                }
            }
            boolean z2 = u21Var4 instanceof u21;
            u21 u21Var6 = u21Var4;
            if (!z2) {
                u21Var6 = m93.c(str, u21Var4);
            }
            if (!(u21Var6 instanceof String) || m93.a(str, (String) u21Var6, (jh1) j.i)) {
                hashMap2.put(str, u21Var6);
            } else {
                hashMap2.put(str, u21Var2);
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            ArrayList arrayList = new ArrayList();
            String str3 = (String) m93.c(str2, (String) ((HashMap) j.j).get(str2));
            if (str3 == null || m93.a(str2, str3, (jh1) j.i)) {
                arrayList.add(str3);
                ((jh1) j.i).c(str2, arrayList);
            }
        }
        hashMap2.put("locale", (jh1) j.i);
        return hashMap2;
    }

    public static final Object N(im2 im2Var, im2 im2Var2, Function2 function2) {
        Object vtVar;
        Object F;
        try {
            f73.k(function2);
            vtVar = function2.invoke(im2Var2, im2Var);
        } catch (f80 e2) {
            Throwable th = e2.h;
            im2Var.E(new vt(th, false));
            throw th;
        } catch (Throwable th2) {
            vtVar = new vt(th2, false);
        }
        fy fyVar = fy.h;
        if (vtVar == fyVar || (F = im2Var.F(vtVar)) == bq1.g) {
            return fyVar;
        }
        im2Var.V();
        if (F instanceof vt) {
            throw ((vt) F).a;
        }
        return bq1.R(F);
    }

    public static final String O(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('A' <= charAt && charAt < '[') {
                charAt = Character.toLowerCase(charAt);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static final t52 P(tv1 tv1Var) {
        tv1Var.getClass();
        if (!(tv1Var instanceof rv1)) {
            if (tv1Var.equals(sv1.a)) {
                return s52.a;
            }
            ka1.a();
            return null;
        }
        if (!(tv1Var instanceof qv1)) {
            rv1 rv1Var = (rv1) tv1Var;
            return new r52((Class) rv1Var.a.i, rv1Var.b, rv1Var.c);
        }
        qv1 qv1Var = (qv1) tv1Var;
        Class cls = (Class) qv1Var.a.i;
        boolean z = qv1Var.b;
        mv1 mv1Var = qv1Var.c;
        List list = qv1Var.d;
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(P((tv1) it.next()));
        }
        return new q52(cls, z, mv1Var, arrayList);
    }

    public static rz Q(Object obj) {
        return new rz(obj.getClass().getSimpleName());
    }

    public static final Object R(mv2 mv2Var) {
        mv2Var.getClass();
        if (mv2Var.equals(kv2.a)) {
            return null;
        }
        if (mv2Var instanceof lv2) {
            return ((lv2) mv2Var).a;
        }
        ka1.a();
        return null;
    }

    public static void S(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void T(ByteArrayOutputStream byteArrayOutputStream, int i) {
        S(byteArrayOutputStream, i, 2);
    }

    public static final mw a(vx vxVar) {
        if (vxVar.get(is1.q) == null) {
            vxVar = vxVar.plus(new w41());
        }
        return new mw(vxVar);
    }

    public static final WritableMap b(Rect rect) {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("x", jo0.b0(rect.left));
        createMap.putDouble("y", jo0.b0(rect.top));
        createMap.putDouble("width", jo0.b0(rect.width()));
        createMap.putDouble("height", jo0.b0(rect.height()));
        return createMap;
    }

    public static final float c(float f2, float f3) {
        float pow = (f3 * (f2 < Math.abs(f3) ? 1.0f + ((float) Math.pow((f2 / Math.abs(f3)) - 1.0f, 3.0d)) : 1.0f)) + f2;
        if (pow < 0.0f) {
            return 0.0f;
        }
        return pow;
    }

    public static final int d(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int e(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static final void f(ey eyVar, CancellationException cancellationException) {
        u41 u41Var = (u41) eyVar.getI().get(is1.q);
        if (u41Var != null) {
            u41Var.r(cancellationException);
        } else {
            ya.w("Scope cannot be cancelled because it does not have a job: ", eyVar);
        }
    }

    public static final String g(String str) {
        char charAt;
        str.getClass();
        if (str.length() == 0 || 'a' > (charAt = str.charAt(0)) || charAt >= '{') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(Character.toUpperCase(charAt));
        sb.append((CharSequence) str, 1, str.length());
        return sb.toString();
    }

    public static final void h(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                f73.b(th, th2);
            }
        }
    }

    public static byte[] i(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static int j(gf2 gf2Var, pf pfVar, View view, View view2, ve2 ve2Var, boolean z) {
        if (ve2Var.v() == 0 || gf2Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(ve2.H(view) - ve2.H(view2)) + 1;
        }
        return Math.min(pfVar.p(), pfVar.f(view2) - pfVar.i(view));
    }

    public static int k(gf2 gf2Var, pf pfVar, View view, View view2, ve2 ve2Var, boolean z, boolean z2) {
        if (ve2Var.v() == 0 || gf2Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (gf2Var.b() - Math.max(ve2.H(view), ve2.H(view2))) - 1) : Math.max(0, Math.min(ve2.H(view), ve2.H(view2)));
        if (z) {
            return Math.round((max * (Math.abs(pfVar.f(view2) - pfVar.i(view)) / (Math.abs(ve2.H(view) - ve2.H(view2)) + 1))) + (pfVar.o() - pfVar.i(view)));
        }
        return max;
    }

    public static int l(gf2 gf2Var, pf pfVar, View view, View view2, ve2 ve2Var, boolean z) {
        if (ve2Var.v() == 0 || gf2Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return gf2Var.b();
        }
        return (int) (((pfVar.f(view2) - pfVar.i(view)) / (Math.abs(ve2.H(view) - ve2.H(view2)) + 1)) * gf2Var.b());
    }

    public static void m(File file, File file2) {
        ArrayList arrayList;
        File[] listFiles;
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer("Source '");
            stringBuffer.append(file);
            stringBuffer.append("' does not exist");
            throw new FileNotFoundException(stringBuffer.toString());
        }
        if (!file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer("Source '");
            stringBuffer2.append(file);
            stringBuffer2.append("' exists but is not a directory");
            ya.o(stringBuffer2);
            return;
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuffer stringBuffer3 = new StringBuffer("Source '");
            stringBuffer3.append(file);
            stringBuffer3.append("' and destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' are the same");
            ya.o(stringBuffer3);
            return;
        }
        if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath()) || (listFiles = file.listFiles()) == null || listFiles.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(listFiles.length);
            for (File file3 : listFiles) {
                arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
            }
        }
        p(file, file2, arrayList);
    }

    public static void n(File file, File file2) {
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer("Source '");
            stringBuffer.append(file);
            stringBuffer.append("' does not exist");
            throw new FileNotFoundException(stringBuffer.toString());
        }
        if (file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer("Source '");
            stringBuffer2.append(file);
            stringBuffer2.append("' exists but is a directory");
            ya.o(stringBuffer2);
            return;
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuffer stringBuffer3 = new StringBuffer("Source '");
            stringBuffer3.append(file);
            stringBuffer3.append("' and destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' are the same");
            ya.o(stringBuffer3);
            return;
        }
        if (file2.getParentFile() != null && !file2.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
            StringBuffer stringBuffer4 = new StringBuffer("Destination '");
            stringBuffer4.append(file2);
            stringBuffer4.append("' directory cannot be created");
            ya.o(stringBuffer4);
            return;
        }
        if (!file2.exists() || file2.canWrite()) {
            q(file, file2);
            return;
        }
        StringBuffer stringBuffer5 = new StringBuffer("Destination '");
        stringBuffer5.append(file2);
        stringBuffer5.append("' exists but is read-only");
        ya.o(stringBuffer5);
    }

    public static ps0 o(is0 is0Var, boolean z) {
        String lowerCase;
        is0Var.getClass();
        List list = is0Var.r;
        ps0 ps0Var = new ps0(is0Var, null, 1, z);
        pd1 k0 = is0Var.k0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((h73) obj).R() != ib3.k) {
                break;
            }
            arrayList.add(obj);
        }
        oc L0 = us.L0(arrayList);
        ArrayList arrayList2 = new ArrayList(ws.T(L0));
        Iterator it = L0.iterator();
        while (true) {
            pa0 pa0Var = (pa0) it;
            if (!pa0Var.i.hasNext()) {
                ks2 J = ((h73) us.q0(list)).J();
                pn1 pn1Var = pn1.l;
                u40 u40Var = v40.e;
                zc0 zc0Var = zc0.h;
                ps0Var.N0(null, k0, zc0Var, zc0Var, arrayList2, J, pn1Var, u40Var);
                ps0 ps0Var2 = ps0Var;
                ps0Var2.D = true;
                return ps0Var2;
            }
            uz0 uz0Var = (uz0) pa0Var.next();
            int i = uz0Var.a;
            h73 h73Var = (h73) uz0Var.b;
            String b2 = h73Var.getName().b();
            b2.getClass();
            if (b2.equals("T")) {
                lowerCase = "instance";
            } else if (b2.equals("E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = b2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            ps0 ps0Var3 = ps0Var;
            v6 v6Var = js1.j;
            gp1 e2 = gp1.e(lowerCase);
            ks2 J2 = h73Var.J();
            J2.getClass();
            arrayList2.add(new eb3(ps0Var3, null, i, v6Var, e2, J2, false, false, false, null, xt2.f));
            ps0Var = ps0Var3;
        }
    }

    public static void p(File file, File file2, List list) {
        if (!file2.exists()) {
            if (!file2.mkdirs()) {
                StringBuffer stringBuffer = new StringBuffer("Destination '");
                stringBuffer.append(file2);
                stringBuffer.append("' directory cannot be created");
                ya.o(stringBuffer);
                return;
            }
            file2.setLastModified(file.lastModified());
        } else if (!file2.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer("Destination '");
            stringBuffer2.append(file2);
            stringBuffer2.append("' exists but is not a directory");
            ya.o(stringBuffer2);
            return;
        }
        if (!file2.canWrite()) {
            StringBuffer stringBuffer3 = new StringBuffer("Destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' cannot be written to");
            ya.o(stringBuffer3);
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            StringBuffer stringBuffer4 = new StringBuffer("Failed to list contents of ");
            stringBuffer4.append(file);
            ya.o(stringBuffer4);
            return;
        }
        for (int i = 0; i < listFiles.length; i++) {
            File file3 = new File(file2, listFiles[i].getName());
            if (list == null || !list.contains(listFiles[i].getCanonicalPath())) {
                if (listFiles[i].isDirectory()) {
                    p(listFiles[i], file3, list);
                } else {
                    q(listFiles[i], file3);
                }
            }
        }
    }

    public static void q(File file, File file2) {
        if (file2.exists() && file2.isDirectory()) {
            StringBuffer stringBuffer = new StringBuffer("Destination '");
            stringBuffer.append(file2);
            stringBuffer.append("' exists but is a directory");
            ya.o(stringBuffer);
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                yw0.a(fileInputStream, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
                if (file.length() == file2.length()) {
                    file2.setLastModified(file.lastModified());
                    return;
                }
                StringBuffer stringBuffer2 = new StringBuffer("Failed to copy full contents from '");
                stringBuffer2.append(file);
                stringBuffer2.append("' to '");
                stringBuffer2.append(file2);
                stringBuffer2.append("'");
                ya.o(stringBuffer2);
            } finally {
                int i = yw0.a;
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    public static final float r(View view, float f2) {
        view.getClass();
        float f3 = view.getResources().getDisplayMetrics().density;
        return f3 > 0.0f ? f2 * f3 : jo0.c0(f2);
    }

    public static boolean s(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void t(File file) {
        if (!file.isDirectory()) {
            boolean exists = file.exists();
            if (file.delete()) {
                return;
            }
            if (!exists) {
                StringBuffer stringBuffer = new StringBuffer("File does not exist: ");
                stringBuffer.append(file);
                throw new FileNotFoundException(stringBuffer.toString());
            }
            StringBuffer stringBuffer2 = new StringBuffer("Unable to delete file: ");
            stringBuffer2.append(file);
            ya.o(stringBuffer2);
            return;
        }
        if (file.exists()) {
            if (!file.exists()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(file);
                stringBuffer3.append(" does not exist");
                throw new IllegalArgumentException(stringBuffer3.toString());
            }
            if (!file.isDirectory()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(file);
                stringBuffer4.append(" is not a directory");
                throw new IllegalArgumentException(stringBuffer4.toString());
            }
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                StringBuffer stringBuffer5 = new StringBuffer("Failed to list contents of ");
                stringBuffer5.append(file);
                ya.o(stringBuffer5);
                return;
            }
            IOException e2 = null;
            for (File file2 : listFiles) {
                try {
                    t(file2);
                } catch (IOException e3) {
                    e2 = e3;
                }
            }
            if (e2 != null) {
                throw e2;
            }
            if (file.delete()) {
                return;
            }
            StringBuffer stringBuffer6 = new StringBuffer("Unable to delete directory ");
            stringBuffer6.append(file);
            stringBuffer6.append(".");
            ya.o(stringBuffer6);
        }
    }

    public static ul1 u(f00 f00Var) {
        if (f00Var instanceof f61) {
            f61 f61Var = (f61) f00Var;
            String str = f61Var.p;
            String str2 = f61Var.q;
            str.getClass();
            str2.getClass();
            return new ul1(str.concat(str2));
        }
        if (!(f00Var instanceof e61)) {
            ka1.a();
            return null;
        }
        e61 e61Var = (e61) f00Var;
        String str3 = e61Var.p;
        String str4 = e61Var.q;
        str3.getClass();
        str4.getClass();
        return new ul1(str3 + '#' + str4);
    }

    public static /* synthetic */ Collection v(sl1 sl1Var, j40 j40Var, int i) {
        if ((i & 1) != 0) {
            j40Var = j40.m;
        }
        sl1.a.getClass();
        return sl1Var.f(j40Var, cb1.o);
    }

    public static final p71 w(b81 b81Var) {
        if (b81Var instanceof p71) {
            return (p71) b81Var;
        }
        Object obj = null;
        if (!(b81Var instanceof ga1)) {
            ka1.e("Cannot calculate JVM erasure for type: ", b81Var);
            return null;
        }
        zg2 zg2Var = ((ga1) b81Var).i;
        v91 v91Var = ga1.k[0];
        Object invoke = zg2Var.invoke();
        invoke.getClass();
        List list = (List) invoke;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            da1 da1Var = (da1) next;
            da1Var.getClass();
            cr c2 = ((fa1) da1Var).h.h0().c();
            rn1 rn1Var = c2 instanceof rn1 ? (rn1) c2 : null;
            if (rn1Var != null && rn1Var.m() != nq.i && rn1Var.m() != nq.l) {
                obj = next;
                break;
            }
        }
        da1 da1Var2 = (da1) obj;
        if (da1Var2 == null) {
            da1Var2 = (da1) us.k0(list);
        }
        return da1Var2 != null ? x(da1Var2) : ah2.a.b(Object.class);
    }

    public static final p71 x(da1 da1Var) {
        b81 i = da1Var.i();
        if (i != null) {
            return w(i);
        }
        ka1.e("Cannot calculate JVM erasure for type: ", da1Var);
        return null;
    }

    public static final int y(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                ya.i("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static final ul1 z(g22 g22Var, hp1 hp1Var, vn0 vn0Var, boolean z, boolean z2, boolean z3) {
        g22Var.getClass();
        hp1Var.getClass();
        it0 it0Var = b71.d;
        it0Var.getClass();
        v61 v61Var = (v61) zk2.m(g22Var, it0Var);
        if (v61Var != null) {
            if (z) {
                pg0 pg0Var = c71.a;
                e61 b2 = c71.b(g22Var, hp1Var, vn0Var, z3);
                if (b2 != null) {
                    return u(b2);
                }
            } else if (z2 && (v61Var.i & 2) == 2) {
                t61 t61Var = v61Var.k;
                t61Var.getClass();
                return new ul1(hp1Var.getString(t61Var.j).concat(hp1Var.getString(t61Var.k)));
            }
        }
        return null;
    }
}
