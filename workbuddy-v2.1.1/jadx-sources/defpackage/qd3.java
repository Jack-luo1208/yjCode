package defpackage;

import android.view.View;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qd3 {
    public xn1 a;
    public final ed3 b;
    public final String c;

    public qd3(xn1 xn1Var, ed3 ed3Var, String str) {
        ed3Var.getClass();
        this.a = xn1Var;
        this.b = ed3Var;
        this.c = str;
        Collection values = ed3Var.c.values();
        if (values == null || !values.isEmpty()) {
            Iterator it = values.iterator();
            while (it.hasNext()) {
                ((ju) it.next()).getClass();
            }
        }
    }

    public final qj1 a() {
        qj1 qj1Var = new qj1();
        tm tmVar = this.b.f;
        if (tmVar != null) {
            for (String str : tmVar.a) {
                qj1Var.put(a21.R(str), uj1.k0(new Pair("registrationName", str)));
            }
        }
        return qj1Var.d();
    }

    public final String b() {
        String str = this.c;
        return str == null ? st2.k(this.a.c(), "_", this.b.d) : str;
    }

    public final void c(View view) {
        ed3 ed3Var = this.b;
        view.getClass();
        try {
            Function1 function1 = ed3Var.e;
            if (function1 != null) {
                function1.invoke(view);
            }
        } catch (Throwable th) {
            if ((view instanceof je0) || (view instanceof yd0)) {
                return;
            }
            CodedException unexpectedException = th instanceof CodedException ? th : new UnexpectedException(th);
            di1 di1Var = ix.a;
            di1Var.getClass();
            di1Var.a(bi1.Error, "❌ '" + view + "' wasn't able to destroy itself", unexpectedException);
            ed3Var.getClass();
            ed3.a(view, unexpectedException);
        }
    }

    public final void d(View view) {
        view.getClass();
        Function1 function1 = this.b.g;
        if (function1 != null) {
            try {
                function1.invoke(view);
            } catch (Throwable th) {
                try {
                    throw new tb("Error occurred when invoking 'onViewDidUpdateProps' on '" + ah2.a.b(view.getClass()).l() + "'", !(th instanceof CodedException) ? new UnexpectedException(th) : th);
                } catch (Throwable th2) {
                    if ((view instanceof je0) || (view instanceof yd0)) {
                        return;
                    }
                    CodedException unexpectedException = th2 instanceof CodedException ? th2 : new UnexpectedException(th2);
                    di1 di1Var = ix.a;
                    String str = "❌ Error occurred when invoking 'onViewDidUpdateProps' on '" + view.getClass().getSimpleName() + "'";
                    di1Var.getClass();
                    di1Var.a(bi1.Error, str, unexpectedException);
                    ed3.a(view, unexpectedException);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[Catch: all -> 0x0052, DONT_GENERATE, FINALLY_INSNS, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x003c, B:16:0x0040, B:22:0x004b, B:24:0x004f, B:25:0x005a, B:26:0x0054), top: B:13:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList e(android.view.View r10, com.facebook.react.bridge.ReadableMap r11) {
        /*
            r9 = this;
            r10.getClass()
            r11.getClass()
            ed3 r0 = r9.b
            java.util.Map r0 = r0.c
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.facebook.react.bridge.ReadableMapKeySetIterator r2 = r11.keySetIterator()
        L13:
            boolean r3 = r2.hasNextKey()
            if (r3 == 0) goto L8e
            java.lang.String r3 = r2.nextKey()
            java.lang.Object r4 = r0.get(r3)
            ju r4 = (defpackage.ju) r4
            if (r4 == 0) goto L13
            com.facebook.react.bridge.Dynamic r5 = r11.getDynamic(r3)     // Catch: java.lang.Throwable -> L3b
            xn1 r6 = r9.a     // Catch: java.lang.Throwable -> L3b
            qn1 r6 = r6.a     // Catch: java.lang.Throwable -> L3b
            xa r6 = r6.b()     // Catch: java.lang.Throwable -> L3b
            r5.getClass()     // Catch: java.lang.Throwable -> L3b
            r4.a(r5, r10, r6)     // Catch: java.lang.Throwable -> L3b
        L37:
            r1.add(r3)
            goto L13
        L3b:
            r4 = move-exception
            boolean r5 = r10 instanceof defpackage.je0     // Catch: java.lang.Throwable -> L52
            if (r5 != 0) goto L47
            boolean r5 = r10 instanceof defpackage.yd0     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L45
            goto L47
        L45:
            r5 = 0
            goto L48
        L47:
            r5 = 1
        L48:
            if (r5 == 0) goto L4b
            goto L37
        L4b:
            boolean r5 = r4 instanceof expo.modules.kotlin.exception.CodedException     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L54
            expo.modules.kotlin.exception.CodedException r4 = (expo.modules.kotlin.exception.CodedException) r4     // Catch: java.lang.Throwable -> L52
            goto L5a
        L52:
            r9 = move-exception
            goto L8a
        L54:
            expo.modules.kotlin.exception.UnexpectedException r5 = new expo.modules.kotlin.exception.UnexpectedException     // Catch: java.lang.Throwable -> L52
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L52
            r4 = r5
        L5a:
            di1 r5 = defpackage.ix.a     // Catch: java.lang.Throwable -> L52
            java.lang.String r6 = r9.b()     // Catch: java.lang.Throwable -> L52
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
            r7.<init>()     // Catch: java.lang.Throwable -> L52
            java.lang.String r8 = "❌ Cannot set the '"
            r7.append(r8)     // Catch: java.lang.Throwable -> L52
            r7.append(r6)     // Catch: java.lang.Throwable -> L52
            java.lang.String r6 = "' prop on the '"
            r7.append(r6)     // Catch: java.lang.Throwable -> L52
            r7.append(r10)     // Catch: java.lang.Throwable -> L52
            java.lang.String r6 = "'"
            r7.append(r6)     // Catch: java.lang.Throwable -> L52
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L52
            r5.getClass()     // Catch: java.lang.Throwable -> L52
            bi1 r7 = defpackage.bi1.Error     // Catch: java.lang.Throwable -> L52
            r5.a(r7, r6, r4)     // Catch: java.lang.Throwable -> L52
            defpackage.ed3.a(r10, r4)     // Catch: java.lang.Throwable -> L52
            goto L37
        L8a:
            r1.add(r3)
            throw r9
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd3.e(android.view.View, com.facebook.react.bridge.ReadableMap):java.util.ArrayList");
    }
}
