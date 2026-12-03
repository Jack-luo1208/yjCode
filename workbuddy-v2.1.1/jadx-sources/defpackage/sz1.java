package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sz1 {
    public final qz2 A;
    public final qz2 B;
    public final ContentResolver a;
    public final pz1 b;
    public final n20 c;
    public final boolean d;
    public final qs2 e;
    public final h90 f;
    public final boolean g;
    public final ez0 h;
    public final Set i;
    public final LinkedHashMap j;
    public final qz2 k;
    public final qz2 l;
    public final qz2 m;
    public final qz2 n;
    public final qz2 o;
    public final qz2 p;
    public final qz2 q;
    public final qz2 r;
    public final qz2 s;
    public final qz2 t;
    public final qz2 u;
    public final qz2 v;
    public final qz2 w;
    public final qz2 x;
    public final qz2 y;
    public final qz2 z;

    public sz1(ContentResolver contentResolver, pz1 pz1Var, n20 n20Var, boolean z, qs2 qs2Var, h90 h90Var, boolean z2, ro1 ro1Var, dd0 dd0Var) {
        contentResolver.getClass();
        pz1Var.getClass();
        n20Var.getClass();
        qs2Var.getClass();
        h90Var.getClass();
        ro1Var.getClass();
        this.a = contentResolver;
        this.b = pz1Var;
        this.c = n20Var;
        this.d = z;
        this.e = qs2Var;
        this.f = h90Var;
        this.g = z2;
        this.h = ro1Var;
        this.i = dd0Var;
        this.j = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        final int i = 0;
        this.k = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i2 = 17;
        this.l = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i2) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i3 = 1;
        this.m = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i3) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i4 = 2;
        this.n = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i4) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i5 = 3;
        this.o = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i5) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i6 = 4;
        this.p = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i6) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i7 = 5;
        this.q = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i7) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i8 = 6;
        this.r = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i8) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i9 = 7;
        this.s = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i9) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i10 = 8;
        this.t = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i10) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i11 = 9;
        this.u = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i11) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i12 = 10;
        this.v = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i12) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i13 = 11;
        this.w = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i13) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i14 = 12;
        this.x = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i14) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i15 = 13;
        this.y = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i15) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i16 = 14;
        this.z = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i16) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i17 = 15;
        this.A = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i17) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
        final int i18 = 16;
        this.B = new qz2(new jr0(this) { // from class: rz1
            public final /* synthetic */ sz1 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                ji2 a;
                boolean z3 = true;
                switch (i18) {
                    case 0:
                        sz1 sz1Var = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var.o.getValue());
                    case 1:
                        sz1 sz1Var2 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var2.t.getValue());
                    case 2:
                        sz1 sz1Var3 = this.i;
                        ir0.d0();
                        oz1 oz1Var = (oz1) sz1Var3.q.getValue();
                        oz1Var.getClass();
                        ir0.d0();
                        pz1 pz1Var2 = sz1Var3.b;
                        pz1Var2.getClass();
                        return sz1Var3.e(new y00(pz1Var2.a, (ExecutorService) ((l) pz1Var2.f).j, pz1Var2.b, pz1Var2.c, pz1Var2.d, pz1Var2.e, oz1Var, pz1Var2.q, pz1Var2.p));
                    case 3:
                        sz1 sz1Var4 = this.i;
                        ir0.d0();
                        pz1 pz1Var3 = sz1Var4.b;
                        oz1 oz1Var2 = (oz1) sz1Var4.q.getValue();
                        qs2 qs2Var2 = sz1Var4.e;
                        pz1Var3.getClass();
                        oz1Var2.getClass();
                        qs2Var2.getClass();
                        return new x23(oz1Var2, qs2Var2);
                    case 4:
                        sz1 sz1Var5 = this.i;
                        ir0.d0();
                        pz1 pz1Var4 = sz1Var5.b;
                        oz1 oz1Var3 = (oz1) sz1Var5.o.getValue();
                        pz1Var4.getClass();
                        oz1Var3.getClass();
                        return new u3(oz1Var3, 2);
                    case BinaryTag.DOUBLE /* 5 */:
                        sz1 sz1Var6 = this.i;
                        ir0.d0();
                        n20 n20Var2 = sz1Var6.c;
                        synchronized (sz1Var6) {
                            try {
                                n20Var2.getClass();
                                ir0.d0();
                                pz1 pz1Var5 = sz1Var6.b;
                                pz1Var5.getClass();
                                u3 u3Var = new u3(sz1Var6.g(new p70(pz1Var5.j, pz1Var5.a, n20Var2, 2)), 0);
                                pz1 pz1Var6 = sz1Var6.b;
                                if (!sz1Var6.d || sz1Var6.f == h90.j) {
                                    z3 = false;
                                }
                                a = pz1Var6.a(u3Var, z3, sz1Var6.h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return a;
                    case BinaryTag.LIST /* 6 */:
                        sz1 sz1Var7 = this.i;
                        ir0.d0();
                        pz1 pz1Var7 = sz1Var7.b;
                        oz1 oz1Var4 = (oz1) sz1Var7.s.getValue();
                        pz1Var7.getClass();
                        oz1Var4.getClass();
                        return new u3(oz1Var4, 2);
                    case BinaryTag.MAP /* 7 */:
                        sz1 sz1Var8 = this.i;
                        ir0.d0();
                        pz1 pz1Var8 = sz1Var8.b;
                        ExecutorService executorService = (ExecutorService) ((l) pz1Var8.f).i;
                        jp0 jp0Var = pz1Var8.j;
                        executorService.getClass();
                        jp0Var.getClass();
                        uh g = sz1Var8.g(new qz(executorService, jp0Var, 1));
                        qs2 qs2Var3 = sz1Var8.e;
                        pz1Var8.getClass();
                        qs2Var3.getClass();
                        return new x23(g, qs2Var3);
                    case 8:
                        sz1 sz1Var9 = this.i;
                        ir0.d0();
                        pz1 pz1Var9 = sz1Var9.b;
                        uh g2 = sz1Var9.g(new zg1((ExecutorService) ((l) pz1Var9.f).i, pz1Var9.j, pz1Var9.g, 0));
                        qs2 qs2Var4 = sz1Var9.e;
                        pz1Var9.getClass();
                        qs2Var4.getClass();
                        return new x23(g2, qs2Var4);
                    case 9:
                        sz1 sz1Var10 = this.i;
                        pz1 pz1Var10 = sz1Var10.b;
                        ExecutorService executorService2 = (ExecutorService) ((l) pz1Var10.f).i;
                        jp0 jp0Var2 = pz1Var10.j;
                        executorService2.getClass();
                        jp0Var2.getClass();
                        return sz1Var10.f(new qz(executorService2, jp0Var2, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var10.f).i, pz1Var10.j, pz1Var10.g)});
                    case 10:
                        sz1 sz1Var11 = this.i;
                        pz1 pz1Var11 = sz1Var11.b;
                        return sz1Var11.e(new x23((ExecutorService) ((l) pz1Var11.f).i, 2, pz1Var11.g));
                    case 11:
                        sz1 sz1Var12 = this.i;
                        pz1 pz1Var12 = sz1Var12.b;
                        zg1 zg1Var = new zg1((ExecutorService) ((l) pz1Var12.f).i, pz1Var12.j, pz1Var12.g, 0);
                        pz1Var12.getClass();
                        lf0 lf0Var = pz1Var12.f;
                        ExecutorService executorService3 = (ExecutorService) ((l) lf0Var).i;
                        jp0 jp0Var3 = pz1Var12.j;
                        ContentResolver contentResolver2 = pz1Var12.g;
                        return sz1Var12.f(zg1Var, new h33[]{new ah1(executorService3, jp0Var3, contentResolver2), new ch1((ExecutorService) ((l) lf0Var).i, jp0Var3, contentResolver2)});
                    case 12:
                        sz1 sz1Var13 = this.i;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        pz1 pz1Var13 = sz1Var13.b;
                        Boolean bool = Boolean.FALSE;
                        return sz1Var13.e(new gh1((ExecutorService) ((l) pz1Var13.f).k, pz1Var13.g, bool, bool));
                    case 13:
                        sz1 sz1Var14 = this.i;
                        pz1 pz1Var14 = sz1Var14.b;
                        return sz1Var14.f(new zg1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g, 1), new h33[]{new ch1((ExecutorService) ((l) pz1Var14.f).i, pz1Var14.j, pz1Var14.g)});
                    case 14:
                        sz1 sz1Var15 = this.i;
                        pz1 pz1Var15 = sz1Var15.b;
                        return sz1Var15.f(new yg1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.h), new h33[]{new ch1((ExecutorService) ((l) pz1Var15.f).i, pz1Var15.j, pz1Var15.g)});
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        sz1 sz1Var16 = this.i;
                        pz1 pz1Var16 = sz1Var16.b;
                        return sz1Var16.f(new yg1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.i), new h33[]{new ch1((ExecutorService) ((l) pz1Var16.f).i, pz1Var16.j, pz1Var16.g)});
                    case 16:
                        sz1 sz1Var17 = this.i;
                        pz1 pz1Var17 = sz1Var17.b;
                        ji2 a2 = pz1Var17.a(new u3(new qz(ln.h, pz1Var17.j, 0), 0), true, sz1Var17.h);
                        ir0.d0();
                        pz1Var17.getClass();
                        return sz1Var17.e(new y00(pz1Var17.a, (ExecutorService) ((l) pz1Var17.f).j, pz1Var17.b, pz1Var17.c, pz1Var17.d, pz1Var17.e, a2, pz1Var17.q, pz1Var17.p));
                    default:
                        sz1 sz1Var18 = this.i;
                        ir0.d0();
                        return new u3((oz1) sz1Var18.s.getValue());
                }
            }
        });
    }

    public final oz1 a(xy0 xy0Var) {
        ir0.d0();
        Uri uri = xy0Var.b;
        uri.getClass();
        int i = xy0Var.c;
        if (i == 0) {
            return (oz1) this.n.getValue();
        }
        qz2 qz2Var = this.v;
        qz2 qz2Var2 = this.x;
        switch (i) {
            case 2:
                return xy0Var.a() ? (oz1) qz2Var2.getValue() : (oz1) qz2Var.getValue();
            case 3:
                return xy0Var.a() ? (oz1) qz2Var2.getValue() : (oz1) this.u.getValue();
            case 4:
                if (xy0Var.a()) {
                    return (oz1) qz2Var2.getValue();
                }
                String type = this.a.getType(uri);
                Map map = gl1.a;
                return type != null ? gy2.D0(type, "video/", false) : false ? (oz1) qz2Var.getValue() : (oz1) this.w.getValue();
            case BinaryTag.DOUBLE /* 5 */:
                return (oz1) this.A.getValue();
            case BinaryTag.LIST /* 6 */:
                return (oz1) this.z.getValue();
            case BinaryTag.MAP /* 7 */:
                return (oz1) this.B.getValue();
            case 8:
                return (oz1) this.y.getValue();
            default:
                Set set = this.i;
                if (set != null) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        throw st2.d(it);
                    }
                }
                throw new IllegalArgumentException("Unsupported uri scheme! Uri is: <" + nb0.e(uri) + "> " + (set != null ? Integer.valueOf(set.size()) : null) + " custom factories");
        }
    }

    public final oz1 b(xy0 xy0Var) {
        aq1.l(Boolean.valueOf(xy0Var.l.h <= 3));
        int i = xy0Var.c;
        if (i == 0) {
            return (oz1) this.p.getValue();
        }
        if (i == 2 || i == 3) {
            return (oz1) this.r.getValue();
        }
        Uri uri = xy0Var.b;
        uri.getClass();
        ya.i("Unsupported uri scheme for encoded image fetch! Uri is: ".concat(nb0.e(uri)));
        return null;
    }

    public final oz1 c(xy0 xy0Var) {
        ir0.d0();
        aq1.l(Boolean.valueOf(xy0Var.l.h <= 3));
        Uri uri = xy0Var.b;
        uri.getClass();
        int i = xy0Var.c;
        if (i == 0) {
            return (oz1) this.k.getValue();
        }
        if (i == 2 || i == 3) {
            return (oz1) this.l.getValue();
        }
        if (i == 4) {
            return (oz1) this.m.getValue();
        }
        Set set = this.i;
        if (set != null) {
            Iterator it = set.iterator();
            if (it.hasNext()) {
                throw st2.d(it);
            }
        }
        ya.i("Unsupported uri scheme for encoded image fetch! Uri is: ".concat(nb0.e(uri)));
        return null;
    }

    public final synchronized oz1 d(oz1 oz1Var) {
        oz1 oz1Var2;
        oz1Var2 = (oz1) this.j.get(oz1Var);
        if (oz1Var2 == null) {
            pz1 pz1Var = this.b;
            pz1Var.getClass();
            oz1Var.getClass();
            p70 p70Var = new p70(oz1Var, pz1Var.o, (ExecutorService) ((l) pz1Var.f).k);
            pz1 pz1Var2 = this.b;
            pz1Var2.getClass();
            p70 p70Var2 = new p70(pz1Var2.m, pz1Var2.n, p70Var, 3);
            this.j.put(oz1Var, p70Var2);
            oz1Var2 = p70Var2;
        }
        return oz1Var2;
    }

    public final oz1 e(oz1 oz1Var) {
        pz1 pz1Var = this.b;
        pz1Var.getClass();
        vl1 vl1Var = pz1Var.m;
        h10 h10Var = pz1Var.n;
        uh uhVar = new uh(h10Var, new wh(vl1Var, h10Var, oz1Var, 0), pz1Var.r);
        qs2 qs2Var = this.e;
        qs2Var.getClass();
        x23 x23Var = new x23(uhVar, qs2Var);
        vl1Var.getClass();
        h10Var.getClass();
        return new sh(vl1Var, h10Var, x23Var, 0);
    }

    public final oz1 f(eh1 eh1Var, h33[] h33VarArr) {
        u3 u3Var = new u3(g(eh1Var), 0);
        pz1 pz1Var = this.b;
        ez0 ez0Var = this.h;
        d33 d33Var = new d33((ExecutorService) ((l) pz1Var.f).l, pz1Var.a(u3Var, true, ez0Var));
        x23 x23Var = new x23(pz1Var.a(new u3((h33[]) Arrays.copyOf(h33VarArr, h33VarArr.length)), true, ez0Var), 1, d33Var);
        ir0.d0();
        pz1Var.getClass();
        return e(new y00(pz1Var.a, (ExecutorService) ((l) pz1Var.f).j, pz1Var.b, pz1Var.c, pz1Var.d, pz1Var.e, x23Var, pz1Var.q, pz1Var.p));
    }

    public final uh g(oz1 oz1Var) {
        boolean z = this.g;
        pz1 pz1Var = this.b;
        if (z) {
            ir0.d0();
            oz1Var = new p70(pz1Var.k, pz1Var.n, new p70(pz1Var.k, pz1Var.n, oz1Var), 0);
        }
        pz1Var.getClass();
        jp0 jp0Var = pz1Var.l;
        h10 h10Var = pz1Var.n;
        return new uh(h10Var, (oz1) new wh(jp0Var, h10Var, oz1Var, 1), pz1Var.r);
    }
}
