package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ig2 extends ng2 implements j41 {
    public final Constructor a;

    public ig2(Constructor constructor) {
        constructor.getClass();
        this.a = constructor;
    }

    @Override // defpackage.ng2
    public final Member b() {
        return this.a;
    }

    @Override // defpackage.j41
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new tg2(typeVariable));
        }
        return arrayList;
    }
}
