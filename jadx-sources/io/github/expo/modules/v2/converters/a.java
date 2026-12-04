package io.github.expo.modules.v2.converters;

import io.github.expo.modules.v2.converters.EnumConverter;
import java.lang.reflect.Field;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence propertyOf$lambda$2;
        propertyOf$lambda$2 = EnumConverter.Companion.propertyOf$lambda$2((Field) obj);
        return propertyOf$lambda$2;
    }
}
