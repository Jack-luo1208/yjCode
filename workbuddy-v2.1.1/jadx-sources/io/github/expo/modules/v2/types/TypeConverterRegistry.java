package io.github.expo.modules.v2.types;

import defpackage.ab0;
import defpackage.jr0;
import defpackage.oc2;
import defpackage.ya;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.SharedRef;
import io.github.expo.modules.v2.TypedArray;
import io.github.expo.modules.v2.cache.ClassCache;
import io.github.expo.modules.v2.converters.ArrayConverter;
import io.github.expo.modules.v2.converters.EnumConverter;
import io.github.expo.modules.v2.converters.JsHandleConverter;
import io.github.expo.modules.v2.converters.ListConverter;
import io.github.expo.modules.v2.converters.MapConverter;
import io.github.expo.modules.v2.converters.RecordConverter;
import io.github.expo.modules.v2.converters.SetConverter;
import io.github.expo.modules.v2.converters.SharedObjectConverter;
import io.github.expo.modules.v2.converters.SharedRefConverter;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.jsi.JavaScriptValue;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordType;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.CppType;
import io.github.expo.modules.v2.types.TypeConverterRegistry;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/github/expo/modules/v2/types/TypeConverterRegistry;", "", "<init>", "()V", "simpleConvertersCache", "Lio/github/expo/modules/v2/cache/ClassCache;", "converter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Simple;", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TypeConverterRegistry {
    public static final TypeConverterRegistry INSTANCE = new TypeConverterRegistry();
    private static final ClassCache simpleConvertersCache;

    static {
        ClassCache.ClassCacheBuilder classCacheBuilder = new ClassCache.ClassCacheBuilder();
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Boolean.class, TypeConverterRegistry$simpleConvertersCache$1$1.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Integer.class, TypeConverterRegistry$simpleConvertersCache$1$2.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Long.class, TypeConverterRegistry$simpleConvertersCache$1$3.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Float.class, TypeConverterRegistry$simpleConvertersCache$1$4.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Double.class, TypeConverterRegistry$simpleConvertersCache$1$5.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(String.class, TypeConverterRegistry$simpleConvertersCache$1$6.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Unit.class, TypeConverterRegistry$simpleConvertersCache$1$7.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(Object.class, TypeConverterRegistry$simpleConvertersCache$1$8.INSTANCE));
        CppType.Companion companion = CppType.INSTANCE;
        final int m228getJS_VALUEz4oZPQ = companion.m228getJS_VALUEz4oZPQ();
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(JavaScriptValue.class, new Function1() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$simpleConvertersCache$lambda$2$$inlined$selectJsHandleConverter-mxgigVc$1
            public final TypeConverter<Object> invoke(boolean z) {
                return new JsHandleConverter(m228getJS_VALUEz4oZPQ, z, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }
        }));
        final int m227getJS_OBJECTz4oZPQ = companion.m227getJS_OBJECTz4oZPQ();
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(JavaScriptObject.class, new Function1() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$simpleConvertersCache$lambda$2$$inlined$selectJsHandleConverter-mxgigVc$2
            public final TypeConverter<Object> invoke(boolean z) {
                return new JsHandleConverter(m227getJS_OBJECTz4oZPQ, z, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }
        }));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(TypedArray.class, TypeConverterRegistry$simpleConvertersCache$1$11.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(ab0.class, TypeConverterRegistry$simpleConvertersCache$1$12.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(File.class, TypeConverterRegistry$simpleConvertersCache$1$13.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(URL.class, TypeConverterRegistry$simpleConvertersCache$1$14.INSTANCE));
        classCacheBuilder.unaryPlus(classCacheBuilder.entry(URI.class, TypeConverterRegistry$simpleConvertersCache$1$15.INSTANCE));
        try {
            classCacheBuilder.unaryPlus(classCacheBuilder.entry(oc2.c(), TypeConverterRegistry$simpleConvertersCache$1$16$1.INSTANCE));
        } catch (Throwable unused) {
        }
        simpleConvertersCache = classCacheBuilder.build();
    }

    private TypeConverterRegistry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypeConverter converter$lambda$3(Class cls, boolean z) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (SharedObject.class.isAssignableFrom(cls)) {
            cls.getClass();
            return new SharedObjectConverter(SharedObjectRegistry.INSTANCE.m193classIdFortOptiM$react_release(cls), cls, z, defaultConstructorMarker);
        }
        if (cls.isEnum()) {
            return new EnumConverter(cls, z);
        }
        RecordType<?> typeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release((Class<?>) cls);
        if (typeFor$react_release != null) {
            return new RecordConverter(typeFor$react_release, z);
        }
        ya.i(cls.getName().concat(" has no bridge type - describe it with a leaf class, a List/Map, a registered RecordCodec, or register a TypeConverter for it with TypeConverterRegistry.register"));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TypeConverter<?> converter(TypeDescriptor.Parametrized typeDescriptor) {
        Class<?> javaClass;
        typeDescriptor.getClass();
        Class<?> component1 = typeDescriptor.component1();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (SharedRef.class.isAssignableFrom(component1)) {
            component1.getClass();
            TypeDescriptor.ObjectLike[] params = typeDescriptor.getParams();
            params.getClass();
            TypeDescriptor.ObjectLike objectLike = params.length == 1 ? params[0] : null;
            TypeDescriptor.Simple simple = objectLike instanceof TypeDescriptor.Simple ? (TypeDescriptor.Simple) objectLike : null;
            if (simple != null && (javaClass = simple.getJavaClass()) != null) {
                return new SharedRefConverter(SharedObjectRegistry.INSTANCE.m193classIdFortOptiM$react_release(component1), javaClass, typeDescriptor.isNullable(), defaultConstructorMarker);
            }
            ya.i("A SharedRef parameter must name the type it carries, as SharedRef<Something>");
            return null;
        }
        if (List.class.isAssignableFrom(component1)) {
            return new ListConverter(typeDescriptor);
        }
        if (Map.class.isAssignableFrom(component1)) {
            return new MapConverter(typeDescriptor);
        }
        if (Set.class.isAssignableFrom(component1)) {
            return new SetConverter(typeDescriptor);
        }
        if (Object[].class.isAssignableFrom(component1)) {
            return new ArrayConverter(typeDescriptor);
        }
        ya.i(component1.getName().concat(" has no bridge type — describe it with a leaf class, a List/Map, a registered RecordCodec, or register a TypeConverter for it with TypeConverterRegistry.register"));
        return null;
    }

    public final TypeConverter<?> converter(TypeDescriptor.Simple typeDescriptor) {
        typeDescriptor.getClass();
        final Class<?> component1 = typeDescriptor.component1();
        final boolean isNullable = typeDescriptor.getIsNullable();
        return simpleConvertersCache.getOrPut(component1, isNullable, new jr0() { // from class: q63
            @Override // defpackage.jr0
            public final Object invoke() {
                TypeConverter converter$lambda$3;
                converter$lambda$3 = TypeConverterRegistry.converter$lambda$3(component1, isNullable);
                return converter$lambda$3;
            }
        });
    }
}
