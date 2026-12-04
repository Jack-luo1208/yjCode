package defpackage;

import com.facebook.react.devsupport.inspector.TracingState;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract /* synthetic */ class t82 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TracingState.values().length];
        try {
            iArr[TracingState.ENABLED_IN_BACKGROUND_MODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TracingState.ENABLED_IN_CDP_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TracingState.DISABLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
