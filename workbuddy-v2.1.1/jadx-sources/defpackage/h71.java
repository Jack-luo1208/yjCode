package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h71 implements fc1 {
    public static final gc1 c = new gc1(ah2.a.b(h71.class));
    public boolean a;
    public final ArrayList b = new ArrayList();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!h71.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        h71 h71Var = (h71) obj;
        return this.a == h71Var.a && a21.h(this.b, h71Var.b);
    }

    @Override // defpackage.fc1
    public final gc1 getType() {
        return c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }
}
