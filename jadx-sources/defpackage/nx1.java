package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.lang.reflect.Constructor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nx1 implements sy2 {
    public final Context a;
    public final ry0 b;
    public final g43 c;

    /* JADX WARN: Type inference failed for: r6v3, types: [h5] */
    /* JADX WARN: Type inference failed for: r9v1, types: [h5] */
    public nx1(Context context, tw2 tw2Var) {
        final int i;
        i30 i30Var;
        b10 b10Var;
        uy0 uy0Var = uy0.q;
        aq1.o("ImagePipelineFactory was not initialized!", uy0Var);
        this.a = context;
        this.b = uy0Var.c();
        g43 g43Var = new g43();
        this.c = g43Var;
        Resources resources = context.getResources();
        synchronized (i30.class) {
            try {
                i = 0;
                if (i30.g == null) {
                    i30.g = new i30(0);
                }
                i30Var = i30.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        ty0 ty0Var = uy0Var.b;
        final int i2 = 1;
        if (uy0Var.p == null) {
            px1 d = uy0Var.d();
            l lVar = ty0Var.g;
            gr0 gr0Var = ty0Var.t;
            ky a = uy0Var.a();
            gr0Var.getClass();
            if (!jo0.g) {
                try {
                    Class cls = Boolean.TYPE;
                    Class cls2 = Integer.TYPE;
                    Constructor constructor = AnimatedFactoryV2Impl.class.getConstructor(px1.class, lf0.class, ky.class, cls, cls, cls2, cls2, gq2.class, cls, vq0.class, cls, j5.class);
                    Boolean bool = Boolean.FALSE;
                    Object newInstance = constructor.newInstance(d, lVar, a, bool, bool, 30, Integer.valueOf(WorkletsWebSocket.CLOSE_NORMAL), null, bool, null, bool, null);
                    newInstance.getClass();
                    jo0.h = (AnimatedFactoryV2Impl) newInstance;
                } catch (Throwable unused) {
                }
                if (jo0.h != null) {
                    jo0.g = true;
                }
            }
            uy0Var.p = jo0.h;
        }
        AnimatedFactoryV2Impl animatedFactoryV2Impl = uy0Var.p;
        if (animatedFactoryV2Impl == null) {
            b10Var = null;
        } else {
            if (animatedFactoryV2Impl.m == null) {
                ?? r9 = new sy2() { // from class: h5
                    @Override // defpackage.sy2
                    public final Object get() {
                        int i3;
                        switch (i) {
                            case 0:
                                i3 = 2;
                                break;
                            default:
                                i3 = 3;
                                break;
                        }
                        return Integer.valueOf(i3);
                    }
                };
                gq2 gq2Var = animatedFactoryV2Impl.h;
                gq2 m20Var = gq2Var == null ? new m20((ExecutorService) ((l) animatedFactoryV2Impl.b).j) : gq2Var;
                ?? r6 = new sy2() { // from class: h5
                    @Override // defpackage.sy2
                    public final Object get() {
                        int i3;
                        switch (i2) {
                            case 0:
                                i3 = 2;
                                break;
                            default:
                                i3 = 3;
                                break;
                        }
                        return Integer.valueOf(i3);
                    }
                };
                if (animatedFactoryV2Impl.k == null) {
                    animatedFactoryV2Impl.k = new tw2(8, animatedFactoryV2Impl);
                }
                tw2 tw2Var2 = animatedFactoryV2Impl.k;
                tw2Var2.getClass();
                if (y83.i == null) {
                    y83.i = new y83();
                }
                y83 y83Var = y83.i;
                y83Var.getClass();
                RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
                realtimeSinceBootClock.getClass();
                animatedFactoryV2Impl.m = new b10(tw2Var2, y83Var, m20Var, realtimeSinceBootClock, animatedFactoryV2Impl.a, animatedFactoryV2Impl.c, r9, r6, new e10(2, Boolean.valueOf(animatedFactoryV2Impl.e)), new e10(2, Boolean.valueOf(animatedFactoryV2Impl.d)), new e10(2, Integer.valueOf(animatedFactoryV2Impl.f)), new e10(2, Integer.valueOf(animatedFactoryV2Impl.g)), animatedFactoryV2Impl.i, animatedFactoryV2Impl.j);
            }
            b10Var = animatedFactoryV2Impl.m;
        }
        o23 o23Var = uy0Var.b.t.h ? new o23() : null;
        if (y83.i == null) {
            y83.i = new y83();
        }
        y83 y83Var2 = y83.i;
        vl1 vl1Var = this.b.f;
        e10 e10Var = (e10) tw2Var.i;
        g43Var.i = resources;
        g43Var.j = i30Var;
        g43Var.k = b10Var;
        g43Var.l = o23Var;
        g43Var.m = y83Var2;
        g43Var.n = vl1Var;
        g43Var.o = e10Var;
    }

    @Override // defpackage.sy2
    public final Object get() {
        return new mx1(this.a, this.c, this.b);
    }
}
