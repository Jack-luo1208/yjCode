package defpackage;

import android.graphics.drawable.ColorDrawable;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class li extends pt1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li(int i, Object obj) {
        super(null);
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(fv2 fv2Var) {
        super(gv2.h);
        this.b = 4;
        this.c = fv2Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public li(defpackage.g03 r2) {
        /*
            r1 = this;
            r0 = 5
            r1.b = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.c = r2
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li.<init>(g03):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(ht htVar) {
        super(gt.h);
        this.b = 1;
        this.c = htVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(Object obj, p40 p40Var) {
        super(obj);
        this.b = 2;
        this.c = p40Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(mi miVar) {
        super(pi.i);
        this.b = 0;
        this.c = miVar;
    }

    @Override // defpackage.pt1
    public void a(v91 v91Var, Object obj, Object obj2) {
        WeakReference<xu2> onStackHeaderSubviewChangeListener$react_native_screens_release;
        xu2 xu2Var;
        int i = this.b;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                v91Var.getClass();
                if (!a21.h(obj, obj2)) {
                    mi miVar = (mi) obj3;
                    miVar.m = true;
                    miVar.invalidateSelf();
                    break;
                }
                break;
            case 1:
                v91Var.getClass();
                if (((gt) obj) != ((gt) obj2)) {
                    ((ht) obj3).b();
                    break;
                }
                break;
            case 2:
            default:
                super.a(v91Var, obj, obj2);
                break;
            case 3:
                v91Var.getClass();
                ((xn0) obj3).h.e = (bo0) obj2;
                break;
            case 4:
                v91Var.getClass();
                if (((gv2) obj) != ((gv2) obj2) && (onStackHeaderSubviewChangeListener$react_native_screens_release = ((fv2) obj3).getOnStackHeaderSubviewChangeListener$react_native_screens_release()) != null && (xu2Var = onStackHeaderSubviewChangeListener$react_native_screens_release.get()) != null) {
                    xu2Var.u(2);
                    break;
                }
                break;
            case BinaryTag.DOUBLE /* 5 */:
                g03 g03Var = (g03) obj3;
                v91Var.getClass();
                if (((Boolean) obj2).booleanValue() != ((Boolean) obj).booleanValue()) {
                    g03Var.i(null);
                    g03Var.getInvalidationFlags$react_native_screens_release().b = true;
                    g03Var.post(new a5(21, g03Var));
                    break;
                }
                break;
            case BinaryTag.LIST /* 6 */:
                v91Var.getClass();
                Integer num = (Integer) obj2;
                if (!a21.h(num, (Integer) obj)) {
                    ((i03) obj3).l.setBackground(num != null ? new ColorDrawable(num.intValue()) : null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pt1
    public void b(v91 v91Var) {
        switch (this.b) {
            case 2:
                v91Var.getClass();
                if (((p40) this.c).a) {
                    w82.r("Cannot modify readonly DescriptorRendererOptions");
                    break;
                }
                break;
            default:
                super.b(v91Var);
                break;
        }
    }
}
