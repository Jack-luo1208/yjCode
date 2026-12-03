package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import defpackage.bq1;
import defpackage.f4;
import defpackage.gs1;
import defpackage.it2;
import defpackage.je2;
import defpackage.jj1;
import defpackage.js1;
import defpackage.k20;
import defpackage.k70;
import defpackage.kt2;
import defpackage.lt2;
import defpackage.mt2;
import defpackage.qt1;
import defpackage.st1;
import defpackage.st2;
import defpackage.wa2;
import defpackage.zk2;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class SoLoader {
    public static js1 b;
    public static int m;
    public static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    public static Context d = null;
    public static volatile mt2[] e = null;
    public static final AtomicInteger f = new AtomicInteger(0);
    public static k20 g = null;
    public static final Set h = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final HashMap i = new HashMap();
    public static final Set j = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final HashMap k = new HashMap();
    public static boolean l = true;
    public static int n = 0;
    public static OpenSourceMergedSoMapping o = null;
    public static final boolean a = true;

    public static void a(ArrayList arrayList) {
        String str = SysUtil$MarshmallowSysdeps.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = st2.k(str2, ":", str);
        }
        Iterator it = new HashSet(Arrays.asList(str.split(":"))).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            wa2.n("adding system library source: " + str3);
            arrayList.add(new k70(new File(str3), 2));
        }
    }

    public static void b(String str, String str2, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (e == null) {
                Log.e("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (a) {
                if (str2 != null) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (mt2 mt2Var : e) {
                            if (p(mt2Var, str, i2, threadPolicy)) {
                                if (z) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        throw kt2.a(str, d, e);
                    } catch (IOException e2) {
                        lt2 lt2Var = new lt2(str, e2.toString());
                        lt2Var.initCause(e2);
                        throw lt2Var;
                    }
                } finally {
                }
            } finally {
                if (a) {
                    if (str2 != null) {
                        Trace.endSection();
                    }
                    Trace.endSection();
                }
                if (z) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            }
        } finally {
        }
    }

    public static int c(Context context) {
        int i2 = n;
        if (i2 != 0) {
            return i2;
        }
        if (context == null) {
            wa2.n("context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i3 = applicationInfo.flags;
        int i4 = (i3 & 1) != 0 ? (i3 & 128) != 0 ? 3 : 2 : 1;
        wa2.n("ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i4);
        return i4;
    }

    public static synchronized f4 d() {
        f4 a2;
        synchronized (SoLoader.class) {
            k20 k20Var = g;
            a2 = k20Var == null ? null : k20Var.a();
        }
        return a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:8:0x0025, B:10:0x002d, B:17:0x004d, B:19:0x003d, B:22:0x004f, B:23:0x0079, B:27:0x0067), top: B:7:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(android.content.Context r5, int r6) {
        /*
            java.lang.String r0 = "SoLoader initialized: "
            boolean r1 = j()
            java.lang.String r2 = "SoLoader"
            if (r1 == 0) goto L10
            java.lang.String r5 = "SoLoader already initialized"
            android.util.Log.w(r2, r5)
            return
        L10:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Initializing SoLoader: "
            r1.<init>(r3)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            android.util.Log.w(r2, r1)
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.allowThreadDiskWrites()
            boolean r3 = g(r5)     // Catch: java.lang.Throwable -> L65
            com.facebook.soloader.SoLoader.l = r3     // Catch: java.lang.Throwable -> L65
            if (r3 == 0) goto L67
            int r3 = c(r5)     // Catch: java.lang.Throwable -> L65
            com.facebook.soloader.SoLoader.n = r3     // Catch: java.lang.Throwable -> L65
            r4 = r6 & 128(0x80, float:1.794E-43)
            if (r4 != 0) goto L4f
            r4 = 2
            if (r3 != r4) goto L3b
            goto L48
        L3b:
            if (r5 == 0) goto L4a
            android.content.pm.ApplicationInfo r3 = r5.getApplicationInfo()     // Catch: java.lang.Throwable -> L65
            int r3 = r3.flags     // Catch: java.lang.Throwable -> L65
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r3 & r4
            if (r3 != 0) goto L4a
        L48:
            r3 = 1
            goto L4b
        L4a:
            r3 = 0
        L4b:
            if (r3 == 0) goto L4f
            r6 = r6 | 8
        L4f:
            h(r5, r6)     // Catch: java.lang.Throwable -> L65
            i(r5, r6)     // Catch: java.lang.Throwable -> L65
            java.lang.String r5 = "Init SoLoader delegate"
            defpackage.wa2.h0(r2, r5)     // Catch: java.lang.Throwable -> L65
            ls1 r5 = new ls1     // Catch: java.lang.Throwable -> L65
            r3 = 22
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L65
            defpackage.bq1.D(r5)     // Catch: java.lang.Throwable -> L65
            goto L79
        L65:
            r5 = move-exception
            goto L8c
        L67:
            f()     // Catch: java.lang.Throwable -> L65
            java.lang.String r5 = "Init System Loader delegate"
            defpackage.wa2.h0(r2, r5)     // Catch: java.lang.Throwable -> L65
            ks1 r5 = new ks1     // Catch: java.lang.Throwable -> L65
            r3 = 29
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L65
            defpackage.bq1.D(r5)     // Catch: java.lang.Throwable -> L65
        L79:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L65
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L65
            r5.append(r6)     // Catch: java.lang.Throwable -> L65
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L65
            android.util.Log.w(r2, r5)     // Catch: java.lang.Throwable -> L65
            android.os.StrictMode.setThreadPolicy(r1)
            return
        L8c:
            android.os.StrictMode.setThreadPolicy(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.e(android.content.Context, int):void");
    }

    public static void f() {
        if (e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (e == null) {
                e = new mt2[0];
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            c.writeLock().unlock();
            throw th;
        }
    }

    public static boolean g(Context context) {
        String str;
        if (o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            str = context.getPackageName();
        } catch (Exception e2) {
            e = e2;
            str = null;
        }
        try {
            bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (Exception e3) {
            e = e3;
            Log.w("SoLoader", "Unexpected issue with package manager (" + str + ")", e);
            return bundle == null ? true : true;
        }
        if (bundle == null && !bundle.getBoolean("com.facebook.soloader.enabled", true)) {
            return false;
        }
    }

    public static synchronized void h(Context context, int i2) {
        synchronized (SoLoader.class) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                    } else {
                        context = applicationContext;
                    }
                    d = context;
                    g = new k20(context, (i2 & 2048) != 0 ? 1 : 0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (b != null) {
                return;
            }
            b = new js1(new jj1(29));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00be A[Catch: all -> 0x01c4, TryCatch #0 {all -> 0x01c4, blocks: (B:7:0x000e, B:12:0x001a, B:15:0x002a, B:19:0x0033, B:20:0x0119, B:32:0x0140, B:35:0x014f, B:37:0x0168, B:38:0x016b, B:40:0x016f, B:41:0x017e, B:43:0x0185, B:48:0x018a, B:50:0x01b0, B:54:0x01bc, B:55:0x01c3, B:57:0x0050, B:58:0x0062, B:62:0x0073, B:67:0x007c, B:68:0x0081, B:70:0x0085, B:72:0x00a9, B:77:0x00be, B:79:0x00d8, B:80:0x00db, B:85:0x00e4, B:86:0x00e9, B:88:0x00ed, B:91:0x0109, B:94:0x0110, B:97:0x00ae, B:22:0x012c), top: B:6:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110 A[Catch: all -> 0x01c4, TryCatch #0 {all -> 0x01c4, blocks: (B:7:0x000e, B:12:0x001a, B:15:0x002a, B:19:0x0033, B:20:0x0119, B:32:0x0140, B:35:0x014f, B:37:0x0168, B:38:0x016b, B:40:0x016f, B:41:0x017e, B:43:0x0185, B:48:0x018a, B:50:0x01b0, B:54:0x01bc, B:55:0x01c3, B:57:0x0050, B:58:0x0062, B:62:0x0073, B:67:0x007c, B:68:0x0081, B:70:0x0085, B:72:0x00a9, B:77:0x00be, B:79:0x00d8, B:80:0x00db, B:85:0x00e4, B:86:0x00e9, B:88:0x00ed, B:91:0x0109, B:94:0x0110, B:97:0x00ae, B:22:0x012c), top: B:6:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i(android.content.Context r12, int r13) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.i(android.content.Context, int):void");
    }

    public static void init(Context context, int i2) {
        e(context, i2);
    }

    public static boolean j() {
        if (e != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            boolean z = e != null;
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    public static void k(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = st1.a;
        qt1[] qt1VarArr = (qt1[]) atomicReference.get();
        if (qt1VarArr != null && qt1VarArr.length > 0) {
            qt1 qt1Var = qt1VarArr[0];
            throw null;
        }
        try {
            o(str, null, null, i2 | 1, threadPolicy);
            qt1[] qt1VarArr2 = (qt1[]) atomicReference.get();
            if (qt1VarArr2 == null || qt1VarArr2.length <= 0) {
                return;
            }
            qt1 qt1Var2 = qt1VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qt1[] qt1VarArr3 = (qt1[]) st1.a.get();
                if (qt1VarArr3 == null || qt1VarArr3.length <= 0) {
                    throw th2;
                }
                qt1 qt1Var3 = qt1VarArr3[0];
                throw null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0117, code lost:
    
        if (r8.equals("reactnativejni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0120, code lost:
    
        if (r8.equals("rninstance") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0129, code lost:
    
        if (r8.equals("mapbufferjni") != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        if (r8.equals("fabricjni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x012b, code lost:
    
        r0 = "reactnative";
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0098, code lost:
    
        if (r8.equals("jsinspector") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00a2, code lost:
    
        if (r8.equals("uimanagerjni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ac, code lost:
    
        if (r8.equals("react_devsupportjni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00b6, code lost:
    
        if (r8.equals("hermes_executor") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00ce, code lost:
    
        r0 = "hermestooling";
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00c0, code lost:
    
        if (r8.equals("jsijniprofiler") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00ca, code lost:
    
        if (r8.equals("hermesinstancejni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00d8, code lost:
    
        if (r8.equals("yoga") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00e1, code lost:
    
        if (r8.equals("turbomodulejsijni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00ea, code lost:
    
        if (r8.equals("react_newarchdefaults") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00f3, code lost:
    
        if (r8.equals("react_tracingjni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00fc, code lost:
    
        if (r8.equals("reactnativejni_common") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0105, code lost:
    
        if (r8.equals("react_featureflagsjni") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x010e, code lost:
    
        if (r8.equals("reactnativeblob") == false) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean l(int r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.l(int, java.lang.String):boolean");
    }

    public static boolean m(String str) {
        return l ? l(0, str) : bq1.H(str);
    }

    public static boolean n(String str, String str2, String str3, int i2) {
        f4 f4Var = null;
        while (true) {
            try {
                return o(str, str2, str3, i2, null);
            } catch (UnsatisfiedLinkError e2) {
                StringBuilder q = st2.q("Running a recovery step for ", str, " due to ");
                q.append(e2.toString());
                Log.w("SoLoader", q.toString());
                ReentrantReadWriteLock reentrantReadWriteLock = c;
                reentrantReadWriteLock.writeLock().lock();
                if (f4Var == null) {
                    try {
                        try {
                            f4Var = d();
                            if (f4Var == null) {
                                Log.w("SoLoader", "No recovery strategy");
                                throw e2;
                            }
                        } catch (Throwable th) {
                            reentrantReadWriteLock.writeLock().unlock();
                            throw th;
                        }
                    } catch (gs1 e3) {
                        Log.e("SoLoader", "Base APK not found during recovery", e3);
                        throw e3;
                    } catch (Exception e4) {
                        Log.e("SoLoader", "Got an exception during recovery, will throw the initial error instead", e4);
                        throw e2;
                    }
                }
                if (!q(e2, f4Var)) {
                    reentrantReadWriteLock.writeLock().unlock();
                    Log.w("SoLoader", "Failed to recover");
                    throw e2;
                }
                f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    public static boolean o(String str, String str2, String str3, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        Object obj;
        Object obj2;
        if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
            Set set = h;
            if (!set.contains(str) || str3 != null) {
                synchronized (SoLoader.class) {
                    try {
                        if (!set.contains(str)) {
                            z = false;
                        } else {
                            if (str3 == null) {
                                return false;
                            }
                            z = true;
                        }
                        HashMap hashMap = i;
                        if (hashMap.containsKey(str)) {
                            obj = hashMap.get(str);
                        } else {
                            Object obj3 = new Object();
                            hashMap.put(str, obj3);
                            obj = obj3;
                        }
                        HashMap hashMap2 = k;
                        if (hashMap2.containsKey(str2)) {
                            obj2 = hashMap2.get(str2);
                        } else {
                            Object obj4 = new Object();
                            hashMap2.put(str2, obj4);
                            obj2 = obj4;
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = c;
                        reentrantReadWriteLock.readLock().lock();
                        try {
                            synchronized (obj) {
                                if (!z) {
                                    if (set.contains(str)) {
                                        if (str3 == null) {
                                            reentrantReadWriteLock.readLock().unlock();
                                            return false;
                                        }
                                        z = true;
                                    }
                                    if (!z) {
                                        try {
                                            wa2.n("About to load: " + str);
                                            b(str, str2, i2, threadPolicy);
                                            wa2.n("Loaded: " + str);
                                            set.add(str);
                                        } catch (UnsatisfiedLinkError e2) {
                                            String message = e2.getMessage();
                                            if (message == null) {
                                                throw e2;
                                            }
                                            if (!message.contains("unexpected e_machine:")) {
                                                throw e2;
                                            }
                                            it2 it2Var = new it2("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil$MarshmallowSysdeps.getSupportedAbis()) + " error: " + message.substring(message.lastIndexOf("unexpected e_machine:")));
                                            it2Var.initCause(e2);
                                            throw it2Var;
                                        }
                                    }
                                }
                                synchronized (obj2) {
                                    if ((i2 & 16) == 0 && str3 != null) {
                                        try {
                                            if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
                                                boolean z2 = a;
                                                if (z2 && o == null) {
                                                    Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                                }
                                                try {
                                                    try {
                                                        wa2.n("About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                                        OpenSourceMergedSoMapping openSourceMergedSoMapping = o;
                                                        if (openSourceMergedSoMapping == null) {
                                                            zk2.u(str2);
                                                            throw null;
                                                        }
                                                        openSourceMergedSoMapping.a(str2);
                                                        j.add(str2);
                                                        if (z2 && o == null) {
                                                            Trace.endSection();
                                                        }
                                                    } catch (UnsatisfiedLinkError e3) {
                                                        throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e3);
                                                    }
                                                } finally {
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                return !z;
                            }
                        } catch (Throwable th) {
                            c.readLock().unlock();
                            throw th;
                        }
                    } finally {
                    }
                }
            }
        }
        return false;
    }

    public static boolean p(mt2 mt2Var, String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = st1.a;
        qt1[] qt1VarArr = (qt1[]) atomicReference.get();
        if (qt1VarArr != null && qt1VarArr.length > 0) {
            qt1 qt1Var = qt1VarArr[0];
            throw null;
        }
        try {
            boolean z = mt2Var.c(str, i2, threadPolicy) != 0;
            qt1[] qt1VarArr2 = (qt1[]) atomicReference.get();
            if (qt1VarArr2 == null || qt1VarArr2.length <= 0) {
                return z;
            }
            qt1 qt1Var2 = qt1VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qt1[] qt1VarArr3 = (qt1[]) st1.a.get();
                if (qt1VarArr3 == null || qt1VarArr3.length <= 0) {
                    throw th2;
                }
                qt1 qt1Var3 = qt1VarArr3[0];
                throw null;
            }
        }
    }

    public static boolean q(UnsatisfiedLinkError unsatisfiedLinkError, je2 je2Var) {
        AtomicReference atomicReference = st1.a;
        qt1[] qt1VarArr = (qt1[]) atomicReference.get();
        if (qt1VarArr != null && qt1VarArr.length > 0) {
            qt1 qt1Var = qt1VarArr[0];
            throw null;
        }
        try {
            boolean i2 = je2Var.i(unsatisfiedLinkError, e);
            qt1[] qt1VarArr2 = (qt1[]) atomicReference.get();
            if (qt1VarArr2 == null || qt1VarArr2.length <= 0) {
                return i2;
            }
            qt1 qt1Var2 = qt1VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qt1[] qt1VarArr3 = (qt1[]) st1.a.get();
                if (qt1VarArr3 == null || qt1VarArr3.length <= 0) {
                    throw th2;
                }
                qt1 qt1Var3 = qt1VarArr3[0];
                throw null;
            }
        }
    }
}
