package com.swmansion.reanimated;

import defpackage.gy2;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"resolveCustomEventName", "", "eventName", "react-native-reanimated_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EventNamesKt {
    public static final String resolveCustomEventName(String str) {
        str.getClass();
        return gy2.D0(str, "top", false) ? "on".concat(str.substring(3)) : str;
    }
}
