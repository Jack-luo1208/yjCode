package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oq2 {
    public int a;
    public final int[] b = new int[10];

    public final int a() {
        return (this.a & 128) != 0 ? this.b[7] : WorkletsWebSocket.MAX_16_BIT_LENGTH;
    }

    public final void b(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i >= iArr.length) {
                return;
            }
            this.a = (1 << i) | this.a;
            iArr[i] = i2;
        }
    }
}
