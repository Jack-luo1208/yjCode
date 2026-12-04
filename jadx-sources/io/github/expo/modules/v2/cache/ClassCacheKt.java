package io.github.expo.modules.v2.cache;

import io.github.expo.modules.v2.cache.ClassCache;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Lio/github/expo/modules/v2/cache/ClassCache$ClassCacheBuilder;", "", "builder", "Lio/github/expo/modules/v2/cache/ClassCache;", "classCacheOf", "(Lkotlin/jvm/functions/Function1;)Lio/github/expo/modules/v2/cache/ClassCache;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ClassCacheKt {
    public static final ClassCache classCacheOf(Function1 function1) {
        function1.getClass();
        ClassCache.ClassCacheBuilder classCacheBuilder = new ClassCache.ClassCacheBuilder();
        function1.invoke(classCacheBuilder);
        return classCacheBuilder.build();
    }
}
