package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i73 extends f1 {
    public final ArrayList r;
    public boolean s;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i73(defpackage.k00 r11, defpackage.w6 r12, boolean r13, defpackage.ib3 r14, defpackage.gp1 r15, int r16, defpackage.sh1 r17) {
        /*
            r10 = this;
            is1 r8 = defpackage.is1.t
            r9 = 0
            if (r11 == 0) goto L3e
            if (r12 == 0) goto L38
            if (r14 == 0) goto L32
            if (r15 == 0) goto L2c
            if (r17 == 0) goto L26
            r0 = r10
            r2 = r11
            r3 = r12
            r6 = r13
            r5 = r14
            r4 = r15
            r7 = r16
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 1
            r11.<init>(r12)
            r10.r = r11
            r11 = 0
            r10.s = r11
            return
        L26:
            r10 = 25
            k0(r10)
            throw r9
        L2c:
            r10 = 22
            k0(r10)
            throw r9
        L32:
            r10 = 21
            k0(r10)
            throw r9
        L38:
            r10 = 20
            k0(r10)
            throw r9
        L3e:
            r10 = 19
            k0(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i73.<init>(k00, w6, boolean, ib3, gp1, int, sh1):void");
    }

    public static i73 K0(k00 k00Var, w6 w6Var, boolean z, ib3 ib3Var, gp1 gp1Var, int i, sh1 sh1Var) {
        if (k00Var == null) {
            k0(6);
            throw null;
        }
        if (w6Var == null) {
            k0(7);
            throw null;
        }
        if (ib3Var == null) {
            k0(8);
            throw null;
        }
        if (gp1Var == null) {
            k0(9);
            throw null;
        }
        if (sh1Var != null) {
            return new i73(k00Var, w6Var, z, ib3Var, gp1Var, i, sh1Var);
        }
        k0(11);
        throw null;
    }

    public static i73 L0(o oVar, ib3 ib3Var, gp1 gp1Var, int i, sh1 sh1Var) {
        v6 v6Var = js1.j;
        if (sh1Var == null) {
            k0(4);
            throw null;
        }
        i73 K0 = K0(oVar, v6Var, false, ib3Var, gp1Var, i, sh1Var);
        ks2 o = t40.e(oVar).o();
        if (K0.s) {
            w82.r("Type parameter descriptor is already initialized: ".concat(K0.M0()));
            return null;
        }
        if (!pa3.S(o)) {
            K0.r.add(o);
        }
        if (K0.s) {
            w82.r("Type parameter descriptor is already initialized: ".concat(K0.M0()));
            return null;
        }
        K0.s = true;
        return K0;
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 28) ? 2 : 3];
        switch (i) {
            case 1:
            case BinaryTag.MAP /* 7 */:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case BinaryTag.LIST /* 6 */:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case 28:
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 5 && i != 28) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.f1
    public final List J0() {
        if (!this.s) {
            w82.r("Type parameter descriptor is not initialized: ".concat(M0()));
            return null;
        }
        ArrayList arrayList = this.r;
        if (arrayList != null) {
            return arrayList;
        }
        k0(28);
        throw null;
    }

    public final String M0() {
        return getName() + " declared in " + r40.g(i());
    }
}
