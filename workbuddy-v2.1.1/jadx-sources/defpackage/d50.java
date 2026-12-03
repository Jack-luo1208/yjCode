package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d50 extends bq1 {
    public final /* synthetic */ int u;
    public final /* synthetic */ AbstractCollection v;

    public /* synthetic */ d50(AbstractCollection abstractCollection, int i) {
        this.u = i;
        this.v = abstractCollection;
    }

    public static /* synthetic */ void U(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.bq1
    public final void a(om omVar) {
        int i = this.u;
        AbstractCollection abstractCollection = this.v;
        switch (i) {
            case 0:
                omVar.getClass();
                lv1.r(omVar, null);
                ((ArrayList) abstractCollection).add(omVar);
                return;
            default:
                if (omVar == null) {
                    U(0);
                    throw null;
                }
                lv1.r(omVar, null);
                ((LinkedHashSet) abstractCollection).add(omVar);
                return;
        }
    }

    @Override // defpackage.bq1
    public final void j(om omVar, om omVar2) {
        switch (this.u) {
            case 0:
                omVar2.getClass();
                if (omVar2 instanceof os0) {
                    ((os0) omVar2).P0(j50.a, omVar);
                    return;
                }
                return;
            default:
                if (omVar2 != null) {
                    return;
                }
                U(2);
                throw null;
        }
    }
}
