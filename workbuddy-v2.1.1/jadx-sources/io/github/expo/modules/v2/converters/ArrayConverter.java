package io.github.expo.modules.v2.converters;

import defpackage.jv1;
import defpackage.mc;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\t2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0017J'\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\"\u001a\u00020#H\u0002¢\u0006\u0002\u0010$R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006%"}, d2 = {"Lio/github/expo/modules/v2/converters/ArrayConverter;", "T", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "<init>", "(Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;)V", "elementConverter", "", "elementClass", "Ljava/lang/Class;", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "isPassthrough", "", "()Z", "fromJni", "value", "(Ljava/lang/Object;)[Ljava/lang/Object;", "toJni", "([Ljava/lang/Object;)Ljava/lang/Object;", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;[Ljava/lang/Object;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)[Ljava/lang/Object;", "newArray", "size", "", "(I)[Ljava/lang/Object;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ArrayConverter<T> extends TypeConverter<T[]> {
    private final Class<?> elementClass;
    private final TypeConverter<Object> elementConverter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayConverter(TypeDescriptor.Parametrized parametrized) {
        super(parametrized.isNullable());
        parametrized.getClass();
        TypeConverter<?> converter = parametrized.getParams()[0].getConverter();
        converter.getClass();
        this.elementConverter = converter;
        Class<?> componentType = parametrized.getJavaClass().getComponentType();
        componentType = (componentType == null || componentType.isPrimitive()) ? null : componentType;
        if (componentType != null) {
            this.elementClass = componentType;
        } else {
            ya.f(parametrized.getJavaClass().getName().concat(" is not an object-array class, so it declares no element type"));
            throw null;
        }
    }

    private final T[] newArray(int size) {
        Object newInstance = Array.newInstance(this.elementClass, size);
        newInstance.getClass();
        return (T[]) ((Object[]) newInstance);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public T[] fromJni(Object value) {
        if (value == null) {
            if (getIsNullable()) {
                return null;
            }
            ya.i(jv1.g("A non-nullable ", CppType.m209toStringimpl(TypeCodes.m244getHeadz4oZPQ(getCodes())), " bridge value arrived as null"));
            return null;
        }
        T[] newArray = newArray(((List) value).size());
        int i = 0;
        if (this.elementConverter.isPassthrough()) {
            Iterator<T> it = ((Iterable) value).iterator();
            while (it.hasNext()) {
                newArray[i] = it.next();
                i++;
            }
        } else {
            Iterator<T> it2 = ((Iterable) value).iterator();
            while (it2.hasNext()) {
                newArray[i] = this.elementConverter.fromJni(it2.next());
                i++;
            }
        }
        return newArray;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: getCodes-pj4Pta4, reason: not valid java name */
    public int[] getCodes() {
        return CppType.m207pluswHJnekk(CppType.m204nullableIpqU398(CppType.INSTANCE.m229getLISTz4oZPQ(), getIsNullable()), this.elementConverter.getCodes());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: readFromBuffer-R_h_rCc */
    public T[] mo124readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (getIsNullable() && !BinaryBuffer.m16getBooleanimpl(buf)) {
            return null;
        }
        int m27getIntimpl = BinaryBuffer.m27getIntimpl(buf);
        T[] newArray = newArray(m27getIntimpl);
        for (int i = 0; i < m27getIntimpl; i++) {
            newArray[i] = this.elementConverter.mo124readFromBufferR_h_rCc(buf);
        }
        return newArray;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(T[] value) {
        if (this.elementConverter.isPassthrough()) {
            if (value != null) {
                return mc.C0(value);
            }
            return null;
        }
        if (value == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(value.length);
        for (T t : value) {
            arrayList.add(this.elementConverter.toJni(t));
        }
        return arrayList;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: writeToBuffer-uOnPpUM, reason: not valid java name and merged with bridge method [inline-methods] */
    public void mo125writeToBufferuOnPpUM(ByteBuffer buf, T[] value) {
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
        BinaryBuffer.m54putIntWPjWIpM(buf, value.length);
        for (T t : value) {
            this.elementConverter.mo125writeToBufferuOnPpUM(buf, t);
        }
    }
}
