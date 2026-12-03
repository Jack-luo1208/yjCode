package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class l02 extends n00 implements ms0 {
    public boolean l;
    public final boolean m;
    public final pn1 n;
    public final r02 o;
    public final boolean p;
    public final int q;
    public u40 r;
    public ms0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l02(pn1 pn1Var, u40 u40Var, r02 r02Var, w6 w6Var, gp1 gp1Var, boolean z, boolean z2, boolean z3, int i, xt2 xt2Var) {
        super(r02Var.i(), w6Var, gp1Var, xt2Var);
        if (pn1Var == null) {
            k0(0);
            throw null;
        }
        if (u40Var == null) {
            k0(1);
            throw null;
        }
        if (w6Var == null) {
            k0(3);
            throw null;
        }
        if (xt2Var == null) {
            k0(5);
            throw null;
        }
        this.s = null;
        this.n = pn1Var;
        this.r = u40Var;
        this.o = r02Var;
        this.l = z;
        this.m = z2;
        this.p = z3;
        this.q = i;
    }

    public static /* synthetic */ void k0(int i) {
        String str;
        int i2;
        switch (i) {
            case BinaryTag.LIST /* 6 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case BinaryTag.MAP /* 7 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case BinaryTag.LIST /* 6 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                i2 = 2;
                break;
            case BinaryTag.MAP /* 7 */:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i) {
            case BinaryTag.LIST /* 6 */:
                objArr[1] = "getKind";
                break;
            case BinaryTag.MAP /* 7 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i) {
            case BinaryTag.LIST /* 6 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case BinaryTag.LIST /* 6 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                throw new IllegalStateException(format);
            case BinaryTag.MAP /* 7 */:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // defpackage.om
    public final int B() {
        int i = this.q;
        if (i != 0) {
            return i;
        }
        k0(6);
        throw null;
    }

    @Override // defpackage.mm
    public final boolean F() {
        return false;
    }

    @Override // defpackage.om
    public final om G(rn1 rn1Var, pn1 pn1Var, u40 u40Var) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    public final r02 I0() {
        r02 r02Var = this.o;
        if (r02Var != null) {
            return r02Var;
        }
        k0(13);
        throw null;
    }

    public final ArrayList J0(boolean z) {
        ArrayList arrayList = new ArrayList(0);
        for (r02 r02Var : I0().j()) {
            mm b = z ? r02Var.b() : r02Var.e();
            if (b != null) {
                arrayList.add(b);
            }
        }
        return arrayList;
    }

    @Override // defpackage.mm
    public final List K() {
        List K = I0().K();
        if (K != null) {
            return K;
        }
        k0(14);
        throw null;
    }

    @Override // defpackage.il1
    public final boolean O() {
        return false;
    }

    @Override // defpackage.ms0
    public final boolean T() {
        return false;
    }

    @Override // defpackage.om
    public final void V(Collection collection) {
        if (collection != null) {
            return;
        }
        k0(16);
        throw null;
    }

    @Override // defpackage.ms0
    public final boolean W() {
        return false;
    }

    @Override // defpackage.ms0
    public final boolean Y() {
        return false;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.ly2
    public final /* bridge */ /* synthetic */ m00 c(r73 r73Var) {
        c(r73Var);
        return this;
    }

    @Override // defpackage.ms0, defpackage.ly2
    public final ms0 c(r73 r73Var) {
        if (r73Var != null) {
            return this;
        }
        k0(7);
        throw null;
    }

    @Override // defpackage.mm
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        k0(9);
        throw null;
    }

    @Override // defpackage.o00, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = this.r;
        if (u40Var != null) {
            return u40Var;
        }
        k0(11);
        throw null;
    }

    @Override // defpackage.il1
    public final boolean isExternal() {
        return this.m;
    }

    @Override // defpackage.ms0
    public final boolean isInfix() {
        return false;
    }

    @Override // defpackage.ms0
    public final boolean isInline() {
        return this.p;
    }

    @Override // defpackage.ms0
    public final boolean isOperator() {
        return false;
    }

    @Override // defpackage.ms0
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.ms0
    public final ms0 o() {
        return this.s;
    }

    @Override // defpackage.mm
    public final Object p(j50 j50Var) {
        return null;
    }

    @Override // defpackage.mm
    public final pd1 r() {
        return I0().r();
    }

    @Override // defpackage.il1
    public final pn1 t() {
        pn1 pn1Var = this.n;
        if (pn1Var != null) {
            return pn1Var;
        }
        k0(10);
        throw null;
    }

    @Override // defpackage.mm
    public final pd1 z() {
        return I0().z();
    }
}
