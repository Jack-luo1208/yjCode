package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yt2 implements ie3 {
    public static final int[] d = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 2048};
    public boolean a;
    public int b;
    public final Object c;

    public yt2() {
        this.c = new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN};
    }

    public yt2(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
        this.a = false;
    }

    public yt2(ks2 ks2Var, int i, boolean z) {
        this.c = ks2Var;
        this.b = i;
        this.a = z;
    }

    @Override // defpackage.ie3
    public void a() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.m = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    @Override // defpackage.ie3
    public void b() {
        this.a = true;
    }

    @Override // defpackage.ie3
    public void d() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }
}
