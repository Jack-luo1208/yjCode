package defpackage;

import expo.modules.securestore.SecureStoreOptions;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gp2 implements jr0 {
    public static final gp2 i = new gp2(0);
    public static final gp2 j = new gp2(1);
    public static final gp2 k = new gp2(2);
    public static final gp2 l = new gp2(3);
    public static final gp2 m = new gp2(4);
    public static final gp2 n = new gp2(5);
    public static final gp2 o = new gp2(6);
    public static final gp2 p = new gp2(7);
    public static final gp2 q = new gp2(8);
    public static final gp2 r = new gp2(9);
    public static final gp2 s = new gp2(10);
    public static final gp2 t = new gp2(11);
    public final /* synthetic */ int h;

    public /* synthetic */ gp2(int i2) {
        this.h = i2;
    }

    public gp2(c11 c11Var) {
        this.h = 15;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return ah2.d(SecureStoreOptions.class);
            case 1:
                return ah2.b(String.class);
            case 2:
                return ah2.b(String.class);
            case 3:
                return ah2.d(SecureStoreOptions.class);
            case 4:
                return ah2.d(String.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(SecureStoreOptions.class);
            case BinaryTag.LIST /* 6 */:
                return ah2.b(String.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.b(String.class);
            case 8:
                return ah2.d(SecureStoreOptions.class);
            case 9:
                return ah2.d(String.class);
            case 10:
                return ah2.d(SecureStoreOptions.class);
            case 11:
                return ah2.b(Integer.class);
            case 12:
                synchronized (c90.a) {
                    c90.b.clear();
                    c90.c = 0;
                }
                return Unit.INSTANCE;
            case 13:
                return "asset:///";
            case 14:
                return "asset://";
            default:
                throw null;
        }
    }
}
