package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class sh1 {
    public static final String d;
    public static final kh1 e;
    public final js2 a;
    public final nb0 b;
    public final String c;

    static {
        String canonicalName = sh1.class.getCanonicalName();
        canonicalName.getClass();
        int N0 = yx2.N0(0, 6, canonicalName, ".");
        d = N0 == -1 ? "" : canonicalName.substring(0, N0);
        e = new kh1("NO_LOCKS", jj1.j);
    }

    public sh1(String str) {
        this(str, new tw2(22, new ReentrantLock()));
    }

    public sh1(String str, js2 js2Var) {
        nb0 nb0Var = nb0.q;
        this.a = js2Var;
        this.b = nb0Var;
        this.c = str;
    }

    public static void e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!stackTrace[i].getClassName().startsWith(d)) {
                break;
            } else {
                i++;
            }
        }
        List subList = Arrays.asList(stackTrace).subList(i, length);
        assertionError.setStackTrace((StackTraceElement[]) subList.toArray(new StackTraceElement[subList.size()]));
    }

    public final qh1 a(jr0 jr0Var) {
        return new qh1(this, jr0Var);
    }

    public final nh1 b(Function1 function1) {
        return new nh1(this, new ConcurrentHashMap(3, 1.0f, 2), function1, 1);
    }

    public final ji0 c(Function1 function1) {
        return new ji0(this, new ConcurrentHashMap(3, 1.0f, 2), function1, 1);
    }

    public xi d(String str, Object obj) {
        String str2;
        StringBuilder sb = new StringBuilder("Recursion detected ");
        sb.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb.append(str2);
        sb.append(" under ");
        sb.append(this);
        AssertionError assertionError = new AssertionError(sb.toString());
        e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return st2.o(sb, this.c, ")");
    }
}
