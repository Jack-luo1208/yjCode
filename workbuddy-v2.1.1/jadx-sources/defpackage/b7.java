package defpackage;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.InvalidArgsNumberException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class b7 {
    public final String a;
    public final d7[] b;
    public boolean c;
    public r63 d;
    public boolean e;
    public final int f;

    public b7(String str, d7[] d7VarArr) {
        List D0;
        str.getClass();
        this.a = str;
        this.b = d7VarArr;
        this.e = true;
        if (d7VarArr.length == 0) {
            D0 = zc0.h;
        } else {
            D0 = mc.D0(d7VarArr);
            Collections.reverse(D0);
        }
        Iterator it = D0.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (!((d7) it.next()).a.a.isNullable()) {
                break;
            } else {
                i++;
            }
        }
        this.f = i >= 0 ? this.b.length - i : 0;
    }

    public static Object[] b(b7 b7Var, Object[] objArr, xa xaVar) {
        d7[] d7VarArr = b7Var.b;
        int i = b7Var.f;
        if (i > objArr.length || objArr.length > d7VarArr.length) {
            int length = objArr.length;
            int length2 = d7VarArr.length;
            throw new InvalidArgsNumberException(i < length2 ? st2.m(st2.p("Received ", length, " arguments, but ", length2, " was expected and at least "), i, " is required") : "Received " + length + " arguments, but " + length2 + " was expected", null);
        }
        Object[] objArr2 = d7VarArr.length == objArr.length ? objArr : new Object[d7VarArr.length];
        int length3 = objArr.length;
        for (int i2 = 0; i2 < length3; i2++) {
            Object obj = objArr[i2];
            d7 d7Var = d7VarArr[i2];
            try {
                qz2 qz2Var = d7Var.c;
                objArr2[i2] = (!((n63) qz2Var.getValue()).c() || (obj instanceof Dynamic)) ? ((n63) qz2Var.getValue()).a(obj, xaVar, false) : obj;
            } catch (Throwable th) {
                CodedException unexpectedException = th instanceof CodedException ? th : new UnexpectedException(th);
                r63 r63Var = d7Var.a;
                String valueOf = String.valueOf(obj != null ? obj.getClass() : null);
                r63Var.getClass();
                int i3 = i2 + 1;
                int i4 = i3 % 100;
                String str = "th";
                if (11 > i4 || i4 >= 14) {
                    int i5 = i3 % 10;
                    if (i5 == 1) {
                        str = "st";
                    } else if (i5 == 2) {
                        str = "nd";
                    } else if (i5 == 3) {
                        str = "rd";
                    }
                }
                StringBuilder sb = new StringBuilder("The ");
                sb.append(i3 + str);
                sb.append(" argument cannot be cast to type ");
                sb.append(r63Var);
                sb.append(" (received ");
                throw new tb(st2.o(sb, valueOf, ")"), unexpectedException);
            }
        }
        return objArr2;
    }

    public abstract void a(xa xaVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str);

    public final ArrayList c() {
        d7[] d7VarArr = this.b;
        ArrayList arrayList = new ArrayList(d7VarArr.length);
        for (d7 d7Var : d7VarArr) {
            arrayList.add(((n63) d7Var.c.getValue()).b());
        }
        return arrayList;
    }

    public final boolean d() {
        d7 d7Var;
        r63 r63Var;
        Class a;
        t52 t52Var;
        Class a2;
        if (!this.c || (d7Var = (d7) mc.p0(this.b)) == null || (r63Var = d7Var.a) == null || (a = r63Var.a.a()) == null) {
            return false;
        }
        if (a.equals(JavaScriptObject.class)) {
            return true;
        }
        r63 r63Var2 = this.d;
        if (r63Var2 == null || (t52Var = r63Var2.a) == null || (a2 = t52Var.a()) == null) {
            return false;
        }
        return a.equals(a2);
    }

    public final void e() {
        this.c = true;
    }

    public final void f(r63 r63Var) {
        this.d = r63Var;
    }
}
