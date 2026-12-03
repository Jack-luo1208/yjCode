package com.facebook.react.common.mapbuffer;

import com.facebook.jni.HybridClassBase;
import defpackage.a21;
import defpackage.ir0;
import defpackage.jv1;
import defpackage.kj1;
import defpackage.ld2;
import defpackage.lj1;
import defpackage.mj1;
import defpackage.us;
import defpackage.xp;
import defpackage.ya;
import defpackage.z01;
import defpackage.zo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0019\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "Lmj1;", "Ljava/nio/ByteBuffer;", "buffer", "", "offsetToMapBuffer", "<init>", "(Ljava/nio/ByteBuffer;I)V", "kd2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReadableMapBuffer extends HybridClassBase implements mj1 {
    public static final lj1[] k = lj1.values();
    public final ByteBuffer h;
    public final int i;
    public final int j;

    private ReadableMapBuffer(ByteBuffer byteBuffer, int i) {
        this.h = byteBuffer;
        this.i = i;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.j = byteBuffer.getShort(i) & 65535;
    }

    @Override // defpackage.mj1
    public final boolean a(int i) {
        return h(i) != -1;
    }

    public final ReadableMapBuffer c(int i) {
        ByteBuffer duplicate = this.h.duplicate();
        duplicate.position(i);
        return new ReadableMapBuffer(duplicate, i);
    }

    @Override // defpackage.mj1
    public final mj1 e(int i) {
        int l = l(i, lj1.l);
        return c(this.h.getInt(l) + k(this.j));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = ((ReadableMapBuffer) obj).h;
        ByteBuffer byteBuffer2 = this.h;
        if (byteBuffer2 == byteBuffer) {
            return true;
        }
        byteBuffer2.rewind();
        byteBuffer.rewind();
        return byteBuffer2.equals(byteBuffer);
    }

    @Override // defpackage.mj1
    public final boolean getBoolean(int i) {
        return this.h.getInt(l(i, lj1.h)) == 1;
    }

    @Override // defpackage.mj1
    /* renamed from: getCount, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    @Override // defpackage.mj1
    public final double getDouble(int i) {
        return this.h.getDouble(l(i, lj1.j));
    }

    @Override // defpackage.mj1
    public final int getInt(int i) {
        return this.h.getInt(l(i, lj1.i));
    }

    @Override // defpackage.mj1
    public final String getString(int i) {
        return m(l(i, lj1.k));
    }

    public final int h(int i) {
        mj1.d.getClass();
        z01 z01Var = kj1.b;
        int i2 = z01Var.h;
        if (i <= z01Var.i && i2 <= i) {
            short s = (short) i;
            int i3 = this.j - 1;
            int i4 = 0;
            while (i4 <= i3) {
                int i5 = (i4 + i3) >>> 1;
                int i6 = this.h.getShort(k(i5)) & 65535;
                int i7 = 65535 & s;
                if (a21.o(i6, i7) < 0) {
                    i4 = i5 + 1;
                } else {
                    if (a21.o(i6, i7) <= 0) {
                        return i5;
                    }
                    i3 = i5 - 1;
                }
            }
        }
        return -1;
    }

    public final int hashCode() {
        ByteBuffer byteBuffer = this.h;
        byteBuffer.rewind();
        return byteBuffer.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ld2(this);
    }

    public final int k(int i) {
        return (i * 12) + this.i + 2;
    }

    public final int l(int i, lj1 lj1Var) {
        int h = h(i);
        if (h == -1) {
            ya.f(jv1.d(i, "Key not found: "));
            return 0;
        }
        int i2 = this.h.getShort(k(h) + 2) & 65535;
        lj1 lj1Var2 = ir0.d.enableAndroidTextMeasurementOptimizations() ? k[i2] : lj1.values()[i2];
        if (lj1Var2 == lj1Var) {
            return k(h) + 4;
        }
        throw new IllegalStateException(("Expected " + lj1Var + " for key: " + i + ", found " + lj1Var2 + " instead.").toString());
    }

    public final String m(int i) {
        int k2 = k(this.j);
        ByteBuffer byteBuffer = this.h;
        int i2 = byteBuffer.getInt(i) + k2;
        int i3 = byteBuffer.getInt(i + 4);
        byte[] bArr = new byte[i3];
        byteBuffer.position(i2);
        byteBuffer.get(bArr, 0, i3);
        return new String(bArr, zo.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        us.n0(this, sb, null, null, null, new xp(23), 62);
        sb.append('}');
        return sb.toString();
    }
}
