package defpackage;

import ai.workbuddy.mobile.MainActivity;
import android.content.Intent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public interface p62 {
    void a(MainActivity mainActivity);

    default boolean onNewIntent(Intent intent) {
        return false;
    }
}
