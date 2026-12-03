package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class bj2 extends mf {
    public bj2(pw pwVar) {
        super(pwVar);
        if (pwVar == null || pwVar.getContext() == xc0.h) {
            return;
        }
        ya.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return xc0.h;
    }
}
