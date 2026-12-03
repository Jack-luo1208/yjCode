package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fe0 implements k63 {
    public final ge0 a;
    public final String[] b;
    public final String c;

    public fe0(ge0 ge0Var, String... strArr) {
        ge0Var.getClass();
        this.a = ge0Var;
        this.b = strArr;
        String str = ge0Var.h;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.c = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{String.format(str, Arrays.copyOf(copyOf, copyOf.length))}, 1));
    }

    @Override // defpackage.k63
    public final boolean a() {
        return false;
    }

    @Override // defpackage.k63
    public final cr c() {
        he0.a.getClass();
        return he0.c;
    }

    @Override // defpackage.k63
    public final Collection d() {
        return zc0.h;
    }

    @Override // defpackage.k63
    public final List getParameters() {
        return zc0.h;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        return (g10) g10.f.getValue();
    }

    public final String toString() {
        return this.c;
    }
}
