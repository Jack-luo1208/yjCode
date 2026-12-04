package com.facebook.react.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class LifecycleState {
    public static final LifecycleState h;
    public static final LifecycleState i;
    public static final LifecycleState j;
    public static final /* synthetic */ LifecycleState[] k;

    static {
        LifecycleState lifecycleState = new LifecycleState("BEFORE_CREATE", 0);
        h = lifecycleState;
        LifecycleState lifecycleState2 = new LifecycleState("BEFORE_RESUME", 1);
        i = lifecycleState2;
        LifecycleState lifecycleState3 = new LifecycleState("RESUMED", 2);
        j = lifecycleState3;
        k = new LifecycleState[]{lifecycleState, lifecycleState2, lifecycleState3};
    }

    public static LifecycleState valueOf(String str) {
        return (LifecycleState) Enum.valueOf(LifecycleState.class, str);
    }

    public static LifecycleState[] values() {
        return (LifecycleState[]) k.clone();
    }
}
