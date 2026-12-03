package com.facebook.common.time;

import android.os.SystemClock;
import defpackage.ho1;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class RealtimeSinceBootClock implements ho1 {
    public static final RealtimeSinceBootClock a = new RealtimeSinceBootClock();

    public static RealtimeSinceBootClock get() {
        return a;
    }

    @Override // defpackage.ho1
    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.ho1
    public final long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
    }
}
