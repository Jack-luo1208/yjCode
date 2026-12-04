package io.github.expo.modules.v2.react;

import io.github.expo.modules.v2.core.ExpoModulesV2;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lio/github/expo/modules/v2/react/ExpoModulesV2React;", "", "<init>", "()V", "ensureLoaded", "", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ExpoModulesV2React {
    public static final ExpoModulesV2React INSTANCE = new ExpoModulesV2React();

    private ExpoModulesV2React() {
    }

    public final void ensureLoaded() {
        ExpoModulesV2.INSTANCE.load();
    }
}
