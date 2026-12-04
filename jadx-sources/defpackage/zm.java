package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zm extends an {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm(Field field, boolean z, int i) {
        super(field, z);
        this.e = i;
    }

    @Override // defpackage.kn
    public void d(Object[] objArr) {
        switch (this.e) {
            case 1:
                objArr.getClass();
                super.d(objArr);
                e(mc.p0(objArr));
                break;
            default:
                super.d(objArr);
                break;
        }
    }
}
