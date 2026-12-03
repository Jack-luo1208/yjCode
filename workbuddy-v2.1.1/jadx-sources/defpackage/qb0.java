package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfThree;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qb0 extends ss1 {
    public final r63 a;
    public final r63 b;
    public final r63 c;
    public final n63 d;
    public final n63 e;
    public final n63 f;
    public final ExpectedType g;
    public final ExpectedType h;
    public final ExpectedType i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006b  */
    /* JADX WARN: Type inference failed for: r9v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public qb0(defpackage.p63 r18, defpackage.r63 r19) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb0.<init>(p63, r63):void");
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        return pa3.V(this.g, this.h, this.i);
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ss1
    public final Object d(Object obj, xa xaVar, boolean z) {
        List P = vs.P(this.a, this.b, this.c);
        return new EitherOfThree(obj, new ArrayList(ir0.e(obj, xaVar, vs.P(new Pair(this.g, this.d), new Pair(this.h, this.e), new Pair(this.i, this.f)), P)), P);
    }
}
