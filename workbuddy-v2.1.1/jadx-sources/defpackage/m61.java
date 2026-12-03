package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m61 extends n20 {
    public final Field k;

    public m61(Field field) {
        field.getClass();
        this.k = field;
    }

    @Override // defpackage.n20
    public final String e() {
        StringBuilder sb = new StringBuilder();
        Field field = this.k;
        String name = field.getName();
        name.getClass();
        sb.append(h51.a(name));
        sb.append("()");
        Class<?> type = field.getType();
        type.getClass();
        sb.append(tf2.b(type));
        return sb.toString();
    }
}
