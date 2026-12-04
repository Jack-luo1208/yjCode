package io.github.expo.modules.v2.converters;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/github/expo/modules/v2/converters/BooleanConverter;", "Lio/github/expo/modules/v2/converters/NonNullablePassthroughConverter;", "", "<init>", "()V", "writeValue", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "value", "writeValue-uOnPpUM", "(Ljava/nio/ByteBuffer;Z)V", "readValue", "readValue-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/lang/Boolean;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BooleanConverter extends NonNullablePassthroughConverter<Boolean> {
    public BooleanConverter() {
        super(CppType.INSTANCE.m213getBOOLEANz4oZPQ(), null);
    }

    @Override // io.github.expo.modules.v2.converters.PassthroughConverter
    /* renamed from: readValue-R_h_rCc, reason: not valid java name */
    public Boolean mo128readValueR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        return Boolean.valueOf(BinaryBuffer.m16getBooleanimpl(buf));
    }

    @Override // io.github.expo.modules.v2.converters.PassthroughConverter
    /* renamed from: writeValue-uOnPpUM, reason: not valid java name */
    public /* bridge */ /* synthetic */ void mo129writeValueuOnPpUM(ByteBuffer byteBuffer, Object obj) {
        m130writeValueuOnPpUM(byteBuffer, ((Boolean) obj).booleanValue());
    }

    /* renamed from: writeValue-uOnPpUM, reason: not valid java name */
    public void m130writeValueuOnPpUM(ByteBuffer buf, boolean value) {
        buf.getClass();
        BinaryBuffer.m43putBooleanWPjWIpM(buf, value);
    }
}
