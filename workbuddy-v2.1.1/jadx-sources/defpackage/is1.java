package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class is1 implements ux, md0, a31, fi3, he2, xa3, ce3, vz1, xt2 {
    public static is1 i;
    public static String k;
    public final /* synthetic */ int h;
    public static final is1 j = new is1(1);
    public static final /* synthetic */ is1 l = new is1(2);
    public static final is1 m = new is1(3);
    public static final is1 n = new is1(4);
    public static final is1 o = new is1(5);
    public static final is1 p = new is1(6);
    public static final /* synthetic */ is1 q = new is1(8);
    public static final /* synthetic */ is1 r = new is1(9);
    public static final is1 s = new is1(10);
    public static final is1 t = new is1(11);
    public static final is1 u = new is1(12);

    public /* synthetic */ is1(int i2) {
        this.h = i2;
    }

    public static final void a(double[] dArr) {
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    public static final xi2 e(xi2 xi2Var) {
        if ((xi2Var != null ? xi2Var.o : null) == null) {
            return xi2Var;
        }
        wi2 m2 = xi2Var.m();
        m2.g = null;
        return m2.a();
    }

    public static Object f(int i2, Object obj) {
        jj1 jj1Var = jj1.n;
        boolean z = (i2 & 4) == 0;
        if (obj == null || (obj instanceof Unit)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return aq1.s0((Bundle) obj, jj1Var);
        }
        if (obj instanceof Object[]) {
            return aq1.r0((Object[]) obj, jj1Var);
        }
        if ((obj instanceof int[]) || (obj instanceof float[]) || (obj instanceof double[]) || (obj instanceof boolean[]) || (obj instanceof long[])) {
            return obj;
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.a.put(obj);
        }
        if (obj instanceof Map) {
            return z ? aq1.y0((Map) obj) : aq1.t0((Map) obj, jj1Var);
        }
        if (obj instanceof Enum) {
            return aq1.u0((Enum) obj);
        }
        if (obj instanceof Record) {
            return aq1.v0((Record) obj, jj1Var);
        }
        if (obj instanceof URI) {
            String uri = ((URI) obj).toString();
            uri.getClass();
            return uri;
        }
        if (obj instanceof URL) {
            String url = ((URL) obj).toString();
            url.getClass();
            return url;
        }
        if (obj instanceof Uri) {
            String uri2 = ((Uri) obj).toString();
            uri2.getClass();
            return uri2;
        }
        if (obj instanceof File) {
            String absolutePath = ((File) obj).getAbsolutePath();
            absolutePath.getClass();
            return absolutePath;
        }
        if (obj instanceof Pair) {
            return aq1.q0((Pair) obj, jj1Var);
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof ab0) {
            return Double.valueOf(ab0.g(((ab0) obj).h));
        }
        if (obj instanceof v52) {
            return ((v52) obj).h();
        }
        if (obj instanceof Collection) {
            return z ? aq1.w0((Collection) obj) : aq1.p0((Collection) obj, jj1Var);
        }
        return obj;
    }

    public static TextView g(Toolbar toolbar) {
        toolbar.getClass();
        int childCount = toolbar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = toolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), toolbar.getTitle())) {
                    return textView;
                }
            }
        }
        return null;
    }

    public static x52 k(String str) {
        nd0 nd0Var = x52.J;
        nd0Var.getClass();
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            x52 x52Var = (x52) e0Var.next();
            if (gy2.x0(x52Var.name(), str)) {
                return x52Var;
            }
        }
        ya.i("Invalid accessibility role value: ".concat(str));
        return null;
    }

    public static x52 m(View view) {
        view.getClass();
        y52 y52Var = (y52) view.getTag(R.id.role);
        if (y52Var == null) {
            return (x52) view.getTag(R.id.accessibility_role);
        }
        int ordinal = y52Var.ordinal();
        if (ordinal == 0) {
            return x52.q;
        }
        if (ordinal == 5) {
            return x52.j;
        }
        if (ordinal == 7) {
            return x52.r;
        }
        if (ordinal == 9) {
            return x52.s;
        }
        if (ordinal == 19) {
            return x52.G;
        }
        if (ordinal == 35) {
            return x52.i;
        }
        if (ordinal == 56) {
            return x52.D;
        }
        if (ordinal == 46) {
            return x52.z;
        }
        if (ordinal == 47) {
            return x52.l;
        }
        if (ordinal == 49) {
            return x52.n;
        }
        if (ordinal == 50) {
            return x52.A;
        }
        if (ordinal == 59) {
            return x52.E;
        }
        if (ordinal == 60) {
            return x52.H;
        }
        switch (ordinal) {
            case 21:
                return x52.p;
            case 22:
                return x52.m;
            case 23:
                return x52.k;
            case 24:
                return x52.F;
            default:
                switch (ordinal) {
                    case 30:
                        return x52.t;
                    case 31:
                        return x52.u;
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        return x52.v;
                    default:
                        switch (ordinal) {
                            case 39:
                                return x52.w;
                            case 40:
                                return x52.x;
                            case 41:
                                return x52.y;
                            default:
                                switch (ordinal) {
                                    case 52:
                                        return x52.o;
                                    case 53:
                                        return x52.B;
                                    case 54:
                                        return x52.C;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final String n() {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (yx2.F0(str, "vbox")) {
            String str2 = Build.MODEL;
            str2.getClass();
            return str2;
        }
        return Build.MODEL + " - " + Build.VERSION.RELEASE + " - API " + Build.VERSION.SDK_INT;
    }

    public static final Map p(Context context) {
        String str;
        String str2;
        String str3 = null;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i2 = applicationInfo.labelRes;
            str2 = context.getPackageName();
            if (i2 == 0) {
                str = applicationInfo.nonLocalizedLabel.toString();
            } else {
                str = context.getString(i2);
                str.getClass();
            }
        } else {
            str = null;
            str2 = null;
        }
        Pair pair = new Pair("appDisplayName", str);
        Pair pair2 = new Pair("appIdentifier", str2);
        Pair pair3 = new Pair("platform", "android");
        Pair pair4 = new Pair("deviceName", st2.k(Build.MANUFACTURER, " ", Build.MODEL));
        Map map = z92.a;
        Object obj = map.get("major");
        Object obj2 = map.get("minor");
        Object obj3 = map.get("patch");
        Object obj4 = map.get("prerelease");
        if (obj4 != null) {
            str3 = "-" + obj4;
        }
        if (str3 == null) {
            str3 = "";
        }
        return tj1.n0(pair, pair2, pair3, pair4, new Pair("reactNativeVersion", obj + "." + obj2 + "." + obj3 + str3));
    }

    public static String t(x52 x52Var) {
        switch (x52Var.ordinal()) {
            case 0:
            case 4:
            case 11:
            case 12:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 22:
            case 25:
            case 26:
            case 27:
            case 28:
            case 39:
                return "android.view.View";
            case 1:
                return "android.widget.Button";
            case 2:
                return "android.widget.Spinner";
            case 3:
                return "android.widget.ToggleButton";
            case BinaryTag.DOUBLE /* 5 */:
                return "android.widget.EditText";
            case BinaryTag.LIST /* 6 */:
                return "android.widget.ImageView";
            case BinaryTag.MAP /* 7 */:
                return "android.widget.ImageButton";
            case 8:
                return "android.inputmethodservice.Keyboard$Key";
            case 9:
                return "android.widget.TextView";
            case 10:
                return "android.widget.SeekBar";
            case 14:
                return "android.widget.CheckBox";
            case 20:
                return "android.widget.RadioButton";
            case 23:
                return "android.widget.SpinButton";
            case 24:
                return "android.widget.Switch";
            case 29:
                return "android.widget.AbsListView";
            case 30:
                return "android.widget.GridView";
            case 31:
                return "androidx.viewpager.widget.ViewPager";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                return "android.widget.ScrollView";
            case 33:
                return "android.widget.HorizontalScrollView";
            case 34:
                return "android.view.ViewGroup";
            case 35:
                return "android.webkit.WebView";
            case 36:
                return "androidx.drawerlayout.widget.DrawerLayout";
            case 37:
                return "android.widget.SlidingDrawer";
            case 38:
                return "com.android.internal.view.menu.IconMenuView";
            default:
                ka1.a();
                return null;
        }
    }

    public static boolean u(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static Object v(Object obj, jj1 jj1Var) {
        jj1Var.getClass();
        if (obj == null || (obj instanceof Unit)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return aq1.s0((Bundle) obj, jj1Var);
        }
        if (obj instanceof Object[]) {
            return aq1.r0((Object[]) obj, jj1Var);
        }
        int i2 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            WritableArray createArray = Arguments.createArray();
            int length = iArr.length;
            while (i2 < length) {
                createArray.pushInt(iArr[i2]);
                i2++;
            }
            return createArray;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            WritableArray createArray2 = Arguments.createArray();
            int length2 = jArr.length;
            while (i2 < length2) {
                createArray2.pushLong(jArr[i2]);
                i2++;
            }
            return createArray2;
        }
        if (obj instanceof float[]) {
            WritableArray createArray3 = Arguments.createArray();
            int length3 = ((float[]) obj).length;
            while (i2 < length3) {
                createArray3.pushDouble(r4[i2]);
                i2++;
            }
            return createArray3;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            WritableArray createArray4 = Arguments.createArray();
            int length4 = dArr.length;
            while (i2 < length4) {
                createArray4.pushDouble(dArr[i2]);
                i2++;
            }
            return createArray4;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            WritableArray createArray5 = Arguments.createArray();
            int length5 = zArr.length;
            while (i2 < length5) {
                createArray5.pushBoolean(zArr[i2]);
                i2++;
            }
            return createArray5;
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.a.put(obj);
        }
        if (obj instanceof Map) {
            return aq1.t0((Map) obj, jj1Var);
        }
        if (obj instanceof Enum) {
            return aq1.u0((Enum) obj);
        }
        if (obj instanceof Record) {
            return aq1.v0((Record) obj, jj1Var);
        }
        if (obj instanceof URI) {
            String uri = ((URI) obj).toString();
            uri.getClass();
            return uri;
        }
        if (obj instanceof URL) {
            String url = ((URL) obj).toString();
            url.getClass();
            return url;
        }
        if (obj instanceof Uri) {
            String uri2 = ((Uri) obj).toString();
            uri2.getClass();
            return uri2;
        }
        if (!(obj instanceof File)) {
            return obj instanceof Pair ? aq1.q0((Pair) obj, jj1Var) : obj instanceof Long ? Double.valueOf(((Number) obj).longValue()) : obj instanceof ab0 ? Double.valueOf(ab0.g(((ab0) obj).h)) : obj instanceof v52 ? ((v52) obj).h() : obj instanceof Collection ? aq1.p0((Collection) obj, jj1Var) : obj;
        }
        String absolutePath = ((File) obj).getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    @Override // defpackage.ce3
    public zd3 b(Class cls) {
        return new xp0(true);
    }

    @Override // defpackage.fi3
    public bi3 c(Activity activity, v30 v30Var) {
        v30Var.getClass();
        pj.a.getClass();
        return new bi3(new nj(oj.a().z(activity)), v30Var.a(activity));
    }

    @Override // defpackage.md0
    public Boolean d() {
        return null;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.ARRAY_BUFFER;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.UNKNOWN;
            default:
                return gj2.NATIVE_ARRAY_BUFFER;
        }
    }

    @Override // defpackage.he2, defpackage.wa3
    public ed1 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // defpackage.vz1
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.vz1
    public void i(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case BinaryTag.LIST /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case BinaryTag.MAP /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.xa3
    public int j(Object obj) {
        return ((zl1) obj).n();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.String q() {
        /*
            r7 = this;
            monitor-enter(r7)
            java.lang.String r0 = defpackage.is1.k     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L7
            monitor-exit(r7)
            return r0
        L7:
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L54
            java.lang.String r2 = "/system/bin/getprop"
            java.lang.String r3 = "metro.host"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L54
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L54
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.lang.String r5 = "UTF-8"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.lang.String r0 = ""
        L2e:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            if (r3 == 0) goto L36
            r0 = r3
            goto L2e
        L36:
            defpackage.is1.k = r0     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            r2.close()     // Catch: java.lang.Throwable -> L3f
        L3b:
            r1.destroy()     // Catch: java.lang.Throwable -> L3f
            goto L6b
        L3f:
            r0 = move-exception
            goto L7e
        L41:
            r0 = move-exception
            goto L73
        L43:
            r0 = move-exception
            goto L58
        L45:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L73
        L4a:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L58
        L4f:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
            goto L73
        L54:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
        L58:
            java.lang.String r3 = "is1"
            java.lang.String r4 = "Failed to query for metro.host prop:"
            defpackage.wg0.u(r3, r4, r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = ""
            defpackage.is1.k = r0     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.lang.Throwable -> L3f
        L68:
            if (r1 == 0) goto L6b
            goto L3b
        L6b:
            java.lang.String r0 = defpackage.is1.k     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L71
            java.lang.String r0 = ""
        L71:
            monitor-exit(r7)
            return r0
        L73:
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.lang.Throwable -> L3f
        L78:
            if (r1 == 0) goto L7d
            r1.destroy()     // Catch: java.lang.Throwable -> L3f
        L7d:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L7e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is1.q():java.lang.String");
    }

    public Signature[] r(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        switch (this.h) {
            case BinaryTag.DOUBLE /* 5 */:
                Enum r1 = (Enum) obj;
                if (r1 != null) {
                    break;
                }
                break;
        }
        return obj;
    }

    public String toString() {
        switch (this.h) {
            case 29:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }

    public void w() {
    }
}
