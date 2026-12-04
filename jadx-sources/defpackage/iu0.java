package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iu0 extends View {
    public iu0(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i) {
        iv ivVar = (iv) getLayoutParams();
        ivVar.a = i;
        setLayoutParams(ivVar);
    }

    public void setGuidelineEnd(int i) {
        iv ivVar = (iv) getLayoutParams();
        ivVar.b = i;
        setLayoutParams(ivVar);
    }

    public void setGuidelinePercent(float f) {
        iv ivVar = (iv) getLayoutParams();
        ivVar.c = f;
        setLayoutParams(ivVar);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
