package defpackage;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tc1 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ vc1 i;

    public /* synthetic */ tc1(vc1 vc1Var, int i) {
        this.h = i;
        this.i = vc1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        vc1 vc1Var = this.i;
        switch (i) {
            case 0:
                return Arrays.asList(vc1Var.l().Q(ax2.l), vc1Var.l().Q(ax2.n), vc1Var.l().Q(ax2.o), vc1Var.l().Q(ax2.m));
            default:
                EnumMap enumMap = new EnumMap(gz1.class);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                for (gz1 gz1Var : gz1.values()) {
                    String b = gz1Var.h.b();
                    if (b == null) {
                        vc1.a(47);
                        throw null;
                    }
                    ks2 J = vc1Var.k(b).J();
                    if (J == null) {
                        vc1.a(48);
                        throw null;
                    }
                    String b2 = gz1Var.i.b();
                    if (b2 == null) {
                        vc1.a(47);
                        throw null;
                    }
                    ks2 J2 = vc1Var.k(b2).J();
                    if (J2 == null) {
                        vc1.a(48);
                        throw null;
                    }
                    enumMap.put((EnumMap) gz1Var, (gz1) J2);
                    hashMap.put(J, J2);
                    hashMap2.put(J2, J);
                }
                return new uc1(enumMap, hashMap, hashMap2);
        }
    }
}
