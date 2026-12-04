package com.facebook.react.devsupport.inspector;

import defpackage.a21;
import defpackage.st2;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class FrameTimingSequence {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final byte[] e;
    public final long f;

    public FrameTimingSequence(int i, int i2, long j, long j2, byte[] bArr, long j3) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameTimingSequence)) {
            return false;
        }
        FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
        return this.a == frameTimingSequence.a && this.b == frameTimingSequence.b && this.c == frameTimingSequence.c && this.d == frameTimingSequence.d && a21.h(this.e, frameTimingSequence.e) && this.f == frameTimingSequence.f;
    }

    public final int hashCode() {
        int hashCode = (Long.hashCode(this.d) + ((Long.hashCode(this.c) + st2.b(this.b, Integer.hashCode(this.a) * 31, 31)) * 31)) * 31;
        byte[] bArr = this.e;
        return Long.hashCode(this.f) + ((hashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.e);
        StringBuilder p = st2.p("FrameTimingSequence(id=", this.a, ", threadId=", this.b, ", beginTimestamp=");
        p.append(this.c);
        p.append(", endTimestamp=");
        p.append(this.d);
        p.append(", screenshot=");
        p.append(arrays);
        p.append(", vsyncIntervalNanos=");
        p.append(this.f);
        p.append(")");
        return p.toString();
    }
}
