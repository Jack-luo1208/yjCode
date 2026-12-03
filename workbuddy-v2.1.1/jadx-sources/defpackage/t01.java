package defpackage;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t01 implements y73, qt0, v52 {
    public final JavaScriptTypedArray h;

    public t01(JavaScriptTypedArray javaScriptTypedArray) {
        javaScriptTypedArray.getClass();
        this.h = javaScriptTypedArray;
    }

    @Override // defpackage.y73
    public final int c() {
        return this.h.c();
    }

    @Override // defpackage.qt0
    public final Object get(int i) {
        if (i < 0 || i >= c()) {
            throw new IndexOutOfBoundsException();
        }
        return Integer.valueOf(this.h.read4Byte(i * 4));
    }

    @Override // defpackage.v52
    public final JavaScriptTypedArray h() {
        return this.h;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e0(this);
    }
}
