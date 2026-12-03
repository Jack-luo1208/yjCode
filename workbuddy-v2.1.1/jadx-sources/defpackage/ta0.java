package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ta0 implements zp2 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Function1 c;

    public /* synthetic */ ta0(Object obj, Function1 function1, int i) {
        this.a = i;
        this.b = obj;
        this.c = function1;
    }

    public ta0(zp2 zp2Var, Function1 function1) {
        this.a = 1;
        zp2Var.getClass();
        this.b = zp2Var;
        this.c = function1;
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new sa0(this);
            case 1:
                return new sa0(this, (byte) 0);
            default:
                return new kt0(this);
        }
    }
}
