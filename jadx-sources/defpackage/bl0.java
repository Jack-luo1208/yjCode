package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bl0 implements zp2 {
    public final zp2 a;
    public final boolean b;
    public final Function1 c;

    public bl0(zp2 zp2Var, boolean z, Function1 function1) {
        zp2Var.getClass();
        this.a = zp2Var;
        this.b = z;
        this.c = function1;
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        return new sa0(this);
    }
}
