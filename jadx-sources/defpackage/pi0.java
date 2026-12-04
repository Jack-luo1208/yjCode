package defpackage;

import expo.modules.filesystem.FileMode;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract /* synthetic */ class pi0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[FileMode.values().length];
        try {
            iArr[FileMode.APPEND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FileMode.TRUNCATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FileMode.READ.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FileMode.WRITE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
