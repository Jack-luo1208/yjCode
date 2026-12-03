package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pd1 extends l00 implements nw1 {
    public final /* synthetic */ int j = 1;
    public final k00 k;
    public final he2 l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pd1(k00 k00Var, o0 o0Var, w6 w6Var) {
        this(k00Var, o0Var, w6Var, lu2.d);
        if (k00Var == null) {
            l0(0);
            throw null;
        }
        if (w6Var != null) {
        } else {
            l0(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd1(k00 k00Var, o0 o0Var, w6 w6Var, gp1 gp1Var) {
        super(w6Var, gp1Var);
        if (k00Var == null) {
            l0(3);
            throw null;
        }
        if (w6Var == null) {
            l0(5);
            throw null;
        }
        if (gp1Var == null) {
            l0(6);
            throw null;
        }
        this.k = k00Var;
        this.l = o0Var;
    }

    public pd1(rn1 rn1Var) {
        super(js1.j, lu2.d);
        this.k = rn1Var;
        this.l = new jz0(rn1Var);
    }

    public static /* synthetic */ void H0(int i) {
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
            case 11:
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
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[1] = "getTypeParameters";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[1] = "getType";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i == 1) {
            objArr[1] = "getValue";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i != 1 && i != 2) {
            if (i != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static /* synthetic */ void l0(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "name";
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.mm
    public final boolean F() {
        return false;
    }

    public final he2 I0() {
        int i = this.j;
        he2 he2Var = this.l;
        switch (i) {
            case 0:
                jz0 jz0Var = (jz0) he2Var;
                if (jz0Var != null) {
                    return jz0Var;
                }
                k0(1);
                throw null;
            default:
                o0 o0Var = (o0) he2Var;
                if (o0Var != null) {
                    return o0Var;
                }
                l0(7);
                throw null;
        }
    }

    @Override // defpackage.ly2
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public final pd1 c(r73 r73Var) {
        if (r73Var == null) {
            H0(3);
            throw null;
        }
        if (!r73Var.a.e()) {
            ed1 h = i() instanceof rn1 ? r73Var.h(getType(), ib3.l) : r73Var.h(getType(), ib3.j);
            if (h == null) {
                return null;
            }
            if (h != getType()) {
                return new pd1(i(), new e53(h), getAnnotations());
            }
        }
        return this;
    }

    @Override // defpackage.l00, defpackage.k00
    public final k00 a() {
        return this;
    }

    @Override // defpackage.l00, defpackage.k00
    public final mm a() {
        return this;
    }

    @Override // defpackage.m00
    public final xt2 d() {
        return xt2.f;
    }

    @Override // defpackage.mm
    public final List f0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        H0(7);
        throw null;
    }

    @Override // defpackage.mm
    public final ed1 getReturnType() {
        return getType();
    }

    @Override // defpackage.o0, defpackage.he2, defpackage.wa3
    public final ed1 getType() {
        ed1 type = I0().getType();
        if (type != null) {
            return type;
        }
        H0(6);
        throw null;
    }

    @Override // defpackage.mm
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        H0(5);
        throw null;
    }

    @Override // defpackage.o00, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = v40.f;
        if (u40Var != null) {
            return u40Var;
        }
        H0(9);
        throw null;
    }

    @Override // defpackage.k00
    public final k00 i() {
        int i = this.j;
        k00 k00Var = this.k;
        switch (i) {
            case 0:
                rn1 rn1Var = (rn1) k00Var;
                if (rn1Var != null) {
                    return rn1Var;
                }
                k0(2);
                throw null;
            default:
                if (k00Var != null) {
                    return k00Var;
                }
                l0(8);
                throw null;
        }
    }

    @Override // defpackage.mm
    public final Collection j() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        H0(8);
        throw null;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                sb.append(getName());
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.mm
    public final pd1 r() {
        return null;
    }

    @Override // defpackage.l00
    public String toString() {
        switch (this.j) {
            case 0:
                return "class " + ((rn1) this.k).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.mm
    public final pd1 z() {
        return null;
    }
}
