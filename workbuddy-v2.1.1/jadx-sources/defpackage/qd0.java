package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qd0 extends gq {
    public final tq n;
    public final pd0 o;
    public final xs1 p;
    public final w6 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd0(sh1 sh1Var, rn1 rn1Var, ks2 ks2Var, gp1 gp1Var, xs1 xs1Var, w6 w6Var, xt2 xt2Var) {
        super(sh1Var, rn1Var, gp1Var, xt2Var);
        if (sh1Var == null) {
            u0(6);
            throw null;
        }
        if (rn1Var == null) {
            u0(7);
            throw null;
        }
        if (ks2Var == null) {
            u0(8);
            throw null;
        }
        if (gp1Var == null) {
            u0(9);
            throw null;
        }
        if (xs1Var == null) {
            u0(10);
            throw null;
        }
        this.q = w6Var;
        this.n = new tq(this, Collections.EMPTY_LIST, Collections.singleton(ks2Var), sh1Var);
        this.o = new pd0(this, sh1Var);
        this.p = xs1Var;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case 12:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
            default:
                objArr[0] = "storageManager";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static qd0 w0(sh1 sh1Var, rn1 rn1Var, gp1 gp1Var, qh1 qh1Var, w6 w6Var, xt2 xt2Var) {
        if (sh1Var == null) {
            u0(0);
            throw null;
        }
        if (rn1Var == null) {
            u0(1);
            throw null;
        }
        if (gp1Var == null) {
            u0(2);
            throw null;
        }
        if (qh1Var != null) {
            return new qd0(sh1Var, rn1Var, rn1Var.J(), gp1Var, qh1Var, w6Var, xt2Var);
        }
        u0(3);
        throw null;
    }

    @Override // defpackage.il1
    public final boolean O() {
        return false;
    }

    @Override // defpackage.dr
    public final boolean P() {
        return false;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.rn1
    public final Collection g() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(16);
        throw null;
    }

    @Override // defpackage.rn1, defpackage.dr
    public final List g0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(22);
        throw null;
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        w6 w6Var = this.q;
        if (w6Var != null) {
            return w6Var;
        }
        u0(21);
        throw null;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = v40.e;
        if (u40Var != null) {
            return u40Var;
        }
        u0(20);
        throw null;
    }

    @Override // defpackage.rn1
    public final sl1 h0() {
        return rl1.b;
    }

    @Override // defpackage.rn1
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.rn1
    public final nq m() {
        return nq.k;
    }

    @Override // defpackage.rn1
    public final sl1 n0(kd1 kd1Var) {
        pd0 pd0Var = this.o;
        if (pd0Var != null) {
            return pd0Var;
        }
        u0(14);
        throw null;
    }

    @Override // defpackage.rn1
    public final bq o0() {
        return null;
    }

    @Override // defpackage.rn1
    public final va3 p0() {
        return null;
    }

    @Override // defpackage.rn1
    public final boolean q0() {
        return false;
    }

    @Override // defpackage.rn1
    public final boolean r0() {
        return false;
    }

    @Override // defpackage.cr
    public final k63 s() {
        tq tqVar = this.n;
        if (tqVar != null) {
            return tqVar;
        }
        u0(17);
        throw null;
    }

    @Override // defpackage.rn1
    public final boolean s0() {
        return false;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final pn1 t() {
        return pn1.i;
    }

    @Override // defpackage.rn1
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }
}
