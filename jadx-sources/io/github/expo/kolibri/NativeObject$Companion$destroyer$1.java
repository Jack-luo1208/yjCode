package io.github.expo.kolibri;

import defpackage.a21;
import defpackage.es0;
import defpackage.fs0;
import defpackage.rs0;
import io.github.expo.kolibri.Cleaner;
import io.github.expo.kolibri.NativeObject;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* synthetic */ class NativeObject$Companion$destroyer$1 implements Cleaner.PointerFree, fs0 {
    final /* synthetic */ NativeObject.Companion $tmp0;

    public NativeObject$Companion$destroyer$1(NativeObject.Companion companion) {
        this.$tmp0 = companion;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Cleaner.PointerFree) && (obj instanceof fs0)) {
            return a21.h(getFunctionDelegate(), ((fs0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // io.github.expo.kolibri.Cleaner.PointerFree
    public final void free(long j) {
        this.$tmp0.nativeDestroy(j);
    }

    @Override // defpackage.fs0
    public final es0 getFunctionDelegate() {
        return new rs0(1, this.$tmp0, NativeObject.Companion.class, "nativeDestroy", "nativeDestroy(J)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
