package defpackage;

import android.app.Activity;
import android.view.WindowManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w30 implements v30 {
    public static final w30 h = new w30();

    @Override // defpackage.v30
    public final float a(Activity activity) {
        return ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }
}
