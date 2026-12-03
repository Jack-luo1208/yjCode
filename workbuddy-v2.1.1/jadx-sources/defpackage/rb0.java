package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Either;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rb0 extends ss1 {
    public final r63 a;
    public final r63 b;
    public final n63 c;
    public final n63 d;
    public final ExpectedType e;
    public final ExpectedType f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006b  */
    /* JADX WARN: Type inference failed for: r9v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public rb0(defpackage.p63 r18, defpackage.r63 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r2.getClass()
            r0.<init>()
            t52 r3 = r2.a
            boolean r4 = r3 instanceof defpackage.r52
            s52 r6 = defpackage.s52.a
            r7 = 1
            r8 = 0
            zc0 r9 = defpackage.zc0.h
            if (r4 == 0) goto L1c
            r11 = r9
        L19:
            r16 = 0
            goto L63
        L1c:
            boolean r10 = r3 instanceof defpackage.q52
            if (r10 == 0) goto L5a
            r10 = r3
            q52 r10 = (defpackage.q52) r10
            java.util.ArrayList r10 = r10.d
            java.util.ArrayList r11 = new java.util.ArrayList
            int r12 = defpackage.ws.T(r10)
            r11.<init>(r12)
            java.util.Iterator r10 = r10.iterator()
            r12 = r8
        L33:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L19
            java.lang.Object r13 = r10.next()
            int r14 = r12 + 1
            if (r12 < 0) goto L54
            t52 r13 = (defpackage.t52) r13
            r63 r15 = new r63
            r16 = 0
            n71 r5 = new n71
            r5.<init>(r12, r7, r2)
            r15.<init>(r13, r5)
            r11.add(r15)
            r12 = r14
            goto L33
        L54:
            r16 = 0
            defpackage.vs.S()
            throw r16
        L5a:
            r16 = 0
            boolean r5 = defpackage.a21.h(r3, r6)
            if (r5 == 0) goto Le1
            r11 = r9
        L63:
            java.lang.Object r5 = defpackage.us.l0(r8, r11)
            java.lang.String r10 = "Required value was null."
            if (r5 == 0) goto Ldd
            r63 r5 = (defpackage.r63) r5
            r0.a = r5
            if (r4 == 0) goto L72
            goto Lb0
        L72:
            boolean r4 = r3 instanceof defpackage.q52
            if (r4 == 0) goto Laa
            q52 r3 = (defpackage.q52) r3
            java.util.ArrayList r3 = r3.d
            java.util.ArrayList r9 = new java.util.ArrayList
            int r4 = defpackage.ws.T(r3)
            r9.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L87:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lb0
            java.lang.Object r4 = r3.next()
            int r5 = r8 + 1
            if (r8 < 0) goto La6
            t52 r4 = (defpackage.t52) r4
            r63 r6 = new r63
            n71 r11 = new n71
            r11.<init>(r8, r7, r2)
            r6.<init>(r4, r11)
            r9.add(r6)
            r8 = r5
            goto L87
        La6:
            defpackage.vs.S()
            throw r16
        Laa:
            boolean r2 = defpackage.a21.h(r3, r6)
            if (r2 == 0) goto Ld9
        Lb0:
            java.lang.Object r2 = defpackage.us.l0(r7, r9)
            if (r2 == 0) goto Ld5
            r63 r2 = (defpackage.r63) r2
            r0.b = r2
            r63 r3 = r0.a
            n63 r3 = r1.a(r3)
            r0.c = r3
            n63 r1 = r1.a(r2)
            r0.d = r1
            expo.modules.kotlin.jni.ExpectedType r2 = r3.b()
            r0.e = r2
            expo.modules.kotlin.jni.ExpectedType r1 = r1.b()
            r0.f = r1
            return
        Ld5:
            defpackage.ya.i(r10)
            throw r16
        Ld9:
            defpackage.ka1.a()
            throw r16
        Ldd:
            defpackage.ya.i(r10)
            throw r16
        Le1:
            defpackage.ka1.a()
            throw r16
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb0.<init>(p63, r63):void");
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        return pa3.V(this.e, this.f);
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ss1
    public final Object d(Object obj, xa xaVar, boolean z) {
        List P = vs.P(this.a, this.b);
        return new Either(obj, new ArrayList(ir0.e(obj, xaVar, vs.P(new Pair(this.e, this.c), new Pair(this.f, this.d)), P)), P);
    }
}
