package com.swmansion.reanimated.keyboard;

import defpackage.jo0;
import defpackage.sh3;
import defpackage.wh3;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/swmansion/reanimated/keyboard/Keyboard;", "", "<init>", "()V", "Lcom/swmansion/reanimated/keyboard/KeyboardState;", "getState", "()Lcom/swmansion/reanimated/keyboard/KeyboardState;", "", "getHeight", "()I", "Lwh3;", "insets", "", "isNavigationBarTranslucent", "", "updateHeight", "(Lwh3;Z)V", "onAnimationStart", "onAnimationEnd", "mState", "Lcom/swmansion/reanimated/keyboard/KeyboardState;", "mHeight", "I", "mActiveTransitionCounter", "Companion", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Keyboard {
    private int mActiveTransitionCounter;
    private int mHeight;
    private KeyboardState mState = KeyboardState.UNKNOWN;
    private static final int CONTENT_TYPE_MASK = 8;
    private static final int SYSTEM_BAR_TYPE_MASK = 519;

    /* renamed from: getHeight, reason: from getter */
    public final int getMHeight() {
        return this.mHeight;
    }

    /* renamed from: getState, reason: from getter */
    public final KeyboardState getMState() {
        return this.mState;
    }

    public final void onAnimationEnd() {
        int i = this.mActiveTransitionCounter - 1;
        this.mActiveTransitionCounter = i;
        if (i == 0) {
            this.mState = this.mHeight <= 0 ? KeyboardState.CLOSED : KeyboardState.OPEN;
        }
    }

    public final void onAnimationStart() {
        int i = this.mActiveTransitionCounter;
        if (i > 0) {
            KeyboardState keyboardState = this.mState;
            KeyboardState keyboardState2 = KeyboardState.OPENING;
            if (keyboardState == keyboardState2) {
                keyboardState2 = KeyboardState.CLOSING;
            }
            this.mState = keyboardState2;
        } else {
            this.mState = this.mHeight <= 0 ? KeyboardState.OPENING : KeyboardState.CLOSING;
        }
        this.mActiveTransitionCounter = i + 1;
    }

    public final void updateHeight(wh3 insets, boolean isNavigationBarTranslucent) {
        insets.getClass();
        int i = CONTENT_TYPE_MASK;
        sh3 sh3Var = insets.a;
        int b0 = (int) jo0.b0(Math.max(0, sh3Var.h(i).d - (isNavigationBarTranslucent ? 0 : sh3Var.h(SYSTEM_BAR_TYPE_MASK).d)));
        if (b0 > 0 || this.mState != KeyboardState.OPEN) {
            this.mHeight = b0;
        }
    }
}
