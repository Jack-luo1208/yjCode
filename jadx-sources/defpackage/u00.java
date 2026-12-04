package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u00 extends x00 {
    public final tf k;
    public final f02 l;
    public final uz1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u00(y00 y00Var, lf lfVar, tf tfVar, f02 f02Var, uz1 uz1Var, int i) {
        super(y00Var, lfVar, tfVar, i);
        lfVar.getClass();
        uz1Var.getClass();
        this.k = tfVar;
        this.l = f02Var;
        this.m = uz1Var;
        this.i = 0;
    }

    @Override // defpackage.x00
    public final int k(ed0 ed0Var) {
        ed0Var.getClass();
        return this.l.f;
    }

    @Override // defpackage.x00
    public final hz0 l() {
        xy0 xy0Var = this.k.a;
        int i = this.l.e;
        Object obj = this.m.i;
        boolean z = i >= 0;
        hz0 hz0Var = new hz0();
        hz0Var.a = i;
        hz0Var.b = z;
        hz0Var.c = false;
        return hz0Var;
    }

    @Override // defpackage.x00
    public final synchronized boolean o(ed0 ed0Var, int i) {
        int i2;
        if (ed0Var == null) {
            return false;
        }
        boolean e = this.h.e(ed0Var, i);
        if (((i & 1) != 1 || (i & 8) == 8) && (i & 4) != 4 && ed0.K(ed0Var)) {
            ed0Var.L();
            if (ed0Var.i == z10.a) {
                if (!this.l.b(ed0Var)) {
                    return false;
                }
                int i3 = this.l.e;
                int i4 = this.i;
                if (i3 <= i4) {
                    return false;
                }
                uz1 uz1Var = this.m;
                xy0 xy0Var = this.k.a;
                Object obj = uz1Var.i;
                List list = Collections.EMPTY_LIST;
                if (list != null && !list.isEmpty()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            i2 = Integer.MAX_VALUE;
                            break;
                        }
                        if (((Integer) list.get(i5)).intValue() > i4) {
                            i2 = ((Integer) list.get(i5)).intValue();
                            break;
                        }
                        i5++;
                    }
                    if (i3 >= i2 && !this.l.g) {
                        return false;
                    }
                    this.i = i3;
                }
                i2 = i4 + 1;
                if (i3 >= i2) {
                }
                this.i = i3;
            }
        }
        return e;
    }
}
