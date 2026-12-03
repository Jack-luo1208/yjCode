package defpackage;

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jc2 {
    public static final void a(jc2 jc2Var, q72 q72Var) {
        jc2Var.getClass();
        if ((q72Var.getStagedInputType() & 12290) == 0 || (q72Var.getStagedInputType() & 128) == 0) {
            return;
        }
        c(q72Var, 128, 16);
    }

    public static final boolean b(jc2 jc2Var) {
        jc2Var.getClass();
        String str = Build.MANUFACTURER;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return Build.VERSION.SDK_INT == 29 && yx2.F0(lowerCase, "xiaomi");
    }

    public static void c(q72 q72Var, int i, int i2) {
        q72Var.setStagedInputType(((~i) & q72Var.getStagedInputType()) | i2);
    }
}
