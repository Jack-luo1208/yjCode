package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rh3 extends qh3 {
    public rh3(wh3 wh3Var, WindowInsets windowInsets) {
        super(wh3Var, windowInsets);
    }

    @Override // defpackage.kh3, defpackage.sh3
    public List<Rect> e(int i) {
        List<Rect> boundingRects;
        boundingRects = this.c.getBoundingRects(vh3.a(i));
        return boundingRects;
    }

    @Override // defpackage.kh3, defpackage.sh3
    public List<Rect> f(int i) {
        List<Rect> boundingRectsIgnoringVisibility;
        boundingRectsIgnoringVisibility = this.c.getBoundingRectsIgnoringVisibility(vh3.a(i));
        return boundingRectsIgnoringVisibility;
    }

    @Override // defpackage.kh3, defpackage.sh3
    public void o() {
    }
}
