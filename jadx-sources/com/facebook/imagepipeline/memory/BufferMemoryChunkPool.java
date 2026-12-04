package com.facebook.imagepipeline.memory;

import defpackage.dm1;
import defpackage.gy1;
import defpackage.hy1;
import defpackage.mk;
import defpackage.yl1;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imagepipeline/memory/BufferMemoryChunkPool;", "Lyl1;", "Ldm1;", "memoryTrimmableRegistry", "Lgy1;", "poolParams", "Lhy1;", "bufferMemoryChunkPoolStatsTracker", "<init>", "(Ldm1;Lgy1;Lhy1;)V", "simple_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class BufferMemoryChunkPool extends yl1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferMemoryChunkPool(dm1 dm1Var, gy1 gy1Var, hy1 hy1Var) {
        super(dm1Var, gy1Var, hy1Var);
        dm1Var.getClass();
        gy1Var.getClass();
        hy1Var.getClass();
    }

    @Override // defpackage.rf
    public final Object b(int i) {
        return new mk(i);
    }
}
