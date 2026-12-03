package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qn2 {
    public Integer a;

    public final void a(on2 on2Var, pm2 pm2Var) {
        int height = on2Var.p ? 0 : on2Var.getToolbar().getHeight();
        Integer num = this.a;
        if (num != null && height == num.intValue()) {
            return;
        }
        this.a = Integer.valueOf(height);
        if (pm2Var != null) {
            Context context = pm2Var.getContext();
            context.getClass();
            ReactContext reactContext = (ReactContext) context;
            int C = a21.C(reactContext);
            pm2Var.getId();
            a21.x(reactContext).a(new vu0(wu1.G(pm2Var, height), C, pm2Var.getId()));
        }
    }
}
