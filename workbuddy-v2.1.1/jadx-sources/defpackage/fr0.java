package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.widget.EdgeEffect;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.util.RCTLog;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemFileHandle;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class fr0 {
    public static nx1 a = null;
    public static volatile boolean b = false;
    public static final float[][] c = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] d = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] e = {95.047f, 100.0f, 108.883f};
    public static final float[][] f = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final p4 g = new p4(3);
    public static final p4 h = new p4(2);
    public static final byte[] i = {48, 49, 53, 0};
    public static final byte[] j = {48, 49, 48, 0};
    public static final byte[] k = {48, 48, 57, 0};
    public static final byte[] l = {48, 48, 53, 0};
    public static final byte[] m = {48, 48, 49, 0};
    public static final byte[] n = {48, 48, 49, 0};
    public static final byte[] o = {48, 48, 50, 0};
    public static final w13 p = new w13(2);
    public static boolean q = true;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Comparable A(defpackage.fr0 r4, defpackage.a60 r5, defpackage.rw r6) {
        /*
            boolean r0 = r6 instanceof defpackage.gx
            if (r0 == 0) goto L13
            r0 = r6
            gx r0 = (defpackage.gx) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            gx r0 = new gx
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.i
            int r1 = r0.k
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            fr0 r4 = r0.h
            defpackage.f73.f0(r6)
            goto L5c
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.f73.f0(r6)
            n93 r6 = r4.n()
            r5.getClass()
            r6.getClass()
            n93 r1 = r5.a
            fr0 r1 = r1.c()
            aq1 r5 = r1.D(r6, r5)
            android.net.Uri r6 = r4.M(r5)
            if (r6 != 0) goto L72
            n93 r6 = r4.n()
            r0.h = r4
            r0.k = r2
            java.lang.Object r6 = r5.e0(r6, r0)
            fy r5 = defpackage.fy.h
            if (r6 != r5) goto L5c
            return r5
        L5c:
            android.net.Uri r6 = (android.net.Uri) r6
            n93 r4 = r4.n()
            boolean r4 = r4.i()
            if (r4 == 0) goto L69
            return r6
        L69:
            tl2 r4 = new tl2
            java.lang.String r5 = "Failed to delete source after move"
            r6 = 6
            r4.<init>(r5, r6)
            throw r4
        L72:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr0.A(fr0, a60, rw):java.lang.Comparable");
    }

    public static float B(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return jb0.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.bm C(defpackage.xu0 r26) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr0.C(xu0):bm");
    }

    public static m01 E(iz izVar, int i2, WindowInsets windowInsets) {
        if (windowInsets == null) {
            return m01.e;
        }
        m01 h2 = wh3.g(null, windowInsets).a.h(i2);
        h2.getClass();
        return h2;
    }

    public static r73 F(List list, p73 p73Var, k00 k00Var, ArrayList arrayList) {
        if (p73Var == null) {
            a(1);
            throw null;
        }
        if (k00Var == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        r73 G = G(list, p73Var, k00Var, arrayList, null);
        if (G != null) {
            return G;
        }
        throw new AssertionError("Substitution failed");
    }

    public static r73 G(List list, p73 p73Var, k00 k00Var, List list2, boolean[] zArr) {
        if (p73Var == null) {
            a(6);
            throw null;
        }
        if (k00Var == null) {
            a(7);
            throw null;
        }
        if (list2 == null) {
            a(8);
            throw null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            h73 h73Var = (h73) it.next();
            i73 K0 = i73.K0(k00Var, h73Var.getAnnotations(), h73Var.E(), h73Var.R(), h73Var.getName(), i2, h73Var.u());
            hashMap.put(h73Var.s(), new cx2(K0.J()));
            hashMap2.put(h73Var, K0);
            list2.add(K0);
            i2++;
        }
        int i3 = 1;
        dx2 dx2Var = new dx2(i3, hashMap);
        r73 e2 = r73.e(p73Var, dx2Var);
        r73 e3 = r73.e(new co(p73Var, i3), dx2Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            h73 h73Var2 = (h73) it2.next();
            i73 i73Var = (i73) hashMap2.get(h73Var2);
            for (ed1 ed1Var : h73Var2.getUpperBounds()) {
                cr c2 = ed1Var.h0().c();
                ed1 h2 = (((c2 instanceof h73) && ij.x((h73) c2, null, null)) ? e2 : e3).h(ed1Var, ib3.l);
                if (h2 == null) {
                    return null;
                }
                if (h2 != ed1Var && zArr != null) {
                    zArr[0] = true;
                }
                if (i73Var.s) {
                    w82.r("Type parameter descriptor is already initialized: ".concat(i73Var.M0()));
                    return null;
                }
                if (!pa3.S(h2)) {
                    i73Var.r.add(h2);
                }
            }
            if (i73Var.s) {
                w82.r("Type parameter descriptor is already initialized: ".concat(i73Var.M0()));
                return null;
            }
            i73Var.s = true;
        }
        return e2;
    }

    public static void H(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            lb.k(viewGroup, z);
        } else if (q) {
            try {
                lb.k(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                q = false;
            }
        }
    }

    public static final long I(String str, long j2, long j3, long j4) {
        String str2;
        int i2 = wz2.a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j2;
        }
        Long v0 = fy2.v0(str2);
        if (v0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = v0.longValue();
        if (j3 <= longValue && longValue <= j4) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + longValue + '\'').toString());
    }

    public static int J(int i2, int i3, String str) {
        return (int) I(str, i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Pair K(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public static xo0 L(gp1 gp1Var) {
        gp1Var.getClass();
        String b2 = gp1Var.b();
        b2.getClass();
        return new xo0(new yo0(b2, xo0.c.a, gp1Var));
    }

    public static void N(Object obj) {
        if (obj instanceof vi3) {
            throw ((vi3) obj).a;
        }
    }

    public static ra3 O(ed0 ed0Var) {
        ed0Var.getClass();
        InputStream r = ed0Var.r();
        try {
            if (r == null) {
                return new qa3(false, "No input stream available");
            }
            try {
                au0 a2 = au0.a(r);
                ArrayList arrayList = a2.e;
                boolean z = a2.f;
                if (!z) {
                    throw new IllegalStateException("getScreenWidth called before decode");
                }
                int i2 = a2.c;
                if (!z) {
                    throw new IllegalStateException("getScreenHeight called before decode");
                }
                int i3 = a2.d;
                if (i2 <= 0 || i3 <= 0) {
                    qa3 qa3Var = new qa3(false, "GIF invalid logical screen size: " + i2 + " x " + i3);
                    r.close();
                    return qa3Var;
                }
                int i4 = i2 * i3;
                if (!z) {
                    throw new IllegalStateException("getFrameCount called before decode");
                }
                int size = i4 * arrayList.size();
                if (size <= 100000000) {
                    r.close();
                    return qa3.k;
                }
                if (!a2.f) {
                    throw new IllegalStateException("getFrameCount called before decode");
                }
                qa3 qa3Var2 = new qa3(false, "GIF too large: " + i2 + " x " + i3 + " x " + arrayList.size() + " frames = " + size + " pixels");
                r.close();
                return qa3Var2;
            } finally {
            }
        } catch (Exception e2) {
            return new qa3(false, st2.j("Error parsing GIF: ", e2.getMessage()));
        }
    }

    public static final void P(ReactContext reactContext, String str) {
        if (reactContext != null && reactContext.hasActiveReactInstance()) {
            ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook("warn", str);
        }
        wg0.t("ReactNative", str);
    }

    public static float Q() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static /* synthetic */ void a(int i2) {
        String str = i2 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 4 ? 3 : 2];
        switch (i2) {
            case 1:
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i2 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i2 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String format = String.format(str, objArr);
        if (i2 == 4) {
            throw new IllegalStateException(format);
        }
    }

    public static final void b(int i2) {
        if (i2 >= 1) {
            return;
        }
        ya.f(jv1.d(i2, "Expected positive parallelism level, but got "));
    }

    public static int c(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    public static boolean d(File file, Resources resources, int i2) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i2);
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            boolean e2 = e(file, inputStream);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            return e2;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static boolean e(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return true;
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    public static lt2 f(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        lt2 lt2Var;
        if (unsatisfiedLinkError.getMessage() == null || !unsatisfiedLinkError.getMessage().contains("ELF")) {
            Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
            if (matcher.find()) {
                Log.w("SoLoader", "Library name is corrupted, contains non-ASCII characters " + matcher.group());
                wa2.n("Corrupted lib name detected");
                lt2Var = new jt2(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
            } else {
                lt2Var = new lt2(str, unsatisfiedLinkError.toString());
            }
        } else {
            wa2.n("Corrupted lib file detected");
            lt2Var = new jt2(str, unsatisfiedLinkError.toString());
        }
        lt2Var.initCause(unsatisfiedLinkError);
        return lt2Var;
    }

    public static i63 g(boolean z, h10 h10Var, jd1 jd1Var, int i2) {
        if ((i2 & 4) != 0) {
            h10Var = h10.s;
        }
        h10 h10Var2 = h10Var;
        if ((i2 & 8) != 0) {
            jd1Var = jd1.a;
        }
        return new i63(z, true, h10Var2, jd1Var, kd1.a);
    }

    public static ul2 h(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new ul2();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                str.getClass();
                hashMap.put(str, bundle2.get(str));
            }
            return new ul2(hashMap);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            w82.r("Invalid bundle passed as restored state");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = parcelableArrayList.get(i2);
            obj.getClass();
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i2));
        }
        return new ul2(linkedHashMap);
    }

    public static final ly1 i(fy1 fy1Var) {
        fy1Var.getClass();
        int i2 = fy1Var.a.c.b;
        my1 my1Var = new my1(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            yz yzVar = r00.a;
            ByteBuffer allocate = ByteBuffer.allocate(16384);
            allocate.getClass();
            my1Var.a(allocate);
        }
        return my1Var;
    }

    public static boolean j(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            z = j(file2) && z;
        }
        return z;
    }

    public static FileSystemFileHandle k(Uri uri, FileMode fileMode, ContentResolver contentResolver) {
        FileChannel channel;
        uri.getClass();
        if (fileMode == FileMode.READ_WRITE) {
            throw new tl2(11);
        }
        ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(uri, fileMode.getDescriptor());
        if (openFileDescriptor == null) {
            throw new bs(jv1.e(uri, "Could not open file descriptor for uri: "), (Throwable) null);
        }
        int i2 = pi0.a[fileMode.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                channel = new FileInputStream(openFileDescriptor.getFileDescriptor()).getChannel();
                channel.getClass();
                return new FileSystemFileHandle(channel, fileMode, openFileDescriptor);
            }
            if (i2 != 4) {
                throw new bs("Unsupported file mode: '" + fileMode + "'", (Throwable) null);
            }
        }
        channel = new FileOutputStream(openFileDescriptor.getFileDescriptor()).getChannel();
        channel.getClass();
        return new FileSystemFileHandle(channel, fileMode, openFileDescriptor);
    }

    public static final lq l(hp1 hp1Var, int i2) {
        hp1Var.getClass();
        return f00.A(hp1Var.l0(i2), hp1Var.b(i2));
    }

    public static float m(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return jb0.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final Field o(v91 v91Var) {
        v91Var.getClass();
        ca1 c2 = ma3.c(v91Var);
        if (c2 != null) {
            return (Field) c2.r.getValue();
        }
        return null;
    }

    public static final Method p(k81 k81Var) {
        um o2;
        k81Var.getClass();
        o71 a2 = ma3.a(k81Var);
        Member b2 = (a2 == null || (o2 = a2.o()) == null) ? null : o2.b();
        if (b2 instanceof Method) {
            return (Method) b2;
        }
        return null;
    }

    public static final ArrayList q(p71 p71Var) {
        p71Var.getClass();
        zg2 zg2Var = ((t71) ((w71) p71Var).j.getValue()).m;
        v91 v91Var = t71.o[13];
        Object invoke = zg2Var.invoke();
        invoke.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Collection) invoke) {
            o71 o71Var = (o71) obj;
            if (!(o71Var.r().z() != null) && (o71Var instanceof o91)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final gp1 r(hp1 hp1Var, int i2) {
        hp1Var.getClass();
        return gp1.d(hp1Var.getString(i2));
    }

    public static File t(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static int w(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = e;
        return ot.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static float x(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static MappedByteBuffer y(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public abstract aq1 D(n93 n93Var, a60 a60Var);

    public Uri M(aq1 aq1Var) {
        aq1Var.getClass();
        return null;
    }

    public abstract n93 n();

    public abstract int s(View view, ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int u();

    public abstract ViewPropertyAnimator v(View view, int i2);

    public Object z(a60 a60Var, xj0 xj0Var) {
        return A(this, a60Var, xj0Var);
    }
}
