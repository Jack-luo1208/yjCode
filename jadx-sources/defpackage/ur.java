package defpackage;

import expo.modules.clipboard.StringFormat;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract /* synthetic */ class ur {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[StringFormat.values().length];
        try {
            iArr[StringFormat.PLAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StringFormat.HTML.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
