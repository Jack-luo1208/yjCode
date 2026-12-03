package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jc1 {
    public static final /* synthetic */ v91[] l;
    public final int a;
    public final kc1 b;
    public final kc1 c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;

    static {
        cp1 cp1Var = new cp1(jc1.class, "_hasSetter", "get_hasSetter()Z", 0);
        bh2 bh2Var = ah2.a;
        l = new v91[]{bh2Var.d(cp1Var), jv1.c(jc1.class, "_hasGetter", "get_hasGetter()Z", 0, bh2Var)};
    }

    public jc1(int i, int i2, int i3, String str) {
        int i4;
        str.getClass();
        this.a = i;
        rl0 rl0Var = ul0.A;
        rl0Var.getClass();
        ql0 ql0Var = new ql0(rl0Var, 1);
        nl0 nl0Var = nl0.i;
        int i5 = ql0Var.b;
        if (i5 != 1 || (i4 = ql0Var.c) != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var, " was passed"));
            throw null;
        }
        rl0 rl0Var2 = ul0.z;
        rl0Var2.getClass();
        ql0 ql0Var2 = new ql0(rl0Var2, 1);
        if (ql0Var2.b != 1 || ql0Var2.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var2, " was passed"));
            throw null;
        }
        int i6 = 1 << ql0Var2.a;
        kc1 kc1Var = new kc1(i2);
        v91[] v91VarArr = l;
        v91VarArr[1].getClass();
        this.a = i6 | this.a;
        this.b = kc1Var;
        v91VarArr[0].getClass();
        this.c = ((((Number) nl0Var.get(this)).intValue() >>> ql0Var.a) & ((1 << i5) - 1)) == i4 ? new kc1(i3) : null;
        this.d = new ArrayList(0);
        this.e = new ArrayList(0);
        this.f = new ArrayList(0);
        this.g = new ArrayList(0);
        this.h = new ArrayList(0);
        this.i = new ArrayList(0);
        this.j = new ArrayList(0);
        gn1.a.getClass();
        List a = fn1.a();
        ArrayList arrayList = new ArrayList(ws.T(a));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            arrayList.add(new l61());
        }
        this.k = arrayList;
    }
}
