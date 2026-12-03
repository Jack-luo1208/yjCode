package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class bq extends os0 implements wv {
    public final boolean K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(rn1 rn1Var, wv wvVar, w6 w6Var, boolean z, int i, xt2 xt2Var) {
        super(i, w6Var, rn1Var, wvVar, lu2.e, xt2Var);
        if (rn1Var == null) {
            k0(0);
            throw null;
        }
        if (w6Var == null) {
            k0(1);
            throw null;
        }
        if (i == 0) {
            k0(2);
            throw null;
        }
        if (xt2Var == null) {
            k0(3);
            throw null;
        }
        this.K = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void k0(int r8) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq.k0(int):void");
    }

    @Override // defpackage.os0, defpackage.om
    public final om G(rn1 rn1Var, pn1 pn1Var, u40 u40Var) {
        return (bq) I0(rn1Var, pn1Var, u40Var);
    }

    @Override // defpackage.os0
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public bq K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        if (k00Var == null) {
            k0(23);
            throw null;
        }
        if (i == 0) {
            k0(24);
            throw null;
        }
        if (w6Var == null) {
            k0(25);
            throw null;
        }
        if (i == 1 || i == 4) {
            return new bq((rn1) k00Var, this, w6Var, this.K, 1, xt2Var);
        }
        StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
        sb.append(this);
        sb.append("\nnewOwner: ");
        sb.append(k00Var);
        String y = st2.y(i);
        sb.append("\nkind: ");
        sb.append(y);
        throw new IllegalStateException(sb.toString());
    }

    @Override // defpackage.n00, defpackage.k00
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final rn1 i() {
        rn1 rn1Var = (rn1) super.i();
        if (rn1Var != null) {
            return rn1Var;
        }
        k0(17);
        throw null;
    }

    @Override // defpackage.os0, defpackage.om
    public final void V(Collection collection) {
        if (collection != null) {
            return;
        }
        k0(22);
        throw null;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final bq a() {
        bq bqVar = (bq) super.a();
        if (bqVar != null) {
            return bqVar;
        }
        k0(19);
        throw null;
    }

    public final void W0(List list, u40 u40Var) {
        if (list == null) {
            k0(13);
            throw null;
        }
        if (u40Var != null) {
            X0(list, u40Var, i().g0());
        } else {
            k0(14);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(java.util.List r12, defpackage.u40 r13, java.util.List r14) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L61
            if (r13 == 0) goto L5b
            if (r14 == 0) goto L55
            rn1 r1 = r11.i()
            boolean r2 = r1.P()
            if (r2 == 0) goto L21
            k00 r1 = r1.i()
            boolean r2 = r1 instanceof defpackage.rn1
            if (r2 == 0) goto L21
            rn1 r1 = (defpackage.rn1) r1
            pd1 r1 = r1.k0()
            r4 = r1
            goto L22
        L21:
            r4 = r0
        L22:
            rn1 r1 = r11.i()
            java.util.List r2 = r1.k()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L3e
            java.util.List r1 = r1.k()
            if (r1 == 0) goto L38
        L36:
            r5 = r1
            goto L43
        L38:
            r11 = 15
            k0(r11)
            throw r0
        L3e:
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            if (r1 == 0) goto L4f
            goto L36
        L43:
            r8 = 0
            pn1 r9 = defpackage.pn1.i
            r3 = 0
            r2 = r11
            r7 = r12
            r10 = r13
            r6 = r14
            r2.N0(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L4f:
            r11 = 16
            k0(r11)
            throw r0
        L55:
            r11 = 12
            k0(r11)
            throw r0
        L5b:
            r11 = 11
            k0(r11)
            throw r0
        L61:
            r11 = 10
            k0(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq.X0(java.util.List, u40, java.util.List):void");
    }

    @Override // defpackage.os0, defpackage.ms0, defpackage.ly2
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final bq c(r73 r73Var) {
        if (r73Var != null) {
            return (bq) super.c(r73Var);
        }
        k0(20);
        throw null;
    }

    @Override // defpackage.os0, defpackage.om, defpackage.mm
    public final Collection j() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        k0(21);
        throw null;
    }

    @Override // defpackage.os0, defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        return tw2Var.K(this, obj);
    }

    @Override // defpackage.wv
    public final boolean x() {
        return this.K;
    }

    @Override // defpackage.wv
    public final rn1 y() {
        rn1 i = i();
        if (i != null) {
            return i;
        }
        k0(18);
        throw null;
    }
}
