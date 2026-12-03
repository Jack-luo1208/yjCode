package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tn1 extends nt1 {
    public final qn1 k;
    public String l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public mj0 o;
    public final ArrayList p;

    public tn1(qn1 qn1Var) {
        this(qn1Var, false);
    }

    public tn1(qn1 qn1Var, boolean z) {
        super(null);
        this.k = qn1Var;
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.p = new ArrayList();
    }

    public final void i(mj0 mj0Var) {
        this.o = mj0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.un1 j() {
        /*
            r9 = this;
            java.lang.String r0 = r9.l
            r1 = 0
            if (r0 != 0) goto L11
            qn1 r0 = r9.k
            if (r0 == 0) goto L13
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L11:
            r3 = r0
            goto L14
        L13:
            r3 = r1
        L14:
            un1 r2 = new un1
            if (r3 == 0) goto L28
            ot1 r4 = r9.c()
            mj0 r7 = r9.o
            java.util.ArrayList r8 = r9.p
            java.util.LinkedHashMap r5 = r9.m
            java.util.LinkedHashMap r6 = r9.n
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
        L28:
            java.lang.String r9 = "Required value was null."
            defpackage.ya.i(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn1.j():un1");
    }

    public final ArrayList k() {
        return this.p;
    }

    public final LinkedHashMap l() {
        return this.n;
    }

    public final qn1 m() {
        return this.k;
    }

    public final void n(ed3 ed3Var) {
        String str = ed3Var.d;
        LinkedHashMap linkedHashMap = this.m;
        if (linkedHashMap.containsKey(str)) {
            ya.f(jv1.g("The module definition defines more than one view with name ", str, "."));
            return;
        }
        linkedHashMap.put(str, ed3Var);
        if (linkedHashMap.containsKey("DEFAULT_MODULE_VIEW")) {
            return;
        }
        linkedHashMap.put("DEFAULT_MODULE_VIEW", ed3Var);
    }
}
