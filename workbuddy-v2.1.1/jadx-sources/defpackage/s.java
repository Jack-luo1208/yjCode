package defpackage;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class s implements tx {
    private final ux key;

    public s(ux uxVar) {
        this.key = uxVar;
    }

    @Override // defpackage.vx
    public <R> R fold(R r, Function2 function2) {
        function2.getClass();
        return (R) function2.invoke(r, this);
    }

    @Override // defpackage.vx
    public tx get(ux uxVar) {
        uxVar.getClass();
        if (a21.h(getKey(), uxVar)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.tx
    public ux getKey() {
        return this.key;
    }

    @Override // defpackage.vx
    public vx minusKey(ux uxVar) {
        uxVar.getClass();
        return a21.h(getKey(), uxVar) ? xc0.h : this;
    }

    @Override // defpackage.vx
    public vx plus(vx vxVar) {
        vxVar.getClass();
        return vxVar == xc0.h ? this : (vx) vxVar.fold(this, new pt(1));
    }
}
