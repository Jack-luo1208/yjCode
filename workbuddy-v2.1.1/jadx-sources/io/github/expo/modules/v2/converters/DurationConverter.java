package io.github.expo.modules.v2.converters;

import defpackage.ab0;
import defpackage.jv1;
import defpackage.n20;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lio/github/expo/modules/v2/converters/DurationConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "Lab0;", "", "isNullable", "<init>", "(Z)V", "", "value", "fromJni-LV8wdWc", "(Ljava/lang/Object;)Lab0;", "fromJni", "toJni-BwNAW2A", "(Lab0;)Ljava/lang/Object;", "toJni", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "buf", "", "writeToBuffer-W7fVSFM", "(Ljava/nio/ByteBuffer;Lab0;)V", "writeToBuffer", "readFromBuffer-inQVWxQ", "(Ljava/nio/ByteBuffer;)Lab0;", "readFromBuffer", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "codes", "isPassthrough", "()Z", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DurationConverter extends TypeConverter<ab0> {
    public DurationConverter(boolean z) {
        super(z);
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: fromJni-LV8wdWc, reason: not valid java name and merged with bridge method [inline-methods] */
    public ab0 fromJni(Object value) {
        if (value != null) {
            return new ab0(n20.j0(((Double) value).doubleValue()));
        }
        if (getIsNullable()) {
            return null;
        }
        ya.i(jv1.g("A non-nullable ", CppType.m209toStringimpl(TypeCodes.m244getHeadz4oZPQ(getCodes())), " bridge value arrived as null"));
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: getCodes-pj4Pta4 */
    public int[] getCodes() {
        return getIsNullable() ? CppType.m210toTypeCodespj4Pta4(CppType.m204nullableIpqU398(CppType.INSTANCE.m216getBOX_DOUBLEz4oZPQ(), true)) : CppType.m210toTypeCodespj4Pta4(CppType.INSTANCE.m221getDOUBLEz4oZPQ());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: readFromBuffer-inQVWxQ, reason: not valid java name and merged with bridge method [inline-methods] */
    public ab0 mo124readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (!getIsNullable() || BinaryBuffer.m16getBooleanimpl(buf)) {
            return new ab0(n20.j0(BinaryBuffer.m20getDoubleimpl(buf)));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: toJni-BwNAW2A, reason: not valid java name and merged with bridge method [inline-methods] */
    public Object toJni(ab0 value) {
        if (value != null) {
            return Double.valueOf(ab0.g(value.h));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: writeToBuffer-W7fVSFM, reason: not valid java name and merged with bridge method [inline-methods] */
    public void mo125writeToBufferuOnPpUM(ByteBuffer buf, ab0 value) {
        buf.getClass();
        if (getIsNullable()) {
            BinaryBuffer.m43putBooleanWPjWIpM(buf, value != null);
            if (value == null) {
                return;
            }
        } else if (value == null) {
            ya.i("Cannot encode null into a non-nullable slot");
            return;
        }
        BinaryBuffer.m47putDoubleWPjWIpM(buf, ab0.g(value.h));
    }
}
