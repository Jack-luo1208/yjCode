package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum n40 {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public static final Set i;
    public static final Set j;
    public final boolean h;

    static {
        n40[] values = values();
        ArrayList arrayList = new ArrayList();
        for (n40 n40Var : values) {
            if (n40Var.h) {
                arrayList.add(n40Var);
            }
        }
        i = us.K0(arrayList);
        j = mc.E0(values());
    }

    n40(boolean z) {
        this.h = z;
    }
}
