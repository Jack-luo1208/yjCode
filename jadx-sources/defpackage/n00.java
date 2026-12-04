package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class n00 extends l00 implements m00 {
    public final k00 j;
    public final xt2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n00(k00 k00Var, w6 w6Var, gp1 gp1Var, xt2 xt2Var) {
        super(w6Var, gp1Var);
        if (k00Var == null) {
            k0(0);
            throw null;
        }
        if (w6Var == null) {
            k0(1);
            throw null;
        }
        if (gp1Var == null) {
            k0(2);
            throw null;
        }
        if (xt2Var == null) {
            k0(3);
            throw null;
        }
        this.j = k00Var;
        this.k = xt2Var;
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.l00, defpackage.k00
    /* renamed from: H0 */
    public m00 a() {
        return this;
    }

    public xt2 d() {
        xt2 xt2Var = this.k;
        if (xt2Var != null) {
            return xt2Var;
        }
        k0(6);
        throw null;
    }

    public k00 i() {
        k00 k00Var = this.j;
        if (k00Var != null) {
            return k00Var;
        }
        k0(5);
        throw null;
    }
}
