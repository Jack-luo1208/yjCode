package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e1 extends b1 {
    public final is1 c;
    public final /* synthetic */ f1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, sh1 sh1Var, is1 is1Var) {
        super(sh1Var);
        if (sh1Var == null) {
            l(0);
            throw null;
        }
        this.d = f1Var;
        this.c = is1Var;
    }

    public static /* synthetic */ void l(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "type";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i == 2) {
            objArr[1] = "getParameters";
        } else if (i == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case 8:
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.k63
    public final boolean a() {
        return true;
    }

    @Override // defpackage.k63
    public final cr c() {
        return this.d;
    }

    @Override // defpackage.b1
    public final Collection e() {
        List J0 = this.d.J0();
        if (J0 != null) {
            return J0;
        }
        l(1);
        throw null;
    }

    @Override // defpackage.b1
    public final ed1 f() {
        return he0.c(ge0.n, new String[0]);
    }

    @Override // defpackage.b1
    public final is1 g() {
        is1 is1Var = this.c;
        if (is1Var != null) {
            return is1Var;
        }
        l(5);
        throw null;
    }

    @Override // defpackage.k63
    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        l(2);
        throw null;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        vc1 e = t40.e(this.d);
        if (e != null) {
            return e;
        }
        l(4);
        throw null;
    }

    @Override // defpackage.b1
    public final boolean j(cr crVar) {
        if (!(crVar instanceof h73)) {
            return false;
        }
        return ls1.k.p(this.d, (h73) crVar, true, k.k);
    }

    @Override // defpackage.b1
    public final List k(List list) {
        List I0 = this.d.I0(list);
        if (I0 != null) {
            return I0;
        }
        l(8);
        throw null;
    }

    public final String toString() {
        return this.d.getName().h;
    }
}
