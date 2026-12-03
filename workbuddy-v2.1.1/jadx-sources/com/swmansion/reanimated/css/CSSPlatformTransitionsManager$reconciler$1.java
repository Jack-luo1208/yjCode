package com.swmansion.reanimated.css;

import defpackage.jr0;
import defpackage.rs0;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* synthetic */ class CSSPlatformTransitionsManager$reconciler$1 extends rs0 implements jr0 {
    public CSSPlatformTransitionsManager$reconciler$1(Object obj) {
        super(0, obj, CSSPlatformTransitionsManager.class, "onPreDraw", "onPreDraw()Z", 0);
    }

    @Override // defpackage.jr0
    public final Boolean invoke() {
        boolean onPreDraw;
        onPreDraw = ((CSSPlatformTransitionsManager) this.receiver).onPreDraw();
        return Boolean.valueOf(onPreDraw);
    }
}
