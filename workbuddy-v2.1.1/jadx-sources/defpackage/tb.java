package defpackage;

import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tb extends CodedException {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tb(String str, da1 da1Var, r63 r63Var, CodedException codedException) {
        this("Cannot cast value for field '" + str + "' ('" + da1Var + "') in record '" + r63Var + "'.", codedException);
        str.getClass();
        da1Var.getClass();
        r63Var.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tb(java.lang.String r5, expo.modules.kotlin.exception.CodedException r6) {
        /*
            r4 = this;
            java.lang.String r0 = r6.getCode()
            java.lang.String r1 = java.lang.System.lineSeparator()
            java.lang.String r2 = r6.getLocalizedMessage()
            if (r2 == 0) goto Lf
            goto L10
        Lf:
            r2 = r6
        L10:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r1)
            java.lang.String r5 = "→ Caused by: "
            r3.append(r5)
            r3.append(r2)
            java.lang.String r5 = r3.toString()
            r4.<init>(r5, r6)
            r4.h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb.<init>(java.lang.String, expo.modules.kotlin.exception.CodedException):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tb(java.lang.String r3, java.lang.String r4, expo.modules.kotlin.exception.CodedException r5) {
        /*
            r2 = this;
            r3.getClass()
            r4.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Call to function '"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "."
            r0.append(r4)
            java.lang.String r4 = "' has been rejected."
            java.lang.String r3 = defpackage.st2.o(r0, r3, r4)
            r2.<init>(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb.<init>(java.lang.String, java.lang.String, expo.modules.kotlin.exception.CodedException):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tb(String str, r63 r63Var, Object obj, CodedException codedException) {
        this("Cannot cast value for field '" + str + "' ('" + r63Var + "') in record '" + obj + "'.", codedException);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tb(r63 r63Var, r63 r63Var2, ReadableType readableType, CodedException codedException) {
        this(r63Var, r63Var2, readableType.name(), codedException);
        r63Var.getClass();
        r63Var2.getClass();
        readableType.getClass();
    }

    public tb(r63 r63Var, r63 r63Var2, String str, CodedException codedException) {
        this("Cannot cast '" + str + "' to '" + r63Var2 + "' required by the collection of type: '" + r63Var + "'.", codedException);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tb(r63 r63Var, r63 r63Var2, p71 p71Var, CodedException codedException) {
        this(r63Var, r63Var2, p71Var.toString(), codedException);
        r63Var.getClass();
        r63Var2.getClass();
        p71Var.getClass();
    }
}
