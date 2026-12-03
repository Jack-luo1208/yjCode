package defpackage;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kd2 {
    public final int a;
    public final /* synthetic */ ReadableMapBuffer b;

    public kd2(ReadableMapBuffer readableMapBuffer, int i) {
        this.b = readableMapBuffer;
        this.a = i;
    }

    public final void a(lj1 lj1Var) {
        lj1 f = f();
        if (lj1Var == f) {
            return;
        }
        throw new IllegalStateException(("Expected " + lj1Var + " for key: " + (this.b.h.getShort(this.a) & 65535) + " found " + f + " instead.").toString());
    }

    public final double b() {
        a(lj1.j);
        return this.b.h.getDouble(this.a + 4);
    }

    public final int c() {
        a(lj1.i);
        return this.b.h.getInt(this.a + 4);
    }

    public final mj1 d() {
        a(lj1.l);
        int i = this.a + 4;
        lj1[] lj1VarArr = ReadableMapBuffer.k;
        ReadableMapBuffer readableMapBuffer = this.b;
        return readableMapBuffer.c(readableMapBuffer.h.getInt(i) + readableMapBuffer.k(readableMapBuffer.j));
    }

    public final String e() {
        a(lj1.k);
        int i = this.a + 4;
        lj1[] lj1VarArr = ReadableMapBuffer.k;
        return this.b.m(i);
    }

    public final lj1 f() {
        ByteBuffer byteBuffer = this.b.h;
        boolean enableAndroidTextMeasurementOptimizations = ir0.d.enableAndroidTextMeasurementOptimizations();
        int i = this.a;
        return enableAndroidTextMeasurementOptimizations ? ReadableMapBuffer.k[byteBuffer.getShort(i + 2) & 65535] : lj1.values()[byteBuffer.getShort(i + 2) & 65535];
    }
}
