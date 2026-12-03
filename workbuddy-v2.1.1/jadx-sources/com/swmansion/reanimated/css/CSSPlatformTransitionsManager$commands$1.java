package com.swmansion.reanimated.css;

import com.swmansion.reanimated.css.CSSPlatformTransitionsManager;
import defpackage.rs0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* synthetic */ class CSSPlatformTransitionsManager$commands$1 extends rs0 implements Function1 {
    public CSSPlatformTransitionsManager$commands$1(Object obj) {
        super(1, obj, CSSPlatformTransitionsManager.class, "executeCommand", "executeCommand(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CSSPlatformTransitionsManager.Command) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(CSSPlatformTransitionsManager.Command command) {
        command.getClass();
        ((CSSPlatformTransitionsManager) this.receiver).executeCommand(command);
    }
}
