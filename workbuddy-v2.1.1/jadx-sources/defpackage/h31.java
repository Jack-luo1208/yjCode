package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h31 extends bq implements g31 {
    public Boolean L;
    public Boolean M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h31(rn1 rn1Var, h31 h31Var, w6 w6Var, boolean z, int i, xt2 xt2Var) {
        super(rn1Var, h31Var, w6Var, z, i, xt2Var);
        if (rn1Var == null) {
            k0(0);
            throw null;
        }
        if (w6Var == null) {
            k0(1);
            throw null;
        }
        if (i == 0) {
            k0(2);
            throw null;
        }
        if (xt2Var == null) {
            k0(3);
            throw null;
        }
        this.L = null;
        this.M = null;
    }

    public static h31 Z0(rn1 rn1Var, w6 w6Var, boolean z, rk2 rk2Var) {
        if (rn1Var != null) {
            return new h31(rn1Var, null, w6Var, z, 1, rk2Var);
        }
        k0(4);
        throw null;
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 11 || i == 18) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.DOUBLE /* 5 */:
            case 9:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case BinaryTag.LIST /* 6 */:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case BinaryTag.MAP /* 7 */:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "createJavaConstructor";
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 11 && i != 18) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.os0, defpackage.mm
    public final boolean F() {
        return this.M.booleanValue();
    }

    @Override // defpackage.bq, defpackage.os0
    public final /* bridge */ /* synthetic */ os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        return a1(k00Var, ms0Var, i, w6Var, xt2Var);
    }

    @Override // defpackage.os0
    public final void Q0(boolean z) {
        this.L = Boolean.valueOf(z);
    }

    @Override // defpackage.os0
    public final void R0(boolean z) {
        this.M = Boolean.valueOf(z);
    }

    @Override // defpackage.bq
    /* renamed from: T0 */
    public final /* bridge */ /* synthetic */ bq K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        return a1(k00Var, ms0Var, i, w6Var, xt2Var);
    }

    public final h31 a1(k00 k00Var, ms0 ms0Var, int i, w6 w6Var, xt2 xt2Var) {
        if (k00Var == null) {
            k0(7);
            throw null;
        }
        if (i == 0) {
            k0(8);
            throw null;
        }
        if (w6Var == null) {
            k0(9);
            throw null;
        }
        if (xt2Var == null) {
            k0(10);
            throw null;
        }
        if (i != 1 && i != 4) {
            StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
            sb.append(this);
            sb.append("\nnewOwner: ");
            sb.append(k00Var);
            String y = st2.y(i);
            sb.append("\nkind: ");
            sb.append(y);
            throw new IllegalStateException(sb.toString());
        }
        rn1 rn1Var = (rn1) k00Var;
        h31 h31Var = (h31) ms0Var;
        if (i == 0) {
            k0(13);
            throw null;
        }
        h31 h31Var2 = new h31(rn1Var, h31Var, w6Var, this.K, i, xt2Var);
        Boolean bool = this.L;
        bool.getClass();
        h31Var2.L = bool;
        Boolean bool2 = this.M;
        bool2.getClass();
        h31Var2.M = bool2;
        return h31Var2;
    }

    @Override // defpackage.g31
    public final g31 j0(ed1 ed1Var, ArrayList arrayList, ed1 ed1Var2, Pair pair) {
        h31 a1 = a1(i(), null, B(), getAnnotations(), d());
        a1.N0(ed1Var == null ? null : n20.u(a1, ed1Var, js1.j), this.q, zc0.h, getTypeParameters(), zk2.d(arrayList, f0(), a1), ed1Var2, t(), getVisibility());
        if (pair != null) {
            a1.P0((j50) pair.h, pair.i);
        }
        return a1;
    }
}
