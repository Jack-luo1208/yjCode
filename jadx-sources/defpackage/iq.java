package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class iq extends gq {
    public final pn1 n;
    public final nq o;
    public final tq p;
    public sl1 q;
    public Set r;
    public bq s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq(k00 k00Var, gp1 gp1Var, pn1 pn1Var, nq nqVar, List list, sh1 sh1Var) {
        super(sh1Var, k00Var, gp1Var, xt2.f);
        if (k00Var == null) {
            u0(0);
            throw null;
        }
        if (gp1Var == null) {
            u0(1);
            throw null;
        }
        if (sh1Var == null) {
            u0(6);
            throw null;
        }
        this.n = pn1Var;
        this.o = nqVar;
        this.p = new tq(this, Collections.EMPTY_LIST, list, sh1Var);
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "storageManager";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 12:
            default:
                throw new IllegalArgumentException(format);
        }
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
        Set set = this.r;
        if (set != null) {
            return set;
        }
        u0(11);
        throw null;
    }

    @Override // defpackage.rn1, defpackage.dr
    public final List g0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(18);
        throw null;
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        return js1.j;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = v40.e;
        if (u40Var != null) {
            return u40Var;
        }
        u0(17);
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
        nq nqVar = this.o;
        if (nqVar != null) {
            return nqVar;
        }
        u0(15);
        throw null;
    }

    @Override // defpackage.rn1
    public final sl1 n0(kd1 kd1Var) {
        sl1 sl1Var = this.q;
        if (sl1Var != null) {
            return sl1Var;
        }
        u0(13);
        throw null;
    }

    @Override // defpackage.rn1
    public final bq o0() {
        return this.s;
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
        tq tqVar = this.p;
        if (tqVar != null) {
            return tqVar;
        }
        u0(10);
        throw null;
    }

    @Override // defpackage.rn1
    public final boolean s0() {
        return false;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final pn1 t() {
        pn1 pn1Var = this.n;
        if (pn1Var != null) {
            return pn1Var;
        }
        u0(16);
        throw null;
    }

    @Override // defpackage.rn1
    public final boolean t0() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    public final void w0(sl1 sl1Var, Set set, bq bqVar) {
        this.q = sl1Var;
        this.r = set;
        this.s = bqVar;
    }
}
