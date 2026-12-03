package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h70 implements oa2 {
    public final /* synthetic */ int h;
    public Object i;

    public h70() {
        this.h = 4;
        this.i = ay1.j;
    }

    public /* synthetic */ h70(ViewGroup viewGroup, int i) {
        this.h = i;
        this.i = viewGroup;
    }

    @Override // defpackage.oa2
    public final ay1 getPointerEvents() {
        int i = this.h;
        ay1 ay1Var = ay1.l;
        ay1 ay1Var2 = ay1.i;
        switch (i) {
            case 0:
                return ((c70) this.i).getBlockGestures$react_native_screens_release() ? ay1Var : ay1Var2;
            case 1:
                return ((d70) this.i).getBlockGestures$react_native_screens_release() ? ay1Var : ay1Var2;
            case 2:
                h70 h70Var = (h70) this.i;
                return h70Var != null ? h70Var.getPointerEvents() : ay1Var2;
            case 3:
                h70 h70Var2 = (h70) this.i;
                return h70Var2 != null ? h70Var2.getPointerEvents() : ay1Var2;
            default:
                return (ay1) this.i;
        }
    }
}
