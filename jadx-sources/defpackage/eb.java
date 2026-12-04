package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class eb {
    public final ya a;
    public final k3 b;
    public final oc0 c;

    public eb(ya yaVar, ab abVar, oc0 oc0Var) {
        this.a = yaVar;
        this.b = abVar;
        this.c = oc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eb) {
            eb ebVar = (eb) obj;
            return this.a == ebVar.a && a21.h(this.b, ebVar.b) && this.c == ebVar.c;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        k3 k3Var = this.b;
        return this.c.hashCode() + ((hashCode + (k3Var == null ? 0 : k3Var.hashCode())) * 31);
    }

    public final String toString() {
        return "CallbacksAndContract(fallbackCallback=" + this.a + ", mainCallback=" + this.b + ", contract=" + this.c + ")";
    }
}
