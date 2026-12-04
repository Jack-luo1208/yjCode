package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class pm0 implements Comparator {
    public final /* synthetic */ int h;

    public /* synthetic */ pm0(int i) {
        this.h = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z;
        switch (this.h) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            default:
                ut0 ut0Var = (ut0) obj;
                ut0 ut0Var2 = (ut0) obj2;
                boolean z2 = ut0Var.L;
                if ((z2 && ut0Var2.L) || ((z = ut0Var.M) && ut0Var2.M)) {
                    return Integer.signum(ut0Var2.K - ut0Var.K);
                }
                if (!z2) {
                    if (!ut0Var2.L) {
                        if (!z) {
                            if (!ut0Var2.M) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
        }
    }
}
