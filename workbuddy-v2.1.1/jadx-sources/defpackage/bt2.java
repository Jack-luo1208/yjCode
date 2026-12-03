package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bt2 implements Iterator {
    public static final bt2 i = new bt2(0);
    public final /* synthetic */ int h;

    public /* synthetic */ bt2(int i2) {
        this.h = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.h) {
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.h) {
            case 0:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.h) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
