package defpackage;

import android.os.Process;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bi2 extends Thread {
    public final int h;

    public bi2(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.h = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.h);
        super.run();
    }
}
