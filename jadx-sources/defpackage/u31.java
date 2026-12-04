package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class u31 extends t02 implements g31 {
    public final boolean H;
    public final Pair I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u31(k00 k00Var, w6 w6Var, pn1 pn1Var, u40 u40Var, boolean z, gp1 gp1Var, xt2 xt2Var, r02 r02Var, int i, boolean z2, Pair pair) {
        super(k00Var, r02Var, w6Var, pn1Var, u40Var, z, gp1Var, i, xt2Var, false, false, false, false, false);
        if (k00Var == null) {
            k0(0);
            throw null;
        }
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
        if (gp1Var == null) {
            k0(4);
            throw null;
        }
        if (xt2Var == null) {
            k0(5);
            throw null;
        }
        if (i == 0) {
            k0(6);
            throw null;
        }
        this.H = z2;
        this.I = pair;
    }

    public static u31 Q0(k00 k00Var, sd1 sd1Var, u40 u40Var, boolean z, gp1 gp1Var, rk2 rk2Var, boolean z2) {
        if (k00Var == null) {
            k0(7);
            throw null;
        }
        if (gp1Var != null) {
            return new u31(k00Var, sd1Var, pn1.i, u40Var, z, gp1Var, rk2Var, null, 1, z2, null);
        }
        k0(11);
        throw null;
    }

    public static /* synthetic */ void k0(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 21 ? 3 : 2];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
            case 16:
                objArr[0] = "kind";
                break;
            case BinaryTag.MAP /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 21) {
            throw new IllegalStateException(format);
        }
    }

    @Override // defpackage.gb3, defpackage.mm
    public final boolean F() {
        return false;
    }

    @Override // defpackage.t02
    public final t02 K0(k00 k00Var, pn1 pn1Var, u40 u40Var, r02 r02Var, int i, gp1 gp1Var) {
        if (k00Var == null) {
            k0(13);
            throw null;
        }
        if (pn1Var == null) {
            k0(14);
            throw null;
        }
        if (u40Var == null) {
            k0(15);
            throw null;
        }
        if (i == 0) {
            k0(16);
            throw null;
        }
        if (gp1Var == null) {
            k0(17);
            throw null;
        }
        return new u31(k00Var, getAnnotations(), pn1Var, u40Var, this.m, gp1Var, xt2.f, r02Var, i, this.H, this.I);
    }

    @Override // defpackage.t02
    public final void O0(ed1 ed1Var) {
    }

    @Override // defpackage.g31
    public final g31 j0(ed1 ed1Var, ArrayList arrayList, ed1 ed1Var2, Pair pair) {
        ed1 ed1Var3;
        u02 u02Var;
        x02 x02Var;
        r02 a = a() == this ? null : a();
        u31 u31Var = new u31(i(), getAnnotations(), t(), getVisibility(), this.m, getName(), d(), a, B(), this.H, pair);
        u02 u02Var2 = this.D;
        if (u02Var2 != null) {
            u02 u02Var3 = new u02(u31Var, u02Var2.getAnnotations(), u02Var2.t(), u02Var2.getVisibility(), u02Var2.l, u02Var2.m, u02Var2.p, B(), a == null ? null : a.b(), u02Var2.d());
            u02Var3.s = u02Var2.s;
            ed1Var3 = ed1Var2;
            u02Var3.t = ed1Var3;
            u02Var = u02Var3;
        } else {
            ed1Var3 = ed1Var2;
            u02Var = null;
        }
        x02 x02Var2 = this.E;
        if (x02Var2 != null) {
            x02Var = new x02(u31Var, x02Var2.getAnnotations(), x02Var2.t(), x02Var2.getVisibility(), x02Var2.l, x02Var2.m, x02Var2.p, B(), a == null ? null : a.e(), x02Var2.d());
            x02Var.s = x02Var.s;
            eb3 eb3Var = (eb3) x02Var2.f0().get(0);
            if (eb3Var == null) {
                x02.k0(6);
                throw null;
            }
            x02Var.t = eb3Var;
        } else {
            x02Var = null;
        }
        u31Var.M0(u02Var, x02Var, this.F, this.G);
        jr0 jr0Var = this.o;
        if (jr0Var != null) {
            u31Var.N0(this.n, jr0Var);
        }
        u31Var.V(j());
        u31Var.P0(ed1Var3, getTypeParameters(), this.A, ed1Var != null ? n20.u(this, ed1Var, js1.j) : null, zc0.h);
        return u31Var;
    }

    @Override // defpackage.t02, defpackage.mm
    public final Object p(j50 j50Var) {
        Pair pair = this.I;
        if (pair == null || !((j50) pair.h).equals(j50Var)) {
            return null;
        }
        return pair.i;
    }

    @Override // defpackage.t02, defpackage.fb3
    public final boolean v() {
        ed1 type = getType();
        if (!this.H) {
            return false;
        }
        type.getClass();
        if (((!vc1.F(type) && !ca3.a(type)) || u73.e(type)) && !vc1.G(type)) {
            return false;
        }
        y6 y6Var = x63.a;
        xo0 xo0Var = i51.p;
        xo0Var.getClass();
        return !ir0.I(type, xo0Var) || vc1.G(type);
    }
}
