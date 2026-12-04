package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u02 extends l02 {
    public ed1 t;
    public final u02 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(r02 r02Var, w6 w6Var, pn1 pn1Var, u40 u40Var, boolean z, boolean z2, boolean z3, int i, u02 u02Var, xt2 xt2Var) {
        super(pn1Var, u40Var, r02Var, w6Var, gp1.g("<get-" + r02Var.getName() + ">"), z, z2, z3, i, xt2Var);
        if (w6Var == null) {
            k0(1);
            throw null;
        }
        if (pn1Var == null) {
            k0(2);
            throw null;
        }
        if (u40Var == null) {
            k0(3);
            throw null;
        }
        if (i == 0) {
            k0(4);
            throw null;
        }
        if (xt2Var == null) {
            k0(5);
            throw null;
        }
        this.u = u02Var != null ? u02Var : this;
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 6 || i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 6 || i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i == 7) {
            objArr[1] = "getValueParameters";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 6 && i != 7 && i != 8) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 6 && i != 7 && i != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public final u02 a() {
        u02 u02Var = this.u;
        if (u02Var != null) {
            return u02Var;
        }
        k0(8);
        throw null;
    }

    public final void L0(ed1 ed1Var) {
        if (ed1Var == null) {
            ed1Var = I0().getType();
        }
        this.t = ed1Var;
    }

    @Override // defpackage.mm
    public final List f0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        k0(7);
        throw null;
    }

    @Override // defpackage.mm
    public final ed1 getReturnType() {
        return this.t;
    }

    @Override // defpackage.om, defpackage.mm
    public final Collection j() {
        return J0(true);
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return tw2Var.L(this, obj);
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                tw2Var.N(this, sb, "getter");
                return Unit.INSTANCE;
        }
    }
}
