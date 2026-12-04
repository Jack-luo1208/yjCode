package com.swmansion.reanimated.pseudoSelectors;

import android.view.MotionEvent;
import android.view.ViewGroup;
import defpackage.rs0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* synthetic */ class PseudoSelectorManager$hover$1 extends rs0 implements Function2 {
    public PseudoSelectorManager$hover$1(Object obj) {
        super(2, obj, PseudoSelectorManager.class, "onWindowPressTouch", "onWindowPressTouch(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((ViewGroup) obj, (MotionEvent) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(ViewGroup viewGroup, MotionEvent motionEvent) {
        motionEvent.getClass();
        ((PseudoSelectorManager) this.receiver).onWindowPressTouch(viewGroup, motionEvent);
    }
}
