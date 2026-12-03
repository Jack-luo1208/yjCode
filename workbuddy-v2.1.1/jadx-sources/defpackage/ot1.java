package defpackage;

import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ot1 {
    public final jr0 a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final tm d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public ot1(jr0 jr0Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, tm tmVar, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4) {
        this.a = jr0Var;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = tmVar;
        this.e = linkedHashMap3;
        this.f = linkedHashMap4;
    }

    public final iu a() {
        return new iu(this.b.values().iterator(), this.c.values().iterator());
    }

    public final ot1 b(ot1 ot1Var) {
        if (ot1Var == null) {
            return this;
        }
        wa waVar = new wa(this, 4, ot1Var);
        LinkedHashMap p0 = tj1.p0(this.b, ot1Var.b);
        LinkedHashMap p02 = tj1.p0(this.c, ot1Var.c);
        tm tmVar = this.d;
        if (tmVar != null) {
            tm tmVar2 = ot1Var.d;
            if (tmVar2 != null) {
                String[] strArr = tmVar.a;
                String[] strArr2 = tmVar2.a;
                strArr.getClass();
                strArr2.getClass();
                int length = strArr.length;
                int length2 = strArr2.length;
                Object[] copyOf = Arrays.copyOf(strArr, length + length2);
                System.arraycopy(strArr2, 0, copyOf, length, length2);
                tmVar = new tm(1, (String[]) copyOf);
            }
        } else {
            tmVar = null;
        }
        return new ot1(waVar, p0, p02, tmVar, tj1.p0(this.e, ot1Var.e), tj1.p0(this.f, ot1Var.f));
    }
}
