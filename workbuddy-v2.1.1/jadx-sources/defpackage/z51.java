package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z51 extends ij {
    public final List j;

    public z51(Class cls) {
        cls.getClass();
        Object[] declaredMethods = cls.getDeclaredMethods();
        declaredMethods.getClass();
        hl1 hl1Var = new hl1(7);
        if (declaredMethods.length != 0) {
            declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
            if (declaredMethods.length > 1) {
                Arrays.sort(declaredMethods, hl1Var);
            }
        }
        List asList = Arrays.asList(declaredMethods);
        asList.getClass();
        this.j = asList;
    }

    @Override // defpackage.ij
    public final String a() {
        return us.o0(this.j, "", "<init>(", ")V", k6.I, 24);
    }
}
