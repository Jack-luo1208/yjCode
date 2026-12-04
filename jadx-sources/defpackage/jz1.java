package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jz1 implements ThreadFactory {
    public final String a;
    public final AtomicInteger b = new AtomicInteger(1);

    public jz1(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        runnable.getClass();
        return new Thread(new ek1(this, runnable), this.a + "-" + this.b.getAndIncrement());
    }
}
