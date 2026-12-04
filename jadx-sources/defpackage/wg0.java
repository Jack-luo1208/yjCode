package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wg0 {
    public static final js1 a = js1.l;

    public static final void a(String str, String str2) {
        a.getClass();
        if (js1.k(3)) {
            str.getClass();
            js1.n(str, 3, str2);
        }
    }

    public static final void b(String str, String str2, Object obj) {
        a.getClass();
        if (js1.k(3)) {
            str.getClass();
            js1.n(str, 3, k(str2, obj));
        }
    }

    public static final void c(String str, String str2, Object obj, Object obj2) {
        a.getClass();
        if (js1.k(3)) {
            str.getClass();
            js1.n(str, 3, k(str2, obj, obj2));
        }
    }

    public static final void d(Class cls, Exception exc, String str, Object... objArr) {
        a.getClass();
        if (js1.k(6)) {
            js1.m(6, cls.getSimpleName(), k(str, Arrays.copyOf(objArr, objArr.length)), exc);
        }
    }

    public static final void e(Class cls, String str, Throwable th) {
        a.getClass();
        if (js1.k(6)) {
            js1.m(6, cls.getSimpleName(), str, th);
        }
    }

    public static final void f(String str, Class cls) {
        a.getClass();
        if (js1.k(6)) {
            js1.n(cls.getSimpleName(), 6, str);
        }
    }

    public static final void g(String str, String str2) {
        a.getClass();
        if (js1.k(6)) {
            str.getClass();
            str2.getClass();
            js1.n(str, 6, str2);
        }
    }

    public static final void h(String str, String str2, Throwable th) {
        a.getClass();
        if (js1.k(6)) {
            str.getClass();
            th.getClass();
            js1.m(6, str, str2, th);
        }
    }

    public static final void i(String str, String str2, Object... objArr) {
        a.getClass();
        if (js1.k(6)) {
            str.getClass();
            js1.n(str, 6, k(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void j(String str, Throwable th, String str2, Object... objArr) {
        a.getClass();
        if (js1.k(6)) {
            js1.m(6, str, k(str2, Arrays.copyOf(objArr, objArr.length)), th);
        }
    }

    public static String k(String str, Object... objArr) {
        str.getClass();
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(null, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final void l(Class cls, String str, Object obj, Object obj2) {
        a.getClass();
        if (js1.k(2)) {
            cls.getClass();
            js1.n(cls.getSimpleName(), 2, k(str, obj, obj2));
        }
    }

    public static final void m(Class cls, String str, Object obj, Object obj2, Object obj3) {
        boolean k = js1.k(2);
        js1 js1Var = a;
        js1Var.getClass();
        if (k) {
            String k2 = k(str, obj, obj2, obj3);
            js1Var.getClass();
            if (k) {
                cls.getClass();
                js1.n(cls.getSimpleName(), 2, k2);
            }
        }
    }

    public static final void n(String str, Object obj, Class cls) {
        a.getClass();
        if (js1.k(2)) {
            js1.n(cls.getSimpleName(), 2, k(str, obj));
        }
    }

    public static final void o(String str, String str2, Integer num, Integer num2) {
        a.getClass();
        if (js1.k(2)) {
            str.getClass();
            js1.n(str, 2, k(str2, num, num2));
        }
    }

    public static final void p(JSApplicationCausedNativeException jSApplicationCausedNativeException, String str, Object... objArr) {
        a.getClass();
        if (js1.k(5)) {
            js1.m(5, "ReactNative", k(str, Arrays.copyOf(objArr, objArr.length)), jSApplicationCausedNativeException);
        }
    }

    public static final void q(Class cls, String str, Exception exc) {
        a.getClass();
        if (js1.k(5)) {
            js1.m(5, cls.getSimpleName(), str, exc);
        }
    }

    public static final void r(Class cls, String str, Object... objArr) {
        a.getClass();
        if (js1.k(5)) {
            js1.n(cls.getSimpleName(), 5, k(str, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void s(Exception exc, String str, Object... objArr) {
        a.getClass();
        if (js1.k(5)) {
            q(sk.class, k(str, Arrays.copyOf(objArr, objArr.length)), exc);
        }
    }

    public static final void t(String str, String str2) {
        a.getClass();
        if (js1.k(5)) {
            str.getClass();
            js1.n(str, 5, str2);
        }
    }

    public static final void u(String str, String str2, Exception exc) {
        a.getClass();
        if (js1.k(5)) {
            js1.m(5, str, str2, exc);
        }
    }

    public static final void v(String str, String str2, Object... objArr) {
        a.getClass();
        if (js1.k(5)) {
            str.getClass();
            js1.n(str, 5, k(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void w(String str, String str2, Object... objArr) {
        a.getClass();
        if (js1.k(6)) {
            js1.n(str, 6, k(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }
}
