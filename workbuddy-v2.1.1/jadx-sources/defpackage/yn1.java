package defpackage;

import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class yn1 {
    public static final Map a = tj1.n0(new Pair("host.exp.exponent.experience.splashscreen.legacy.SplashScreenPackage", 11), new Pair("expo.modules.updates.UpdatesPackage", 10));

    public static int a(String str) {
        Integer num;
        if (str == null || (num = (Integer) a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
