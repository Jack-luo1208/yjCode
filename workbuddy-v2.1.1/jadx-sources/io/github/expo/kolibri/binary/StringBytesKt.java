package io.github.expo.kolibri.binary;

import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080\b¨\u0006\u0005"}, d2 = {"copyAsciiTo", "", "", "destination", "", "runtime"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class StringBytesKt {
    public static final void copyAsciiTo(String str, byte[] bArr) {
        str.getClass();
        bArr.getClass();
        str.getBytes(0, str.length(), bArr, 0);
    }
}
