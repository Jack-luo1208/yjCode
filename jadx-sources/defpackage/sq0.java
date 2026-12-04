package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.a;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sq0 implements su0, am2, ee3 {
    public final dp0 h;
    public final de3 i;
    public final x4 j;
    public ce3 k;
    public a l = null;
    public ie m = null;

    public sq0(dp0 dp0Var, de3 de3Var, x4 x4Var) {
        this.h = dp0Var;
        this.i = de3Var;
        this.j = x4Var;
    }

    @Override // defpackage.am2
    public final g8 b() {
        d();
        return (g8) this.m.k;
    }

    public final void c(hf1 hf1Var) {
        this.l.d(hf1Var);
    }

    public final void d() {
        if (this.l == null) {
            this.l = new a(this);
            ie ieVar = new ie(this);
            this.m = ieVar;
            ieVar.f();
            this.j.run();
        }
    }

    @Override // defpackage.su0
    public final ce3 e() {
        Application application;
        dp0 dp0Var = this.h;
        ce3 e = dp0Var.e();
        if (!e.equals(dp0Var.Z)) {
            this.k = e;
            return e;
        }
        if (this.k == null) {
            Context applicationContext = dp0Var.R().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.k = new bm2(application, dp0Var, dp0Var.m);
        }
        return this.k;
    }

    @Override // defpackage.su0
    public final ap1 f() {
        Application application;
        dp0 dp0Var = this.h;
        Context applicationContext = dp0Var.R().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        ap1 ap1Var = new ap1();
        LinkedHashMap linkedHashMap = (LinkedHashMap) ap1Var.h;
        if (application != null) {
            linkedHashMap.put(nb0.t, application);
        }
        linkedHashMap.put(bq1.m, dp0Var);
        linkedHashMap.put(bq1.n, this);
        Bundle bundle = dp0Var.m;
        if (bundle != null) {
            linkedHashMap.put(bq1.o, bundle);
        }
        return ap1Var;
    }

    @Override // defpackage.ee3
    public final de3 g() {
        d();
        return this.i;
    }

    @Override // defpackage.nf1
    public final a h() {
        d();
        return this.l;
    }
}
