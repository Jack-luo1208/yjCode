package defpackage;

import expo.modules.font.FontFaceRecord;
import java.util.List;
import java.util.ServiceLoader;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vj0 implements jr0 {
    public final /* synthetic */ int h;
    public static final vj0 i = new vj0(0);
    public static final vj0 j = new vj0(1);
    public static final vj0 k = new vj0(2);
    public static final vj0 l = new vj0(3);
    public static final vj0 m = new vj0(4);
    public static final vj0 n = new vj0(5);
    public static final vj0 o = new vj0(6);
    public static final vj0 p = new vj0(7);
    public static final vj0 q = new vj0(8);
    public static final vj0 r = new vj0(9);
    public static final vj0 s = new vj0(10);
    public static final vj0 t = new vj0(11);
    public static final vj0 u = new vj0(12);
    public static final vj0 v = new vj0(13);
    public static final vj0 w = new vj0(14);
    public static final vj0 x = new vj0(15);
    public static final vj0 y = new vj0(16);
    public static final vj0 z = new vj0(17);
    public static final vj0 A = new vj0(18);
    public static final vj0 B = new vj0(19);
    public static final vj0 C = new vj0(20);
    public static final vj0 D = new vj0(21);
    public static final vj0 E = new vj0(22);
    public static final vj0 F = new vj0(23);
    public static final vj0 G = new vj0(24);
    public static final vj0 H = new vj0(25);
    public static final vj0 I = new vj0(26);
    public static final vj0 J = new vj0(27);
    public static final vj0 K = new vj0(28);
    public static final vj0 L = new vj0(29);

    public /* synthetic */ vj0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 17:
                ja1 ja1Var = ja1.c;
                ja1 E2 = bq1.E(ah2.d(FontFaceRecord.class));
                bh2 bh2Var = ah2.a;
                break;
            case 20:
                v91[] v91VarArr = l31.g;
                break;
            case 21:
                v91[] v91VarArr2 = t71.o;
                break;
            case 24:
                fn1 fn1Var = fn1.a;
                ServiceLoader load = ServiceLoader.load(gn1.class, gn1.class.getClassLoader());
                load.getClass();
                List G0 = us.G0(load);
                if (G0.isEmpty()) {
                    w82.r("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                    break;
                }
                break;
        }
        return ah2.d(String.class);
    }
}
