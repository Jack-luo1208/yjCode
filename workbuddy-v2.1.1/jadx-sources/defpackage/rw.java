package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rw extends mf {
    private final vx _context;
    private transient pw intercepted;

    public rw(pw pwVar) {
        this(pwVar, pwVar != null ? pwVar.getContext() : null);
    }

    public rw(pw pwVar, vx vxVar) {
        super(pwVar);
        this._context = vxVar;
    }

    @Override // defpackage.pw
    public vx getContext() {
        vx vxVar = this._context;
        vxVar.getClass();
        return vxVar;
    }

    public final pw intercepted() {
        pw pwVar = this.intercepted;
        if (pwVar == null) {
            xx xxVar = (xx) getContext().get(is1.l);
            if (xxVar == null || (pwVar = xxVar.interceptContinuation(this)) == null) {
                pwVar = this;
            }
            this.intercepted = pwVar;
        }
        return pwVar;
    }

    @Override // defpackage.mf
    public void releaseIntercepted() {
        pw pwVar = this.intercepted;
        if (pwVar != null && pwVar != this) {
            tx txVar = getContext().get(is1.l);
            txVar.getClass();
            ((xx) txVar).releaseInterceptedContinuation(pwVar);
        }
        this.intercepted = ut.h;
    }
}
