package com.facebook.soloader;

import android.os.StrictMode;
import android.os.Trace;
import defpackage.fr0;
import defpackage.iz0;
import defpackage.mn1;
import defpackage.pa3;
import defpackage.qt1;
import defpackage.st1;
import defpackage.st2;
import defpackage.tb0;
import defpackage.ub0;
import defpackage.wa2;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class d {
    public static final iz0 a;

    static {
        new ReentrantReadWriteLock();
        iz0 iz0Var = new iz0();
        iz0Var.add("libEGL.so");
        iz0Var.add("libGLESv2.so");
        iz0Var.add("libGLESv3.so");
        iz0Var.add("libOpenSLES.so");
        iz0Var.add("libandroid.so");
        iz0Var.add("libc.so");
        iz0Var.add("libdl.so");
        iz0Var.add("libjnigraphics.so");
        iz0Var.add("liblog.so");
        iz0Var.add("libm.so");
        iz0Var.add("libstdc++.so");
        iz0Var.add("libz.so");
        a = iz0Var;
    }

    public static String[] a(String str, tb0 tb0Var) {
        boolean z = SoLoader.a;
        if (z) {
            Api18TraceUtils.a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        AtomicReference atomicReference = st1.a;
        qt1[] qt1VarArr = (qt1[]) atomicReference.get();
        if (qt1VarArr != null && qt1VarArr.length > 0) {
            qt1 qt1Var = qt1VarArr[0];
            throw null;
        }
        try {
            try {
                String[] w = pa3.w(tb0Var);
                qt1[] qt1VarArr2 = (qt1[]) atomicReference.get();
                if (qt1VarArr2 != null && qt1VarArr2.length > 0) {
                    qt1 qt1Var2 = qt1VarArr2[0];
                    throw null;
                }
                if (z) {
                    Trace.endSection();
                }
                return w;
            } catch (RuntimeException e) {
                throw e;
            } catch (mn1 e2) {
                throw fr0.f(str, e2);
            } catch (Error e3) {
                throw e3;
            }
        } catch (Throwable th) {
            qt1[] qt1VarArr3 = (qt1[]) st1.a.get();
            if (qt1VarArr3 != null && qt1VarArr3.length > 0) {
                qt1 qt1Var3 = qt1VarArr3[0];
                throw null;
            }
            if (SoLoader.a) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public static void b(String str, ub0 ub0Var, int i, StrictMode.ThreadPolicy threadPolicy) {
        String[] a2 = a(str, ub0Var);
        StringBuilder q = st2.q("Loading ", str, "'s dependencies: ");
        q.append(Arrays.toString(a2));
        wa2.n(q.toString());
        for (String str2 : a2) {
            if (!str2.startsWith("/") && !a.contains(str2)) {
                SoLoader.k(str2, i, threadPolicy);
            }
        }
    }
}
