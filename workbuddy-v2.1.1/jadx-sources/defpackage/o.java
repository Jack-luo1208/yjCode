package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class o extends rn1 {
    public final gp1 h;
    public final qh1 i;
    public final qh1 j;
    public final qh1 k;

    public o(sh1 sh1Var, gp1 gp1Var) {
        int i = 0;
        if (sh1Var == null) {
            u0(0);
            throw null;
        }
        int i2 = 1;
        if (gp1Var == null) {
            u0(1);
            throw null;
        }
        this.h = gp1Var;
        this.i = new qh1(sh1Var, new n(this, i));
        this.j = new qh1(sh1Var, new n(this, i2));
        this.k = new qh1(sh1Var, new n(this, 2));
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case BinaryTag.MAP /* 7 */:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i == 9 || i == 12 || i == 14 || i == 16) {
            objArr[1] = "getMemberScope";
        } else if (i == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i == 19) {
            objArr[1] = "substitute";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i) {
            case 2:
            case 3:
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 10:
            case 11:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 9 && i != 12 && i != 14 && i != 16 && i != 17 && i != 19 && i != 20) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.rn1, defpackage.cr
    public final ks2 J() {
        ks2 ks2Var = (ks2) this.i.invoke();
        if (ks2Var != null) {
            return ks2Var;
        }
        u0(20);
        throw null;
    }

    @Override // defpackage.rn1
    public final sl1 L(p73 p73Var) {
        t40.h(r40.d(this));
        sl1 d0 = d0(p73Var, kd1.a);
        if (d0 != null) {
            return d0;
        }
        u0(16);
        throw null;
    }

    @Override // defpackage.rn1, defpackage.k00
    public final cr a() {
        return this;
    }

    @Override // defpackage.rn1, defpackage.k00
    public final k00 a() {
        return this;
    }

    @Override // defpackage.rn1
    public sl1 d0(p73 p73Var, kd1 kd1Var) {
        if (!p73Var.e()) {
            return new my2(n0(kd1Var), new r73(p73Var));
        }
        sl1 n0 = n0(kd1Var);
        if (n0 != null) {
            return n0;
        }
        u0(12);
        throw null;
    }

    @Override // defpackage.rn1
    /* renamed from: e0 */
    public final rn1 a() {
        return this;
    }

    @Override // defpackage.k00
    public final gp1 getName() {
        gp1 gp1Var = this.h;
        if (gp1Var != null) {
            return gp1Var;
        }
        u0(2);
        throw null;
    }

    @Override // defpackage.rn1
    public List k() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(6);
        throw null;
    }

    @Override // defpackage.rn1
    public final pd1 k0() {
        pd1 pd1Var = (pd1) this.k.invoke();
        if (pd1Var != null) {
            return pd1Var;
        }
        u0(5);
        throw null;
    }

    @Override // defpackage.rn1
    public sl1 l0() {
        sl1 sl1Var = (sl1) this.j.invoke();
        if (sl1Var != null) {
            return sl1Var;
        }
        u0(4);
        throw null;
    }

    @Override // defpackage.rn1
    public sl1 m0() {
        t40.h(r40.d(this));
        sl1 n0 = n0(kd1.a);
        if (n0 != null) {
            return n0;
        }
        u0(17);
        throw null;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        return tw2Var.J(this, obj);
    }

    @Override // defpackage.ly2
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public rn1 c(r73 r73Var) {
        if (r73Var != null) {
            return r73Var.a.e() ? this : new we1(this, r73Var);
        }
        u0(18);
        throw null;
    }
}
