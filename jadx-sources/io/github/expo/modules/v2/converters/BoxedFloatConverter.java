package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/github/expo/modules/v2/converters/BoxedFloatConverter;", "Lio/github/expo/modules/v2/converters/PassthroughConverter;", "", "isNullable", "", "<init>", "(Z)V", "writeValue", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "value", "writeValue-uOnPpUM", "(Ljava/nio/ByteBuffer;F)V", "readValue", "readValue-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/lang/Float;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BoxedFloatConverter extends PassthroughConverter<Float> {
    public BoxedFloatConverter(boolean z) {
        super(CppType.INSTANCE.m217getBOX_FLOATz4oZPQ(), z, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.github.expo.modules.v2.converters.PassthroughConverter
    /* renamed from: readValue-R_h_rCc */
    public Float mo128readValueR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        return Float.valueOf(BinaryBuffer.m24getFloatimpl(buf));
    }

    /* renamed from: writeValue-uOnPpUM, reason: not valid java name */
    public void m133writeValueuOnPpUM(ByteBuffer buf, float value) {
        buf.getClass();
        BinaryBuffer.m51putFloatWPjWIpM(buf, value);
    }

    @Override // io.github.expo.modules.v2.converters.PassthroughConverter
    /* renamed from: writeValue-uOnPpUM */
    public /* bridge */ /* synthetic */ void mo129writeValueuOnPpUM(ByteBuffer byteBuffer, Float f) {
        m133writeValueuOnPpUM(byteBuffer, f.floatValue());
    }
}
