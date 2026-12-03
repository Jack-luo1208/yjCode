package com.facebook.imagepipeline.nativecode;

import defpackage.aq1;
import defpackage.dz0;
import defpackage.ez0;
import defpackage.gy0;
import defpackage.z10;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class NativeJpegTranscoderFactory implements ez0 {
    public final int a;
    public final boolean b;
    public final boolean c;

    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.ez0
    public dz0 createImageTranscoder(gy0 gy0Var, boolean z) {
        if (gy0Var != z10.a) {
            return null;
        }
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.h = z;
        nativeJpegTranscoder.i = this.a;
        nativeJpegTranscoder.j = this.b;
        if (this.c) {
            aq1.v();
        }
        return nativeJpegTranscoder;
    }
}
