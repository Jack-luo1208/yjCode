package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sp0 implements rp0 {
    public final String a;
    public final int b;
    public final /* synthetic */ up0 c;

    public sp0(up0 up0Var, String str, int i) {
        this.c = up0Var;
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.rp0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        up0 up0Var = this.c;
        dp0 dp0Var = up0Var.z;
        if (dp0Var != null && this.b < 0 && this.a == null && dp0Var.m().U(-1, 0)) {
            return false;
        }
        return up0Var.V(arrayList, arrayList2, this.a, this.b, 1);
    }
}
