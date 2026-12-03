package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x02 extends l02 {
    public eb3 t;
    public final x02 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x02(r02 r02Var, w6 w6Var, pn1 pn1Var, u40 u40Var, boolean z, boolean z2, boolean z3, int i, x02 x02Var, xt2 xt2Var) {
        super(pn1Var, u40Var, r02Var, w6Var, gp1.g("<set-" + r02Var.getName() + ">"), z, z2, z3, i, xt2Var);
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
        this.u = x02Var != null ? x02Var : this;
    }

    public static eb3 K0(x02 x02Var, ed1 ed1Var, w6 w6Var) {
        if (ed1Var == null) {
            k0(8);
            throw null;
        }
        if (w6Var != null) {
            return new eb3(x02Var, null, 0, w6Var, lu2.g, ed1Var, false, false, false, null, xt2.f);
        }
        k0(9);
        throw null;
    }

    public static /* synthetic */ void k0(int i) {
        String str;
        int i2;
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i) {
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "initialize";
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public final x02 a() {
        x02 x02Var = this.u;
        if (x02Var != null) {
            return x02Var;
        }
        k0(13);
        throw null;
    }

    @Override // defpackage.mm
    public final List f0() {
        eb3 eb3Var = this.t;
        if (eb3Var == null) {
            throw new IllegalStateException();
        }
        List singletonList = Collections.singletonList(eb3Var);
        if (singletonList != null) {
            return singletonList;
        }
        k0(11);
        throw null;
    }

    @Override // defpackage.mm
    public final ed1 getReturnType() {
        return t40.e(this).w();
    }

    @Override // defpackage.om, defpackage.mm
    public final Collection j() {
        return J0(false);
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return tw2Var.L(this, obj);
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                tw2Var.N(this, sb, "setter");
                return Unit.INSTANCE;
        }
    }
}
