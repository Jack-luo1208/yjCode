package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public enum wc1 {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    public static final nb0 i = new nb0(21);
    public static final LinkedHashMap j;
    public final int h;

    static {
        wc1[] values = values();
        int j0 = uj1.j0(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0 < 16 ? 16 : j0);
        for (wc1 wc1Var : values) {
            linkedHashMap.put(Integer.valueOf(wc1Var.h), wc1Var);
        }
        j = linkedHashMap;
    }

    wc1(int i2) {
        this.h = i2;
    }
}
