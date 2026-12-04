package defpackage;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class kp1 implements l2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ int j;

    public /* synthetic */ kp1(int i, int i2, Object obj) {
        this.h = i2;
        this.i = obj;
        this.j = i;
    }

    @Override // defpackage.l2
    public boolean e(View view) {
        ((SideSheetBehavior) this.i).w(this.j);
        return true;
    }
}
