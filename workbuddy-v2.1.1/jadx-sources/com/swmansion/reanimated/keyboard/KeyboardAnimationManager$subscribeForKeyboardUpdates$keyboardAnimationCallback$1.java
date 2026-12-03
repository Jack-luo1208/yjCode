package com.swmansion.reanimated.keyboard;

import defpackage.a21;
import defpackage.es0;
import defpackage.fs0;
import defpackage.rs0;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* synthetic */ class KeyboardAnimationManager$subscribeForKeyboardUpdates$keyboardAnimationCallback$1 implements NotifyAboutKeyboardChangeFunction, fs0 {
    final /* synthetic */ KeyboardAnimationManager $tmp0;

    public KeyboardAnimationManager$subscribeForKeyboardUpdates$keyboardAnimationCallback$1(KeyboardAnimationManager keyboardAnimationManager) {
        this.$tmp0 = keyboardAnimationManager;
    }

    @Override // com.swmansion.reanimated.keyboard.NotifyAboutKeyboardChangeFunction
    public final void call() {
        this.$tmp0.notifyAboutKeyboardChange();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof NotifyAboutKeyboardChangeFunction) && (obj instanceof fs0)) {
            return a21.h(getFunctionDelegate(), ((fs0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.fs0
    public final es0 getFunctionDelegate() {
        return new rs0(0, this.$tmp0, KeyboardAnimationManager.class, "notifyAboutKeyboardChange", "notifyAboutKeyboardChange()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
