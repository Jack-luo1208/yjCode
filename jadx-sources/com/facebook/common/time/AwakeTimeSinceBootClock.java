package com.facebook.common.time;

import defpackage.ho1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class AwakeTimeSinceBootClock implements ho1 {
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // defpackage.ho1
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // defpackage.ho1
    public long nowNanos() {
        return System.nanoTime();
    }
}
