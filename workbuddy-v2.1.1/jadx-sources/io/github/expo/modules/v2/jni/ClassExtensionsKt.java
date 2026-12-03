package io.github.expo.modules.v2.jni;

import defpackage.jv1;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"%\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jniDescriptor", "", "T", "", "Ljava/lang/Class;", "getJniDescriptor", "(Ljava/lang/Class;)Ljava/lang/String;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ClassExtensionsKt {
    public static final <T> String getJniDescriptor(Class<T> cls) {
        cls.getClass();
        String replace = cls.getName().replace('.', '/');
        replace.getClass();
        return jv1.g("L", replace, ";");
    }
}
