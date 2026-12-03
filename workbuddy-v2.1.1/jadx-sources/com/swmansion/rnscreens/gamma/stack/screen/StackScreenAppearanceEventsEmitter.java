package com.swmansion.rnscreens.gamma.stack.screen;

import androidx.lifecycle.a;
import defpackage.fc3;
import defpackage.hf1;
import defpackage.iw2;
import defpackage.ka1;
import defpackage.lf1;
import defpackage.lw2;
import defpackage.nf1;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenAppearanceEventsEmitter;", "Llf1;", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class StackScreenAppearanceEventsEmitter implements lf1 {
    public final fc3 h;

    public StackScreenAppearanceEventsEmitter(a aVar, lw2 lw2Var) {
        aVar.getClass();
        lw2Var.getClass();
        this.h = lw2Var;
        aVar.a(this);
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        int i = iw2.a[hf1Var.ordinal()];
        fc3 fc3Var = this.h;
        switch (i) {
            case 1:
                fc3Var.b();
                break;
            case 2:
                fc3Var.d();
                break;
            case 3:
                fc3Var.c();
                break;
            case 4:
                fc3Var.a();
                break;
            case BinaryTag.DOUBLE /* 5 */:
                nf1Var.h().f(this);
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
                break;
            default:
                ka1.a();
                break;
        }
    }
}
