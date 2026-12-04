package defpackage;

import com.swmansion.rnscreens.gamma.stack.screen.PreventNativeDismissCallback;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gw2 extends pt1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ hw2 c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gw2(defpackage.hw2 r1, int r2) {
        /*
            r0 = this;
            r0.b = r2
            switch(r2) {
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.c = r1
            r0.<init>(r2)
            return
        Ld:
            r0.c = r1
            fw2 r1 = defpackage.fw2.h
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw2.<init>(hw2, int):void");
    }

    @Override // defpackage.pt1
    public final void a(v91 v91Var, Object obj, Object obj2) {
        ez1 preventNativeDismissChangeObserver$react_native_screens_release;
        dw2 dw2Var;
        int i = this.b;
        hw2 hw2Var = this.c;
        v91Var.getClass();
        switch (i) {
            case 0:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && (preventNativeDismissChangeObserver$react_native_screens_release = hw2Var.getPreventNativeDismissChangeObserver$react_native_screens_release()) != null) {
                    ((PreventNativeDismissCallback) preventNativeDismissChangeObserver$react_native_screens_release).i();
                    break;
                }
                break;
            default:
                if (((fw2) obj) != ((fw2) obj2) && (dw2Var = hw2Var.getStackHost$react_native_screens_release().get()) != null) {
                    dc1 dc1Var = dw2Var.k;
                    int ordinal = hw2Var.getActivityMode().ordinal();
                    if (ordinal == 0) {
                        dc1Var.getClass();
                        dc1Var.b.add(new ny1(hw2Var));
                        break;
                    } else if (ordinal != 1) {
                        ka1.a();
                        break;
                    } else {
                        dc1Var.getClass();
                        dc1Var.a.add(new q32(hw2Var));
                        break;
                    }
                }
                break;
        }
    }
}
