package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class r40 {
    public static final /* synthetic */ int a = 0;

    static {
        new xo0("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case 8:
            case 11:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 60:
            case bq1.t /* 63 */:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 45:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case WorkletsWebSocket.DEFAULT_PORT /* 80 */:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = "scope";
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case bq1.t /* 63 */:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case WorkletsWebSocket.DEFAULT_PORT /* 80 */:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 4:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static void b(mm mmVar, LinkedHashSet linkedHashSet) {
        if (mmVar == null) {
            a(72);
            throw null;
        }
        if (linkedHashSet.contains(mmVar)) {
            return;
        }
        Iterator it = mmVar.a().j().iterator();
        while (it.hasNext()) {
            mm a2 = ((mm) it.next()).a();
            b(a2, linkedHashSet);
            linkedHashSet.add(a2);
        }
    }

    public static rn1 c(ed1 ed1Var) {
        if (ed1Var == null) {
            a(45);
            throw null;
        }
        k63 h0 = ed1Var.h0();
        if (h0 == null) {
            a(46);
            throw null;
        }
        rn1 rn1Var = (rn1) h0.c();
        if (rn1Var != null) {
            return rn1Var;
        }
        a(47);
        throw null;
    }

    public static vn1 d(k00 k00Var) {
        if (k00Var == null) {
            a(21);
            throw null;
        }
        vn1 e = e(k00Var);
        if (e != null) {
            return e;
        }
        a(22);
        throw null;
    }

    public static vn1 e(k00 k00Var) {
        if (k00Var == null) {
            a(23);
            throw null;
        }
        while (k00Var != null) {
            if (k00Var instanceof vn1) {
                return (vn1) k00Var;
            }
            if (k00Var instanceof re1) {
                return ((re1) k00Var).j;
            }
            k00Var = k00Var.i();
        }
        return null;
    }

    public static nb0 f(k00 k00Var) {
        nb0 nb0Var = nb0.s;
        if (k00Var == null) {
            a(81);
            throw null;
        }
        if (k00Var instanceof x02) {
            k00Var = ((x02) k00Var).I0();
        }
        if (k00Var instanceof m00) {
            ((m00) k00Var).d().getClass();
        }
        return nb0Var;
    }

    public static yo0 g(k00 k00Var) {
        if (k00Var != null) {
            xo0 h = h(k00Var);
            return h != null ? h.a : g(k00Var.i()).a(k00Var.getName());
        }
        a(2);
        throw null;
    }

    public static xo0 h(k00 k00Var) {
        if (k00Var == null) {
            a(5);
            throw null;
        }
        if ((k00Var instanceof vn1) || he0.f(k00Var)) {
            return xo0.c;
        }
        if (k00Var instanceof re1) {
            return ((re1) k00Var).k;
        }
        if (k00Var instanceof zv1) {
            return ((aw1) ((zv1) k00Var)).l;
        }
        return null;
    }

    public static k00 i(k00 k00Var, Class cls, boolean z) {
        if (k00Var == null) {
            return null;
        }
        if (z) {
            k00Var = k00Var.i();
        }
        while (k00Var != null) {
            if (cls.isInstance(k00Var)) {
                return k00Var;
            }
            k00Var = k00Var.i();
        }
        return null;
    }

    public static rn1 j(rn1 rn1Var) {
        if (rn1Var == null) {
            a(44);
            throw null;
        }
        Iterator it = rn1Var.s().d().iterator();
        while (it.hasNext()) {
            rn1 c = c((ed1) it.next());
            if (c.m() != nq.i) {
                return c;
            }
        }
        return null;
    }

    public static boolean k(k00 k00Var) {
        return m(k00Var, nq.h) && k00Var.getName().equals(lu2.a);
    }

    public static boolean l(k00 k00Var) {
        return m(k00Var, nq.m) && ((rn1) k00Var).q0();
    }

    public static boolean m(k00 k00Var, nq nqVar) {
        return (k00Var instanceof rn1) && ((rn1) k00Var).m() == nqVar;
    }

    public static boolean n(k00 k00Var) {
        if (k00Var == null) {
            a(1);
            throw null;
        }
        while (k00Var != null) {
            if (k(k00Var) || ((k00Var instanceof o00) && ((o00) k00Var).getVisibility() == v40.f)) {
                return true;
            }
            k00Var = k00Var.i();
        }
        return false;
    }

    public static boolean o(ed1 ed1Var, k00 k00Var) {
        if (ed1Var == null) {
            a(30);
            throw null;
        }
        if (k00Var == null) {
            a(31);
            throw null;
        }
        cr c = ed1Var.h0().c();
        if (c == null) {
            return false;
        }
        k00 a2 = c.a();
        return (a2 instanceof cr) && (k00Var instanceof cr) && ((cr) k00Var).s().equals(((cr) a2).s());
    }

    public static boolean p(k00 k00Var) {
        return (m(k00Var, nq.h) || m(k00Var, nq.i)) && ((rn1) k00Var).t() == pn1.j;
    }

    public static boolean q(ed1 ed1Var, k00 k00Var) {
        if (ed1Var == null) {
            a(32);
            throw null;
        }
        if (k00Var == null) {
            a(33);
            throw null;
        }
        if (o(ed1Var, k00Var)) {
            return true;
        }
        Iterator it = ed1Var.h0().d().iterator();
        while (it.hasNext()) {
            if (q((ed1) it.next(), k00Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(k00 k00Var) {
        return k00Var != null && (k00Var.i() instanceof zv1);
    }

    public static om s(om omVar) {
        if (omVar == null) {
            a(58);
            throw null;
        }
        while (omVar.B() == 2) {
            Collection j = omVar.j();
            if (j.isEmpty()) {
                ya.l("Fake override should have at least one overridden descriptor: ", omVar);
                return null;
            }
            omVar = (om) j.iterator().next();
        }
        return omVar;
    }
}
