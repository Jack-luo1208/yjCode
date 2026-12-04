package defpackage;

import expo.modules.kotlin.jni.ExpectedType;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x31 extends ss1 {
    public final /* synthetic */ int a;
    public final Object b;

    public x31(ll llVar) {
        this.a = 2;
        this.b = llVar;
    }

    public x31(r63 r63Var, int i) {
        this.a = i;
        r63Var.getClass();
        switch (i) {
            case 1:
                this.b = r63Var;
                break;
            default:
                this.b = r63Var;
                break;
        }
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        switch (this.a) {
            case 0:
                return new ExpectedType(qy.C);
            case 1:
                return new ExpectedType(qy.l, qy.A);
            default:
                return ((ll) this.b).b();
        }
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        switch (this.a) {
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r9 != null) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [zc0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    @Override // defpackage.ss1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.Object r8, defpackage.xa r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x31.d(java.lang.Object, xa, boolean):java.lang.Object");
    }
}
