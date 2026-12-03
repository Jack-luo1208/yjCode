package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class io extends se2 {
    public final Paint a;
    public final List b;

    public io() {
        Paint paint = new Paint();
        this.a = paint;
        this.b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // defpackage.se2
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        int F;
        Canvas canvas2;
        int i;
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.a;
        paint.setStrokeWidth(dimension);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ab1) it.next()).getClass();
            paint.setColor(ot.b(-65281, -16776961, 0.0f));
            int i2 = 0;
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).C0()) {
                jo joVar = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                switch (joVar.b) {
                    case 0:
                        break;
                    default:
                        i2 = joVar.c.G();
                        break;
                }
                float f = i2;
                jo joVar2 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                switch (joVar2.b) {
                    case 0:
                        i = joVar2.c.o;
                        break;
                    default:
                        CarouselLayoutManager carouselLayoutManager = joVar2.c;
                        i = carouselLayoutManager.o - carouselLayoutManager.D();
                        break;
                }
                float f2 = i;
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f, 0.0f, f2, paint);
            } else {
                jo joVar3 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                switch (joVar3.b) {
                    case 0:
                        i2 = joVar3.c.E();
                        break;
                }
                float f3 = i2;
                jo joVar4 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                switch (joVar4.b) {
                    case 0:
                        CarouselLayoutManager carouselLayoutManager2 = joVar4.c;
                        F = carouselLayoutManager2.n - carouselLayoutManager2.F();
                        break;
                    default:
                        F = joVar4.c.n;
                        break;
                }
                canvas2 = canvas;
                canvas2.drawLine(f3, 0.0f, F, 0.0f, paint);
            }
            canvas = canvas2;
        }
    }
}
