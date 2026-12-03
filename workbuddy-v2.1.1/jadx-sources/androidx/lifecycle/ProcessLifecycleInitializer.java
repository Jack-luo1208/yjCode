package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.b01;
import defpackage.hf1;
import defpackage.jf1;
import defpackage.kf1;
import defpackage.lz1;
import defpackage.mz1;
import defpackage.rz;
import defpackage.w82;
import defpackage.zc0;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lb01;", "Lnf1;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements b01 {
    @Override // defpackage.b01
    public final List a() {
        return zc0.h;
    }

    @Override // defpackage.b01
    public final Object b(Context context) {
        context.getClass();
        rz G = rz.G(context);
        G.getClass();
        if (!((HashSet) G.j).contains(ProcessLifecycleInitializer.class)) {
            w82.r("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!kf1.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new jf1());
        }
        mz1 mz1Var = mz1.p;
        mz1Var.getClass();
        mz1Var.l = new Handler();
        mz1Var.m.d(hf1.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new lz1(mz1Var));
        return mz1Var;
    }
}
