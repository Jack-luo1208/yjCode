package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qo1 extends va3 {
    public final ArrayList a;
    public final Map b;

    public qo1(ArrayList arrayList) {
        this.a = arrayList;
        this.b = tj1.s0(arrayList);
    }

    @Override // defpackage.va3
    public final boolean a(gp1 gp1Var) {
        return this.b.containsKey(gp1Var);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.a + ')';
    }
}
