package defpackage;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qt implements vx, Serializable {
    public final vx h;
    public final tx i;

    public qt(vx vxVar, tx txVar) {
        vxVar.getClass();
        txVar.getClass();
        this.h = vxVar;
        this.i = txVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof qt) {
            qt qtVar = (qt) obj;
            int i = 2;
            qt qtVar2 = qtVar;
            int i2 = 2;
            while (true) {
                vx vxVar = qtVar2.h;
                qtVar2 = vxVar instanceof qt ? (qt) vxVar : null;
                if (qtVar2 == null) {
                    break;
                }
                i2++;
            }
            qt qtVar3 = this;
            while (true) {
                vx vxVar2 = qtVar3.h;
                qtVar3 = vxVar2 instanceof qt ? (qt) vxVar2 : null;
                if (qtVar3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    tx txVar = this.i;
                    if (!a21.h(qtVar.get(txVar.getKey()), txVar)) {
                        z = false;
                        break;
                    }
                    vx vxVar3 = this.h;
                    if (!(vxVar3 instanceof qt)) {
                        vxVar3.getClass();
                        tx txVar2 = (tx) vxVar3;
                        z = a21.h(qtVar.get(txVar2.getKey()), txVar2);
                        break;
                    }
                    this = (qt) vxVar3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.vx
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(this.h.fold(obj, function2), this.i);
    }

    @Override // defpackage.vx
    public final tx get(ux uxVar) {
        uxVar.getClass();
        while (true) {
            tx txVar = this.i.get(uxVar);
            if (txVar != null) {
                return txVar;
            }
            vx vxVar = this.h;
            if (!(vxVar instanceof qt)) {
                return vxVar.get(uxVar);
            }
            this = (qt) vxVar;
        }
    }

    public final int hashCode() {
        return this.i.hashCode() + this.h.hashCode();
    }

    @Override // defpackage.vx
    public final vx minusKey(ux uxVar) {
        uxVar.getClass();
        tx txVar = this.i;
        tx txVar2 = txVar.get(uxVar);
        vx vxVar = this.h;
        if (txVar2 != null) {
            return vxVar;
        }
        vx minusKey = vxVar.minusKey(uxVar);
        return minusKey == vxVar ? this : minusKey == xc0.h ? txVar : new qt(minusKey, txVar);
    }

    @Override // defpackage.vx
    public final vx plus(vx vxVar) {
        vxVar.getClass();
        return vxVar == xc0.h ? this : (vx) vxVar.fold(this, new pt(1));
    }

    public final String toString() {
        return st2.n(new StringBuilder("["), (String) fold("", new pt(0)), ']');
    }
}
