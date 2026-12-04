package defpackage;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ii {
    public static final ii c = new ii();
    public final ExecutorService a;
    public final ch b;

    public ii() {
        ExecutorService executorService;
        String property = System.getProperty("java.runtime.name");
        if (property == null ? false : property.toLowerCase(Locale.US).contains("android")) {
            q4 q4Var = q4.b;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(q4.c, q4.d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorService = threadPoolExecutor;
        } else {
            executorService = Executors.newCachedThreadPool();
        }
        this.a = executorService;
        Executors.newSingleThreadScheduledExecutor();
        ch chVar = new ch(4);
        chVar.i = new ThreadLocal();
        this.b = chVar;
    }
}
