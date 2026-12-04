package io.github.expo.modules.v2.converters;

import defpackage.a21;
import defpackage.jv1;
import defpackage.mc;
import defpackage.q;
import defpackage.st2;
import defpackage.tj1;
import defpackage.us;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.Enumerable;
import io.github.expo.modules.v2.logging.Logger;
import io.github.expo.modules.v2.logging.PlatformLoggerKt;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeCodes;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001:\u0001'B#\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J\u0014\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u0010H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lio/github/expo/modules/v2/converters/EnumConverter;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "enumClass", "Ljava/lang/Class;", "isNullable", "", "<init>", "(Ljava/lang/Class;Z)V", "constants", "", "[Ljava/lang/Enum;", "property", "Ljava/lang/reflect/Field;", "isIntBacked", "jsValues", "", "[Ljava/lang/Object;", "constantsByValue", "", "codes", "Lio/github/expo/modules/v2/types/TypeCodes;", "getCodes-pj4Pta4", "()[I", "isPassthrough", "()Z", "fromJni", "value", "toJni", "writeToBuffer", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "writeToBuffer-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/lang/Enum;)V", "readFromBuffer", "readFromBuffer-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/lang/Enum;", "entryOf", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EnumConverter extends TypeConverter<Enum<?>> {
    private static final Companion Companion = new Companion(null);
    private static final Set<Class<?>> warnedEnums;
    private final Enum<?>[] constants;
    private final Map<Object, Enum<?>> constantsByValue;
    private final Class<? extends Enum<?>> enumClass;
    private final boolean isIntBacked;
    private final Object[] jsValues;
    private final Field property;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\u0006R\u0018\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/github/expo/modules/v2/converters/EnumConverter$Companion;", "", "<init>", "()V", "warnedEnums", "", "Ljava/lang/Class;", "propertyOf", "Ljava/lang/reflect/Field;", "enumClass", "", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence propertyOf$lambda$2(Field field) {
            return st2.k(field.getName(), ": ", field.getType().getSimpleName());
        }

        public final Field propertyOf(Class<? extends Enum<?>> enumClass) {
            enumClass.getClass();
            Field[] declaredFields = enumClass.getDeclaredFields();
            declaredFields.getClass();
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                    arrayList.add(field);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            Field field2 = (Field) us.z0(arrayList);
            if (field2 != null) {
                Field field3 = (a21.h(field2.getType(), String.class) || a21.h(field2.getType(), Integer.TYPE)) ? field2 : null;
                if (field3 != null) {
                    field3.setAccessible(true);
                    return field3;
                }
            }
            throw new IllegalArgumentException(enumClass.getName() + " cannot cross to JavaScript: an enum crosses by its entry names, or by the value of its only property when that property is a String or an Int, but it declares " + us.o0(arrayList, null, null, null, new a(), 31) + ". Give it a single String or Int property, or remove its properties");
        }
    }

    static {
        ConcurrentHashMap.KeySetView newKeySet = ConcurrentHashMap.newKeySet();
        newKeySet.getClass();
        warnedEnums = newKeySet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumConverter(Class<? extends Enum<?>> cls, boolean z) {
        super(z);
        Object name;
        cls.getClass();
        this.enumClass = cls;
        if (!Enumerable.class.isAssignableFrom(cls) && warnedEnums.add(cls)) {
            Logger.warn$default(PlatformLoggerKt.getPlatformLogger(), cls.getName().concat(" does not implement io.github.expo.modules.v2.Enumerable. It crosses to JavaScript here, but R8 keeps an enum's entries and its property only when it does, so a release build may fail on it or send its entry names instead"), null, 2, null);
        }
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            ya.f(cls.getName().concat(" lost its entries to R8: an enum that crosses to JavaScript must implement io.github.expo.modules.v2.Enumerable"));
            throw null;
        }
        Enum<?>[] enumArr = (Enum[]) enumConstants;
        this.constants = enumArr;
        Field propertyOf = Companion.propertyOf(cls);
        this.property = propertyOf;
        this.isIntBacked = a21.h(propertyOf != null ? propertyOf.getType() : null, Integer.TYPE);
        int length = enumArr.length;
        Object[] objArr = new Object[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Field field = this.property;
            if (field == null || (name = field.get(this.constants[i2])) == null) {
                name = this.constants[i2].name();
            }
            objArr[i2] = name;
        }
        this.jsValues = objArr;
        ArrayList arrayList = new ArrayList(length);
        int i3 = 0;
        while (i < length) {
            arrayList.add(new Pair(objArr[i], this.constants[i3]));
            i++;
            i3++;
        }
        this.constantsByValue = tj1.s0(arrayList);
    }

    private final Enum<?> entryOf(Object value) {
        Enum<?> r0 = this.constantsByValue.get(value);
        if (r0 != null) {
            return r0;
        }
        throw new IllegalArgumentException("'" + value + "' is not a valid " + this.enumClass.getSimpleName() + ". Pass one of: " + mc.u0(this.jsValues, null, null, null, new q(2, this), 31));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence entryOf$lambda$6(EnumConverter enumConverter, Object obj) {
        obj.getClass();
        if (enumConverter.isIntBacked) {
            return String.valueOf(obj);
        }
        return "'" + obj + "'";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Enum<?> fromJni(Object value) {
        if (value != null) {
            return entryOf(value);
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
        return CppType.m210toTypeCodespj4Pta4(!this.isIntBacked ? CppType.m204nullableIpqU398(CppType.INSTANCE.m235getSTRINGz4oZPQ(), getIsNullable()) : getIsNullable() ? CppType.m204nullableIpqU398(CppType.INSTANCE.m218getBOX_INTz4oZPQ(), true) : CppType.INSTANCE.m225getINTz4oZPQ());
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public boolean isPassthrough() {
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: readFromBuffer-R_h_rCc */
    public Enum<?> mo124readFromBufferR_h_rCc(ByteBuffer buf) {
        buf.getClass();
        if (!getIsNullable() || BinaryBuffer.m16getBooleanimpl(buf)) {
            return entryOf(this.isIntBacked ? Integer.valueOf(BinaryBuffer.m27getIntimpl(buf)) : BinaryBuffer.m38getStringimpl(buf));
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    public Object toJni(Enum<?> value) {
        if (value != null) {
            return this.jsValues[value.ordinal()];
        }
        return null;
    }

    @Override // io.github.expo.modules.v2.converters.TypeConverter
    /* renamed from: writeToBuffer-uOnPpUM, reason: avoid collision after fix types in other method and not valid java name and merged with bridge method [inline-methods] */
    public void mo125writeToBufferuOnPpUM(ByteBuffer buf, Enum<?> value) {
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
        boolean z = this.isIntBacked;
        Object[] objArr = this.jsValues;
        if (z) {
            Object obj = objArr[value.ordinal()];
            obj.getClass();
            BinaryBuffer.m54putIntWPjWIpM(buf, ((Integer) obj).intValue());
        } else {
            Object obj2 = objArr[value.ordinal()];
            obj2.getClass();
            BinaryBuffer.m62putStringWPjWIpM(buf, (String) obj2);
        }
    }
}
