package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class l00 extends o0 implements k00 {
    public final gp1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l00(w6 w6Var, gp1 gp1Var) {
        super(w6Var);
        if (w6Var == null) {
            k0(0);
            throw null;
        }
        if (gp1Var == null) {
            k0(1);
            throw null;
        }
        this.i = gp1Var;
    }

    public static String G0(k00 k00Var) {
        try {
            return m40.e.w(k00Var) + "[" + k00Var.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(k00Var)) + "]";
        } catch (Throwable unused) {
            return k00Var.getClass().getSimpleName() + " " + k00Var.getName();
        }
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                objArr[2] = "toString";
            } else if (i != 5 && i != 6) {
                objArr[2] = "<init>";
            }
        }
        String format = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public k00 a() {
        return this;
    }

    @Override // defpackage.k00
    public final gp1 getName() {
        gp1 gp1Var = this.i;
        if (gp1Var != null) {
            return gp1Var;
        }
        k0(2);
        throw null;
    }

    public String toString() {
        return G0(this);
    }
}
