package defpackage;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k93 implements tx, ux {
    public static final k93 h = new k93();

    @Override // defpackage.vx
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // defpackage.vx
    public final tx get(ux uxVar) {
        uxVar.getClass();
        if (a21.h(this, uxVar)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.tx
    public final ux getKey() {
        return this;
    }

    @Override // defpackage.vx
    public final vx minusKey(ux uxVar) {
        uxVar.getClass();
        return a21.h(this, uxVar) ? xc0.h : this;
    }

    @Override // defpackage.vx
    public final vx plus(vx vxVar) {
        vxVar.getClass();
        return vxVar == xc0.h ? this : (vx) vxVar.fold(this, new pt(1));
    }
}
