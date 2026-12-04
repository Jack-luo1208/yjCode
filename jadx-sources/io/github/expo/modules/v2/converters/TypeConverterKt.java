package io.github.expo.modules.v2.converters;

import defpackage.jr0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aA\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"T", "Lkotlin/Function0;", "Lio/github/expo/modules/v2/converters/TypeConverter;", "selector", "selectConverter", "(Ljr0;)Lio/github/expo/modules/v2/converters/TypeConverter;", "", "isNullable", "Lkotlin/Function1;", "(ZLkotlin/jvm/functions/Function1;)Lio/github/expo/modules/v2/converters/TypeConverter;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TypeConverterKt {
    public static final <T> TypeConverter<T> selectConverter(jr0 jr0Var) {
        jr0Var.getClass();
        return (TypeConverter) jr0Var.invoke();
    }

    public static final <T> TypeConverter<T> selectConverter(boolean z, Function1 function1) {
        function1.getClass();
        return (TypeConverter) function1.invoke(Boolean.valueOf(z));
    }
}
