package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class u82 implements ow, fs0 {
    public final /* synthetic */ q a;

    public u82(q qVar) {
        this.a = qVar;
    }

    @Override // defpackage.ow
    public final /* synthetic */ Object a(g13 g13Var) {
        return this.a.invoke(g13Var);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ow) && (obj instanceof fs0)) {
            return this.a == ((fs0) obj).getFunctionDelegate();
        }
        return false;
    }

    @Override // defpackage.fs0
    public final es0 getFunctionDelegate() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
