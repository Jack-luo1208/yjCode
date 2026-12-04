package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class us2 extends n20 {
    public final /* synthetic */ int k;

    public /* synthetic */ us2(int i) {
        this.k = i;
    }

    @Override // defpackage.vs2
    public final float a(ViewGroup viewGroup, View view) {
        switch (this.k) {
            case 0:
                return view.getTranslationY() - viewGroup.getHeight();
            default:
                return view.getTranslationY() + viewGroup.getHeight();
        }
    }
}
