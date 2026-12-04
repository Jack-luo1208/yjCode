package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ns0 implements ls0 {
    public boolean A;
    public final LinkedHashMap B;
    public Boolean C;
    public boolean D;
    public final /* synthetic */ os0 E;
    public p73 h;
    public k00 i;
    public pn1 j;
    public u40 k;
    public ms0 l;
    public int m;
    public List n;
    public final List o;
    public pd1 p;
    public pd1 q;
    public ed1 r;
    public gp1 s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public zc0 y;
    public w6 z;

    public ns0(os0 os0Var, p73 p73Var, k00 k00Var, pn1 pn1Var, u40 u40Var, int i, List list, List list2, pd1 pd1Var, ed1 ed1Var) {
        if (p73Var == null) {
            b(0);
            throw null;
        }
        if (k00Var == null) {
            b(1);
            throw null;
        }
        if (pn1Var == null) {
            b(2);
            throw null;
        }
        if (u40Var == null) {
            b(3);
            throw null;
        }
        if (i == 0) {
            b(4);
            throw null;
        }
        if (list == null) {
            b(5);
            throw null;
        }
        if (list2 == null) {
            b(6);
            throw null;
        }
        if (ed1Var == null) {
            b(7);
            throw null;
        }
        this.E = os0Var;
        this.l = null;
        this.q = os0Var.q;
        this.t = true;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = os0Var.z;
        this.y = null;
        this.z = null;
        this.A = os0Var.A;
        this.B = new LinkedHashMap();
        this.C = null;
        this.D = false;
        this.h = p73Var;
        this.i = k00Var;
        this.j = pn1Var;
        this.k = u40Var;
        this.m = i;
        this.n = list;
        this.o = list2;
        this.p = pd1Var;
        this.r = ed1Var;
        this.s = null;
    }

    public static /* synthetic */ void b(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 11:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 11:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i2 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "newContextReceiverParameters";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 11:
            case 13:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(format);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // defpackage.ls0
    public final ls0 A() {
        this.B.put(r31.N, Boolean.TRUE);
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 B() {
        this.A = true;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 C(w6 w6Var) {
        if (w6Var != null) {
            this.z = w6Var;
            return this;
        }
        b(35);
        throw null;
    }

    @Override // defpackage.ls0
    public final ls0 D() {
        this.u = true;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 a(u40 u40Var) {
        if (u40Var != null) {
            this.k = u40Var;
            return this;
        }
        b(12);
        throw null;
    }

    @Override // defpackage.ls0
    public final ms0 build() {
        return this.E.L0(this);
    }

    @Override // defpackage.ls0
    public final ls0 d() {
        this.t = false;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 f(List list) {
        this.n = list;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 g(pn1 pn1Var) {
        if (pn1Var != null) {
            this.j = pn1Var;
            return this;
        }
        b(10);
        throw null;
    }

    @Override // defpackage.ls0
    public final ls0 i() {
        this.y = zc0.h;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 k(ed1 ed1Var) {
        if (ed1Var != null) {
            this.r = ed1Var;
            return this;
        }
        b(23);
        throw null;
    }

    @Override // defpackage.ls0
    public final ls0 m() {
        this.x = true;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 n(k00 k00Var) {
        if (k00Var != null) {
            this.i = k00Var;
            return this;
        }
        b(8);
        throw null;
    }

    @Override // defpackage.ls0
    public final ls0 q(int i) {
        if (i != 0) {
            this.m = i;
            return this;
        }
        b(14);
        throw null;
    }

    @Override // defpackage.ls0
    public final ls0 r(pd1 pd1Var) {
        this.q = pd1Var;
        return this;
    }

    @Override // defpackage.ls0
    public final ls0 t(gp1 gp1Var) {
        if (gp1Var != null) {
            this.s = gp1Var;
            return this;
        }
        b(17);
        throw null;
    }

    @Override // defpackage.ls0
    public final ls0 u() {
        this.v = true;
        return this;
    }
}
