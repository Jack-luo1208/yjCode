package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s9 extends qo0 {
    public final /* synthetic */ z9 q;
    public final /* synthetic */ ca r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(ca caVar, ca caVar2, z9 z9Var) {
        super(caVar2);
        this.r = caVar;
        this.q = z9Var;
    }

    @Override // defpackage.qo0
    public final xr2 b() {
        return this.q;
    }

    @Override // defpackage.qo0
    public final boolean c() {
        ca caVar = this.r;
        if (caVar.getInternalPopup().c()) {
            return true;
        }
        caVar.m.n(caVar.getTextDirection(), caVar.getTextAlignment());
        return true;
    }
}
