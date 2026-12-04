package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class JSRuntimeFactory {
    private final HybridData mHybridData;

    static {
        SoLoader.m("rninstance");
    }

    public JSRuntimeFactory(HybridData hybridData) {
        hybridData.getClass();
        this.mHybridData = hybridData;
    }
}
