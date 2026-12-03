package defpackage;

import android.view.View;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class zs0 implements xr0 {
    public static final zs0 i = new zs0(0);
    public final /* synthetic */ int h;

    public /* synthetic */ zs0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.h) {
            case 0:
                break;
            case 1:
                View view = (View) obj;
                int intValue = ((Number) obj2).intValue();
                view.getClass();
                qi1.h.getClass();
                f00.b0(view, nb0.n(intValue), (Integer) obj3);
                break;
            case 2:
                View view2 = (View) obj;
                int intValue2 = ((Number) obj2).intValue();
                Float f = (Float) obj3;
                view2.getClass();
                f00.c0(view2, (ni) ni.v.get(intValue2), f != null ? new df1(f.floatValue(), ef1.h) : null);
                break;
            default:
                View view3 = (View) obj;
                int intValue3 = ((Number) obj2).intValue();
                view3.getClass();
                f00.e0(view3, (qi1) qi1.v.get(intValue3), (Float) obj3);
                break;
        }
        return Unit.INSTANCE;
    }
}
