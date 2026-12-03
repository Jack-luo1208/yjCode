package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class gs2 extends os0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs2(k00 k00Var, gs2 gs2Var, w6 w6Var, gp1 gp1Var, int i, xt2 xt2Var) {
        super(i, w6Var, k00Var, gs2Var, gp1Var, xt2Var);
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
        if (i == 0) {
            k0(3);
            throw null;
        }
        if (xt2Var != null) {
        } else {
            k0(4);
            throw null;
        }
    }

    public static gs2 T0(rn1 rn1Var, gp1 gp1Var, int i, xt2 xt2Var) {
        v6 v6Var = js1.j;
        if (rn1Var == null) {
            k0(5);
            throw null;
        }
        if (gp1Var == null) {
            k0(7);
            throw null;
        }
        if (i == 0) {
            k0(8);
            throw null;
        }
        if (xt2Var != null) {
            return new gs2(rn1Var, null, v6Var, gp1Var, i, xt2Var);
        }
        k0(9);
        throw null;
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.LIST /* 6 */:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 18 || i == 23) {
            objArr[1] = "initialize";
        } else if (i == 24) {
            objArr[1] = "getOriginal";
        } else if (i == 29) {
            objArr[1] = "copy";
        } else if (i != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 23 && i != 24 && i != 29 && i != 30) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.os0
    public os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        if (k00Var == null) {
            k0(25);
            throw null;
        }
        if (i == 0) {
            k0(26);
            throw null;
        }
        if (w6Var == null) {
            k0(27);
            throw null;
        }
        gs2 gs2Var = (gs2) ms0Var;
        if (gp1Var == null) {
            gp1Var = getName();
        }
        return new gs2(k00Var, gs2Var, w6Var, gp1Var, i, xt2Var);
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    /* renamed from: U0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final gs2 a() {
        gs2 gs2Var = (gs2) super.a();
        if (gs2Var != null) {
            return gs2Var;
        }
        k0(24);
        throw null;
    }

    @Override // defpackage.os0
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final gs2 N0(pd1 pd1Var, pd1 pd1Var2, List list, List list2, List list3, ed1 ed1Var, pn1 pn1Var, u40 u40Var) {
        if (list == null) {
            k0(14);
            throw null;
        }
        if (list2 == null) {
            k0(15);
            throw null;
        }
        if (list3 == null) {
            k0(16);
            throw null;
        }
        if (u40Var != null) {
            return W0(pd1Var, pd1Var2, list, list2, list3, ed1Var, pn1Var, u40Var, null);
        }
        k0(17);
        throw null;
    }

    public gs2 W0(pd1 pd1Var, pd1 pd1Var2, List list, List list2, List list3, ed1 ed1Var, pn1 pn1Var, u40 u40Var, Map map) {
        if (list == null) {
            k0(19);
            throw null;
        }
        if (list2 == null) {
            k0(20);
            throw null;
        }
        if (list3 == null) {
            k0(21);
            throw null;
        }
        if (u40Var == null) {
            k0(22);
            throw null;
        }
        super.N0(pd1Var, pd1Var2, list, list2, list3, ed1Var, pn1Var, u40Var);
        if (map != null && !map.isEmpty()) {
            this.J = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // defpackage.os0, defpackage.ms0
    public ls0 Z() {
        return O0(r73.b);
    }
}
