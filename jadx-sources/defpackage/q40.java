package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q40 extends bq1 {
    public final /* synthetic */ be0 u;
    public final /* synthetic */ LinkedHashSet v;
    public final /* synthetic */ boolean w;

    public q40(be0 be0Var, LinkedHashSet linkedHashSet, boolean z) {
        this.u = be0Var;
        this.v = linkedHashSet;
        this.w = z;
    }

    public static /* synthetic */ void U(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.bq1
    public final void P(om omVar, Collection collection) {
        if (omVar == null) {
            U(3);
            throw null;
        }
        if (!this.w || omVar.B() == 2) {
            omVar.V(collection);
        }
    }

    @Override // defpackage.bq1
    public final void a(om omVar) {
        if (omVar == null) {
            U(0);
            throw null;
        }
        lv1.r(omVar, new j(10, this));
        this.v.add(omVar);
    }

    @Override // defpackage.bq1
    public final void j(om omVar, om omVar2) {
        if (omVar2 != null) {
            return;
        }
        U(2);
        throw null;
    }
}
