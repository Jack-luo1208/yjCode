package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cx2 extends m73 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cx2(ed1 ed1Var) {
        this(ed1Var, ib3.j);
        if (ed1Var != null) {
        } else {
            e(2);
            throw null;
        }
    }

    public cx2(ed1 ed1Var, ib3 ib3Var) {
        if (ib3Var == null) {
            e(0);
            throw null;
        }
        if (ed1Var == null) {
            e(1);
            throw null;
        }
        this.b = ib3Var;
        this.c = ed1Var;
    }

    public cx2(h73 h73Var) {
        h73Var.getClass();
        this.b = h73Var;
        this.c = n20.N(xe1.i, new y0(28, this));
    }

    public static /* synthetic */ void e(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i == 3) {
            objArr[2] = "replaceType";
        } else if (i != 4 && i != 5) {
            if (i != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // defpackage.m73
    public final ib3 a() {
        switch (this.a) {
            case 0:
                return ib3.l;
            default:
                ib3 ib3Var = (ib3) this.b;
                if (ib3Var != null) {
                    return ib3Var;
                }
                e(4);
                throw null;
        }
    }

    @Override // defpackage.m73
    public final ed1 b() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return (ed1) ((Lazy) obj).getValue();
            default:
                ed1 ed1Var = (ed1) obj;
                if (ed1Var != null) {
                    return ed1Var;
                }
                e(5);
                throw null;
        }
    }

    @Override // defpackage.m73
    public final boolean c() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.m73
    public final m73 d(kd1 kd1Var) {
        switch (this.a) {
            case 0:
                kd1Var.getClass();
                return this;
            default:
                if (kd1Var == null) {
                    e(6);
                    throw null;
                }
                ib3 ib3Var = (ib3) this.b;
                ed1 ed1Var = (ed1) this.c;
                kd1Var.getClass();
                ed1Var.getClass();
                return new cx2(ed1Var, ib3Var);
        }
    }
}
