package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nn0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ on0 i;

    public /* synthetic */ nn0(on0 on0Var, int i) {
        this.h = i;
        this.i = on0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        zk1 zk1Var;
        int i9 = this.h;
        on0 on0Var = this.i;
        switch (i9) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                on0Var.e = false;
                Drawable background = view.getBackground();
                zk1Var = background instanceof zk1 ? (zk1) background : null;
                if (zk1Var != null) {
                    on0Var.a(zk1Var);
                    break;
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                on0Var.d = false;
                Drawable background2 = view.getBackground();
                zk1Var = background2 instanceof zk1 ? (zk1) background2 : null;
                if (zk1Var != null) {
                    on0Var.b(zk1Var);
                    break;
                }
                break;
        }
    }
}
