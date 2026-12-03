package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k20 implements je2 {
    public final Context h;
    public final f4 i;
    public final int j;

    public k20(Context context, int i) {
        this.h = context;
        this.j = i;
        f4 f4Var = new f4(1);
        this.i = f4Var;
        f4Var.m(context.getApplicationInfo().sourceDir);
    }

    public k20(Context context, f4 f4Var) {
        int i;
        this.h = context;
        this.i = f4Var;
        synchronized (f4Var) {
            i = f4Var.i;
        }
        this.j = i;
    }

    public f4 a() {
        Context context = this.h;
        f4 f4Var = this.i;
        k20 k20Var = new k20(context, f4Var);
        m9 m9Var = new m9(context, f4Var, 19, false);
        c63 c63Var = new c63();
        hh hhVar = new hh(context, 1);
        il0 il0Var = new il0();
        il0Var.h = this.j;
        return new f4(3, new je2[]{k20Var, m9Var, c63Var, hhVar, il0Var, new ls1(14), new ks1(27), new c63()});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        int i;
        f4 f4Var = this.i;
        Context context = this.h;
        String str = context.getApplicationInfo().sourceDir;
        if (new File(str).exists() && f4Var.m(str)) {
            for (int i2 = 0; i2 < mt2VarArr.length; i2++) {
                Object[] objArr = mt2VarArr[i2];
                if (objArr instanceof ie2) {
                    mt2VarArr[i2] = ((ie2) objArr).a(context);
                }
            }
            return true;
        }
        int i3 = this.j;
        synchronized (f4Var) {
            i = f4Var.i;
        }
        if (i3 == i) {
            return false;
        }
        Log.w("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }
}
