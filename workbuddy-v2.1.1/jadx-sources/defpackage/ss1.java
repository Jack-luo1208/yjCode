package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ss1 implements n63 {
    @Override // defpackage.n63
    public final Object a(Object obj, xa xaVar, boolean z) {
        xaVar.getClass();
        if (obj != null) {
            return d(obj, xaVar, z);
        }
        throw new hi0(26);
    }

    @Override // defpackage.n63
    public boolean c() {
        return true;
    }

    public abstract Object d(Object obj, xa xaVar, boolean z);
}
