package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fm2 extends ir0 {
    public static final fm2 g = new fm2(0);
    public static final fm2 h = new fm2(1);
    public static final fm2 i = new fm2(2);
    public static final fm2 j = new fm2(3);
    public static final fm2 k = new fm2(4);
    public static final fm2 l = new fm2(5);
    public final /* synthetic */ int f;

    public /* synthetic */ fm2(int i2) {
        this.f = i2;
    }

    @Override // defpackage.ir0
    public final void E(Matrix matrix, Rect rect, int i2, int i3, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        switch (this.f) {
            case 0:
                matrix.getClass();
                rect.getClass();
                float min = Math.min(f3, f4);
                float f7 = min <= 1.0f ? min : 1.0f;
                float f8 = rect.left;
                float f9 = rect.top;
                matrix.setScale(f7, f7);
                matrix.postTranslate(Math.round(f8), Math.round(f9));
                break;
            case 1:
                matrix.setTranslate((int) (((rect.width() - i2) * 0.5f) + rect.left + 0.5f), (int) (((rect.height() - i3) * 0.5f) + rect.top + 0.5f));
                break;
            case 2:
                if (f4 > f3) {
                    f5 = ((rect.width() - (i2 * f4)) * 0.5f) + rect.left;
                    f6 = rect.top;
                    f3 = f4;
                } else {
                    float f10 = rect.left;
                    float height = ((rect.height() - (i3 * f3)) * 0.5f) + rect.top;
                    f5 = f10;
                    f6 = height;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (f5 + 0.5f), (int) (f6 + 0.5f));
                break;
            case 3:
                float min2 = Math.min(Math.min(f3, f4), 1.0f);
                float width = ((rect.width() - (i2 * min2)) * 0.5f) + rect.left;
                float height2 = ((rect.height() - (i3 * min2)) * 0.5f) + rect.top;
                matrix.setScale(min2, min2);
                matrix.postTranslate((int) (width + 0.5f), (int) (height2 + 0.5f));
                break;
            case 4:
                float min3 = Math.min(f3, f4);
                float width2 = ((rect.width() - (i2 * min3)) * 0.5f) + rect.left;
                float height3 = ((rect.height() - (i3 * min3)) * 0.5f) + rect.top;
                matrix.setScale(min3, min3);
                matrix.postTranslate((int) (width2 + 0.5f), (int) (height3 + 0.5f));
                break;
            default:
                float f11 = rect.left;
                float f12 = rect.top;
                matrix.setScale(f3, f4);
                matrix.postTranslate((int) (f11 + 0.5f), (int) (f12 + 0.5f));
                break;
        }
    }

    public String toString() {
        switch (this.f) {
            case 0:
                return "start_inside";
            default:
                return super.toString();
        }
    }
}
