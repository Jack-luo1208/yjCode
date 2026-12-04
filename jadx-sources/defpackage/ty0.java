package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ty0 {
    public final e10 a;
    public final h10 b;
    public final Context c;
    public final h90 d;
    public final u70 e;
    public final tz f;
    public final l g;
    public final ks1 h;
    public final tz i;
    public final m70 j;
    public final ls1 k;
    public final n20 l;
    public final fy1 m;
    public final uz1 n;
    public final Set o;
    public final dd0 p;
    public final dd0 q;
    public final boolean r;
    public final m70 s;
    public final gr0 t;
    public final boolean u;
    public final is1 v;
    public final ms1 w;

    public ty0(sy0 sy0Var) {
        h10 h10Var;
        ks1 ks1Var;
        ir0.d0();
        ie ieVar = sy0Var.g;
        ieVar.getClass();
        this.t = new gr0(ieVar);
        Object systemService = sy0Var.a.getSystemService("activity");
        if (systemService == null) {
            w82.r("Required value was null.");
            throw null;
        }
        int i = 0;
        this.a = new e10(0, (ActivityManager) systemService);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        synchronized (h10.class) {
            try {
                if (h10.i == null) {
                    h10.i = new h10(i);
                }
                h10Var = h10.i;
            } finally {
            }
        }
        h10Var.getClass();
        this.b = h10Var;
        Context context = sy0Var.a;
        if (context == null) {
            w82.r("Required value was null.");
            throw null;
        }
        this.c = context;
        this.d = sy0Var.b;
        this.f = new tz(1);
        synchronized (ks1.class) {
            try {
                if (ks1.i == null) {
                    ks1.i = new ks1(i);
                }
                ks1Var = ks1.i;
            } finally {
            }
        }
        ks1Var.getClass();
        this.h = ks1Var;
        this.i = m83.d;
        Context context2 = sy0Var.a;
        ir0.d0();
        m70 m70Var = new m70(new rz(context2, 12));
        this.j = m70Var;
        ls1 E = ls1.E();
        E.getClass();
        this.k = E;
        int i2 = sy0Var.f;
        i2 = i2 < 0 ? WorkletsWebSocket.CONNECT_TIMEOUT_MS : i2;
        ir0.d0();
        n20 n20Var = sy0Var.c;
        this.l = n20Var == null ? new vw0(i2) : n20Var;
        dy1 dy1Var = new dy1(new ms1(24));
        this.m = new fy1(dy1Var);
        this.n = new uz1(11);
        Set set = sy0Var.d;
        this.o = set == null ? dd0.h : set;
        dd0 dd0Var = dd0.h;
        this.p = dd0Var;
        this.q = dd0Var;
        this.r = sy0Var.e;
        this.s = m70Var;
        this.g = new l(dy1Var.c.b);
        this.u = sy0Var.h;
        this.v = sy0Var.i;
        this.w = new ms1(15);
        this.e = new u70(new ks1(17), this);
        ir0.d0();
    }
}
