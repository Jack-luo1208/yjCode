package com.swmansion.reanimated.css;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/reanimated/css/DurationScale;", "", "<init>", "()V", "effectiveScale", "", "context", "Landroid/content/Context;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DurationScale {
    public static final DurationScale INSTANCE = new DurationScale();

    private DurationScale() {
    }

    public final float effectiveScale(Context context) {
        float durationScale;
        boolean areAnimatorsEnabled;
        context.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            areAnimatorsEnabled = ValueAnimator.areAnimatorsEnabled();
            if (!areAnimatorsEnabled) {
                return 0.0f;
            }
        }
        if (i < 33) {
            return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        durationScale = ValueAnimator.getDurationScale();
        return durationScale;
    }
}
