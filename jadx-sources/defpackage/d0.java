package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class d0 extends f1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(sh1 sh1Var, k00 k00Var, w6 w6Var, gp1 gp1Var, ib3 ib3Var, boolean z, int i, is1 is1Var) {
        super(sh1Var, k00Var, w6Var, gp1Var, ib3Var, z, i, is1Var);
        if (sh1Var == null) {
            k0(0);
            throw null;
        }
        if (k00Var == null) {
            k0(1);
            throw null;
        }
        if (is1Var != null) {
        } else {
            k0(6);
            throw null;
        }
    }

    public static /* synthetic */ void k0(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.l00
    public final String toString() {
        String str = "";
        String str2 = this.m ? "reified " : "";
        if (R() != ib3.j) {
            str = R() + " ";
        }
        return str2 + str + getName();
    }
}
