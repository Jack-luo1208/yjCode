package defpackage;

import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pc implements zp2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return new e0((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                aq2 aq2Var = new aq2();
                aq2Var.k = a21.s(aq2Var, aq2Var, (Function2) obj);
                return aq2Var;
            case 3:
                return (Iterator) obj;
            case 4:
                return new dq2(0, obj);
            default:
                return new e0(3, (ViewGroup) obj);
        }
    }
}
