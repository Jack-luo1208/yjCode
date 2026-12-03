package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hb {
    public final /* synthetic */ oc0 a;
    public final /* synthetic */ ib b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ya d;

    public hb(oc0 oc0Var, ib ibVar, String str, ya yaVar) {
        this.a = oc0Var;
        this.b = ibVar;
        this.c = str;
        this.d = yaVar;
    }

    public final Object a(zh0 zh0Var, ez2 ez2Var) {
        int intValue;
        sn snVar = new sn(1, a21.G(ez2Var));
        snVar.u();
        ab abVar = new ab(snVar, 0);
        final ib ibVar = this.b;
        HashMap hashMap = (HashMap) ibVar.d;
        final String str = this.c;
        Integer num = (Integer) hashMap.get(str);
        final ya yaVar = this.d;
        final oc0 oc0Var = this.a;
        if (num != null) {
            intValue = num.intValue();
        } else {
            final x7 d = ibVar.d();
            if (a21.h(Looper.myLooper(), Looper.getMainLooper())) {
                ibVar.f(str, d, oc0Var, yaVar);
            } else {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final qf2 qf2Var = new qf2();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cb
                    @Override // java.lang.Runnable
                    public final void run() {
                        ib ibVar2 = ib.this;
                        String str2 = str;
                        x7 x7Var = d;
                        oc0 oc0Var2 = oc0Var;
                        ya yaVar2 = yaVar;
                        qf2 qf2Var2 = qf2Var;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        try {
                            ibVar2.f(str2, x7Var, oc0Var2, yaVar2);
                        } catch (Throwable th) {
                            try {
                                qf2Var2.h = th;
                            } finally {
                                countDownLatch2.countDown();
                            }
                        }
                    }
                });
                countDownLatch.await();
                Throwable th = (Throwable) qf2Var.h;
                if (th != null) {
                    throw th;
                }
            }
            Integer num2 = (Integer) hashMap.get(str);
            if (num2 == null) {
                ya.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", oc0Var, " and input ", zh0Var, ". You must ensure the ActivityResultLauncher is registered before calling launch()");
                return null;
            }
            intValue = num2.intValue();
        }
        ((HashMap) ibVar.f).put(str, new eb(yaVar, abVar, oc0Var));
        ((HashMap) ibVar.g).put(str, zh0Var);
        ((ArrayList) ibVar.h).add(str);
        try {
            ibVar.e(intValue, oc0Var, zh0Var);
            return snVar.s();
        } catch (Exception e) {
            ((ArrayList) ibVar.h).remove(str);
            throw e;
        }
    }
}
