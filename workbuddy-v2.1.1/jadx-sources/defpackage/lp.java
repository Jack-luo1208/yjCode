package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lp extends ViewOutlineProvider {
    public final /* synthetic */ Chip a;

    public lp(Chip chip) {
        this.a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        np npVar = this.a.l;
        if (npVar != null) {
            npVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
