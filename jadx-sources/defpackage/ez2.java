package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ez2 extends rw implements gs0 {
    private final int arity;

    public ez2(int i, pw pwVar) {
        super(pwVar);
        this.arity = i;
    }

    @Override // defpackage.gs0
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.mf
    public String toString() {
        return getCompletion() == null ? ah2.a.g(this) : super.toString();
    }
}
