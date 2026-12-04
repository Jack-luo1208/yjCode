package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tm0 implements zb0 {
    public final Context h;
    public final sm0 i;
    public final nb0 j;
    public final Object k = new Object();
    public Handler l;
    public ThreadPoolExecutor m;
    public ThreadPoolExecutor n;
    public a21 o;

    public tm0(Context context, sm0 sm0Var) {
        bq1.g("Context cannot be null", context);
        this.h = context.getApplicationContext();
        this.i = sm0Var;
        this.j = um0.d;
    }

    @Override // defpackage.zb0
    public final void a(a21 a21Var) {
        synchronized (this.k) {
            this.o = a21Var;
        }
        synchronized (this.k) {
            try {
                if (this.o == null) {
                    return;
                }
                if (this.m == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ku("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.n = threadPoolExecutor;
                    this.m = threadPoolExecutor;
                }
                this.m.execute(new x4(22, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.k) {
            try {
                this.o = null;
                Handler handler = this.l;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.l = null;
                ThreadPoolExecutor threadPoolExecutor = this.n;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.m = null;
                this.n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final in0 c() {
        try {
            nb0 nb0Var = this.j;
            Context context = this.h;
            sm0 sm0Var = this.i;
            nb0Var.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{sm0Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            f4 a = rm0.a(context, Collections.unmodifiableList(arrayList));
            int i = a.i;
            if (i != 0) {
                ka1.d(st2.g("fetchFonts failed (", i, ")"));
                return null;
            }
            in0[] in0VarArr = (in0[]) ((List) a.j).get(0);
            if (in0VarArr != null && in0VarArr.length != 0) {
                return in0VarArr[0];
            }
            ka1.d("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            w82.l("provider not found", e);
            return null;
        }
    }
}
