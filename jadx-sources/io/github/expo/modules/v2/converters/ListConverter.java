package io.github.expo.modules.v2.converters;

import defpackage.jv1;
import defpackage.mc;
import defpackage.w82;
import defpackage.ws;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J6\u0010\f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0082\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lio/github/expo/modules/v2/converters/ListConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "typeDescriptor", "<init>", "(Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;)V", "T", "values", "Lkotlin/Function1;", "", "putElement", "iterateOver", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "value", "fromJni", "(Ljava/lang/Object;)Ljava/util/List;", "toJni", "(Ljava/util/List;)Ljava/lang/Object;", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "buf", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "writeToBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/List;", "readFromBuffer", "Lio/github/expo/modules/v2/types/TypeDescriptor$ObjectLike;", "elementDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$ObjectLike;", "elementConverter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "Lio/github/expo/modules/v2/types/TypeCodes;", "codes", "[I", "getCodes-pj4Pta4", "()[I", "", "isPassthrough", "()Z", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ListConverter extends TypeConverter<List<?>> {
    private final int[] codes;
    private final TypeConverter<Object> elementConverter;
    private final TypeDescriptor.ObjectLike elementDescriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListConverter(TypeDescriptor.Parametrized parametrized) {
        super(parametrized.isNullable());
        parametrized.getClass();
        TypeDescriptor.ObjectLike objectLike = parametrized.getParams()[0];
        this.elementDescriptor = objectLike;
        TypeConverter<?> converter = objectLike.getConverter();
        converter.getClass();
        this.elementConverter = converter;
        this.codes = CppType.m207pluswHJnekk(CppType.m204nullableIpqU398(CppType.INSTANCE.m229getLISTz4oZPQ(), getIsNullable()), converter.getCodes());
    }

    private final <T> void iterateOver(List<?> values, Function1 putElement) {
        values.getClass();
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            putElement.invoke(it.next());
        }
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public List<?> fromJni(Object value) {
        if (value == null) {
            if (getIsNullable()) {
                return null;
            }
            ya.i(jv1.g("A non-nullable ", CppType.m209toStringimpl(TypeCodes.m244getHeadz4oZPQ(getCodes())), " bridge value arrived as null"));
            return null;
        }
        List<?> list = (List) value;
        if (this.elementConverter.isPassthrough()) {
            return list;
        }
        Iterable iterable = (Iterable) value;
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(this.elementConverter.fromJni(it.next()));
        }
        return arrayList;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: getCodes-pj4Pta4, reason: from getter */
    public int[] getCodes() {
        return this.codes;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return this.elementConverter.isPassthrough();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List<?>] */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: readFromBuffer-R_h_rCc, reason: avoid collision after fix types in other method */
    public List<?> mo124readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        ?? r1 = 0;
        if (getIsNullable() && !BinaryBuffer.m16getBooleanimpl(buf)) {
            return null;
        }
        int m27getIntimpl = BinaryBuffer.m27getIntimpl(buf);
        if (!this.elementConverter.getIsNullable()) {
            TypeConverter<Object> typeConverter = this.elementConverter;
            if (typeConverter instanceof PassthroughConverter) {
                int kind = ((PassthroughConverter) typeConverter).getKind();
                CppType.Companion companion = CppType.INSTANCE;
                if (CppType.m199equalsimpl0(kind, companion.m216getBOX_DOUBLEz4oZPQ())) {
                    r1 = mc.y0(BinaryBuffer.m22getDoublesimpl(buf, m27getIntimpl));
                } else if (CppType.m199equalsimpl0(kind, companion.m218getBOX_INTz4oZPQ())) {
                    r1 = mc.A0(BinaryBuffer.m29getIntsimpl(buf, m27getIntimpl));
                } else if (CppType.m199equalsimpl0(kind, companion.m219getBOX_LONGz4oZPQ())) {
                    r1 = mc.B0(BinaryBuffer.m34getLongsimpl(buf, m27getIntimpl));
                } else if (CppType.m199equalsimpl0(kind, companion.m217getBOX_FLOATz4oZPQ())) {
                    r1 = mc.z0(BinaryBuffer.m26getFloatsimpl(buf, m27getIntimpl));
                } else if (CppType.m199equalsimpl0(kind, companion.m215getBOX_BOOLEANz4oZPQ())) {
                    r1 = new ArrayList(m27getIntimpl);
                    for (int i = 0; i < m27getIntimpl; i++) {
                        r1.add(Boolean.valueOf(BinaryBuffer.m16getBooleanimpl(buf)));
                    }
                } else if (CppType.m199equalsimpl0(kind, companion.m221getDOUBLEz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m225getINTz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m230getLONGz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m223getFLOATz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m213getBOOLEANz4oZPQ())) {
                    w82.r("List has to use boxed types");
                    return null;
                }
                if (r1 != 0) {
                    return r1;
                }
            }
        }
        ArrayList arrayList = new ArrayList(m27getIntimpl);
        for (int i2 = 0; i2 < m27getIntimpl; i2++) {
            arrayList.add(this.elementConverter.mo124readFromBufferR_h_rCc(buf));
        }
        return arrayList;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(List<?> value) {
        if (this.elementConverter.isPassthrough()) {
            return value;
        }
        if (value == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ws.T(value));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(this.elementConverter.toJni(it.next()));
        }
        return arrayList;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: writeToBuffer-uOnPpUM, reason: avoid collision after fix types in other method and not valid java name and merged with bridge method [inline-methods] */
    public void mo125writeToBufferuOnPpUM(ByteBuffer buf, List<?> value) {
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
        BinaryBuffer.m54putIntWPjWIpM(buf, value.size());
        if (!this.elementConverter.getIsNullable()) {
            TypeConverter<Object> typeConverter = this.elementConverter;
            if (typeConverter instanceof PassthroughConverter) {
                int kind = ((PassthroughConverter) typeConverter).getKind();
                CppType.Companion companion = CppType.INSTANCE;
                if (CppType.m199equalsimpl0(kind, companion.m216getBOX_DOUBLEz4oZPQ())) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        BinaryBuffer.m47putDoubleWPjWIpM(buf, ((Number) it.next()).doubleValue());
                    }
                    return;
                }
                if (CppType.m199equalsimpl0(kind, companion.m218getBOX_INTz4oZPQ())) {
                    Iterator<T> it2 = value.iterator();
                    while (it2.hasNext()) {
                        BinaryBuffer.m54putIntWPjWIpM(buf, ((Number) it2.next()).intValue());
                    }
                    return;
                }
                if (CppType.m199equalsimpl0(kind, companion.m219getBOX_LONGz4oZPQ())) {
                    Iterator<T> it3 = value.iterator();
                    while (it3.hasNext()) {
                        BinaryBuffer.m58putLongWPjWIpM(buf, ((Number) it3.next()).longValue());
                    }
                    return;
                }
                if (CppType.m199equalsimpl0(kind, companion.m217getBOX_FLOATz4oZPQ())) {
                    Iterator<T> it4 = value.iterator();
                    while (it4.hasNext()) {
                        BinaryBuffer.m51putFloatWPjWIpM(buf, ((Number) it4.next()).floatValue());
                    }
                    return;
                } else if (CppType.m199equalsimpl0(kind, companion.m215getBOX_BOOLEANz4oZPQ())) {
                    Iterator<T> it5 = value.iterator();
                    while (it5.hasNext()) {
                        BinaryBuffer.m43putBooleanWPjWIpM(buf, ((Boolean) it5.next()).booleanValue());
                    }
                    return;
                } else if (CppType.m199equalsimpl0(kind, companion.m221getDOUBLEz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m225getINTz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m230getLONGz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m223getFLOATz4oZPQ()) || CppType.m199equalsimpl0(kind, companion.m213getBOOLEANz4oZPQ())) {
                    w82.r("List has to use boxed types");
                    return;
                }
            }
        }
        Iterator<?> it6 = value.iterator();
        while (it6.hasNext()) {
            this.elementConverter.mo125writeToBufferuOnPpUM(buf, it6.next());
        }
    }
}
