package defpackage;

import android.R;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.soloader.SoLoader;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class n20 implements vs2 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final String[] g = new String[0];
    public static final jj1 h = new jj1(25);
    public static final byte[] i = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
    public static final int[] j = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];

    public static final long A(long j2) {
        return (-4611686018426L > j2 || j2 >= 4611686018427L) ? z(a21.n(j2)) : B(j2 * 1000000);
    }

    public static final long B(long j2) {
        long j3 = j2 << 1;
        int i2 = ab0.k;
        int i3 = bb0.a;
        return j3;
    }

    public static iy2 D(MotionEvent motionEvent) {
        double atan;
        double d2 = 1.5707963267948966d;
        double axisValue = 1.5707963267948966d - motionEvent.getAxisValue(25);
        double pressure = motionEvent.getPressure(0);
        double orientation = (motionEvent.getOrientation(0) + 1.5707963267948966d) % 6.283185307179586d;
        if (orientation != 0.0d && Math.signum(orientation) != Math.signum(6.283185307179586d)) {
            orientation += 6.283185307179586d;
        }
        double d3 = orientation;
        if (axisValue < 1.0E-9d) {
            double d4 = (d3 < 1.0E-9d || Math.abs(d3 - 6.283185307179586d) < 1.0E-9d) ? 1.5707963267948966d : 0.0d;
            double d5 = d3 - 1.5707963267948966d;
            double d6 = Math.abs(d5) < 1.0E-9d ? 1.5707963267948966d : 0.0d;
            double d7 = d3 - 3.141592653589793d;
            atan = -1.5707963267948966d;
            if (Math.abs(d7) < 1.0E-9d) {
                d4 = -1.5707963267948966d;
            }
            double d8 = d3 - 4.71238898038469d;
            if (Math.abs(d8) < 1.0E-9d) {
                d6 = -1.5707963267948966d;
            }
            if (d3 > 1.0E-9d && Math.abs(d5) < 1.0E-9d) {
                d6 = 1.5707963267948966d;
                d4 = 1.5707963267948966d;
            }
            if (Math.abs(d5) > 1.0E-9d && Math.abs(d7) < 1.0E-9d) {
                d6 = 1.5707963267948966d;
                d4 = -1.5707963267948966d;
            }
            if (Math.abs(d7) > 1.0E-9d && Math.abs(d8) < 1.0E-9d) {
                d6 = -1.5707963267948966d;
                d4 = -1.5707963267948966d;
            }
            if (Math.abs(d8) <= 1.0E-9d || Math.abs(d3 - 6.283185307179586d) >= 1.0E-9d) {
                atan = d6;
                d2 = d4;
            }
        } else {
            double tan = Math.tan(axisValue);
            d2 = Math.atan(Math.cos(d3) / tan);
            atan = Math.atan(Math.sin(d3) / tan);
        }
        return new iy2(Double.valueOf(Math.rint(d2 * 57.29577951308232d)).doubleValue(), Double.valueOf(Math.rint(atan * 57.29577951308232d)).doubleValue(), axisValue, d3, pressure);
    }

    public static View E(x7 x7Var, String str) {
        View inflate = LayoutInflater.from(x7Var).inflate(ai.workbuddy.mobile.R.layout.alert_title_layout, (ViewGroup) null);
        inflate.getClass();
        View findViewById = inflate.findViewById(ai.workbuddy.mobile.R.id.alert_title);
        f73.i(findViewById);
        TextView textView = (TextView) findViewById;
        textView.setText(str);
        int i2 = 1;
        textView.setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityHeading(true);
            return inflate;
        }
        tc3.p(textView, new bb2(i2, textView));
        return inflate;
    }

    public static zu0 G(ReactContext reactContext) {
        WeakHashMap weakHashMap = zu0.e;
        Object obj = weakHashMap.get(reactContext);
        if (obj == null) {
            obj = new zu0(reactContext);
            weakHashMap.put(reactContext, obj);
        }
        return (zu0) obj;
    }

    public static i9 H(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        i9 i9Var;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new i9((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                i9Var = i9.b(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                i9Var = null;
            }
            if (i9Var != null) {
                return i9Var;
            }
        }
        return new i9((Shader) null, (ColorStateList) null, 0);
    }

    public static boolean K(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static boolean L(ms0 ms0Var) {
        if (ms0Var.B() != 4) {
            return false;
        }
        k00 i2 = ms0Var.i();
        int i3 = r40.a;
        return r40.m(i2, nq.j);
    }

    public static String M(sw0 sw0Var) {
        sw0Var.getClass();
        nl nlVar = nl.k;
        return nb0.m(sw0Var.i).b("MD5").d();
    }

    public static Lazy N(xe1 xe1Var, jr0 jr0Var) {
        h10 h10Var = h10.t;
        int ordinal = xe1Var.ordinal();
        if (ordinal == 0) {
            return new qz2(jr0Var);
        }
        if (ordinal == 1) {
            ql2 ql2Var = new ql2();
            ql2Var.h = jr0Var;
            ql2Var.i = h10Var;
            return ql2Var;
        }
        if (ordinal != 2) {
            ka1.a();
            return null;
        }
        z93 z93Var = new z93();
        z93Var.h = jr0Var;
        z93Var.i = h10Var;
        return z93Var;
    }

    public static final synchronized void O() {
        synchronized (n20.class) {
            SoLoader.m("react_newarchdefaults");
            try {
                SoLoader.m("appmodules");
            } catch (UnsatisfiedLinkError unused) {
            }
        }
    }

    public static void P(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static e52 Q(ut0 ut0Var, int i2, int i3, int i4, vt0 vt0Var, se0 se0Var) {
        vt0Var.getClass();
        e52 e52Var = (e52) e52.j.b();
        if (e52Var == null) {
            e52Var = new e52();
            e52Var.h = 2;
        }
        View q = ut0Var.q();
        e52Var.j(a21.D(q), q.getId());
        e52Var.e = vt0Var;
        e52Var.f = i2;
        e52Var.g = i3;
        e52Var.h = i4;
        e52Var.i = se0Var;
        return e52Var;
    }

    public static TypedArray R(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static void a0(ad1 ad1Var, Annotation annotation) {
        Class F = pa3.F(pa3.A(annotation));
        yc1 a2 = ad1Var.a(tf2.a(F), new sf2(annotation));
        if (a2 != null) {
            b0(a2, annotation, F);
        }
    }

    public static void b0(yc1 yc1Var, Annotation annotation, Class cls) {
        e0 F = wa2.F(cls.getDeclaredMethods());
        while (F.hasNext()) {
            Method method = (Method) F.next();
            try {
                Object invoke = method.invoke(annotation, null);
                invoke.getClass();
                gp1 e2 = gp1.e(method.getName());
                Class<?> cls2 = invoke.getClass();
                if (cls2.equals(Class.class)) {
                    yc1Var.h(e2, k((Class) invoke));
                } else if (xg2.a.contains(cls2)) {
                    yc1Var.l(e2, invoke);
                } else {
                    List list = tf2.a;
                    if (Enum.class.isAssignableFrom(cls2)) {
                        if (!cls2.isEnum()) {
                            cls2 = cls2.getEnclosingClass();
                        }
                        cls2.getClass();
                        yc1Var.j(e2, tf2.a(cls2), gp1.e(((Enum) invoke).name()));
                    } else if (Annotation.class.isAssignableFrom(cls2)) {
                        Class<?>[] interfaces = cls2.getInterfaces();
                        interfaces.getClass();
                        Class cls3 = (Class) mc.x0(interfaces);
                        cls3.getClass();
                        yc1 n = yc1Var.n(tf2.a(cls3), e2);
                        if (n != null) {
                            b0(n, (Annotation) invoke, cls3);
                        }
                    } else {
                        if (!cls2.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + cls2 + "): " + invoke);
                        }
                        zc1 i2 = yc1Var.i(e2);
                        if (i2 != null) {
                            Class<?> componentType = cls2.getComponentType();
                            int i3 = 0;
                            if (componentType.isEnum()) {
                                lq a2 = tf2.a(componentType);
                                Object[] objArr = (Object[]) invoke;
                                int length = objArr.length;
                                while (i3 < length) {
                                    Object obj = objArr[i3];
                                    obj.getClass();
                                    i2.k(a2, gp1.e(((Enum) obj).name()));
                                    i3++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) invoke;
                                int length2 = objArr2.length;
                                while (i3 < length2) {
                                    Object obj2 = objArr2[i3];
                                    obj2.getClass();
                                    i2.h0(k((Class) obj2));
                                    i3++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) invoke;
                                int length3 = objArr3.length;
                                while (i3 < length3) {
                                    Object obj3 = objArr3[i3];
                                    yc1 m = i2.m(tf2.a(componentType));
                                    if (m != null) {
                                        obj3.getClass();
                                        b0(m, (Annotation) obj3, componentType);
                                    }
                                    i3++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) invoke;
                                int length4 = objArr4.length;
                                while (i3 < length4) {
                                    i2.d0(objArr4[i3]);
                                    i3++;
                                }
                            }
                            i2.g();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        yc1Var.g();
    }

    public static /* synthetic */ void c(int i2) {
        String str = (i2 == 12 || i2 == 23 || i2 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i2 == 12 || i2 == 23 || i2 == 25) ? 2 : 3];
        switch (i2) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case BinaryTag.DOUBLE /* 5 */:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case BinaryTag.MAP /* 7 */:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case BinaryTag.LIST /* 6 */:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i2 == 12) {
            objArr[1] = "createSetter";
        } else if (i2 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i2 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i2) {
            case 3:
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String format = String.format(str, objArr);
        if (i2 != 12 && i2 != 23 && i2 != 25) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r6 == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        defpackage.pa3.d(16);
        r0 = java.lang.Integer.toString(r10, 16);
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0045, code lost:
    
        throw new java.lang.NumberFormatException("Expected a digit or '-' but was 0x".concat(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c0(defpackage.rd2 r12) {
        /*
            java.lang.String r0 = "expected an int but was \""
            ik r1 = r12.i     // Catch: java.lang.NumberFormatException -> L80
            r2 = 1
            r12.A(r2)     // Catch: java.lang.NumberFormatException -> L80
            r4 = 0
            r6 = r4
        Lc:
            long r8 = r6 + r2
            boolean r10 = r12.l(r8)     // Catch: java.lang.NumberFormatException -> L80
            if (r10 == 0) goto L46
            byte r10 = r1.n(r6)     // Catch: java.lang.NumberFormatException -> L80
            r11 = 48
            if (r10 < r11) goto L20
            r11 = 57
            if (r10 <= r11) goto L29
        L20:
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 != 0) goto L2b
            r7 = 45
            if (r10 == r7) goto L29
            goto L2b
        L29:
            r6 = r8
            goto Lc
        L2b:
            if (r6 == 0) goto L2e
            goto L46
        L2e:
            java.lang.NumberFormatException r12 = new java.lang.NumberFormatException     // Catch: java.lang.NumberFormatException -> L80
            r0 = 16
            defpackage.pa3.d(r0)     // Catch: java.lang.NumberFormatException -> L80
            java.lang.String r0 = java.lang.Integer.toString(r10, r0)     // Catch: java.lang.NumberFormatException -> L80
            r0.getClass()     // Catch: java.lang.NumberFormatException -> L80
            java.lang.String r1 = "Expected a digit or '-' but was 0x"
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.NumberFormatException -> L80
            r12.<init>(r0)     // Catch: java.lang.NumberFormatException -> L80
            throw r12     // Catch: java.lang.NumberFormatException -> L80
        L46:
            long r1 = r1.D()     // Catch: java.lang.NumberFormatException -> L80
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r12 = r12.v(r6)     // Catch: java.lang.NumberFormatException -> L80
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 < 0) goto L66
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L66
            int r3 = r12.length()     // Catch: java.lang.NumberFormatException -> L80
            if (r3 > 0) goto L66
            int r12 = (int) r1     // Catch: java.lang.NumberFormatException -> L80
            return r12
        L66:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.NumberFormatException -> L80
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L80
            r4.<init>(r0)     // Catch: java.lang.NumberFormatException -> L80
            r4.append(r1)     // Catch: java.lang.NumberFormatException -> L80
            r4.append(r12)     // Catch: java.lang.NumberFormatException -> L80
            r12 = 34
            r4.append(r12)     // Catch: java.lang.NumberFormatException -> L80
            java.lang.String r12 = r4.toString()     // Catch: java.lang.NumberFormatException -> L80
            r3.<init>(r12)     // Catch: java.lang.NumberFormatException -> L80
            throw r3     // Catch: java.lang.NumberFormatException -> L80
        L80:
            r12 = move-exception
            java.lang.String r12 = r12.getMessage()
            defpackage.ya.t(r12)
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n20.c0(rd2):int");
    }

    public static void d(StringBuilder sb, String str) {
        str.getClass();
        sb.append('\"');
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
    }

    public static final ByteBuffer d0(ByteBuffer byteBuffer, InputStream inputStream) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(inputStream.available() + byteBuffer.remaining());
        allocateDirect.put(byteBuffer);
        ReadableByteChannel newChannel = Channels.newChannel(inputStream);
        while (allocateDirect.hasRemaining() && newChannel.read(allocateDirect) >= 0) {
        }
        byte[] H = ij.H(inputStream);
        if (!allocateDirect.hasRemaining() && H.length == 0) {
            allocateDirect.rewind();
            return allocateDirect;
        }
        allocateDirect.flip();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(allocateDirect.remaining() + H.length);
        allocateDirect2.put(allocateDirect);
        allocateDirect2.put(H);
        allocateDirect2.rewind();
        return allocateDirect2;
    }

    public static final void e0(View view, ay1 ay1Var, hv1 hv1Var) {
        int i2;
        view.getClass();
        ay1Var.getClass();
        hv1Var.getClass();
        if (ir0.d.syncAndroidClipBoundsWithOverflow()) {
            int ordinal = ay1Var.ordinal();
            if (ordinal != 0) {
                i2 = 2;
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        i2 = 12;
                    } else {
                        if (ordinal != 3) {
                            ka1.a();
                            return;
                        }
                        i2 = 8;
                    }
                }
            } else {
                i2 = 6;
            }
            view.setTag(ai.workbuddy.mobile.R.id.important_for_interaction, Integer.valueOf((hv1Var == hv1.i ? 16 : 0) | i2));
        }
    }

    public static int f(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) != -1) {
            String permissionToOp = AppOpsManager.permissionToOp(str);
            if (permissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int myUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                } else if (Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    noteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                    if (noteProxyOpNoThrow == 0) {
                        noteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(permissionToOp, myUid, lb.g(context)) : 1;
                    }
                } else {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                }
                if (noteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static void f0(View view, zk1 zk1Var) {
        sb0 sb0Var = zk1Var.i.c;
        if (sb0Var == null || !sb0Var.a) {
            return;
        }
        float f2 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f2 += ((View) parent).getElevation();
        }
        xk1 xk1Var = zk1Var.i;
        if (xk1Var.m != f2) {
            xk1Var.m = f2;
            zk1Var.t();
        }
    }

    public static l g(l lVar, qq qqVar, eg2 eg2Var, int i2) {
        int i3 = 2;
        if ((i2 & 2) != 0) {
            eg2Var = null;
        }
        lVar.getClass();
        return new l((v31) lVar.i, eg2Var != null ? new pe1(lVar, qqVar, eg2Var, 0) : (j73) lVar.j, N(xe1.j, new d1(lVar, qqVar, i3, false)));
    }

    public static void g0(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String h0(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final fc1 i0(Collection collection, gc1 gc1Var) {
        Iterator it = collection.iterator();
        fc1 fc1Var = null;
        while (it.hasNext()) {
            fc1 fc1Var2 = (fc1) it.next();
            if (a21.h(fc1Var2.getType(), gc1Var)) {
                if (fc1Var != null) {
                    ya.l("Multiple extensions handle the same extension type: ", gc1Var);
                    return null;
                }
                fc1Var = fc1Var2;
            }
        }
        if (fc1Var != null) {
            return fc1Var;
        }
        ya.l("No extensions handle the extension type: ", gc1Var);
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String j(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final long j0(double d2) {
        cb0 cb0Var = cb0.NANOSECONDS;
        cb0 cb0Var2 = cb0.SECONDS;
        double e2 = jo0.e(d2, cb0Var2, cb0Var);
        if (Double.isNaN(e2)) {
            ya.i("Duration value cannot be NaN.");
            return 0L;
        }
        if (Double.isNaN(e2)) {
            ya.i("Cannot round NaN value.");
            return 0L;
        }
        long round = Math.round(e2);
        if (-4611686018426999999L <= round && round < 4611686018427000000L) {
            return B(round);
        }
        double e3 = jo0.e(d2, cb0Var2, cb0.MILLISECONDS);
        if (!Double.isNaN(e3)) {
            return A(Math.round(e3));
        }
        ya.i("Cannot round NaN value.");
        return 0L;
    }

    public static oq k(Class cls) {
        int i2 = 0;
        while (cls.isArray()) {
            i2++;
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (!cls.isPrimitive()) {
            lq a2 = tf2.a(cls);
            String str = g41.a;
            lq f2 = g41.f(a2.a());
            if (f2 != null) {
                a2 = f2;
            }
            return new oq(a2, i2);
        }
        if (cls.equals(Void.TYPE)) {
            xo0 g2 = zw2.d.g();
            return new oq(new lq(g2.b(), g2.a.f()), i2);
        }
        gz1 c2 = k61.b(cls.getName()).c();
        c2.getClass();
        if (i2 > 0) {
            xo0 xo0Var = (xo0) c2.k.getValue();
            xo0Var.getClass();
            return new oq(new lq(xo0Var.b(), xo0Var.a.f()), i2 - 1);
        }
        xo0 xo0Var2 = (xo0) c2.j.getValue();
        xo0Var2.getClass();
        return new oq(new lq(xo0Var2.b(), xo0Var2.a.f()), i2);
    }

    public static final long k0(int i2, cb0 cb0Var) {
        if (cb0Var.compareTo(cb0.SECONDS) > 0) {
            return l0(i2, cb0Var);
        }
        return B(TimeUnit.NANOSECONDS.convert(i2, cb0Var.h));
    }

    public static final l l(l lVar, w6 w6Var) {
        lVar.getClass();
        w6Var.getClass();
        if (w6Var.isEmpty()) {
            return lVar;
        }
        return new l((v31) lVar.i, (j73) lVar.j, N(xe1.j, new d1(lVar, w6Var, 3, false)));
    }

    public static final long l0(long j2, cb0 cb0Var) {
        TimeUnit timeUnit = cb0Var.h;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        return ((-convert) > j2 || j2 > convert) ? z(a21.n(TimeUnit.MILLISECONDS.convert(j2, timeUnit))) : B(timeUnit2.convert(j2, timeUnit));
    }

    public static pd1 m(mm mmVar, ed1 ed1Var, gp1 gp1Var, w6 w6Var, int i2) {
        if (w6Var == null) {
            c(33);
            throw null;
        }
        if (ed1Var == null) {
            return null;
        }
        jw jwVar = new jw(mmVar, ed1Var, gp1Var);
        gh2 gh2Var = ip1.a;
        return new pd1(mmVar, jwVar, w6Var, gp1.e(ip1.b + '_' + i2));
    }

    public static ir0 n(int i2) {
        if (i2 != 0 && i2 == 1) {
            return new kz();
        }
        return new gk2();
    }

    public static Set n0(xu0 xu0Var) {
        int size = xu0Var.size();
        TreeSet treeSet = null;
        for (int i2 = 0; i2 < size; i2++) {
            if ("Vary".equalsIgnoreCase(xu0Var.h(i2))) {
                String m = xu0Var.m(i2);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    comparator.getClass();
                    treeSet = new TreeSet(comparator);
                }
                for (String str : yx2.Y0(m, new char[]{','}, 6)) {
                    if (str == null) {
                        ya.v("null cannot be cast to non-null type kotlin.CharSequence");
                        return null;
                    }
                    treeSet.add(yx2.f1(str).toString());
                }
            }
        }
        return treeSet != null ? treeSet : dd0.h;
    }

    public static u02 o(r02 r02Var, w6 w6Var) {
        return w(r02Var, w6Var, true, r02Var.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0288 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o0(android.content.Context r18, java.util.concurrent.Executor r19, defpackage.vz1 r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n20.o0(android.content.Context, java.util.concurrent.Executor, vz1, boolean):void");
    }

    public static x02 p(r02 r02Var, w6 w6Var) {
        v6 v6Var = js1.j;
        xt2 d2 = r02Var.d();
        if (d2 != null) {
            return x(r02Var, w6Var, v6Var, true, r02Var.getVisibility(), d2);
        }
        c(6);
        throw null;
    }

    public static t02 q(rn1 rn1Var) {
        if (rn1Var == null) {
            c(26);
            throw null;
        }
        vn1 d2 = r40.d(rn1Var);
        d2.getClass();
        rn1 A = tx2.A(d2, xw2.A);
        if (A == null) {
            return null;
        }
        v6 v6Var = js1.j;
        u40 u40Var = v40.e;
        gp1 gp1Var = ax2.b;
        xt2 d3 = rn1Var.d();
        pn1 pn1Var = pn1.i;
        t02 J0 = t02.J0(rn1Var, pn1Var, u40Var, false, gp1Var, 4, d3);
        u02 u02Var = new u02(J0, v6Var, pn1Var, u40Var, false, false, false, 4, null, rn1Var.d());
        J0.M0(u02Var, null, null, null);
        f63.i.getClass();
        f63 f63Var = f63.j;
        k63 s = A.s();
        List singletonList = Collections.singletonList(new cx2(rn1Var.J()));
        f63Var.getClass();
        s.getClass();
        singletonList.getClass();
        ks2 c0 = m83.c0(f63Var, s, singletonList, false);
        List list = Collections.EMPTY_LIST;
        J0.P0(c0, list, null, null, list);
        u02Var.L0(J0.getReturnType());
        return J0;
    }

    public static gs2 r(rn1 rn1Var) {
        if (rn1Var == null) {
            c(24);
            throw null;
        }
        v6 v6Var = js1.j;
        gs2 T0 = gs2.T0(rn1Var, ax2.c, 4, rn1Var.d());
        eb3 eb3Var = new eb3(T0, null, 0, v6Var, gp1.e("value"), t40.e(rn1Var).u(), false, false, false, null, rn1Var.d());
        List list = Collections.EMPTY_LIST;
        return T0.N0(null, null, list, list, Collections.singletonList(eb3Var), rn1Var.J(), pn1.i, v40.e);
    }

    public static gs2 s(rn1 rn1Var) {
        if (rn1Var == null) {
            c(22);
            throw null;
        }
        gs2 T0 = gs2.T0(rn1Var, ax2.a, 4, rn1Var.d());
        List list = Collections.EMPTY_LIST;
        return T0.N0(null, null, list, list, list, t40.e(rn1Var).h(rn1Var.J()), pn1.i, v40.e);
    }

    public static WritableMap t(vt0 vt0Var, int i2, int i3) {
        vt0Var.getClass();
        WritableMap createMap = Arguments.createMap();
        vt0Var.a(createMap);
        createMap.putInt("handlerTag", vt0Var.a);
        createMap.putInt("state", i2);
        createMap.putInt("oldState", i3);
        return createMap;
    }

    public static pd1 u(mm mmVar, ed1 ed1Var, w6 w6Var) {
        if (ed1Var == null) {
            return null;
        }
        return new pd1(mmVar, new ng0(mmVar, ed1Var), w6Var);
    }

    public static u02 w(r02 r02Var, w6 w6Var, boolean z, xt2 xt2Var) {
        if (w6Var == null) {
            c(18);
            throw null;
        }
        if (xt2Var != null) {
            return new u02(r02Var, w6Var, r02Var.t(), r02Var.getVisibility(), z, false, false, 1, null, xt2Var);
        }
        c(19);
        throw null;
    }

    public static x02 x(r02 r02Var, w6 w6Var, w6 w6Var2, boolean z, u40 u40Var, xt2 xt2Var) {
        if (w6Var == null) {
            c(8);
            throw null;
        }
        if (w6Var2 == null) {
            c(9);
            throw null;
        }
        if (u40Var == null) {
            c(10);
            throw null;
        }
        if (xt2Var == null) {
            c(11);
            throw null;
        }
        x02 x02Var = new x02(r02Var, w6Var, r02Var.t(), u40Var, z, false, false, 1, null, xt2Var);
        x02Var.t = x02.K0(x02Var, r02Var.getType(), w6Var2);
        return x02Var;
    }

    public static final boolean y(o0 o0Var) {
        if (o0Var.z0()) {
            o0[] E0 = o0Var.E0();
            E0.getClass();
            for (o0 o0Var2 : E0) {
                o0Var2.getClass();
                y(o0Var2);
            }
        }
        return o0Var.s0();
    }

    public static final long z(long j2) {
        long j3 = (j2 << 1) + 1;
        int i2 = ab0.k;
        int i3 = bb0.a;
        return j3;
    }

    public abstract void C(ph0 ph0Var, jp0 jp0Var);

    public abstract Map F(ph0 ph0Var, int i2);

    public int I(View view) {
        return 0;
    }

    public int J() {
        return 0;
    }

    public void S(int i2, int i3) {
    }

    public void T() {
    }

    public abstract void U(ph0 ph0Var);

    public abstract Rect V();

    public void W(View view, int i2) {
    }

    public abstract void X(int i2);

    public abstract void Y(View view, int i2, int i3);

    public abstract void Z(View view, float f2, float f3);

    @Override // defpackage.vs2
    public float b(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }

    public abstract String e();

    public abstract int h(View view, int i2);

    public abstract int i(View view, int i2);

    public abstract boolean m0(View view, int i2);

    public abstract ph0 v(lf lfVar, tf tfVar);
}
