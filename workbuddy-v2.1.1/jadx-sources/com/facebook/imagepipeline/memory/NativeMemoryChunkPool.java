package com.facebook.imagepipeline.memory;

import defpackage.dm1;
import defpackage.gy1;
import defpackage.hy1;
import defpackage.yl1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class NativeMemoryChunkPool extends yl1 {
    public NativeMemoryChunkPool(dm1 dm1Var, gy1 gy1Var, hy1 hy1Var) {
        super(dm1Var, gy1Var, hy1Var);
    }

    @Override // defpackage.rf
    public final Object b(int i) {
        return new NativeMemoryChunk(i);
    }
}
