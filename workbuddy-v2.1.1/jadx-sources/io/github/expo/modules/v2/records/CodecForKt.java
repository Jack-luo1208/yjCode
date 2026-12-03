package io.github.expo.modules.v2.records;

import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a$\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005¨\u0006\u0006"}, d2 = {"codecFor", "Lio/github/expo/modules/v2/records/RecordCodec;", "T", "Lio/github/expo/modules/v2/records/Record;", "clazz", "Ljava/lang/Class;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CodecForKt {
    public static final <T extends Record> RecordCodec<T> codecFor() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static final <T extends Record> RecordCodec<T> codecFor(Class<T> cls) {
        cls.getClass();
        RecordType<?> typeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release((Class<?>) cls);
        if (typeFor$react_release == null) {
            ya.i(cls.getName().concat(" has no RecordCodec - annotate it with @io.github.expo.modules.v2.Record"));
            return null;
        }
        RecordCodec<T> recordCodec = (RecordCodec<T>) typeFor$react_release.getCodec();
        recordCodec.getClass();
        return recordCodec;
    }
}
