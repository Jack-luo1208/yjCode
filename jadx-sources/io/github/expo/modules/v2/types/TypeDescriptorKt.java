package io.github.expo.modules.v2.types;

import defpackage.ka1;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.types.TypeDescriptor;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005\"\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00048Æ\u0002¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"nullableSuffix", "", "isNullable", "", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)Z", "anyConverter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "getAnyConverter$annotations", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)V", "getAnyConverter", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)Lio/github/expo/modules/v2/converters/TypeConverter;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TypeDescriptorKt {
    public static final TypeConverter<Object> getAnyConverter(TypeDescriptor typeDescriptor) {
        typeDescriptor.getClass();
        TypeConverter<?> converter = typeDescriptor.getConverter();
        converter.getClass();
        return converter;
    }

    public static /* synthetic */ void getAnyConverter$annotations(TypeDescriptor typeDescriptor) {
    }

    public static final boolean isNullable(TypeDescriptor typeDescriptor) {
        typeDescriptor.getClass();
        if (typeDescriptor instanceof TypeDescriptor.Primitive) {
            return false;
        }
        if (typeDescriptor instanceof TypeDescriptor.PrimitiveArray) {
            return ((TypeDescriptor.PrimitiveArray) typeDescriptor).getIsNullable();
        }
        if (typeDescriptor instanceof TypeDescriptor.Simple) {
            return ((TypeDescriptor.Simple) typeDescriptor).isNullable();
        }
        if (typeDescriptor instanceof TypeDescriptor.Parametrized) {
            return ((TypeDescriptor.Parametrized) typeDescriptor).isNullable();
        }
        ka1.a();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String nullableSuffix(String str, boolean z) {
        return str + (z ? "?" : "");
    }
}
