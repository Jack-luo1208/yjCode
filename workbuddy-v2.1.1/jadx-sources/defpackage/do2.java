package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class do2 implements eo2 {
    public final ScrollFeedbackProvider h;

    public do2(NestedScrollView nestedScrollView) {
        this.h = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // defpackage.eo2
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.h.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.eo2
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.h.onScrollProgress(i, i2, i3, i4);
    }
}
