package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.a;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class jo0 {
    public static final kc0 b;
    public static final kc0 c;
    public static boolean g;
    public static AnimatedFactoryV2Impl h;
    public static final Object a = new Object();
    public static final byte[] d = {112, 114, 111, 0};
    public static final byte[] e = {112, 114, 109, 0};
    public static final int[] f = {R.attr.stateListAnimator};

    static {
        int i = 2;
        b = new kc0("REMOVED_TASK", i);
        c = new kc0("CLOSED_EMPTY", i);
    }

    public jo0() {
        new ConcurrentHashMap();
    }

    public static final Drawable A(Context context, String str) {
        context.getClass();
        if (str == null) {
            return null;
        }
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier > 0) {
            return bq1.v(context, identifier);
        }
        int identifier2 = context.getResources().getIdentifier(str, "drawable", "android");
        if (identifier2 > 0) {
            return bq1.v(context, identifier2);
        }
        Log.w("SystemDrawable", "[RNScreens] Unable to resolve drawable resource with the name ".concat(str));
        return null;
    }

    public static boolean B(om omVar) {
        omVar.getClass();
        if (!kl.d.contains(omVar.getName())) {
            return false;
        }
        if (us.d0(kl.c, t40.c(omVar)) && omVar.f0().isEmpty()) {
            return true;
        }
        if (!vc1.z(omVar)) {
            return false;
        }
        Collection<om> j = omVar.j();
        j.getClass();
        if (j.isEmpty()) {
            return false;
        }
        for (om omVar2 : j) {
            omVar2.getClass();
            if (B(omVar2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean C(k71 k71Var) {
        um o;
        um q;
        if (k71Var instanceof x81) {
            v91 v91Var = (v91) k71Var;
            Field o2 = fr0.o(v91Var);
            if (!(o2 != null ? o2.isAccessible() : true)) {
                return false;
            }
            Method p = fr0.p(v91Var.b());
            if (!(p != null ? p.isAccessible() : true)) {
                return false;
            }
            Method p2 = fr0.p(((x81) k71Var).e());
            if (!(p2 != null ? p2.isAccessible() : true)) {
                return false;
            }
        } else if (k71Var instanceof v91) {
            v91 v91Var2 = (v91) k71Var;
            Field o3 = fr0.o(v91Var2);
            if (!(o3 != null ? o3.isAccessible() : true)) {
                return false;
            }
            Method p3 = fr0.p(v91Var2.b());
            if (!(p3 != null ? p3.isAccessible() : true)) {
                return false;
            }
        } else if (k71Var instanceof z91) {
            Field o4 = fr0.o(((z91) k71Var).m());
            if (!(o4 != null ? o4.isAccessible() : true)) {
                return false;
            }
            Method p4 = fr0.p((k81) k71Var);
            if (!(p4 != null ? p4.isAccessible() : true)) {
                return false;
            }
        } else if (k71Var instanceof ba1) {
            Field o5 = fr0.o(((ba1) k71Var).m());
            if (!(o5 != null ? o5.isAccessible() : true)) {
                return false;
            }
            Method p5 = fr0.p((k81) k71Var);
            if (!(p5 != null ? p5.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(k71Var instanceof k81)) {
                StringBuilder sb = new StringBuilder("Unknown callable: ");
                sb.append(k71Var);
                Class<?> cls = k71Var.getClass();
                sb.append(" (");
                sb.append(cls);
                sb.append(')');
                throw new UnsupportedOperationException(sb.toString());
            }
            k81 k81Var = (k81) k71Var;
            Method p6 = fr0.p(k81Var);
            if (!(p6 != null ? p6.isAccessible() : true)) {
                return false;
            }
            o71 a2 = ma3.a(k71Var);
            Object b2 = (a2 == null || (q = a2.q()) == null) ? null : q.b();
            AccessibleObject accessibleObject = b2 instanceof AccessibleObject ? (AccessibleObject) b2 : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            o71 a3 = ma3.a(k81Var);
            Object b3 = (a3 == null || (o = a3.o()) == null) ? null : o.b();
            Constructor constructor = b3 instanceof Constructor ? (Constructor) b3 : null;
            if (!(constructor != null ? constructor.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    public static final kb0 D(kb0 kb0Var, kb0 kb0Var2) {
        return (kb0Var == null || kb0Var2 == null) ? kb0Var : new kb0(Math.max(kb0Var.a, kb0Var2.a), Math.max(kb0Var.b, kb0Var2.b), Math.max(kb0Var.c, kb0Var2.c), Math.max(kb0Var.d, kb0Var2.d));
    }

    public static f52 E(ut0 ut0Var, int i, se0 se0Var) {
        f52 f52Var = (f52) f52.i.b();
        if (f52Var == null) {
            f52Var = new f52();
            f52Var.g = 4;
        }
        View q = ut0Var.q();
        f52Var.j(a21.D(q), q.getId());
        f52Var.e = i(ut0Var);
        f52Var.f = ut0Var.x;
        f52Var.g = i;
        f52Var.h = se0Var;
        return f52Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.zm0 F(android.content.res.XmlResourceParser r26, android.content.res.Resources r27) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo0.F(android.content.res.XmlResourceParser, android.content.res.Resources):zm0");
    }

    public static long G(int i, String str) {
        int o = o(str, 0, i, false);
        Matcher matcher = vw.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (o < i) {
            int o2 = o(str, o + 1, i, true);
            matcher.region(o, o2);
            if (i3 == -1 && matcher.usePattern(vw.m).matches()) {
                String group = matcher.group(1);
                group.getClass();
                i3 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                group2.getClass();
                i6 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                group3.getClass();
                i7 = Integer.parseInt(group3);
            } else if (i4 == -1 && matcher.usePattern(vw.l).matches()) {
                String group4 = matcher.group(1);
                group4.getClass();
                i4 = Integer.parseInt(group4);
            } else {
                if (i5 == -1) {
                    Pattern pattern = vw.k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        group5.getClass();
                        Locale locale = Locale.US;
                        locale.getClass();
                        String lowerCase = group5.toLowerCase(locale);
                        lowerCase.getClass();
                        String pattern2 = pattern.pattern();
                        pattern2.getClass();
                        i5 = yx2.K0(pattern2, lowerCase, 0, 6) / 4;
                    }
                }
                if (i2 == -1 && matcher.usePattern(vw.j).matches()) {
                    String group6 = matcher.group(1);
                    group6.getClass();
                    i2 = Integer.parseInt(group6);
                }
            }
            o = o(str, o2 + 1, i, false);
        }
        if (70 <= i2 && 99 >= i2) {
            i2 += 1900;
        }
        if (i2 >= 0 && 69 >= i2) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            ya.i("Failed requirement.");
            return 0L;
        }
        if (i5 == -1) {
            ya.i("Failed requirement.");
            return 0L;
        }
        if (1 > i4 || 31 < i4) {
            ya.i("Failed requirement.");
            return 0L;
        }
        if (i3 < 0 || 23 < i3) {
            ya.i("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || 59 < i6) {
            ya.i("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || 59 < i7) {
            ya.i("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(ka3.e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r5 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r5 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void H(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.Object r0 = defpackage.jo0.a
            monitor-enter(r0)
            java.lang.String r1 = ""
            boolean r1 = r6.equals(r1)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            java.lang.String r6 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r5.deleteFile(r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r5 = move-exception
            goto L60
        L14:
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2 = 0
            java.io.FileOutputStream r5 = r5.openFileOutput(r1, r2)     // Catch: java.lang.Throwable -> L12 java.io.FileNotFoundException -> L57
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r1.setOutput(r5, r2)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "UTF-8"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.startDocument(r3, r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "locales"
            r1.startTag(r2, r3)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "application_locales"
            r1.attribute(r2, r3, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r6 = "locales"
            r1.endTag(r2, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.endDocument()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r5 == 0) goto L4f
        L3e:
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L4f
            goto L4f
        L42:
            r6 = move-exception
            goto L51
        L44:
            r6 = move-exception
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : Failed to persist app-locales in storage "
            android.util.Log.w(r1, r2, r6)     // Catch: java.lang.Throwable -> L42
            if (r5 == 0) goto L4f
            goto L3e
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            goto L5f
        L51:
            if (r5 == 0) goto L56
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L56
        L56:
            throw r6     // Catch: java.lang.Throwable -> L12
        L57:
            java.lang.String r5 = "AppLocalesStorageHelper"
            java.lang.String r6 = "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing "
            android.util.Log.w(r5, r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
        L5f:
            return
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo0.H(android.content.Context, java.lang.String):void");
    }

    public static List I(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static int[] J(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) wu1.K(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r2 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        if (r5 != 4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x003b, code lost:
    
        if (r3.getName().equals("locales") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003d, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0053, code lost:
    
        if (r2 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String K(android.content.Context r8) {
        /*
            java.lang.Object r0 = defpackage.jo0.a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.lang.Throwable -> L4a java.io.FileNotFoundException -> L6a
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L18:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            r6 = 1
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 != r6) goto L2b
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r7 <= r4) goto L44
            goto L2b
        L29:
            r8 = move-exception
            goto L64
        L2b:
            if (r5 == r6) goto L18
            r6 = 4
            if (r5 != r6) goto L31
            goto L18
        L31:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r5 == 0) goto L18
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L44:
            if (r2 == 0) goto L56
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L56
            goto L56
        L4a:
            r8 = move-exception
            goto L6c
        L4c:
            java.lang.String r3 = "AppLocalesStorageHelper"
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L56
            goto L46
        L56:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L5d
            goto L62
        L5d:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> L4a
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L64:
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L69
        L69:
            throw r8     // Catch: java.lang.Throwable -> L4a
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo0.K(android.content.Context):java.lang.String");
    }

    public static p60[] L(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, p60[] p60VarArr) {
        byte[] bArr3 = fr0.n;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, fr0.o)) {
                w82.r("Unsupported meta version");
                return null;
            }
            int K = (int) wu1.K(fileInputStream, 2);
            byte[] I = wu1.I(fileInputStream, (int) wu1.K(fileInputStream, 4), (int) wu1.K(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                w82.r("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(I);
            try {
                p60[] N = N(byteArrayInputStream, bArr2, K, p60VarArr);
                byteArrayInputStream.close();
                return N;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(fr0.i, bArr2)) {
            w82.r("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            w82.r("Unsupported meta version");
            return null;
        }
        int K2 = (int) wu1.K(fileInputStream, 1);
        byte[] I2 = wu1.I(fileInputStream, (int) wu1.K(fileInputStream, 4), (int) wu1.K(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            w82.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(I2);
        try {
            p60[] M = M(byteArrayInputStream2, K2, p60VarArr);
            byteArrayInputStream2.close();
            return M;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static p60[] M(ByteArrayInputStream byteArrayInputStream, int i, p60[] p60VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new p60[0];
        }
        if (i != p60VarArr.length) {
            w82.r("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int K = (int) wu1.K(byteArrayInputStream, 2);
            iArr[i2] = (int) wu1.K(byteArrayInputStream, 2);
            strArr[i2] = new String(wu1.H(byteArrayInputStream, K), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            p60 p60Var = p60VarArr[i3];
            if (!p60Var.b.equals(strArr[i3])) {
                w82.r("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            p60Var.e = i4;
            p60Var.h = J(byteArrayInputStream, i4);
        }
        return p60VarArr;
    }

    public static p60[] N(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, p60[] p60VarArr) {
        p60 p60Var;
        if (byteArrayInputStream.available() == 0) {
            return new p60[0];
        }
        if (i != p60VarArr.length) {
            w82.r("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            wu1.K(byteArrayInputStream, 2);
            String str = new String(wu1.H(byteArrayInputStream, (int) wu1.K(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long K = wu1.K(byteArrayInputStream, 4);
            int K2 = (int) wu1.K(byteArrayInputStream, 2);
            if (p60VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < p60VarArr.length; i3++) {
                    if (p60VarArr[i3].b.equals(substring)) {
                        p60Var = p60VarArr[i3];
                        break;
                    }
                }
            }
            p60Var = null;
            if (p60Var == null) {
                w82.r("Missing profile key: ".concat(str));
                return null;
            }
            p60Var.d = K;
            int[] J = J(byteArrayInputStream, K2);
            if (Arrays.equals(bArr, fr0.m)) {
                p60Var.e = K2;
                p60Var.h = J;
            }
        }
        return p60VarArr;
    }

    public static p60[] O(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, fr0.j)) {
            w82.r("Unsupported version");
            return null;
        }
        int K = (int) wu1.K(fileInputStream, 1);
        byte[] I = wu1.I(fileInputStream, (int) wu1.K(fileInputStream, 4), (int) wu1.K(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            w82.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(I);
        try {
            p60[] P = P(byteArrayInputStream, str, K);
            byteArrayInputStream.close();
            return P;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static p60[] P(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new p60[0];
        }
        p60[] p60VarArr = new p60[i];
        for (int i3 = 0; i3 < i; i3++) {
            int K = (int) wu1.K(byteArrayInputStream, 2);
            int K2 = (int) wu1.K(byteArrayInputStream, 2);
            p60VarArr[i3] = new p60(str, new String(wu1.H(byteArrayInputStream, K), StandardCharsets.UTF_8), wu1.K(byteArrayInputStream, 4), K2, (int) wu1.K(byteArrayInputStream, 4), (int) wu1.K(byteArrayInputStream, 4), new int[K2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            p60 p60Var = p60VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = p60Var.f;
            int i6 = p60Var.g;
            TreeMap treeMap = p60Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) wu1.K(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i8), 1);
                int K3 = (int) wu1.K(byteArrayInputStream, 2);
                while (K3 > 0) {
                    wu1.K(byteArrayInputStream, 2);
                    int K4 = (int) wu1.K(byteArrayInputStream, 1);
                    if (K4 != 6 && K4 != 7) {
                        while (K4 > 0) {
                            wu1.K(byteArrayInputStream, 1);
                            int i9 = i2;
                            int i10 = i4;
                            for (int K5 = (int) wu1.K(byteArrayInputStream, 1); K5 > 0; K5--) {
                                wu1.K(byteArrayInputStream, 2);
                            }
                            K4--;
                            i2 = i9;
                            i4 = i10;
                        }
                    }
                    K3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                w82.r("Read too much data during profile line parse");
                return null;
            }
            p60Var.h = J(byteArrayInputStream, p60Var.e);
            BitSet valueOf = BitSet.valueOf(wu1.H(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | num.intValue()));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return p60VarArr;
    }

    public static final void Q(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.endViewTransition(view);
            viewGroup.removeView(view);
        }
        view.setVisibility(0);
        view.setTranslationY(0.0f);
    }

    public static final boolean R(ed1 ed1Var) {
        cr c2 = ed1Var.h0().c();
        if (c2 != null && ((d01.b(c2) && d01.e(c2) && !t40.g((rn1) c2).equals(ax2.h)) || d01.f(ed1Var))) {
            return true;
        }
        cr c3 = ed1Var.h0().c();
        h73 h73Var = c3 instanceof h73 ? (h73) c3 : null;
        return h73Var != null && R(ij.v(h73Var));
    }

    public static final n93 S(FileSystemPath fileSystemPath, URI uri) {
        uri.getClass();
        fileSystemPath.O(yh0.i);
        if (!(fileSystemPath instanceof FileSystemDirectory)) {
            if (fileSystemPath instanceof FileSystemFile) {
                return fileSystemPath.J();
            }
            throw new tl2("Invalid destination type", 5);
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String b1 = yx2.b1(path, '/');
        if (yx2.M0(b1)) {
            String lastPathSegment = Uri.parse(uri.toString()).getLastPathSegment();
            b1 = lastPathSegment != null ? lastPathSegment : "";
        }
        if (yx2.M0(b1)) {
            b1 = "download";
        }
        Object J = fileSystemPath.J();
        if (!(J instanceof tk2)) {
            if (J instanceof o31) {
                return new o31(Uri.fromFile(new File((File) J, b1)));
            }
            throw new tl2("Invalid destination directory type", 5);
        }
        tk2 tk2Var = (tk2) J;
        tk2 n = tk2Var.n(b1);
        if (n != null) {
            return n;
        }
        String guessContentTypeFromName = URLConnection.guessContentTypeFromName(b1);
        if (guessContentTypeFromName == null) {
            guessContentTypeFromName = "application/octet-stream";
        }
        n93 g2 = tk2Var.g(guessContentTypeFromName, b1);
        if (g2 != null) {
            return g2;
        }
        throw new tl2("Unable to create destination file", 5);
    }

    public static LinkedHashSet T(gp1 gp1Var, Collection collection, Collection collection2, rn1 rn1Var, be0 be0Var, lv1 lv1Var, boolean z) {
        if (gp1Var == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (rn1Var == null) {
            a(15);
            throw null;
        }
        if (be0Var == null) {
            a(16);
            throw null;
        }
        if (lv1Var == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        lv1Var.h(gp1Var, collection, collection2, rn1Var, new q40(be0Var, linkedHashSet, z));
        return linkedHashSet;
    }

    public static LinkedHashSet U(be0 be0Var, rn1 rn1Var, gp1 gp1Var, lv1 lv1Var, AbstractCollection abstractCollection, Collection collection) {
        if (gp1Var == null) {
            a(0);
            throw null;
        }
        if (rn1Var == null) {
            a(3);
            throw null;
        }
        if (be0Var == null) {
            a(4);
            throw null;
        }
        if (lv1Var != null) {
            return T(gp1Var, abstractCollection, collection, rn1Var, be0Var, lv1Var, false);
        }
        a(5);
        throw null;
    }

    public static LinkedHashSet V(be0 be0Var, rn1 rn1Var, gp1 gp1Var, lv1 lv1Var, AbstractCollection abstractCollection, Collection collection) {
        if (gp1Var == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (rn1Var == null) {
            a(9);
            throw null;
        }
        if (be0Var == null) {
            a(10);
            throw null;
        }
        if (lv1Var != null) {
            return T(gp1Var, collection, abstractCollection, rn1Var, be0Var, lv1Var, true);
        }
        a(11);
        throw null;
    }

    public static int W(double d2) {
        if (Double.isNaN(d2)) {
            ya.i("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int X(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        ya.i("Cannot round NaN value.");
        return 0;
    }

    public static final void Y(o91 o91Var) {
        o91Var.getClass();
        if (!(o91Var instanceof x81)) {
            Field o = fr0.o(o91Var);
            if (o != null) {
                o.setAccessible(true);
            }
            Method p = fr0.p(o91Var.b());
            if (p != null) {
                p.setAccessible(true);
                return;
            }
            return;
        }
        Field o2 = fr0.o(o91Var);
        if (o2 != null) {
            o2.setAccessible(true);
        }
        Method p2 = fr0.p(o91Var.b());
        if (p2 != null) {
            p2.setAccessible(true);
        }
        Method p3 = fr0.p(((x81) o91Var).e());
        if (p3 != null) {
            p3.setAccessible(true);
        }
    }

    public static void Z(u7 u7Var, float f2) {
        int integer = u7Var.getResources().getInteger(ai.workbuddy.mobile.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, ai.workbuddy.mobile.R.attr.state_liftable, -2130969749}, ObjectAnimator.ofFloat(u7Var, "elevation", 0.0f).setDuration(j));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(u7Var, "elevation", f2).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(u7Var, "elevation", 0.0f).setDuration(0L));
        u7Var.setStateListAnimator(stateListAnimator);
    }

    public static /* synthetic */ void a(int i) {
        String str = i != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 18 ? 3 : 2];
        switch (i) {
            case 1:
            case BinaryTag.MAP /* 7 */:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case BinaryTag.LIST /* 6 */:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i) {
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 18) {
            throw new IllegalStateException(format);
        }
    }

    public static void a0(XmlPullParser xmlPullParser) {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final boolean b(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (a21.o(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    public static final float b0(float f2) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        return f2 / f73.D().density;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.view.View r11, com.facebook.react.bridge.ReadableArray r12, java.lang.Boolean r13) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo0.c(android.view.View, com.facebook.react.bridge.ReadableArray, java.lang.Boolean):void");
    }

    public static final float c0(float f2) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f2, f73.D());
    }

    public static final void d(zd3 zd3Var, g8 g8Var, a aVar) {
        Object obj;
        g8Var.getClass();
        aVar.getClass();
        HashMap hashMap = zd3Var.a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = zd3Var.a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || savedStateHandleController.j) {
            return;
        }
        savedStateHandleController.a(g8Var, aVar);
        if1 if1Var = aVar.d;
        if (if1Var == if1.i || if1Var.compareTo(if1.k) >= 0) {
            g8Var.l();
        } else {
            aVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(g8Var, aVar));
        }
    }

    public static final float d0(float f2, float f3) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        DisplayMetrics D = f73.D();
        float applyDimension = TypedValue.applyDimension(2, f2, D);
        return f3 >= 1.0f ? Math.min(applyDimension, f2 * D.density * f3) : applyDimension;
    }

    public static final double e(double d2, cb0 cb0Var, cb0 cb0Var2) {
        long convert = cb0Var2.h.convert(1L, cb0Var.h);
        return convert > 0 ? d2 * convert : d2 / r8.convert(1L, r9);
    }

    /* JADX WARN: Finally extract failed */
    public static boolean e0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, p60[] p60VarArr) {
        int i;
        long j;
        int length;
        byte[] bArr2 = fr0.m;
        byte[] bArr3 = fr0.l;
        byte[] bArr4 = fr0.i;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = fr0.j;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] h2 = h(p60VarArr, bArr5);
                wu1.S(byteArrayOutputStream, p60VarArr.length, 1);
                wu1.S(byteArrayOutputStream, h2.length, 4);
                byte[] i3 = wu1.i(h2);
                wu1.S(byteArrayOutputStream, i3.length, 4);
                byteArrayOutputStream.write(i3);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                wu1.S(byteArrayOutputStream, p60VarArr.length, 1);
                for (p60 p60Var : p60VarArr) {
                    int size = p60Var.i.size() * 4;
                    String s = s(p60Var.a, p60Var.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    wu1.T(byteArrayOutputStream, s.getBytes(charset).length);
                    wu1.T(byteArrayOutputStream, p60Var.h.length);
                    wu1.S(byteArrayOutputStream, size, 4);
                    wu1.S(byteArrayOutputStream, p60Var.c, 4);
                    byteArrayOutputStream.write(s.getBytes(charset));
                    Iterator it = p60Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        wu1.T(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        wu1.T(byteArrayOutputStream, 0);
                    }
                    for (int i4 : p60Var.h) {
                        wu1.T(byteArrayOutputStream, i4);
                    }
                }
                return true;
            }
            byte[] bArr6 = fr0.k;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] h3 = h(p60VarArr, bArr6);
                wu1.S(byteArrayOutputStream, p60VarArr.length, 1);
                wu1.S(byteArrayOutputStream, h3.length, 4);
                byte[] i5 = wu1.i(h3);
                wu1.S(byteArrayOutputStream, i5.length, 4);
                byteArrayOutputStream.write(i5);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            wu1.T(byteArrayOutputStream, p60VarArr.length);
            for (p60 p60Var2 : p60VarArr) {
                String str = p60Var2.a;
                TreeMap treeMap = p60Var2.i;
                String s2 = s(str, p60Var2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                wu1.T(byteArrayOutputStream, s2.getBytes(charset2).length);
                wu1.T(byteArrayOutputStream, treeMap.size());
                wu1.T(byteArrayOutputStream, p60Var2.h.length);
                wu1.S(byteArrayOutputStream, p60Var2.c, 4);
                byteArrayOutputStream.write(s2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    wu1.T(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i6 : p60Var2.h) {
                    wu1.T(byteArrayOutputStream, i6);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            wu1.T(byteArrayOutputStream2, p60VarArr.length);
            int i7 = 2;
            int i8 = 2;
            for (p60 p60Var3 : p60VarArr) {
                wu1.S(byteArrayOutputStream2, p60Var3.c, 4);
                wu1.S(byteArrayOutputStream2, p60Var3.d, 4);
                wu1.S(byteArrayOutputStream2, p60Var3.g, 4);
                String s3 = s(p60Var3.a, p60Var3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = s3.getBytes(charset3).length;
                wu1.T(byteArrayOutputStream2, length2);
                i8 = i8 + 14 + length2;
                byteArrayOutputStream2.write(s3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i8 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            }
            xi3 xi3Var = new xi3(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(xi3Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i9 = 0;
            int i10 = 0;
            while (i9 < p60VarArr.length) {
                try {
                    p60 p60Var4 = p60VarArr[i9];
                    wu1.T(byteArrayOutputStream3, i9);
                    wu1.T(byteArrayOutputStream3, p60Var4.e);
                    i10 = i10 + 4 + (p60Var4.e * i7);
                    int[] iArr = p60Var4.h;
                    int length3 = iArr.length;
                    int i11 = i2;
                    while (i2 < length3) {
                        int i12 = iArr[i2];
                        wu1.T(byteArrayOutputStream3, i12 - i11);
                        i2++;
                        i7 = i7;
                        i11 = i12;
                    }
                    i9++;
                    i2 = 0;
                } catch (Throwable th) {
                }
            }
            int i13 = i7;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i10 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray2.length);
            }
            xi3 xi3Var2 = new xi3(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(xi3Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i14 = 0;
            for (int i15 = 0; i15 < p60VarArr.length; i15++) {
                try {
                    p60 p60Var5 = p60VarArr[i15];
                    Iterator it3 = p60Var5.i.entrySet().iterator();
                    int i16 = 0;
                    while (it3.hasNext()) {
                        i16 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        g0(byteArrayOutputStream4, p60Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            h0(byteArrayOutputStream4, p60Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            wu1.T(byteArrayOutputStream3, i15);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i17 = i14 + 6;
                            wu1.S(byteArrayOutputStream3, length4, 4);
                            wu1.T(byteArrayOutputStream3, i16);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i14 = i17 + length4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i14 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray5.length);
            }
            xi3 xi3Var3 = new xi3(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList.add(xi3Var3);
            long size2 = 12 + (arrayList.size() * 16);
            wu1.S(byteArrayOutputStream, arrayList.size(), 4);
            int i18 = 0;
            while (i18 < arrayList.size()) {
                xi3 xi3Var4 = (xi3) arrayList.get(i18);
                int i19 = xi3Var4.a;
                byte[] bArr7 = xi3Var4.b;
                if (i19 != 1) {
                    i = i13;
                    if (i19 == i) {
                        j = 1;
                    } else if (i19 == 3) {
                        j = 2;
                    } else if (i19 == 4) {
                        j = 3;
                    } else {
                        if (i19 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                } else {
                    i = i13;
                    j = 0;
                }
                wu1.S(byteArrayOutputStream, j, 4);
                wu1.S(byteArrayOutputStream, size2, 4);
                if (xi3Var4.c) {
                    long length5 = bArr7.length;
                    byte[] i20 = wu1.i(bArr7);
                    arrayList2.add(i20);
                    wu1.S(byteArrayOutputStream, i20.length, 4);
                    wu1.S(byteArrayOutputStream, length5, 4);
                    length = i20.length;
                } else {
                    arrayList2.add(bArr7);
                    wu1.S(byteArrayOutputStream, bArr7.length, 4);
                    wu1.S(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i18++;
                i13 = i;
            }
            for (int i21 = 0; i21 < arrayList2.size(); i21++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i21));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static ft2 f() {
        return new ft2(0);
    }

    public static void f0(ByteArrayOutputStream byteArrayOutputStream, p60 p60Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        wu1.T(byteArrayOutputStream, str.getBytes(charset).length);
        wu1.T(byteArrayOutputStream, p60Var.e);
        wu1.S(byteArrayOutputStream, p60Var.f, 4);
        wu1.S(byteArrayOutputStream, p60Var.c, 4);
        wu1.S(byteArrayOutputStream, p60Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static ObjectAnimator g(View view, t53 t53Var, int i, int i2, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, ws2 ws2Var) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) t53Var.b.getTag(ai.workbuddy.mobile.R.id.transition_position)) != null) {
            f2 = (r2[0] - i) + translationX;
            f3 = (r2[1] - i2) + translationY;
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f5));
        u53 u53Var = new u53(view, t53Var.b, translationX, translationY);
        ws2Var.a(u53Var);
        ofPropertyValuesHolder.addListener(u53Var);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    public static void g0(ByteArrayOutputStream byteArrayOutputStream, p60 p60Var) {
        byte[] bArr = new byte[(((p60Var.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : p60Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + p60Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static byte[] h(p60[] p60VarArr, byte[] bArr) {
        int i = 0;
        for (p60 p60Var : p60VarArr) {
            i += ((((p60Var.g * 2) + 7) & (-8)) / 8) + (p60Var.e * 2) + s(p60Var.a, p60Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + p60Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, fr0.k)) {
            for (p60 p60Var2 : p60VarArr) {
                f0(byteArrayOutputStream, p60Var2, s(p60Var2.a, p60Var2.b, bArr));
                h0(byteArrayOutputStream, p60Var2);
                int[] iArr = p60Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    wu1.T(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                g0(byteArrayOutputStream, p60Var2);
            }
        } else {
            for (p60 p60Var3 : p60VarArr) {
                f0(byteArrayOutputStream, p60Var3, s(p60Var3.a, p60Var3.b, bArr));
            }
            for (p60 p60Var4 : p60VarArr) {
                h0(byteArrayOutputStream, p60Var4);
                int[] iArr2 = p60Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    wu1.T(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                g0(byteArrayOutputStream, p60Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static void h0(ByteArrayOutputStream byteArrayOutputStream, p60 p60Var) {
        int i = 0;
        for (Map.Entry entry : p60Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                wu1.T(byteArrayOutputStream, intValue - i);
                wu1.T(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    public static WritableMap i(ut0 ut0Var) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("handlerTag", ut0Var.d);
        createMap.putInt("state", ut0Var.h);
        createMap.putInt("numberOfTouches", ut0Var.q);
        createMap.putInt("eventType", ut0Var.p);
        createMap.putInt("pointerType", ut0Var.I);
        WritableArray writableArray = ut0Var.n;
        ut0Var.n = null;
        if (writableArray == null) {
            writableArray = Arguments.createArray();
        }
        createMap.putArray("changedTouches", writableArray);
        WritableArray writableArray2 = ut0Var.o;
        ut0Var.o = null;
        if (writableArray2 == null) {
            writableArray2 = Arguments.createArray();
        }
        createMap.putArray("allTouches", writableArray2);
        if (ut0Var.M && ut0Var.h == 4) {
            createMap.putInt("state", 2);
        }
        return createMap;
    }

    public static vo1 j(String str, String str2, zh2 zh2Var) {
        str.getClass();
        zh2Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=");
        fl1 fl1Var = wo1.e;
        n20.d(sb, str);
        if (str2 != null) {
            sb.append("; filename=");
            n20.d(sb, str2);
        }
        String sb2 = sb.toString();
        ArrayList arrayList = new ArrayList(20);
        f00.l("Content-Disposition");
        arrayList.add("Content-Disposition");
        arrayList.add(yx2.f1(sb2).toString());
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            ya.v("null cannot be cast to non-null type kotlin.Array<T>");
            return null;
        }
        xu0 xu0Var = new xu0((String[]) array);
        if (xu0Var.c("Content-Type") != null) {
            ya.i("Unexpected header: Content-Type");
            return null;
        }
        if (xu0Var.c("Content-Length") == null) {
            return new vo1(xu0Var, zh2Var);
        }
        ya.i("Unexpected header: Content-Length");
        return null;
    }

    public static int o(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && '9' >= charAt) || (('a' <= charAt && 'z' >= charAt) || (('A' <= charAt && 'Z' >= charAt) || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final void p(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public static final uf2 q(Annotation[] annotationArr, xo0 xo0Var) {
        Annotation annotation;
        annotationArr.getClass();
        xo0Var.getClass();
        int length = annotationArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i];
            if (a21.h(tf2.a(pa3.F(pa3.A(annotation))).a(), xo0Var)) {
                break;
            }
            i++;
        }
        if (annotation != null) {
            return new uf2(annotation);
        }
        return null;
    }

    public static in0 r(in0[] in0VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        in0 in0Var = null;
        int i3 = Integer.MAX_VALUE;
        for (in0 in0Var2 : in0VarArr) {
            int abs = (Math.abs(in0Var2.c - i2) * 2) + (in0Var2.d == z ? 0 : 1);
            if (in0Var == null || i3 > abs) {
                in0Var = in0Var2;
                i3 = abs;
            }
        }
        return in0Var;
    }

    public static String s(String str, String str2, byte[] bArr) {
        byte[] bArr2 = fr0.l;
        byte[] bArr3 = fr0.m;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return st2.o(sb, (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static eb3 u(gp1 gp1Var, rn1 rn1Var) {
        if (gp1Var == null) {
            a(19);
            throw null;
        }
        if (rn1Var == null) {
            a(20);
            throw null;
        }
        Collection g2 = rn1Var.g();
        if (g2.size() != 1) {
            return null;
        }
        for (eb3 eb3Var : ((bq) g2.iterator().next()).f0()) {
            if (eb3Var.getName().equals(gp1Var)) {
                return eb3Var;
            }
        }
        return null;
    }

    public static final ArrayList v(Annotation[] annotationArr) {
        annotationArr.getClass();
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new uf2(annotation));
        }
        return arrayList;
    }

    public static final ke2 w(ViewGroup viewGroup, View view) {
        view.getClass();
        if (view.getParent() == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        try {
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            return new ke2(rect.left, rect.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static final kb0 x(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return null;
        }
        return new kb0(windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), Math.min(windowInsets.getSystemWindowInsetBottom(), windowInsets.getStableInsetBottom()), windowInsets.getSystemWindowInsetLeft());
    }

    public static final kb0 y(WindowInsets windowInsets) {
        int statusBars;
        int displayCutout;
        int navigationBars;
        int captionBar;
        Insets insets;
        int i;
        int i2;
        int i3;
        int i4;
        if (windowInsets == null) {
            return null;
        }
        statusBars = WindowInsets.Type.statusBars();
        displayCutout = WindowInsets.Type.displayCutout();
        int i5 = statusBars | displayCutout;
        navigationBars = WindowInsets.Type.navigationBars();
        int i6 = i5 | navigationBars;
        captionBar = WindowInsets.Type.captionBar();
        insets = windowInsets.getInsets(i6 | captionBar);
        if (insets == null) {
            return null;
        }
        i = insets.top;
        i2 = insets.right;
        i3 = insets.bottom;
        i4 = insets.left;
        return new kb0(i, i2, i3, i4);
    }

    public static final kb0 z(View view, WindowInsets windowInsets) {
        view.getClass();
        if (view.getHeight() == 0) {
            return null;
        }
        View rootView = view.getRootView();
        rootView.getClass();
        kb0 D = Build.VERSION.SDK_INT >= 30 ? D(y(rootView.getRootWindowInsets()), y(windowInsets)) : D(x(rootView.getRootWindowInsets()), x(windowInsets));
        if (D == null) {
            return null;
        }
        float width = rootView.getWidth();
        float height = rootView.getHeight();
        view.getGlobalVisibleRect(new Rect());
        return new kb0(Math.max(D.a - r2.top, 0.0f), Math.max(Math.min((view.getWidth() + r2.left) - width, 0.0f) + D.b, 0.0f), Math.max(Math.min((view.getHeight() + r2.top) - height, 0.0f) + D.c, 0.0f), Math.max(D.d - r2.left, 0.0f));
    }

    public abstract Typeface k(Context context, an0 an0Var, Resources resources, int i);

    public abstract Typeface l(Context context, in0[] in0VarArr, int i);

    public Typeface m(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface n(Context context, Resources resources, int i, String str, int i2) {
        File t = fr0.t(context);
        if (t == null) {
            return null;
        }
        try {
            if (fr0.d(t, resources, i)) {
                return Typeface.createFromFile(t.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            t.delete();
        }
    }

    public abstract Object t(Class cls);
}
