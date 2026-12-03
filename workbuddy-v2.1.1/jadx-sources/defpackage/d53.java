package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d53 implements zp2 {
    public final zp2 a;
    public final Function1 b;

    public d53(zp2 zp2Var, Function1 function1) {
        function1.getClass();
        this.a = zp2Var;
        this.b = function1;
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        return new iu(this);
    }
}
