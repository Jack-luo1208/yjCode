package defpackage;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ut1 {
    public long A;
    public uz1 B;
    public j80 a = new j80();
    public tw2 b = new tw2(17);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public f53 e = new f53();
    public boolean f = true;
    public ks1 g;
    public boolean h;
    public boolean i;
    public ww j;
    public yl k;
    public nb0 l;
    public ProxySelector m;
    public ks1 n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public tt1 t;
    public oo u;
    public tx2 v;
    public int w;
    public int x;
    public int y;
    public int z;

    public ut1() {
        ks1 ks1Var = ks1.j;
        this.g = ks1Var;
        this.h = true;
        this.i = true;
        this.j = ww.b;
        this.l = nb0.k;
        this.n = ks1Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.o = socketFactory;
        this.r = vt1.K;
        this.s = vt1.J;
        this.t = tt1.a;
        this.u = oo.c;
        this.x = 10000;
        this.y = 10000;
        this.z = 10000;
        this.A = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.x = ka3.b(j, timeUnit);
    }

    public final void b(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.y = ka3.b(j, timeUnit);
    }
}
