package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nm1 extends FrameLayout implements ns {
    public final CollapsibleActionView h;

    /* JADX WARN: Multi-variable type inference failed */
    public nm1(View view) {
        super(view.getContext());
        this.h = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // defpackage.ns
    public final void onActionViewCollapsed() {
        this.h.onActionViewCollapsed();
    }

    @Override // defpackage.ns
    public final void onActionViewExpanded() {
        this.h.onActionViewExpanded();
    }
}
