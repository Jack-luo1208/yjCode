package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class x91 extends o71 implements k81, j91 {
    @Override // defpackage.k81
    public final boolean isExternal() {
        return v().m;
    }

    @Override // defpackage.k81
    public final boolean isInfix() {
        v();
        return false;
    }

    @Override // defpackage.k81
    public final boolean isInline() {
        return v().p;
    }

    @Override // defpackage.k81
    public final boolean isOperator() {
        v();
        return false;
    }

    @Override // defpackage.k71
    public final boolean isSuspend() {
        v();
        return false;
    }

    @Override // defpackage.o71
    public final i81 p() {
        return w().n;
    }

    @Override // defpackage.o71
    public final um q() {
        return null;
    }

    @Override // defpackage.o71
    public final boolean u() {
        return w().u();
    }

    public abstract l02 v();

    public abstract ca1 w();
}
