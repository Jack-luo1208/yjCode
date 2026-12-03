package defpackage;

import ai.workbuddy.mobile.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class a21 {
    public static final Object[] a = new Object[0];
    public static final kc0 b;
    public static final kc0 c;

    static {
        int i = 1;
        b = new kc0("InvalidModuleNotifier", i);
        c = new kc0("ResolutionAnchorProvider", i);
    }

    public static String A(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final ReactContext B(View view) {
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        context.getClass();
        return (ReactContext) context;
    }

    public static final int C(Context context) {
        if (context instanceof v23) {
            return ((v23) context).b;
        }
        return -1;
    }

    public static final int D(View view) {
        view.getClass();
        if (view instanceof va2) {
            return ((va2) view).getRootViewTag();
        }
        Context context = view.getContext();
        if (!(context instanceof v23) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        int C = C(context);
        if (C == -1) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(st2.g("Fabric View [", view.getId(), "] does not have SurfaceId associated with it")));
        }
        return C;
    }

    public static final UIManager E(ReactContext reactContext) {
        reactContext.getClass();
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active React instance."));
            return null;
        }
        UIManager fabricUIManager = reactContext.getFabricUIManager();
        if (fabricUIManager == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
        }
        return fabricUIManager;
    }

    public static boolean F(w6 w6Var, xo0 xo0Var) {
        xo0Var.getClass();
        return w6Var.i(xo0Var) != null;
    }

    public static pw G(pw pwVar) {
        pw intercepted;
        pwVar.getClass();
        rw rwVar = pwVar instanceof rw ? (rw) pwVar : null;
        return (rwVar == null || (intercepted = rwVar.intercepted()) == null) ? pwVar : intercepted;
    }

    public static boolean H(xi2 xi2Var, c9 c9Var) {
        c9Var.getClass();
        int i = xi2Var.l;
        if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
            if (i != 307) {
                if (i != 308 && i != 404 && i != 405) {
                    switch (i) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            String c2 = xi2Var.n.c("Expires");
            if (c2 == null) {
                c2 = null;
            }
            if (c2 == null && xi2Var.b().c == -1 && !xi2Var.b().f && !xi2Var.b().e) {
                return false;
            }
        }
        if (xi2Var.b().b) {
            return false;
        }
        bm bmVar = (bm) c9Var.i;
        if (bmVar == null) {
            int i2 = bm.n;
            bmVar = fr0.C((xu0) c9Var.l);
            c9Var.i = bmVar;
        }
        return !bmVar.b;
    }

    public static final boolean I(Uri uri) {
        uri.getClass();
        return h(uri.getScheme(), "content");
    }

    public static boolean J(String str) {
        if (str == null) {
            return false;
        }
        int hashCode = str.hashCode();
        return hashCode != -1780335505 ? hashCode != -1065042973 ? hashCode == 1343400710 && str.equals("topPointerOut") : str.equals("topPointerUp") : str.equals("topPointerLeave");
    }

    public static final boolean K(View view, zx1 zx1Var) {
        int ordinal;
        if (view != null && (ordinal = zx1Var.ordinal()) != 0 && ordinal != 1 && ordinal != 2 && ordinal != 3 && ordinal != 4 && ordinal != 5 && ordinal != 12 && ordinal != 13) {
            Object tag = view.getTag(R.id.pointer_events);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num == null || (num.intValue() & (1 << zx1Var.ordinal())) == 0) {
                return false;
            }
        }
        return true;
    }

    public static zg2 L(om omVar, jr0 jr0Var) {
        if (jr0Var != null) {
            return new zg2(omVar, jr0Var);
        }
        ya.i("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
        return null;
    }

    public static int M(int i, int i2, int i3) {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        ya.t(st2.e(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    public static final dt2 N(ArrayList arrayList) {
        dt2 dt2Var = new dt2();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            sl1 sl1Var = (sl1) next;
            if (sl1Var != null && sl1Var != rl1.b) {
                dt2Var.add(next);
            }
        }
        return dt2Var;
    }

    public static final ea3 O(ea3 ea3Var, boolean z) {
        ea3Var.getClass();
        m30 I = ls1.I(ea3Var, z);
        if (I != null) {
            return I;
        }
        ks2 P = P(ea3Var);
        return P != null ? P : ea3Var.n0(false);
    }

    public static final ks2 P(ea3 ea3Var) {
        w11 w11Var;
        k63 h0 = ea3Var.h0();
        w11 w11Var2 = h0 instanceof w11 ? (w11) h0 : null;
        if (w11Var2 != null) {
            LinkedHashSet<ed1> linkedHashSet = w11Var2.b;
            ArrayList arrayList = new ArrayList(ws.T(linkedHashSet));
            boolean z = false;
            for (ed1 ed1Var : linkedHashSet) {
                if (u73.e(ed1Var)) {
                    ed1Var = O(ed1Var.m0(), false);
                    z = true;
                }
                arrayList.add(ed1Var);
            }
            if (z) {
                ed1 ed1Var2 = w11Var2.a;
                if (ed1Var2 == null) {
                    ed1Var2 = null;
                } else if (u73.e(ed1Var2)) {
                    ed1Var2 = O(ed1Var2.m0(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                w11Var = new w11(linkedHashSet2);
                w11Var.a = ed1Var2;
            } else {
                w11Var = null;
            }
            if (w11Var != null) {
                return w11Var.e();
            }
        }
        return null;
    }

    public static final boolean Q(ViewGroup viewGroup) {
        int i = 0;
        while (true) {
            if (!(i < viewGroup.getChildCount())) {
                return false;
            }
            int i2 = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag(R.id.mix_blend_mode) != null) {
                return true;
            }
            i = i2;
        }
    }

    public static final String R(String str) {
        str.getClass();
        return gy2.D0(str, "on", false) ? "top".concat(str.substring(2)) : str;
    }

    public static PorterDuff.Mode U(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static final void V(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static void W(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static final String X(String str) {
        if (str == null) {
            return null;
        }
        return gy2.D0(str, "file:///", false) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }

    public static x01 Y(x01 x01Var, int i) {
        x01Var.getClass();
        boolean z = i > 0;
        Integer valueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
        }
        int i2 = x01Var.h;
        int i3 = x01Var.i;
        if (x01Var.j <= 0) {
            i = -i;
        }
        return new x01(i2, i3, i);
    }

    public static void Z(String str) {
        qf qfVar = new qf(jv1.g("lateinit property ", str, " has not been initialized"));
        W(qfVar, a21.class.getName());
        throw qfVar;
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        if (i == 1 || i == 2) {
            objArr[0] = "companionObject";
        } else if (i != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static int a0(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static /* synthetic */ void b(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case 10:
                objArr[0] = "subtype";
                break;
            case BinaryTag.LIST /* 6 */:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final Object[] b0(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArr = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArr[i] = it.next();
                    if (i2 >= objArr.length) {
                        if (!it.hasNext()) {
                            return objArr;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr = Arrays.copyOf(objArr, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArr, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final int c(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static final Object[] c0(Collection collection, Object[] objArr) {
        Object[] objArr2;
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArr2[i] = it.next();
                    if (i2 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i3);
                    } else if (!it.hasNext()) {
                        if (objArr2 != objArr) {
                            return Arrays.copyOf(objArr2, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final void d(i13 i13Var, l13 l13Var, String str) {
        n13 n13Var = n13.h;
        n13.i.fine(l13Var.f + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + i13Var.c);
    }

    public static z01 d0(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new z01(i, i2 - 1, 1);
        }
        z01 z01Var = z01.k;
        return z01.k;
    }

    public static final String e(Object[] objArr, int i, int i2, k0 k0Var) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == k0Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final j93 e0(pw pwVar, vx vxVar, Object obj) {
        j93 j93Var = null;
        if ((pwVar instanceof gy) && vxVar.get(k93.h) != null) {
            gy gyVar = (gy) pwVar;
            while (true) {
                if ((gyVar instanceof h80) || (gyVar = gyVar.getCallerFrame()) == null) {
                    break;
                }
                if (gyVar instanceof j93) {
                    j93Var = (j93) gyVar;
                    break;
                }
            }
            if (j93Var != null) {
                j93Var.Y(vxVar, obj);
            }
        }
        return j93Var;
    }

    public static boolean f(float f, Float f2) {
        return f2 != null && f2.floatValue() == f;
    }

    public static final void f0(String str) {
        int i;
        str.getClass();
        if (str.length() != 0 && !str.equals(".") && !str.equals("..")) {
            while (i < str.length()) {
                char charAt = str.charAt(i);
                i = (charAt == '/' || charAt == '\\') ? 0 : i + 1;
            }
            return;
        }
        throw new tl2("child name must be a single path segment", 2);
    }

    public static boolean g(Float f, Float f2) {
        return f == null ? f2 == null : f2 != null && f.floatValue() == f2.floatValue();
    }

    public static final ks2 g0(ks2 ks2Var, ks2 ks2Var2) {
        ks2Var.getClass();
        ks2Var2.getClass();
        return pa3.S(ks2Var) ? ks2Var : new e(ks2Var, ks2Var2);
    }

    public static boolean h(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static Object h0(Function2 function2, r rVar, r rVar2) {
        function2.getClass();
        vx vxVar = rVar2.l;
        Object d21Var = vxVar == xc0.h ? new d21(rVar2) : new e21(rVar2, vxVar);
        f73.k(function2);
        return function2.invoke(rVar, d21Var);
    }

    public static final void i(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode2 == 0) {
            w82.r("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }

    public static double j(double d) {
        if (d < 0.0d) {
            return 0.0d;
        }
        if (d > 1.0d) {
            return 1.0d;
        }
        return d;
    }

    public static float k(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static int l(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static int m(int i, z01 z01Var) {
        int i2 = z01Var.i;
        int i3 = z01Var.h;
        if (!z01Var.isEmpty()) {
            return i < i3 ? i3 : i > i2 ? i2 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + z01Var + '.');
    }

    public static long n(long j) {
        if (j < -4611686018427387903L) {
            return -4611686018427387903L;
        }
        if (j > 4611686018427387903L) {
            return 4611686018427387903L;
        }
        return j;
    }

    public static int o(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int p(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static final void q(rn1 rn1Var, LinkedHashSet linkedHashSet, sl1 sl1Var, boolean z) {
        for (k00 k00Var : wu1.v(sl1Var, j40.o, 2)) {
            if (k00Var instanceof rn1) {
                rn1 rn1Var2 = (rn1) k00Var;
                if (rn1Var2.O()) {
                    gp1 name = rn1Var2.getName();
                    name.getClass();
                    cr a2 = sl1Var.a(name, hs1.k);
                    rn1Var2 = a2 instanceof rn1 ? (rn1) a2 : a2 instanceof u50 ? ((u50) a2).I0() : null;
                }
                if (rn1Var2 != null) {
                    int i = r40.a;
                    Iterator it = rn1Var2.s().d().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (r40.o((ed1) it.next(), rn1Var.a())) {
                                linkedHashSet.add(rn1Var2);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z) {
                        sl1 l0 = rn1Var2.l0();
                        l0.getClass();
                        q(rn1Var, linkedHashSet, l0, z);
                    }
                }
            }
        }
    }

    public static final Collection r(Collection collection, Collection collection2) {
        collection2.getClass();
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pw s(pw pwVar, pw pwVar2, Function2 function2) {
        function2.getClass();
        if (function2 instanceof mf) {
            return ((mf) function2).create(pwVar, pwVar2);
        }
        vx context = pwVar2.getContext();
        return context == xc0.h ? new b21(pwVar2, pwVar, function2) : new c21(pwVar2, context, function2, pwVar);
    }

    public static void t(View view, qe3 qe3Var) {
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        re3 re3Var = new re3();
        re3Var.a = paddingStart;
        re3Var.b = paddingTop;
        re3Var.c = paddingEnd;
        re3Var.d = paddingBottom;
        ne3 ne3Var = new ne3(qe3Var, re3Var);
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(view, ne3Var);
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new oe3());
        }
    }

    public static l6 u(w6 w6Var, xo0 xo0Var) {
        Object obj;
        xo0Var.getClass();
        Iterator it = w6Var.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (h(((l6) obj).e(), xo0Var)) {
                break;
            }
        }
        return (l6) obj;
    }

    public static final vx v(vx vxVar, vx vxVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i = 2;
        boolean booleanValue = ((Boolean) vxVar.fold(bool, new pt(i))).booleanValue();
        boolean booleanValue2 = ((Boolean) vxVar2.fold(bool, new pt(i))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return vxVar.plus(vxVar2);
        }
        pt ptVar = new pt(3);
        xc0 xc0Var = xc0.h;
        vx vxVar3 = (vx) vxVar.fold(xc0Var, ptVar);
        Object obj = vxVar2;
        if (booleanValue2) {
            obj = vxVar2.fold(xc0Var, new pt(4));
        }
        return vxVar3.plus((vx) obj);
    }

    public static final String w(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final EventDispatcher x(ReactContext reactContext) {
        reactContext.getClass();
        if (reactContext instanceof v23) {
            reactContext = ((v23) reactContext).a;
        }
        reactContext.getClass();
        ReactInstance reactInstance = ((zj) reactContext).a.j;
        if (reactInstance == null) {
            return ls1.j;
        }
        EventDispatcher eventDispatcher = reactInstance.f.getEventDispatcher();
        eventDispatcher.getClass();
        return eventDispatcher;
    }

    public static Intent y(x7 x7Var) {
        Intent parentActivityIntent = x7Var.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String A = A(x7Var, x7Var.getComponentName());
            if (A == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(x7Var, A);
            try {
                return A(x7Var, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + A + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Intent z(x7 x7Var, ComponentName componentName) {
        String A = A(x7Var, componentName);
        if (A == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), A);
        return A(x7Var, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public abstract void S(Throwable th);

    public abstract void T(l lVar);
}
