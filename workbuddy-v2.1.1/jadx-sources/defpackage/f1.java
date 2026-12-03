package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class f1 extends n00 implements h73 {
    public final ib3 l;
    public final boolean m;
    public final int n;
    public final qh1 o;
    public final qh1 p;
    public final sh1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(sh1 sh1Var, k00 k00Var, w6 w6Var, gp1 gp1Var, ib3 ib3Var, boolean z, int i, is1 is1Var) {
        super(k00Var, w6Var, gp1Var, xt2.f);
        int i2 = 0;
        if (sh1Var == null) {
            k0(0);
            throw null;
        }
        if (k00Var == null) {
            k0(1);
            throw null;
        }
        if (w6Var == null) {
            k0(2);
            throw null;
        }
        if (gp1Var == null) {
            k0(3);
            throw null;
        }
        if (ib3Var == null) {
            k0(4);
            throw null;
        }
        if (is1Var == null) {
            k0(6);
            throw null;
        }
        this.l = ib3Var;
        this.m = z;
        this.n = i;
        this.o = new qh1(sh1Var, new c1(this, sh1Var, is1Var));
        this.p = new qh1(sh1Var, new d1(this, i2, gp1Var));
        this.q = sh1Var;
    }

    public static /* synthetic */ void k0(int i) {
        String str;
        int i2;
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "source";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "supertypeLoopChecker";
                break;
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(format);
            case 12:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // defpackage.h73
    public final boolean D() {
        return false;
    }

    @Override // defpackage.h73
    public final boolean E() {
        return this.m;
    }

    @Override // defpackage.n00
    /* renamed from: H0 */
    public final m00 a() {
        return this;
    }

    public List I0(List list) {
        return list;
    }

    @Override // defpackage.cr
    public final ks2 J() {
        ks2 ks2Var = (ks2) this.p.invoke();
        if (ks2Var != null) {
            return ks2Var;
        }
        k0(10);
        throw null;
    }

    public abstract List J0();

    @Override // defpackage.h73
    public final ib3 R() {
        ib3 ib3Var = this.l;
        if (ib3Var != null) {
            return ib3Var;
        }
        k0(7);
        throw null;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final cr a() {
        return this;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final h73 a() {
        return this;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final k00 a() {
        return this;
    }

    @Override // defpackage.h73
    public final int getIndex() {
        return this.n;
    }

    @Override // defpackage.h73
    public final List getUpperBounds() {
        List d = ((e1) s()).d();
        if (d != null) {
            return d;
        }
        k0(8);
        throw null;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                ((m40) tw2Var.i).Z(this, sb, true);
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.cr
    public final k63 s() {
        k63 k63Var = (k63) this.o.invoke();
        if (k63Var != null) {
            return k63Var;
        }
        k0(9);
        throw null;
    }

    @Override // defpackage.h73
    public final sh1 u() {
        sh1 sh1Var = this.q;
        if (sh1Var != null) {
            return sh1Var;
        }
        k0(14);
        throw null;
    }
}
