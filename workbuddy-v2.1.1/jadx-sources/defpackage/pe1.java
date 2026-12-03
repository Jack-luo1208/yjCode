package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pe1 implements j73 {
    public final l h;
    public final m00 i;
    public final int j;
    public final LinkedHashMap k;
    public final ji0 l;

    public pe1(l lVar, m00 m00Var, j41 j41Var, int i) {
        lVar.getClass();
        j41Var.getClass();
        this.h = lVar;
        this.i = m00Var;
        this.j = i;
        ArrayList typeParameters = j41Var.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        this.k = linkedHashMap;
        this.l = ((v31) this.h.i).a.c(new j(21, this));
    }

    @Override // defpackage.j73
    public final h73 d(tg2 tg2Var) {
        tg2Var.getClass();
        oe1 oe1Var = (oe1) this.l.invoke(tg2Var);
        return oe1Var != null ? oe1Var : ((j73) this.h.j).d(tg2Var);
    }
}
