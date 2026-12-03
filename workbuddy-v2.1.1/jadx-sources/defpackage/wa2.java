package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wa2 {
    public static int a = 1;
    public static final int[] b = {0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 0, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, 12, 16, 12, 12, 20, 12, 16, 24, 28, 12, 12, 32, 12, 36, 12, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 32, 32, 24, 40, 28, 12, 12, 48, 52, 52, 52, 48, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 24, 12, 28, 12, 12, 12, 56, 60, 60, 60, 56, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 24, 12, 28, 12, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 
    40, 40, 40, 40, 40, 40, 40, 40, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 56, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 23, 23, 23, 23, 24, 24, 24, 24, 25, 25, 25, 25, 26, 26, 26, 26, 27, 27, 27, 27, 28, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 30, 31, 31, 31, 31, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 37, 37, 37, 37, 38, 38, 38, 38, 39, 39, 39, 39, 40, 40, 40, 40, 41, 41, 41, 41, 42, 42, 42, 42, 43, 43, 43, 43, 44, 44, 44, 44, 45, 45, 45, 45, 46, 46, 46, 46, 47, 47, 47, 47, 48, 48, 48, 48, 49, 49, 49, 49, 50, 50, 50, 50, 51, 51, 51, 51, 52, 52, 52, 52, 53, 53, 53, 53, 54, 54, 54, 54, 55, 55, 55, 55, 56, 56, 56, 56, 57, 57, 57, 57, 58, 58, 58, 58, 59, 59, 59, 59, 60, 60, 60, 60, 61, 61, 61, 61, 62, 62, 62, 62, 63, 63, 63, 63, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final int[] c = {IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 1536, 1280, 1536, 0, 256, CppType.HEAD_FLAGS, 512};
    public static final Object d = new Object();
    public static final bt2 e = new bt2(1);
    public static final ys2 f = new ys2();
    public static int g = 0;
    public static boolean h = false;
    public static Method i = null;
    public static boolean j = false;
    public static Field k;
    public static vt1 l;

    public static int A(int i2, int i3) {
        if (i2 > -12 || i3 > -65) {
            return -1;
        }
        return i2 ^ (i3 << 8);
    }

    public static int B(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2 - 1];
        int i4 = i3 - i2;
        if (i4 == 0) {
            if (b2 > -12) {
                return -1;
            }
            return b2;
        }
        if (i4 == 1) {
            return A(b2, bArr[i2]);
        }
        if (i4 != 2) {
            throw new AssertionError();
        }
        byte b3 = bArr[i2];
        byte b4 = bArr[i2 + 1];
        if (b2 > -12 || b3 > -65 || b4 > -65) {
            return -1;
        }
        return (b4 << 16) ^ ((b3 << 8) ^ b2);
    }

    public static final boolean C(ed1 ed1Var) {
        ed1Var.getClass();
        cr c2 = ed1Var.h0().c();
        if (c2 == null) {
            return false;
        }
        ws0 u = u(c2);
        return a21.h(u, ss0.c) || a21.h(u, vs0.c);
    }

    public static final boolean D(r02 r02Var) {
        r02Var.getClass();
        return r02Var.b() == null;
    }

    public static boolean E(int i2, String str) {
        return (Build.VERSION.SDK_INT > 25 || str.length() <= 23) ? Log.isLoggable(str, i2) : Log.isLoggable(str.substring(0, 23), i2);
    }

    public static final e0 F(Object[] objArr) {
        objArr.getClass();
        return new e0(objArr);
    }

    public static vw2 G(ey eyVar, vx vxVar, hy hyVar, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            vxVar = xc0.h;
        }
        if ((i2 & 2) != 0) {
            hyVar = hy.h;
        }
        vx v = a21.v(eyVar.getI(), vxVar, true);
        l20 l20Var = k80.a;
        if (v != l20Var && v.get(is1.l) == null) {
            v = v.plus(l20Var);
        }
        vw2 te1Var = hyVar == hy.i ? new te1(v, function2) : new vw2(v, true);
        te1Var.U(hyVar, te1Var, function2);
        return te1Var;
    }

    public static void H(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                String absolutePath = file.getAbsolutePath();
                p10 p10Var = new p10(file.getAbsolutePath());
                rk0 rk0Var = new rk0(absolutePath);
                rk0Var.initCause(p10Var);
                throw rk0Var;
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new rk0(file.getAbsolutePath());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object O(java.lang.String r5, defpackage.rw r6) {
        /*
            boolean r0 = r6 instanceof defpackage.mi2
            if (r0 == 0) goto L13
            r0 = r6
            mi2 r0 = (defpackage.mi2) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            mi2 r0 = new mi2
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.h
            int r1 = r0.i
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.f73.f0(r6)
            goto L72
        L26:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r5)
            return r2
        L2c:
            defpackage.f73.f0(r6)
            i30 r6 = new i30
            r1 = 3
            r6.<init>(r1)
            r6.q(r5)
            c9 r5 = r6.b()
            vt1 r6 = defpackage.wa2.l
            if (r6 != 0) goto L4c
            ut1 r6 = l()
            vt1 r1 = new vt1
            r1.<init>(r6)
            defpackage.wa2.l = r1
            r6 = r1
        L4c:
            r0.i = r3
            sn r1 = new sn
            pw r0 = defpackage.a21.G(r0)
            r1.<init>(r3, r0)
            r1.u()
            ab r0 = new ab
            r3 = 2
            r0.<init>(r1, r3)
            vd2 r3 = new vd2
            r4 = 0
            r3.<init>(r6, r5, r4)
            r3.e(r0)
            java.lang.Object r6 = r1.s()
            fy r5 = defpackage.fy.h
            if (r6 != r5) goto L72
            return r5
        L72:
            xi2 r6 = (defpackage.xi2) r6
            yi2 r5 = r6.o
            boolean r0 = r6.j()
            if (r0 == 0) goto L84
            if (r5 != 0) goto L7f
            goto L84
        L7f:
            java.io.InputStream r5 = r5.b()
            return r5
        L84:
            r6.close()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.O(java.lang.String, rw):java.lang.Object");
    }

    public static List P(Context context, ReadableMap readableMap, LinkedHashMap linkedHashMap) {
        String N;
        Iterator it;
        Object pv2Var;
        ReadableArray array = readableMap.getArray("children");
        if (array == null) {
            return zc0.h;
        }
        boolean z = false;
        z01 d0 = a21.d0(0, array.size());
        ArrayList arrayList = new ArrayList(ws.T(d0));
        Iterator it2 = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it2;
            if (!y01Var.j) {
                return arrayList;
            }
            ReadableMap map = array.getMap(y01Var.nextInt());
            if (map == null) {
                ya.i("[RNScreens] Menu children array must contain valid menu element specification objects.");
                return null;
            }
            String R = ij.R(map, "id");
            String N2 = ij.N(map, "title");
            if (N2 == null) {
                N2 = null;
            }
            String N3 = ij.N(map, "titleCondensed");
            if (N3 == null) {
                N3 = null;
            }
            String N4 = ij.N(map, "tooltipText");
            if (N4 == null) {
                N4 = null;
            }
            String N5 = ij.N(map, "accessibilityLabel");
            if (N5 == null) {
                N5 = null;
            }
            Boolean K = ij.K(map, "hidden");
            boolean booleanValue = K != null ? K.booleanValue() : z;
            Boolean K2 = ij.K(map, "disabled");
            boolean booleanValue2 = K2 != null ? K2.booleanValue() : z;
            zv2 zv2Var = tx2.e;
            String N6 = ij.N(map, "showAsAction");
            if (N6 != null) {
                zv2Var = f0(N6);
            }
            Integer I = ij.I(map, context, "iconTintColorNormal");
            Integer I2 = ij.I(map, context, "iconTintColorPressed");
            Integer I3 = ij.I(map, context, "iconTintColorFocused");
            Integer I4 = ij.I(map, context, "iconTintColorDisabled");
            String N7 = ij.N(map, "groupId");
            aw2 aw2Var = tx2.f;
            N = ij.N(map, "itemType");
            ReadableArray readableArray = array;
            if (N != null) {
                int hashCode = N.hashCode();
                it = it2;
                if (hashCode == -1422950858) {
                    if (!N.equals("action")) {
                        break;
                    }
                    aw2Var = aw2.h;
                } else if (hashCode == -868304044) {
                    if (!N.equals("toggle")) {
                        break;
                    }
                    aw2Var = aw2.i;
                } else {
                    if (hashCode != 1673671211 || !N.equals("automatic")) {
                        break;
                    }
                    aw2Var = aw2.j;
                }
            } else {
                it = it2;
            }
            aw2 aw2Var2 = aw2Var;
            Boolean K3 = ij.K(map, "initialToggleState");
            xv2 xv2Var = new xv2(R, N2, N3, N4, N5, booleanValue, booleanValue2, zv2Var, null, I, I2, I3, I4, N7, aw2Var2, K3 != null ? K3.booleanValue() : false);
            String string = map.getString("drawableIconResourceName");
            if (string == null) {
                string = null;
            }
            linkedHashMap.put(R, new yv2(string, ij.J(map)));
            String N8 = ij.N(map, "type");
            if (a21.h(N8, "menuItem")) {
                pv2Var = new ov2(xv2Var);
            } else {
                if (!a21.h(N8, "menu")) {
                    w82.g(jv1.g("[RNScreens] Unknown toolbar menu element type: ", N8, "."));
                    return null;
                }
                pv2Var = new pv2(xv2Var, new nv2(Q(map), P(context, map, linkedHashMap)), ij.N(map, "menuTitle"));
            }
            arrayList.add(pv2Var);
            array = readableArray;
            it2 = it;
            z = false;
        }
        w82.g(jv1.g("[RNScreens] Invalid value for StackHeaderToolbarMenuItemType: ", N, "."));
        return null;
    }

    public static List Q(ReadableMap readableMap) {
        ReadableArray array = readableMap.getArray("groups");
        if (array == null) {
            return zc0.h;
        }
        z01 d0 = a21.d0(0, array.size());
        ArrayList arrayList = new ArrayList(ws.T(d0));
        Iterator it = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                return arrayList;
            }
            ReadableMap map = array.getMap(y01Var.nextInt());
            if (map == null) {
                ya.i("[RNScreens] Menu groups array must contain valid group specification objects.");
                return null;
            }
            String R = ij.R(map, "groupId");
            Boolean K = ij.K(map, "singleSelection");
            arrayList.add(new uv2(R, K != null ? K.booleanValue() : false));
        }
    }

    public static int R(byte[] bArr, int i2, int i3) {
        while (i2 < i3 && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i3) {
            return 0;
        }
        while (i2 < i3) {
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                i2 = i4;
            } else if (b2 < -32) {
                if (i4 >= i3) {
                    return b2;
                }
                if (b2 < -62) {
                    return -1;
                }
                i2 += 2;
                if (bArr[i4] > -65) {
                    return -1;
                }
            } else if (b2 < -16) {
                if (i4 >= i3 - 1) {
                    return B(bArr, i4, i3);
                }
                int i5 = i2 + 2;
                byte b3 = bArr[i4];
                if (b3 > -65) {
                    return -1;
                }
                if (b2 == -32 && b3 < -96) {
                    return -1;
                }
                if (b2 == -19 && b3 >= -96) {
                    return -1;
                }
                i2 += 3;
                if (bArr[i5] > -65) {
                    return -1;
                }
            } else {
                if (i4 >= i3 - 2) {
                    return B(bArr, i4, i3);
                }
                int i6 = i2 + 2;
                byte b4 = bArr[i4];
                if (b4 > -65) {
                    return -1;
                }
                if ((((b4 + 112) + (b2 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i7 = i2 + 3;
                if (bArr[i6] > -65) {
                    return -1;
                }
                i2 += 4;
                if (bArr[i7] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static gp1 S(gp1 gp1Var, String str, String str2, int i2) {
        char charAt;
        char charAt2;
        Object obj;
        boolean z = (i2 & 4) != 0;
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if (!gp1Var.i) {
            String c2 = gp1Var.c();
            if (gy2.D0(c2, str, false) && c2.length() != str.length() && ('a' > (charAt = c2.charAt(str.length())) || charAt >= '{')) {
                if (str2 != null) {
                    return gp1.e(str2.concat(yx2.S0(c2, str)));
                }
                if (!z) {
                    return gp1Var;
                }
                String S0 = yx2.S0(c2, str);
                if (S0.length() != 0 && wu1.E(0, S0)) {
                    if (S0.length() != 1 && wu1.E(1, S0)) {
                        Iterator it = new z01(0, S0.length() - 1, 1).iterator();
                        while (true) {
                            y01 y01Var = (y01) it;
                            if (!y01Var.j) {
                                obj = null;
                                break;
                            }
                            obj = y01Var.next();
                            if (!wu1.E(((Number) obj).intValue(), S0)) {
                                break;
                            }
                        }
                        Integer num = (Integer) obj;
                        if (num != null) {
                            int intValue = num.intValue() - 1;
                            S0 = wu1.O(S0.substring(0, intValue)).concat(S0.substring(intValue));
                        } else {
                            S0 = wu1.O(S0);
                        }
                    } else if (S0.length() != 0 && 'A' <= (charAt2 = S0.charAt(0)) && charAt2 < '[') {
                        S0 = Character.toLowerCase(charAt2) + S0.substring(1);
                    }
                }
                if (gp1.f(S0)) {
                    return gp1.e(S0);
                }
            }
        }
        return null;
    }

    public static Boolean T(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return readableMap.isNull(str) ? Boolean.FALSE : Boolean.valueOf(readableMap.getBoolean(str));
        }
        return null;
    }

    public static mv2 U(ReadableMap readableMap, Context context, String str) {
        Integer F;
        if (readableMap.hasKey(str)) {
            return (readableMap.isNull(str) || (F = ij.F(readableMap, context, str)) == null) ? kv2.a : new lv2(F);
        }
        return null;
    }

    public static mv2 V(ReadableMap readableMap, String str) {
        String string;
        if (readableMap.hasKey(str)) {
            return (readableMap.isNull(str) || (string = readableMap.getString(str)) == null) ? kv2.a : new lv2(string);
        }
        return null;
    }

    public static void W(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = drawable.mutate();
        mutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    public static void X(File file, File file2) {
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        Throwable fileNotFoundException = !file2.exists() ? file.getParentFile().exists() ? !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null : new sk0(file.getAbsolutePath()) : new p10(file2.getAbsolutePath());
        tk0 tk0Var = new tk0("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath());
        tk0Var.initCause(fileNotFoundException);
        throw tk0Var;
    }

    public static final ed1 Y(ed1 ed1Var, ArrayList arrayList) {
        cx2 cx2Var;
        ed1Var.d0().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d63 d63Var = (d63) it.next();
            d63Var.getClass();
            ed1 ed1Var2 = d63Var.c;
            ed1 ed1Var3 = d63Var.b;
            h73 h73Var = d63Var.a;
            gd1.a.b(ed1Var3, ed1Var2);
            if (!a21.h(ed1Var3, ed1Var2)) {
                ib3 R = h73Var.R();
                ib3 ib3Var = ib3.k;
                if (R != ib3Var) {
                    boolean E = vc1.E(ed1Var3);
                    ib3 ib3Var2 = ib3.l;
                    ib3 ib3Var3 = ib3.j;
                    if (E && h73Var.R() != ib3Var) {
                        if (ib3Var2 == h73Var.R()) {
                            ib3Var2 = ib3Var3;
                        }
                        cx2Var = new cx2(ed1Var2, ib3Var2);
                    } else {
                        if (ed1Var2 == null) {
                            vc1.a(140);
                            throw null;
                        }
                        if (vc1.x(ed1Var2) && ed1Var2.k0()) {
                            if (ib3Var == h73Var.R()) {
                                ib3Var = ib3Var3;
                            }
                            cx2Var = new cx2(ed1Var3, ib3Var);
                        } else {
                            if (ib3Var2 == h73Var.R()) {
                                ib3Var2 = ib3Var3;
                            }
                            cx2Var = new cx2(ed1Var2, ib3Var2);
                        }
                    }
                    arrayList2.add(cx2Var);
                }
            }
            cx2Var = new cx2(ed1Var3);
            arrayList2.add(cx2Var);
        }
        return m83.V(ed1Var, arrayList2, null, 6);
    }

    public static Object Z(Function2 function2) {
        long K;
        Thread currentThread = Thread.currentThread();
        is1 is1Var = is1.l;
        ve0 a2 = y23.a();
        vx v = a21.v(xc0.h, a2, true);
        l20 l20Var = k80.a;
        if (v != l20Var && v.get(is1Var) == null) {
            v = v.plus(l20Var);
        }
        fi fiVar = new fi(v, currentThread, a2);
        fiVar.U(hy.h, fiVar, function2);
        ve0 ve0Var = fiVar.n;
        if (ve0Var != null) {
            int i2 = ve0.k;
            ve0Var.J(false);
        }
        while (true) {
            if (ve0Var != null) {
                try {
                    K = ve0Var.K();
                } catch (Throwable th) {
                    if (ve0Var != null) {
                        int i3 = ve0.k;
                        ve0Var.y(false);
                    }
                    throw th;
                }
            } else {
                K = Long.MAX_VALUE;
            }
            if (fiVar.C()) {
                break;
            }
            LockSupport.parkNanos(fiVar, K);
            if (Thread.interrupted()) {
                fiVar.i(new InterruptedException());
            }
        }
        if (ve0Var != null) {
            int i4 = ve0.k;
            ve0Var.y(false);
        }
        Object R = bq1.R(fiVar.x());
        vt vtVar = R instanceof vt ? (vt) R : null;
        if (vtVar == null) {
            return R;
        }
        throw vtVar.a;
    }

    public static final int a(int i2, int i3, int i4) {
        return Math.min(Math.max(0, i4 - i2), i3);
    }

    public static final Object a0(Set set, Enum r2, Enum r3, Enum r4, boolean z) {
        if (!z) {
            if (r4 != null) {
                set = us.K0(mq2.p0(set, r4));
            }
            return us.y0(set);
        }
        Enum r1 = set.contains(r2) ? r2 : set.contains(r3) ? r3 : null;
        if (a21.h(r1, r2) && a21.h(r4, r3)) {
            return null;
        }
        return r4 == null ? r1 : r4;
    }

    public static void b(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static void b0(TextView textView, int i2) {
        bq1.f(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            kw.l(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static final rb c(ed1 ed1Var) {
        d63 d63Var;
        ed1Var.getClass();
        if (ed1Var.m0() instanceof wl0) {
            rb c2 = c(m83.O(ed1Var));
            rb c3 = c(m83.h0(ed1Var));
            return new rb(f00.O(m83.r(m83.O((ed1) c2.a), m83.h0((ed1) c3.a)), ed1Var), f00.O(m83.r(m83.O((ed1) c2.b), m83.h0((ed1) c3.b)), ed1Var));
        }
        k63 h0 = ed1Var.h0();
        boolean z = true;
        if (ed1Var.h0() instanceof ao) {
            h0.getClass();
            m73 b2 = ((ao) h0).b();
            ed1 b3 = b2.b();
            b3.getClass();
            ed1 h2 = u73.h(b3, ed1Var.k0());
            h2.getClass();
            int ordinal = b2.a().ordinal();
            if (ordinal == 1) {
                return new rb(h2, ij.o(ed1Var).o());
            }
            if (ordinal == 2) {
                ed1 h3 = u73.h(ij.o(ed1Var).n(), ed1Var.k0());
                h3.getClass();
                return new rb(h3, h2);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + b2);
        }
        if (ed1Var.d0().isEmpty() || ed1Var.d0().size() != h0.getParameters().size()) {
            return new rb(ed1Var, ed1Var);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List d0 = ed1Var.d0();
        List parameters = h0.getParameters();
        parameters.getClass();
        Iterator it = us.M0(d0, parameters).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            m73 m73Var = (m73) pair.h;
            h73 h73Var = (h73) pair.i;
            h73Var.getClass();
            ib3 R = h73Var.R();
            if (R == null) {
                r73.a(35);
                throw null;
            }
            if (m73Var == null) {
                r73.a(36);
                throw null;
            }
            r73 r73Var = r73.b;
            int ordinal2 = (m73Var.c() ? ib3.l : r73.b(R, m73Var.a())).ordinal();
            if (ordinal2 == 0) {
                ed1 b4 = m73Var.b();
                b4.getClass();
                ed1 b5 = m73Var.b();
                b5.getClass();
                d63Var = new d63(h73Var, b4, b5);
            } else if (ordinal2 == 1) {
                ed1 b6 = m73Var.b();
                b6.getClass();
                d63Var = new d63(h73Var, b6, t40.e(h73Var).o());
            } else {
                if (ordinal2 != 2) {
                    ka1.a();
                    return null;
                }
                ks2 n = t40.e(h73Var).n();
                ed1 b7 = m73Var.b();
                b7.getClass();
                d63Var = new d63(h73Var, n, b7);
            }
            if (m73Var.c()) {
                arrayList.add(d63Var);
                arrayList2.add(d63Var);
            } else {
                rb c4 = c(d63Var.b);
                ed1 ed1Var2 = (ed1) c4.a;
                ed1 ed1Var3 = (ed1) c4.b;
                rb c5 = c(d63Var.c);
                ed1 ed1Var4 = (ed1) c5.a;
                ed1 ed1Var5 = (ed1) c5.b;
                h73 h73Var2 = d63Var.a;
                d63 d63Var2 = new d63(h73Var2, ed1Var3, ed1Var4);
                d63 d63Var3 = new d63(h73Var2, ed1Var2, ed1Var5);
                arrayList.add(d63Var2);
                arrayList2.add(d63Var3);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                d63 d63Var4 = (d63) it2.next();
                d63Var4.getClass();
                if (!gd1.a.b(d63Var4.b, d63Var4.c)) {
                    break;
                }
            }
        }
        z = false;
        return new rb(z ? ij.o(ed1Var).n() : Y(ed1Var, arrayList), Y(ed1Var, arrayList2));
    }

    public static void c0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = hasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static final void d(int i2, int i3, int i4, int i5, int i6) {
        aq1.n(i5 >= 0, "count (%d) ! >= 0", Integer.valueOf(i5));
        aq1.n(i2 >= 0, "offset (%d) ! >= 0", Integer.valueOf(i2));
        aq1.n(i4 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i4));
        aq1.n(i2 + i5 <= i6, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i2), Integer.valueOf(i5), Integer.valueOf(i6));
        aq1.n(i4 + i5 <= i3, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i3));
    }

    public static void d0(TextView textView, int i2) {
        bq1.f(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void e(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            StringBuilder p = st2.p("startIndex: ", i2, ", endIndex: ", i3, ", size: ");
            p.append(i4);
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (i2 <= i3) {
            return;
        }
        ya.i(st2.e(i2, i3, "startIndex: ", " > endIndex: "));
    }

    public static void e0(TextView textView, int i2) {
        bq1.f(i2);
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    public static void f(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            StringBuilder p = st2.p("fromIndex: ", i2, ", toIndex: ", i3, ", size: ");
            p.append(i4);
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (i2 <= i3) {
            return;
        }
        ya.i(st2.e(i2, i3, "fromIndex: ", " > toIndex: "));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static zv2 f0(String str) {
        switch (str.hashCode()) {
            case -1962930485:
                if (str.equals("ifRoomWithText")) {
                    return zv2.k;
                }
                break;
            case -1414557169:
                if (str.equals("always")) {
                    return zv2.h;
                }
                break;
            case -1192154216:
                if (str.equals("ifRoom")) {
                    return zv2.j;
                }
                break;
            case 104712844:
                if (str.equals("never")) {
                    return zv2.l;
                }
                break;
            case 264769090:
                if (str.equals("alwaysWithText")) {
                    return zv2.i;
                }
                break;
        }
        w82.g(jv1.g("[RNScreens] Invalid value for StackHeaderToolbarMenuItemShowAsAction: ", str, "."));
        return null;
    }

    public static final sk g(xy0 xy0Var, sk skVar, sk skVar2, gz0 gz0Var) {
        xy0Var.getClass();
        vy0 vy0Var = xy0Var.a;
        if (vy0Var == vy0.h) {
            return skVar;
        }
        if (vy0Var == vy0.i) {
            return skVar2;
        }
        return null;
    }

    public static ActionMode.Callback g0(ActionMode.Callback callback) {
        return (!(callback instanceof r23) || Build.VERSION.SDK_INT < 26) ? callback : ((r23) callback).a;
    }

    public static final List h(ArrayList arrayList) {
        arrayList.getClass();
        int size = arrayList.size();
        if (size == 0) {
            return zc0.h;
        }
        if (size == 1) {
            return zk2.w(us.i0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static void h0(String str, String str2) {
        if (E(2, str)) {
            Log.v(str, str2);
        }
    }

    public static final int i(ed1 ed1Var) {
        ed1Var.getClass();
        l6 i2 = ed1Var.getAnnotations().i(zw2.q);
        if (i2 == null) {
            return 0;
        }
        bv bvVar = (bv) tj1.l0(i2.f(), ax2.e);
        bvVar.getClass();
        return ((Number) ((b11) bvVar).a).intValue();
    }

    public static final Object i0(vx vxVar, Function2 function2, pw pwVar) {
        vx context = pwVar.getContext();
        vx plus = !((Boolean) vxVar.fold(Boolean.FALSE, new pt(2))).booleanValue() ? context.plus(vxVar) : a21.v(context, vxVar, false);
        f73.v(plus);
        if (plus == context) {
            im2 im2Var = new im2(pwVar, plus);
            return wu1.N(im2Var, im2Var, function2);
        }
        is1 is1Var = is1.l;
        if (a21.h(plus.get(is1Var), context.get(is1Var))) {
            j93 j93Var = new j93(pwVar, plus);
            vx vxVar2 = j93Var.l;
            Object d0 = ij.d0(vxVar2, null);
            try {
                return wu1.N(j93Var, j93Var, function2);
            } finally {
                ij.X(vxVar2, d0);
            }
        }
        h80 h80Var = new h80(pwVar, plus);
        try {
            ij.Y(Unit.INSTANCE, a21.G(a21.s(h80Var, h80Var, function2)));
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h80.n;
            do {
                int i2 = atomicIntegerFieldUpdater.get(h80Var);
                if (i2 != 0) {
                    if (i2 != 2) {
                        w82.r("Already suspended");
                        return null;
                    }
                    Object R = bq1.R(h80Var.x());
                    if (R instanceof vt) {
                        throw ((vt) R).a;
                    }
                    return R;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(h80Var, 0, 1));
            return fy.h;
        } catch (Throwable th) {
            th = th;
            if (th instanceof f80) {
                th = ((f80) th).h;
            }
            h80Var.resumeWith(f73.q(th));
            throw th;
        }
    }

    public static ImageView.ScaleType j(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 5 ? i2 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static ActionMode.Callback j0(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof r23) || callback == null) ? callback : new r23(callback, textView);
    }

    public static final vt1 k(Context context) {
        ut1 l2 = l();
        l2.k = new yl(new File(context.getCacheDir(), "http-cache"), 10485760L);
        return new vt1(l2);
    }

    public static final ut1 l() {
        ut1 ut1Var = new ut1();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ut1Var.a(0L, timeUnit);
        ut1Var.y = ka3.b(0L, timeUnit);
        ut1Var.z = ka3.b(0L, timeUnit);
        ut1Var.j = new c72();
        return ut1Var;
    }

    public static final ks2 m(vc1 vc1Var, w6 w6Var, ed1 ed1Var, List list, ArrayList arrayList, ed1 ed1Var2, boolean z) {
        rn1 k2;
        w6 w6Var2 = js1.j;
        int i2 = 0;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (ed1Var != null ? 1 : 0) + 1);
        ArrayList arrayList3 = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ed1 ed1Var3 = (ed1) it.next();
            ed1Var3.getClass();
            arrayList3.add(new cx2(ed1Var3));
        }
        arrayList2.addAll(arrayList3);
        cx2 cx2Var = ed1Var != null ? new cx2(ed1Var) : null;
        if (cx2Var != null) {
            arrayList2.add(cx2Var);
        }
        Iterator it2 = arrayList.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                vs.S();
                throw null;
            }
            ed1 ed1Var4 = (ed1) next;
            ed1Var4.getClass();
            arrayList2.add(new cx2(ed1Var4));
            i3 = i4;
        }
        arrayList2.add(new cx2(ed1Var2));
        int size = list.size() + arrayList.size() + (ed1Var == null ? 0 : 1);
        if (z) {
            k2 = vc1Var.v(size);
        } else {
            gp1 gp1Var = ax2.a;
            k2 = vc1Var.k("Function" + size);
        }
        if (ed1Var != null) {
            xo0 xo0Var = zw2.p;
            if (!w6Var.b(xo0Var)) {
                ArrayList t0 = us.t0(w6Var, new xk(vc1Var, xo0Var, ad0.h));
                w6Var = t0.isEmpty() ? w6Var2 : new y6(i2, t0);
            }
        }
        if (!list.isEmpty()) {
            int size2 = list.size();
            xo0 xo0Var2 = zw2.q;
            if (!w6Var.b(xo0Var2)) {
                ArrayList t02 = us.t0(w6Var, new xk(vc1Var, xo0Var2, uj1.k0(new Pair(ax2.e, new b11(size2)))));
                if (!t02.isEmpty()) {
                    w6Var2 = new y6(i2, t02);
                }
                w6Var = w6Var2;
            }
        }
        return m83.b0(ir0.C0(w6Var), k2, arrayList2);
    }

    public static void n(String str) {
        if (E(3, "SoLoader")) {
            Log.d("SoLoader", str);
        }
    }

    public static boolean o(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = tc3.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = sc3.d;
            sc3 sc3Var = (sc3) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (sc3Var == null) {
                sc3Var = new sc3();
                sc3Var.a = null;
                sc3Var.b = null;
                sc3Var.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, sc3Var);
            }
            WeakReference weakReference2 = sc3Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                sc3Var.c = new WeakReference(keyEvent);
                if (sc3Var.b == null) {
                    sc3Var.b = new SparseArray();
                }
                SparseArray sparseArray = sc3Var.b;
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    ya.a();
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean p(defpackage.ua1 r6, android.view.View r7, android.view.Window.Callback r8, android.view.KeyEvent r9) {
        /*
            r0 = 0
            if (r6 != 0) goto L5
            goto Le4
        L5:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L10
            boolean r6 = r6.d(r9)
            return r6
        L10:
            boolean r1 = r8 instanceof android.app.Activity
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L82
            android.app.Activity r8 = (android.app.Activity) r8
            r8.onUserInteraction()
            android.view.Window r6 = r8.getWindow()
            r7 = 8
            boolean r7 = r6.hasFeature(r7)
            if (r7 == 0) goto L65
            android.app.ActionBar r7 = r8.getActionBar()
            int r1 = r9.getKeyCode()
            r4 = 82
            if (r1 != r4) goto L65
            if (r7 == 0) goto L65
            boolean r1 = defpackage.wa2.h
            if (r1 != 0) goto L4d
            java.lang.Class r1 = r7.getClass()     // Catch: java.lang.NoSuchMethodException -> L4b
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class<android.view.KeyEvent> r5 = android.view.KeyEvent.class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch: java.lang.NoSuchMethodException -> L4b
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L4b
            defpackage.wa2.i = r1     // Catch: java.lang.NoSuchMethodException -> L4b
        L4b:
            defpackage.wa2.h = r3
        L4d:
            java.lang.reflect.Method r1 = defpackage.wa2.i
            if (r1 == 0) goto L62
            java.lang.Object[] r4 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = r1.invoke(r7, r4)     // Catch: java.lang.Throwable -> L62
            if (r7 != 0) goto L5c
            goto L62
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L62
            boolean r0 = r7.booleanValue()     // Catch: java.lang.Throwable -> L62
        L62:
            if (r0 == 0) goto L65
            goto L81
        L65:
            boolean r7 = r6.superDispatchKeyEvent(r9)
            if (r7 == 0) goto L6c
            goto L81
        L6c:
            android.view.View r6 = r6.getDecorView()
            boolean r7 = defpackage.tc3.d(r6, r9)
            if (r7 == 0) goto L77
            goto L81
        L77:
            if (r6 == 0) goto L7d
            android.view.KeyEvent$DispatcherState r2 = r6.getKeyDispatcherState()
        L7d:
            boolean r3 = r9.dispatch(r8, r2, r8)
        L81:
            return r3
        L82:
            boolean r1 = r8 instanceof android.app.Dialog
            if (r1 == 0) goto Ld5
            android.app.Dialog r8 = (android.app.Dialog) r8
            boolean r6 = defpackage.wa2.j
            if (r6 != 0) goto L9b
            java.lang.Class<android.app.Dialog> r6 = android.app.Dialog.class
            java.lang.String r7 = "mOnKeyListener"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L99
            defpackage.wa2.k = r6     // Catch: java.lang.NoSuchFieldException -> L99
            r6.setAccessible(r3)     // Catch: java.lang.NoSuchFieldException -> L99
        L99:
            defpackage.wa2.j = r3
        L9b:
            java.lang.reflect.Field r6 = defpackage.wa2.k
            if (r6 == 0) goto La6
            java.lang.Object r6 = r6.get(r8)     // Catch: java.lang.IllegalAccessException -> La6
            android.content.DialogInterface$OnKeyListener r6 = (android.content.DialogInterface.OnKeyListener) r6     // Catch: java.lang.IllegalAccessException -> La6
            goto La7
        La6:
            r6 = r2
        La7:
            if (r6 == 0) goto Lb4
            int r7 = r9.getKeyCode()
            boolean r6 = r6.onKey(r8, r7, r9)
            if (r6 == 0) goto Lb4
            goto Ld4
        Lb4:
            android.view.Window r6 = r8.getWindow()
            boolean r7 = r6.superDispatchKeyEvent(r9)
            if (r7 == 0) goto Lbf
            goto Ld4
        Lbf:
            android.view.View r6 = r6.getDecorView()
            boolean r7 = defpackage.tc3.d(r6, r9)
            if (r7 == 0) goto Lca
            goto Ld4
        Lca:
            if (r6 == 0) goto Ld0
            android.view.KeyEvent$DispatcherState r2 = r6.getKeyDispatcherState()
        Ld0:
            boolean r3 = r9.dispatch(r8, r2, r8)
        Ld4:
            return r3
        Ld5:
            if (r7 == 0) goto Ldd
            boolean r7 = defpackage.tc3.d(r7, r9)
            if (r7 != 0) goto Le3
        Ldd:
            boolean r6 = r6.d(r9)
            if (r6 == 0) goto Le4
        Le3:
            return r3
        Le4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.p(ua1, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    public static final nd0 q(Enum[] enumArr) {
        enumArr.getClass();
        return new nd0(enumArr);
    }

    public static final gp1 r(ed1 ed1Var) {
        String str;
        l6 i2 = ed1Var.getAnnotations().i(zw2.r);
        if (i2 != null) {
            Object y0 = us.y0(i2.f().values());
            xx2 xx2Var = y0 instanceof xx2 ? (xx2) y0 : null;
            if (xx2Var != null && (str = (String) xx2Var.a) != null) {
                if (!gp1.f(str)) {
                    str = null;
                }
                if (str != null) {
                    return gp1.e(str);
                }
            }
        }
        return null;
    }

    public static HorizontalScrollView s(View view, MotionEvent motionEvent, boolean z) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z && (view instanceof HorizontalScrollView)) {
            WeakHashMap weakHashMap = tc3.a;
            if (view.isNestedScrollingEnabled() && (view instanceof b82) && ((b82) view).getScrollEnabled()) {
                return (HorizontalScrollView) view;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            HorizontalScrollView s = s(viewGroup.getChildAt(i2), motionEvent, false);
            if (s != null) {
                return s;
            }
        }
        return null;
    }

    public static final List t(ed1 ed1Var) {
        ed1Var.getClass();
        C(ed1Var);
        int i2 = i(ed1Var);
        if (i2 == 0) {
            return zc0.h;
        }
        List subList = ed1Var.d0().subList(0, i2);
        ArrayList arrayList = new ArrayList(ws.T(subList));
        Iterator it = subList.iterator();
        while (it.hasNext()) {
            arrayList.add(((m73) it.next()).b());
        }
        return arrayList;
    }

    public static final ws0 u(cr crVar) {
        if (!(crVar instanceof rn1) || !vc1.I(crVar)) {
            return null;
        }
        int i2 = t40.a;
        yo0 g2 = r40.g(crVar);
        g2.getClass();
        if (!g2.d() || g2.c()) {
            return null;
        }
        ys0 ys0Var = ys0.c;
        xo0 b2 = g2.g().b();
        String b3 = g2.f().b();
        b3.getClass();
        ys0Var.getClass();
        xs0 a2 = ys0Var.a(b2, b3);
        if (a2 != null) {
            return a2.a;
        }
        return null;
    }

    public static final synchronized int v() {
        int i2;
        synchronized (wa2.class) {
            i2 = a;
            a = i2 + 10;
        }
        return i2;
    }

    public static final ed1 w(ed1 ed1Var) {
        ed1Var.getClass();
        C(ed1Var);
        if (ed1Var.getAnnotations().i(zw2.p) == null) {
            return null;
        }
        return ((m73) ed1Var.d0().get(i(ed1Var))).b();
    }

    public static final op2 x(Object obj) {
        if (obj != aq1.i) {
            return (op2) obj;
        }
        w82.r("Does not contain segment");
        return null;
    }

    public static ty1 y(na naVar) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new ty1(kw.k(naVar));
        }
        TextPaint textPaint = new TextPaint(naVar.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = naVar.getBreakStrategy();
        int hyphenationFrequency = naVar.getHyphenationFrequency();
        if (naVar.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i2 < 28 || (naVar.getInputType() & 15) != 3) {
                boolean z = naVar.getLayoutDirection() == 1;
                switch (naVar.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case BinaryTag.DOUBLE /* 5 */:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case BinaryTag.LIST /* 6 */:
                        break;
                    case BinaryTag.MAP /* 7 */:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(kw.c(DecimalFormatSymbols.getInstance(naVar.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new ty1(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final List z(ed1 ed1Var) {
        ed1Var.getClass();
        C(ed1Var);
        List d0 = ed1Var.d0();
        return d0.subList(((!C(ed1Var) || ed1Var.getAnnotations().i(zw2.p) == null) ? 0 : 1) + i(ed1Var), d0.size() - 1);
    }

    public abstract void I(fe2 fe2Var, int i2, String str);

    public void J(fe2 fe2Var, int i2, String str) {
        fe2Var.getClass();
    }

    public abstract void K(fe2 fe2Var, Exception exc);

    public void L(fe2 fe2Var, nl nlVar) {
        fe2Var.getClass();
    }

    public abstract void M(fe2 fe2Var, String str);

    public abstract void N(fe2 fe2Var, xi2 xi2Var);
}
