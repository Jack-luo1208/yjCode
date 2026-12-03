package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r31 extends gs2 implements g31 {
    public static final j50 M = new j50();
    public static final j50 N = new j50();
    public int K;
    public final boolean L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r31(k00 k00Var, gs2 gs2Var, w6 w6Var, gp1 gp1Var, int i, xt2 xt2Var, boolean z) {
        super(k00Var, gs2Var, w6Var, gp1Var, i, xt2Var);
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
        this.K = 0;
        this.L = z;
    }

    public static r31 X0(k00 k00Var, sd1 sd1Var, gp1 gp1Var, rk2 rk2Var, boolean z) {
        if (k00Var == null) {
            k0(5);
            throw null;
        }
        if (gp1Var != null) {
            return new r31(k00Var, null, sd1Var, gp1Var, 1, rk2Var, z);
        }
        k0(7);
        throw null;
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.LIST /* 6 */:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "name";
                break;
            case 3:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.os0, defpackage.mm
    public final boolean F() {
        return st2.a(this.K);
    }

    @Override // defpackage.gs2, defpackage.os0
    public final os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        if (k00Var == null) {
            k0(14);
            throw null;
        }
        if (i == 0) {
            k0(15);
            throw null;
        }
        if (w6Var == null) {
            k0(16);
            throw null;
        }
        gs2 gs2Var = (gs2) ms0Var;
        if (gp1Var == null) {
            gp1Var = getName();
        }
        r31 r31Var = new r31(k00Var, gs2Var, w6Var, gp1Var, i, xt2Var, this.L);
        int i2 = this.K;
        boolean z = false;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw null;
                    }
                }
            }
            z = true;
        }
        r31Var.Y0(z, st2.a(i2));
        return r31Var;
    }

    @Override // defpackage.gs2
    public final gs2 W0(pd1 pd1Var, pd1 pd1Var2, List list, List list2, List list3, ed1 ed1Var, pn1 pn1Var, u40 u40Var, Map map) {
        bp bpVar;
        if (list == null) {
            k0(9);
            throw null;
        }
        if (list2 == null) {
            k0(10);
            throw null;
        }
        if (list3 == null) {
            k0(11);
            throw null;
        }
        if (u40Var == null) {
            k0(12);
            throw null;
        }
        super.W0(pd1Var, pd1Var2, list, list2, list3, ed1Var, pn1Var, u40Var, map);
        for (ep epVar : yu1.a) {
            gh2 gh2Var = epVar.b;
            gp1 gp1Var = epVar.a;
            if (gp1Var == null || a21.h(getName(), gp1Var)) {
                if (gh2Var != null) {
                    String b = getName().b();
                    b.getClass();
                    if (!gh2Var.b(b)) {
                        continue;
                    }
                }
                Collection collection = epVar.c;
                if (collection == null || collection.contains(getName())) {
                    ap[] apVarArr = epVar.e;
                    int length = apVarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            bpVar = ((String) epVar.d.invoke(this)) != null ? new bp(false) : bp.c;
                        } else {
                            if (apVarArr[i].d(this) != null) {
                                bpVar = new bp(false);
                                break;
                            }
                            i++;
                        }
                    }
                    this.t = bpVar.a;
                    return this;
                }
            }
        }
        bpVar = bp.b;
        this.t = bpVar.a;
        return this;
    }

    public final void Y0(boolean z, boolean z2) {
        this.K = z ? z2 ? 4 : 2 : z2 ? 3 : 1;
    }

    @Override // defpackage.g31
    public final g31 j0(ed1 ed1Var, ArrayList arrayList, ed1 ed1Var2, Pair pair) {
        ArrayList d = zk2.d(arrayList, f0(), this);
        pd1 u = ed1Var == null ? null : n20.u(this, ed1Var, js1.j);
        ns0 O0 = O0(r73.b);
        O0.n = d;
        O0.r = ed1Var2;
        O0.p = u;
        O0.w = true;
        O0.v = true;
        r31 r31Var = (r31) O0.E.L0(O0);
        if (pair != null) {
            r31Var.P0((j50) pair.h, pair.i);
        }
        if (r31Var != null) {
            return r31Var;
        }
        k0(21);
        throw null;
    }
}
