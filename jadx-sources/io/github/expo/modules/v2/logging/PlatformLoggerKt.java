package io.github.expo.modules.v2.logging;

import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"platformLogger", "Lio/github/expo/modules/v2/logging/Logger;", "getPlatformLogger", "()Lio/github/expo/modules/v2/logging/Logger;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PlatformLoggerKt {
    private static final Logger platformLogger = AndroidLogger.INSTANCE;

    public static final Logger getPlatformLogger() {
        return platformLogger;
    }
}
