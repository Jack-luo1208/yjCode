package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class so extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                return Float.valueOf(((oz2) obj).G);
            case BinaryTag.LIST /* 6 */:
                return Float.valueOf(se3.a.G((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                vo voVar = (vo) obj;
                PointF pointF = (PointF) obj2;
                voVar.getClass();
                voVar.a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                voVar.b = round;
                int i = voVar.f + 1;
                voVar.f = i;
                if (i == voVar.g) {
                    se3.a(voVar.e, voVar.a, round, voVar.c, voVar.d);
                    voVar.f = 0;
                    voVar.g = 0;
                    break;
                }
                break;
            case 1:
                vo voVar2 = (vo) obj;
                PointF pointF2 = (PointF) obj2;
                voVar2.getClass();
                voVar2.c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                voVar2.d = round2;
                int i2 = voVar2.g + 1;
                voVar2.g = i2;
                if (voVar2.f == i2) {
                    se3.a(voVar2.e, voVar2.a, voVar2.b, voVar2.c, round2);
                    voVar2.f = 0;
                    voVar2.g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                se3.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                se3.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                se3.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                ((oz2) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case BinaryTag.LIST /* 6 */:
                float floatValue = ((Float) obj2).floatValue();
                se3.a.o0((View) obj, floatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
