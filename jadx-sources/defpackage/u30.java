package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u30 implements zp2 {
    public final CharSequence a;
    public final int b;
    public final Function2 c;

    public u30(CharSequence charSequence, int i, Function2 function2) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = function2;
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        return new t30(this);
    }
}
