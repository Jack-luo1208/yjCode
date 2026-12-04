package io.github.expo.modules.v2.types;

import defpackage.rs0;
import io.github.expo.modules.v2.converters.BoxedBooleanConverter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* synthetic */ class TypeConverterRegistry$simpleConvertersCache$1$1 extends rs0 implements Function1 {
    public static final TypeConverterRegistry$simpleConvertersCache$1$1 INSTANCE = new TypeConverterRegistry$simpleConvertersCache$1$1();

    public TypeConverterRegistry$simpleConvertersCache$1$1() {
        super(1, BoxedBooleanConverter.class, "<init>", "<init>(Z)V", 0);
    }

    public final BoxedBooleanConverter invoke(boolean z) {
        return new BoxedBooleanConverter(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Boolean) obj).booleanValue());
    }
}
