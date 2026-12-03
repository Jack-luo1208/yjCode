package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class h51 {
    public static final xo0 a;
    public static final lq b;

    static {
        xo0 xo0Var = new xo0("kotlin.jvm.JvmField");
        a = xo0Var;
        f00.o0(xo0Var);
        f00.o0(new xo0("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        b = f00.A("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String str) {
        str.getClass();
        return b(str) ? str : "get".concat(wu1.g(str));
    }

    public static final boolean b(String str) {
        str.getClass();
        if (gy2.D0(str, "is", false) && str.length() != 2) {
            char charAt = str.charAt(2);
            if (a21.o(97, charAt) > 0 || a21.o(charAt, 122) > 0) {
                return true;
            }
        }
        return false;
    }
}
