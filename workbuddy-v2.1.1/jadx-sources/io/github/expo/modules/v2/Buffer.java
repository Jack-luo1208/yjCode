package io.github.expo.modules.v2;

import defpackage.wa2;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/github/expo/modules/v2/Buffer;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "YES", "NO", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Buffer {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Buffer[] $VALUES;
    public static final Buffer AUTO = new Buffer("AUTO", 0);
    public static final Buffer YES = new Buffer("YES", 1);
    public static final Buffer NO = new Buffer("NO", 2);

    private static final /* synthetic */ Buffer[] $values() {
        return new Buffer[]{AUTO, YES, NO};
    }

    static {
        Buffer[] $values = $values();
        $VALUES = $values;
        $ENTRIES = wa2.q($values);
    }

    private Buffer(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static Buffer valueOf(String str) {
        return (Buffer) Enum.valueOf(Buffer.class, str);
    }

    public static Buffer[] values() {
        return (Buffer[]) $VALUES.clone();
    }
}
