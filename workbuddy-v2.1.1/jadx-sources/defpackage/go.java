package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.swmansion.reanimated.view.REASharedTransitionBoundaryView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class go implements View.OnLayoutChangeListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ go(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        df dfVar;
        int i9 = this.h;
        Object obj = this.i;
        switch (i9) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    view.post(new x4(3, carouselLayoutManager));
                    break;
                }
                break;
            case 1:
                ri riVar = (ri) obj;
                View view2 = riVar.y;
                ImageView imageView = riVar.A;
                if (imageView.getVisibility() == 0 && (dfVar = riVar.h0) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    dfVar.setBounds(rect);
                    dfVar.k(imageView, null);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) riVar.x.getLayoutParams();
                int i10 = (i3 - i) + layoutParams.rightMargin + layoutParams.leftMargin;
                int i11 = (i4 - i2) + layoutParams.topMargin + layoutParams.bottomMargin;
                boolean z2 = true;
                if (riVar.i0 == 1 && riVar.c0 == -2) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    if (riVar.c0 != -2 || view2.getMeasuredWidth() == i10) {
                        z = false;
                    } else {
                        layoutParams2.width = Math.max(i10, Math.min(riVar.a0, riVar.getMeasuredWidth() - (riVar.f0 * 2)));
                        z = true;
                    }
                    if (view2.getMeasuredHeight() < i11) {
                        layoutParams2.height = i11;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        view2.setLayoutParams(layoutParams2);
                        break;
                    }
                }
                break;
            case 2:
                ((REASharedTransitionBoundaryView) obj).coverParent();
                break;
            default:
                ((ev2) obj).B();
                break;
        }
    }
}
