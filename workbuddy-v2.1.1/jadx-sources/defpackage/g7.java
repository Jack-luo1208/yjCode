package defpackage;

import java.util.ServiceLoader;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g7 implements jr0 {
    public final /* synthetic */ int h;
    public static final g7 i = new g7(0);
    public static final g7 j = new g7(1);
    public static final g7 k = new g7(2);
    public static final g7 l = new g7(3);
    public static final g7 m = new g7(4);
    public static final g7 n = new g7(5);
    public static final g7 o = new g7(6);
    public static final g7 p = new g7(7);
    public static final g7 q = new g7(8);
    public static final g7 r = new g7(9);
    public static final g7 s = new g7(10);
    public static final g7 t = new g7(11);
    public static final g7 u = new g7(12);
    public static final g7 v = new g7(13);
    public static final g7 w = new g7(14);
    public static final g7 x = new g7(15);
    public static final g7 y = new g7(16);
    public static final g7 z = new g7(17);
    public static final g7 A = new g7(18);
    public static final g7 B = new g7(19);
    public static final g7 C = new g7(20);
    public static final g7 D = new g7(21);
    public static final g7 E = new g7(22);
    public static final g7 F = new g7(23);
    public static final g7 G = new g7(24);
    public static final g7 H = new g7(25);
    public static final g7 I = new g7(26);
    public static final g7 J = new g7(27);
    public static final g7 K = new g7(28);
    public static final g7 L = new g7(29);

    public /* synthetic */ g7(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 13:
                bl blVar = bl.a;
                ServiceLoader load = ServiceLoader.load(cl.class, cl.class.getClassLoader());
                load.getClass();
                cl clVar = (cl) us.j0(load);
                if (clVar == null) {
                    w82.r("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                    break;
                }
                break;
        }
        return ah2.d(String.class);
    }
}
