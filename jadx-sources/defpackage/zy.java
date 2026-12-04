package defpackage;

import ai.workbuddy.mobile.R;
import android.content.res.TypedArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zy extends vi implements oa2 {
    public final g03 m;
    public b03 n;

    public zy(nw nwVar, g03 g03Var) {
        super(nwVar);
        rz Z = pa3.Z(getContext(), null, a42.d, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) Z.j;
        setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        Z.R();
        a21.t(this, new ls1(13));
        this.m = g03Var;
    }

    public final g03 getContainer() {
        return this.m;
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return getVisibility() == 0 ? ay1.l : ay1.i;
    }

    @Override // defpackage.kr1
    public void setSelectedItemId(int i) {
        b03 b03Var = this.n;
        b03 b03Var2 = b03.h;
        if (b03Var == null) {
            this.n = b03Var2;
        }
        b03 b03Var3 = this.n;
        if (b03Var3 == null) {
            w82.r("Required value was null.");
            return;
        }
        super.setSelectedItemId(i);
        g03 g03Var = this.m;
        g03Var.getClass();
        if (b03Var3 == b03Var2) {
            g03Var.h();
        }
        this.n = null;
    }
}
