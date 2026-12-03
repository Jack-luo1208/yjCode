package defpackage;

import android.app.Activity;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.runtime.ReactHostImpl;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ks1 implements v30, a31, md0, fi3, ux, je2, eo2, cq1 {
    public static ks1 i;
    public static final ks1 j = new ks1(1);
    public static final ks1 k = new ks1(2);
    public static final ks1 l = new ks1(3);
    public static final ks1 m = new ks1(4);
    public static final ks1 n = new ks1(5);
    public static final ks1 o = new ks1(6);
    public static final ks1 p = new ks1(7);
    public static final ks1 q = new ks1(8);
    public static final ks1 r = new ks1(9);
    public static final ks1 s = new ks1(10);
    public static final ks1 t = new ks1(11);
    public static final ks1 u = new ks1(12);
    public final /* synthetic */ int h;

    public /* synthetic */ ks1(int i2) {
        this.h = i2;
    }

    public ks1(ReactHostImpl reactHostImpl) {
        this.h = 26;
    }

    public static j10 b(j10 j10Var) {
        j10 m2;
        try {
            if (j10.D(j10Var)) {
                j10Var.getClass();
                if (j10Var.u() instanceof k10) {
                    k10 k10Var = (k10) j10Var.u();
                    synchronized (k10Var) {
                        m2 = j10.m(k10Var.k);
                    }
                    j10Var.close();
                    return m2;
                }
            }
            j10.n(j10Var);
            return null;
        } catch (Throwable th) {
            j10.n(j10Var);
            throw th;
        }
    }

    public static int j(double d, double[] dArr) {
        int i2 = 1;
        while (i2 < dArr.length - 1 && dArr[i2] < d) {
            i2++;
        }
        return i2 - 1;
    }

    public static pi k(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int hashCode = lowerCase.hashCode();
        if (hashCode == -1338941519) {
            if (lowerCase.equals("dashed")) {
                return pi.j;
            }
            return null;
        }
        if (hashCode == -1325970902) {
            if (lowerCase.equals("dotted")) {
                return pi.k;
            }
            return null;
        }
        if (hashCode == 109618859 && lowerCase.equals("solid")) {
            return pi.i;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r23.equals("extend") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        if (r24.equals("extend") != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double m(double r13, double r15, double r17, double r19, double r21, java.lang.String r23, java.lang.String r24) {
        /*
            r0 = r23
            r1 = r24
            int r2 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            r3 = 0
            java.lang.String r5 = "Invalid extrapolation type "
            java.lang.String r6 = "extend"
            java.lang.String r7 = "identity"
            java.lang.String r8 = "clamp"
            r9 = 94742715(0x5a5a8bb, float:1.5578507E-35)
            r10 = -135761730(0xfffffffff7e870be, float:-9.428903E33)
            r11 = -1289044198(0xffffffffb32abf1a, float:-3.9755015E-8)
            if (r2 >= 0) goto L47
            if (r0 == 0) goto L3d
            int r12 = r0.hashCode()
            if (r12 == r11) goto L36
            if (r12 == r10) goto L2f
            if (r12 != r9) goto L3d
            boolean r13 = r0.equals(r8)
            if (r13 == 0) goto L3d
            r13 = r15
            goto L47
        L2f:
            boolean r1 = r0.equals(r7)
            if (r1 == 0) goto L3d
            return r13
        L36:
            boolean r12 = r0.equals(r6)
            if (r12 == 0) goto L3d
            goto L47
        L3d:
            java.lang.String r13 = "for left extrapolation"
            java.lang.String r13 = defpackage.jv1.g(r5, r0, r13)
            defpackage.w82.g(r13)
            return r3
        L47:
            int r0 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r0 <= 0) goto L78
            if (r1 == 0) goto L6e
            int r0 = r1.hashCode()
            if (r0 == r11) goto L67
            if (r0 == r10) goto L60
            if (r0 != r9) goto L6e
            boolean r13 = r1.equals(r8)
            if (r13 == 0) goto L6e
            r13 = r17
            goto L78
        L60:
            boolean r0 = r1.equals(r7)
            if (r0 == 0) goto L6e
            return r13
        L67:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L6e
            goto L78
        L6e:
            java.lang.String r13 = "for right extrapolation"
            java.lang.String r13 = defpackage.jv1.g(r5, r1, r13)
            defpackage.w82.g(r13)
            return r3
        L78:
            int r0 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r0 != 0) goto L7d
            goto L83
        L7d:
            int r0 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r0 != 0) goto L85
            if (r2 > 0) goto L84
        L83:
            return r19
        L84:
            return r21
        L85:
            double r0 = r21 - r19
            double r13 = r13 - r15
            double r13 = r13 * r0
            double r0 = r17 - r15
            double r13 = r13 / r0
            double r13 = r13 + r19
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks1.m(double, double, double, double, double, java.lang.String, java.lang.String):double");
    }

    public static rk2 o(n31 n31Var) {
        n31Var.getClass();
        return new rk2((jg2) n31Var);
    }

    @Override // defpackage.v30
    public float a(Activity activity) {
        return activity.getResources().getDisplayMetrics().density;
    }

    @Override // defpackage.fi3
    public bi3 c(Activity activity, v30 v30Var) {
        v30Var.getClass();
        pj.a.getClass();
        return new bi3(new nj(oj.a().z(activity)), v30Var.a(activity));
    }

    @Override // defpackage.md0
    public Boolean d() {
        return Boolean.TRUE;
    }

    public void e(File file) {
        file.getClass();
        if (file.delete() || !file.exists()) {
            return;
        }
        w82.j("failed to delete ", file);
    }

    @Override // defpackage.cq1
    public boolean f(String str) {
        System.loadLibrary(str);
        return true;
    }

    public void g(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            w82.j("not a readable directory: ", file);
            return;
        }
        for (File file2 : listFiles) {
            file2.getClass();
            if (file2.isDirectory()) {
                g(file2);
            }
            if (!file2.delete()) {
                w82.j("failed to delete ", file2);
                return;
            }
        }
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.BOOLEAN_ARRAY;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.FLOAT_ARRAY;
            default:
                return gj2.UNKNOWN;
        }
    }

    public boolean h(File file) {
        file.getClass();
        return file.exists();
    }

    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        if (!(unsatisfiedLinkError instanceof lt2) || (unsatisfiedLinkError instanceof kt2)) {
            return false;
        }
        String str = ((lt2) unsatisfiedLinkError).h;
        StringBuilder sb = new StringBuilder("Reunpacking NonApk UnpackingSoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(str == null ? "" : ", retrying for specific library ".concat(str));
        Log.e("SoLoader", sb.toString());
        for (mt2 mt2Var : mt2VarArr) {
            if (mt2Var instanceof v93) {
                v93 v93Var = (v93) mt2Var;
                if (v93Var instanceof cf) {
                    continue;
                } else {
                    try {
                        Log.e("SoLoader", "Runpacking " + v93Var.b());
                        v93Var.d(2);
                    } catch (Exception e) {
                        Log.e("SoLoader", "Encountered an exception while reunpacking " + v93Var.b() + " for library " + str + ": ", e);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public e80 l(m70 m70Var) {
        hb0 hb0Var = new hb0(m70Var.a, m70Var.c, m70Var.b, m70Var.h);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        return new e80(hb0Var, m70Var.g, new d80(m70Var.f, m70Var.e, m70Var.d), m70Var.i, m70Var.h, newSingleThreadExecutor);
    }

    public void n(File file, File file2) {
        file.getClass();
        file2.getClass();
        e(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    @Override // defpackage.eo2
    public void onScrollLimit(int i2, int i3, int i4, boolean z) {
    }

    @Override // defpackage.eo2
    public void onScrollProgress(int i2, int i3, int i4, int i5) {
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        WritableArray writableArray = null;
        int i2 = 0;
        switch (this.h) {
            case 4:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null) {
                    writableArray = Arguments.createArray();
                    int length = zArr.length;
                    while (i2 < length) {
                        writableArray.pushBoolean(zArr[i2]);
                        i2++;
                    }
                }
                return writableArray;
            case BinaryTag.DOUBLE /* 5 */:
                float[] fArr = (float[]) obj;
                if (fArr != null) {
                    writableArray = Arguments.createArray();
                    int length2 = fArr.length;
                    while (i2 < length2) {
                        writableArray.pushDouble(fArr[i2]);
                        i2++;
                    }
                }
                return writableArray;
            default:
                return obj;
        }
    }

    public String toString() {
        switch (this.h) {
            case 3:
                return "FileSystem.SYSTEM";
            default:
                return super.toString();
        }
    }
}
