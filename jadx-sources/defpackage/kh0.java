package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kh0 extends pl2 {
    public final HashMap l = new HashMap();

    @Override // defpackage.pl2
    public final ml2 c(Object obj) {
        return (ml2) this.l.get(obj);
    }

    @Override // defpackage.pl2
    public final Object h(Object obj) {
        Object h = super.h(obj);
        this.l.remove(obj);
        return h;
    }
}
