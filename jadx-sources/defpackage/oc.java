package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oc implements Iterable, n81 {
    public final /* synthetic */ int h;
    public final Object i;

    public /* synthetic */ oc(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                return wa2.F((Object[]) obj);
            case 1:
                return new pa0((Iterator) ((jr0) obj).invoke());
            default:
                return ((zp2) obj).iterator();
        }
    }
}
