package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class td3 extends xd3 {
    public final /* synthetic */ int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td3(qa2 qa2Var, Method method, int i, int i2) {
        super(qa2Var, "mixed", method);
        this.e = i2;
        switch (i2) {
            case 1:
                super(qa2Var, "number", method);
                this.f = i;
                break;
            default:
                this.f = i;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td3(ra2 ra2Var, Method method, int i, int i2, int i3) {
        super(ra2Var, "mixed", method, i);
        this.e = i3;
        switch (i3) {
            case 1:
                super(ra2Var, "number", method, i);
                this.f = i2;
                break;
            default:
                this.f = i2;
                break;
        }
    }

    @Override // defpackage.xd3
    public final Object a(Object obj, Context context) {
        int i = this.e;
        int i2 = this.f;
        switch (i) {
            case 0:
                return obj == null ? Integer.valueOf(i2) : ColorPropConverter.getColor(obj, context);
            default:
                if (obj != null) {
                    i2 = (int) ((Double) obj).doubleValue();
                }
                return Integer.valueOf(i2);
        }
    }
}
