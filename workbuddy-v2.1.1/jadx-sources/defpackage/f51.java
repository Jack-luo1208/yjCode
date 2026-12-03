package defpackage;

import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class f51 {
    public static final fz0 a;

    static {
        fz0 fz0Var = new fz0(4);
        Collections.addAll(fz0Var, 2, 7, 4, 5);
        a = fz0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(ak2 ak2Var, ed0 ed0Var) {
        ed0Var.getClass();
        ed0Var.L();
        Integer valueOf = Integer.valueOf(ed0Var.k);
        fz0 fz0Var = a;
        int indexOf = fz0Var.indexOf(valueOf);
        int i = 0;
        if (indexOf < 0) {
            ya.i("Only accepts inverted exif orientations");
            return 0;
        }
        int i2 = ak2Var.a;
        if (i2 != -1) {
            if (i2 == -1) {
                w82.r("Rotation is set to use EXIF");
                return 0;
            }
            i = i2;
        }
        E e = fz0Var.get(((i / 90) + indexOf) % fz0Var.size());
        e.getClass();
        return ((Number) e).intValue();
    }

    public static final int b(ak2 ak2Var, ed0 ed0Var) {
        int i;
        ak2Var.getClass();
        ed0Var.getClass();
        int i2 = ak2Var.a;
        if (i2 != -2) {
            ed0Var.L();
            int i3 = ed0Var.j;
            if (i3 == 90 || i3 == 180 || i3 == 270) {
                ed0Var.L();
                i = ed0Var.j;
            } else {
                i = 0;
            }
            if (i2 == -1) {
                return i;
            }
            if (i2 != -1) {
                return (i2 + i) % 360;
            }
            w82.r("Rotation is set to use EXIF");
        }
        return 0;
    }

    public static final int c(ak2 ak2Var, ki2 ki2Var, ed0 ed0Var, boolean z) {
        int i;
        int i2;
        ed0Var.getClass();
        if (z && ki2Var != null) {
            int b = b(ak2Var, ed0Var);
            ed0Var.L();
            int a2 = a.contains(Integer.valueOf(ed0Var.k)) ? a(ak2Var, ed0Var) : 0;
            boolean z2 = b == 90 || b == 270 || a2 == 5 || a2 == 7;
            if (z2) {
                ed0Var.L();
                i = ed0Var.m;
            } else {
                ed0Var.L();
                i = ed0Var.l;
            }
            if (z2) {
                ed0Var.L();
                i2 = ed0Var.l;
            } else {
                ed0Var.L();
                i2 = ed0Var.m;
            }
            float f = i;
            float f2 = i2;
            float max = Math.max(ki2Var.a / f, ki2Var.b / f2);
            if (f * max > 2048.0f) {
                max = 2048.0f / f;
            }
            if (f2 * max > 2048.0f) {
                max = 2048.0f / f2;
            }
            int i3 = (int) ((max * 8.0f) + 0.6666667f);
            if (i3 <= 8) {
                if (i3 < 1) {
                    return 1;
                }
                return i3;
            }
        }
        return 8;
    }
}
