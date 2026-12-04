package defpackage;

import android.util.SparseIntArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.StringScratchKt;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dy1 {
    public final gy1 a;
    public final ms1 b;
    public final gy1 c;
    public final ls1 d;
    public final gy1 e;
    public final ms1 f;
    public final gy1 g;
    public final ms1 h;
    public final String i;
    public final int j;

    public dy1(ms1 ms1Var) {
        ir0.d0();
        this.a = new gy1(f10.a);
        ms1 u = ms1.u();
        u.getClass();
        this.b = u;
        int i = t10.a;
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (int i2 = 131072; i2 <= 4194304; i2 *= 2) {
            sparseIntArray.put(i2, i);
        }
        this.c = new gy1(sparseIntArray, 131072, 4194304, i);
        ls1 E = ls1.E();
        E.getClass();
        this.d = E;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 5);
        sparseIntArray2.put(2048, 5);
        sparseIntArray2.put(StringScratchKt.MAX_RETAINED_STRING_UNITS, 5);
        sparseIntArray2.put(8192, 5);
        sparseIntArray2.put(16384, 5);
        sparseIntArray2.put(32768, 5);
        sparseIntArray2.put(WorkletsWebSocket.MAX_HANDSHAKE_BYTES, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(262144, 2);
        sparseIntArray2.put(524288, 2);
        sparseIntArray2.put(1048576, 2);
        this.e = new gy1(sparseIntArray2);
        ms1 u2 = ms1.u();
        u2.getClass();
        this.f = u2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(16384, 5);
        this.g = new gy1(sparseIntArray3);
        ms1 u3 = ms1.u();
        u3.getClass();
        this.h = u3;
        this.i = "legacy";
        this.j = 4194304;
        ir0.d0();
    }
}
