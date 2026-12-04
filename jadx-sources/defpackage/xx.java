package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class xx extends s implements tx {
    public static final wx Key = new wx(is1.l, new xp(1));

    public xx() {
        super(is1.l);
    }

    public static /* synthetic */ xx limitedParallelism$default(xx xxVar, int i, String str, int i2, Object obj) {
        if (obj != null) {
            w82.t("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return xxVar.limitedParallelism(i, str);
    }

    public abstract void dispatch(vx vxVar, Runnable runnable);

    public void dispatchYield(vx vxVar, Runnable runnable) {
        ij.Z(this, vxVar, runnable);
    }

    @Override // defpackage.s, defpackage.vx
    public <E extends tx> E get(ux uxVar) {
        E e;
        uxVar.getClass();
        if (uxVar instanceof wx) {
            wx wxVar = (wx) uxVar;
            ux key = getKey();
            key.getClass();
            if ((key == wxVar || wxVar.i == key) && (e = (E) wxVar.h.invoke(this)) != null) {
                return e;
            }
        } else if (is1.l == uxVar) {
            return this;
        }
        return null;
    }

    public final <T> pw interceptContinuation(pw pwVar) {
        return new g80(this, pwVar);
    }

    public boolean isDispatchNeeded(vx vxVar) {
        return true;
    }

    public /* synthetic */ xx limitedParallelism(int i) {
        return limitedParallelism(i, null);
    }

    public xx limitedParallelism(int i, String str) {
        fr0.b(i);
        return new qf1(this, i, str);
    }

    @Override // defpackage.s, defpackage.vx
    public vx minusKey(ux uxVar) {
        uxVar.getClass();
        if (uxVar instanceof wx) {
            wx wxVar = (wx) uxVar;
            ux key = getKey();
            key.getClass();
            if ((key != wxVar && wxVar.i != key) || ((tx) wxVar.h.invoke(this)) == null) {
                return this;
            }
        } else if (is1.l != uxVar) {
            return this;
        }
        return xc0.h;
    }

    public final xx plus(xx xxVar) {
        return xxVar;
    }

    public final void releaseInterceptedContinuation(pw pwVar) {
        pwVar.getClass();
        g80 g80Var = (g80) pwVar;
        g80Var.k();
        sn m = g80Var.m();
        if (m != null) {
            m.o();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + f00.I(this);
    }
}
