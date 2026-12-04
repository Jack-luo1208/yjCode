package com.swmansion.rnscreens.gamma.stack.screen;

import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.a21;
import defpackage.bu1;
import defpackage.dz1;
import defpackage.ez1;
import defpackage.gw2;
import defpackage.hf1;
import defpackage.hw2;
import defpackage.jw2;
import defpackage.lf1;
import defpackage.lw2;
import defpackage.nf1;
import defpackage.v91;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/PreventNativeDismissCallback;", "Lbu1;", "Llf1;", "Lez1;", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PreventNativeDismissCallback extends bu1 implements lf1, ez1 {
    public final hw2 k;
    public boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreventNativeDismissCallback(StackScreenFragment stackScreenFragment, hw2 hw2Var) {
        super(false);
        hw2Var.getClass();
        this.k = hw2Var;
        this.l = false;
        stackScreenFragment.W.a(this);
    }

    @Override // defpackage.bu1
    public final void c() {
        hw2 hw2Var = this.k;
        Log.i("RNScreens", "PreventNativeDismissCallback called for screen " + hw2Var.getScreenKey());
        lw2 eventEmitter$react_native_screens_release = hw2Var.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new jw2(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, "topNativeDismissPrevented", "onNativeDismissPrevented"));
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        int i = dz1.a[hf1Var.ordinal()];
        hw2 hw2Var = this.k;
        if (i == 1) {
            hw2Var.setPreventNativeDismissChangeObserver$react_native_screens_release(this);
            return;
        }
        if (i == 2) {
            i();
            return;
        }
        if (i == 3) {
            h(false);
        } else {
            if (i != 4) {
                return;
            }
            nf1Var.h().f(this);
            hw2Var.setPreventNativeDismissChangeObserver$react_native_screens_release(null);
        }
    }

    public final void i() {
        boolean z = false;
        if (this.l) {
            gw2 gw2Var = this.k.j;
            v91 v91Var = hw2.t[0];
            gw2Var.getClass();
            v91Var.getClass();
            if (((Boolean) gw2Var.a).booleanValue()) {
                z = true;
            }
        }
        h(z);
    }
}
