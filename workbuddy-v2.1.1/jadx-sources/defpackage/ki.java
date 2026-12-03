package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ki extends bv {
    public final /* synthetic */ int b = 1;

    public ki(double d) {
        super(Double.valueOf(d));
    }

    public ki(float f) {
        super(Float.valueOf(f));
    }

    public /* synthetic */ ki(Object obj) {
        super(obj);
    }

    @Override // defpackage.bv
    public final ed1 a(vn1 vn1Var) {
        switch (this.b) {
            case 0:
                vn1Var.getClass();
                vc1 h = vn1Var.h();
                h.getClass();
                return h.s(gz1.BOOLEAN);
            case 1:
                vn1Var.getClass();
                vc1 h2 = vn1Var.h();
                h2.getClass();
                return h2.s(gz1.DOUBLE);
            default:
                vn1Var.getClass();
                vc1 h3 = vn1Var.h();
                h3.getClass();
                return h3.s(gz1.FLOAT);
        }
    }

    @Override // defpackage.bv
    public String toString() {
        int i = this.b;
        Object obj = this.a;
        switch (i) {
            case 1:
                return ((Number) obj).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) obj).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }
}
