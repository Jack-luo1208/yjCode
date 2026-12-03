package defpackage;

import android.content.Context;
import com.google.android.material.appbar.MaterialToolbar;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class su2 extends tu2 {
    public final MaterialToolbar J;
    public na K;

    public su2(Context context) {
        super(context);
        MaterialToolbar materialToolbar = new MaterialToolbar(context, null);
        materialToolbar.setElevation(0.0f);
        materialToolbar.setLayoutParams(new s7(-2));
        this.J = materialToolbar;
        addView(getToolbar());
    }

    public final na getManagedTitleView$react_native_screens_release() {
        return this.K;
    }

    @Override // defpackage.tu2
    public MaterialToolbar getToolbar() {
        return this.J;
    }

    public final void setManagedTitleView$react_native_screens_release(na naVar) {
        this.K = naVar;
    }
}
