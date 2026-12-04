package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.activity.b;
import androidx.lifecycle.a;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fp0 extends aq1 implements ee3, ju1, am2, yp0 {
    public final x7 u;
    public final x7 v;
    public final Handler w;
    public final vp0 x;
    public final /* synthetic */ x7 y;

    public fp0(x7 x7Var) {
        this.y = x7Var;
        Handler handler = new Handler();
        this.u = x7Var;
        this.v = x7Var;
        this.w = handler;
        this.x = new vp0();
    }

    @Override // defpackage.aq1
    public final View T(int i) {
        return this.y.findViewById(i);
    }

    @Override // defpackage.aq1
    public final boolean W() {
        Window window = this.y.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.ju1
    public final b a() {
        return this.y.a();
    }

    @Override // defpackage.am2
    public final g8 b() {
        return (g8) this.y.l.k;
    }

    @Override // defpackage.yp0
    public final void c() {
    }

    @Override // defpackage.ee3
    public final de3 g() {
        return this.y.g();
    }

    @Override // defpackage.nf1
    public final a h() {
        return this.y.A;
    }
}
