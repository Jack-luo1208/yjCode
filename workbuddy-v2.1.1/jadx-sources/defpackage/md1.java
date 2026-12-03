package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class md1 implements gs0, Serializable {
    public final int h;

    public md1(int i) {
        this.h = i;
    }

    @Override // defpackage.gs0
    public final int getArity() {
        return this.h;
    }

    public final String toString() {
        String h = ah2.a.h(this);
        h.getClass();
        return h;
    }
}
