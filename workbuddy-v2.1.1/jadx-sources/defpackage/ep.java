package defpackage;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ep {
    public final gp1 a;
    public final gh2 b;
    public final Collection c;
    public final Function1 d;
    public final ap[] e;

    public ep(gp1 gp1Var, gh2 gh2Var, Collection collection, Function1 function1, ap... apVarArr) {
        this.a = gp1Var;
        this.b = gh2Var;
        this.c = collection;
        this.d = function1;
        this.e = apVarArr;
    }

    public /* synthetic */ ep(gp1 gp1Var, ap[] apVarArr) {
        this(gp1Var, apVarArr, k6.r);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ep(gp1 gp1Var, ap[] apVarArr, Function1 function1) {
        this(gp1Var, null, null, function1, (ap[]) Arrays.copyOf(apVarArr, apVarArr.length));
        gp1Var.getClass();
    }

    public /* synthetic */ ep(Collection collection, ap[] apVarArr) {
        this(collection, apVarArr, k6.t);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ep(Collection collection, ap[] apVarArr, Function1 function1) {
        this(null, null, collection, function1, (ap[]) Arrays.copyOf(apVarArr, apVarArr.length));
        collection.getClass();
    }
}
