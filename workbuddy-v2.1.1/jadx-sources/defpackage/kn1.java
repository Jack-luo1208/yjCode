package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kn1 extends tg {
    public static final kn1 g;
    public static final kn1 h;
    public final boolean f;

    static {
        kn1 kn1Var = new kn1(new int[]{2, 2, 0}, false);
        g = kn1Var;
        int i = kn1Var.c;
        int i2 = kn1Var.b;
        h = (i2 == 1 && i == 9) ? new kn1(new int[]{2, 0, 0}, false) : new kn1(new int[]{i2, i + 1, 0}, false);
        new kn1(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn1(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.f = z;
    }

    public final boolean b(kn1 kn1Var) {
        kn1Var.getClass();
        kn1 kn1Var2 = this.f ? g : h;
        int i = kn1Var2.b;
        int i2 = kn1Var.b;
        if (i > i2 || (i >= i2 && kn1Var2.c > kn1Var.c)) {
            kn1Var = kn1Var2;
        }
        int i3 = this.c;
        boolean z = false;
        int i4 = this.b;
        if ((i4 == 1 && i3 == 0) || i4 == 0) {
            return false;
        }
        int i5 = kn1Var.b;
        if (i4 > i5 || (i4 >= i5 && i3 > kn1Var.c)) {
            z = true;
        }
        return !z;
    }
}
