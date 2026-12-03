package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o83 extends d11 {
    public final /* synthetic */ int b = 0;

    public o83(byte b) {
        super(Byte.valueOf(b));
    }

    public o83(int i) {
        super(Integer.valueOf(i));
    }

    public o83(long j) {
        super(Long.valueOf(j));
    }

    public o83(short s) {
        super(Short.valueOf(s));
    }

    @Override // defpackage.bv
    public final ed1 a(vn1 vn1Var) {
        ks2 J;
        ks2 J2;
        ks2 J3;
        ks2 J4;
        int i = this.b;
        ge0 ge0Var = ge0.G;
        vn1Var.getClass();
        switch (i) {
            case 0:
                rn1 A = tx2.A(vn1Var, zw2.S);
                return (A == null || (J = A.J()) == null) ? he0.c(ge0Var, "UByte") : J;
            case 1:
                rn1 A2 = tx2.A(vn1Var, zw2.U);
                return (A2 == null || (J2 = A2.J()) == null) ? he0.c(ge0Var, "UInt") : J2;
            case 2:
                rn1 A3 = tx2.A(vn1Var, zw2.V);
                return (A3 == null || (J3 = A3.J()) == null) ? he0.c(ge0Var, "ULong") : J3;
            default:
                rn1 A4 = tx2.A(vn1Var, zw2.T);
                return (A4 == null || (J4 = A4.J()) == null) ? he0.c(ge0Var, "UShort") : J4;
        }
    }

    @Override // defpackage.bv
    public final String toString() {
        int i = this.b;
        Object obj = this.a;
        switch (i) {
            case 0:
                return ((Number) obj).intValue() + ".toUByte()";
            case 1:
                return ((Number) obj).intValue() + ".toUInt()";
            case 2:
                return ((Number) obj).longValue() + ".toULong()";
            default:
                return ((Number) obj).intValue() + ".toUShort()";
        }
    }
}
