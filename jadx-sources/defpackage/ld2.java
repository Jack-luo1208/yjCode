package defpackage;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ld2 implements Iterator, n81 {
    public int h;
    public final int i;
    public final /* synthetic */ ReadableMapBuffer j;

    public ld2(ReadableMapBuffer readableMapBuffer) {
        this.j = readableMapBuffer;
        this.i = readableMapBuffer.j - 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h <= this.i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        this.h = i + 1;
        lj1[] lj1VarArr = ReadableMapBuffer.k;
        ReadableMapBuffer readableMapBuffer = this.j;
        return new kd2(readableMapBuffer, readableMapBuffer.k(i));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
