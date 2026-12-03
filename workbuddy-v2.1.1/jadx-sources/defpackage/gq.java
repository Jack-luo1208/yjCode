package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gq extends o {
    public final k00 l;
    public final xt2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(sh1 sh1Var, k00 k00Var, gp1 gp1Var, xt2 xt2Var) {
        super(sh1Var, gp1Var);
        if (sh1Var == null) {
            u0(0);
            throw null;
        }
        if (k00Var == null) {
            u0(1);
            throw null;
        }
        if (gp1Var == null) {
            u0(2);
            throw null;
        }
        this.l = k00Var;
        this.m = xt2Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.m00
    public final xt2 d() {
        xt2 xt2Var = this.m;
        if (xt2Var != null) {
            return xt2Var;
        }
        u0(5);
        throw null;
    }

    @Override // defpackage.k00
    public final k00 i() {
        k00 k00Var = this.l;
        if (k00Var != null) {
            return k00Var;
        }
        u0(4);
        throw null;
    }

    @Override // defpackage.il1
    public boolean isExternal() {
        return false;
    }
}
