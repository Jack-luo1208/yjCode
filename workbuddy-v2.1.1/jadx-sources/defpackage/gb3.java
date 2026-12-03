package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gb3 extends n00 implements fb3 {
    public ed1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb3(k00 k00Var, w6 w6Var, gp1 gp1Var, ed1 ed1Var, xt2 xt2Var) {
        super(k00Var, w6Var, gp1Var, xt2Var);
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
        this.l = ed1Var;
    }

    public static /* synthetic */ void k0(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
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
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getType";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[1] = "getOriginal";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[1] = "getValueParameters";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i) {
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // defpackage.mm
    public boolean F() {
        return false;
    }

    @Override // defpackage.mm
    public final List f0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        k0(6);
        throw null;
    }

    @Override // defpackage.mm
    public ed1 getReturnType() {
        ed1 type = getType();
        if (type != null) {
            return type;
        }
        k0(10);
        throw null;
    }

    @Override // defpackage.o0, defpackage.he2, defpackage.wa3
    public final ed1 getType() {
        ed1 ed1Var = this.l;
        if (ed1Var != null) {
            return ed1Var;
        }
        k0(4);
        throw null;
    }

    @Override // defpackage.mm
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        k0(8);
        throw null;
    }

    @Override // defpackage.mm
    public pd1 r() {
        return null;
    }

    @Override // defpackage.mm
    public pd1 z() {
        return null;
    }
}
