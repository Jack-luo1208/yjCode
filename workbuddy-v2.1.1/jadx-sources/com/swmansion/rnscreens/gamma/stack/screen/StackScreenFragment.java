package com.swmansion.rnscreens.gamma.stack.screen;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.b;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.a21;
import defpackage.cp0;
import defpackage.dp0;
import defpackage.ev2;
import defpackage.fw2;
import defpackage.hw2;
import defpackage.ka1;
import defpackage.kw2;
import defpackage.lw2;
import defpackage.sq0;
import defpackage.w82;
import defpackage.ws2;
import defpackage.xu2;
import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenFragment;", "Ldp0;", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class StackScreenFragment extends dp0 {
    public final hw2 e0;
    public final boolean f0;
    public PreventNativeDismissCallback g0;
    public boolean h0;

    public StackScreenFragment(hw2 hw2Var, boolean z) {
        hw2Var.getClass();
        this.e0 = hw2Var;
        this.f0 = z;
    }

    @Override // defpackage.dp0
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return new ev2(R(), this.e0, this.f0);
    }

    @Override // defpackage.dp0
    public final void D() {
        this.M = true;
        hw2 hw2Var = this.e0;
        if (hw2Var.getActivityMode() == fw2.i) {
            hw2Var.setNativelyDismissed$react_native_screens_release(true);
        }
        lw2 eventEmitter$react_native_screens_release = hw2Var.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new kw2(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, hw2Var.k));
        PreventNativeDismissCallback preventNativeDismissCallback = this.g0;
        if (preventNativeDismissCallback == null) {
            w82.r("[RNScreens] Attempt to require nullish OnBackPressedCallback");
        } else {
            preventNativeDismissCallback.g();
            this.g0 = null;
        }
    }

    @Override // defpackage.dp0
    public final void E() {
        View view = this.O;
        if (!(view instanceof ev2)) {
            ka1.i("[RNScreens] Unexpected fragment view type: ", view);
            return;
        }
        ev2 ev2Var = (ev2) view;
        ev2Var.E();
        ev2Var.D();
        ev2Var.requestLayout();
        FrameLayout frameLayout = ev2Var.Q;
        hw2 hw2Var = ev2Var.E;
        frameLayout.removeView(hw2Var);
        xu2 xu2Var = ev2Var.G;
        if (xu2Var != null) {
            xu2Var.setConfigurationObserver(null);
        }
        ev2Var.G = null;
        ev2Var.H = null;
        hw2Var.q = null;
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void N(View view) {
        view.getClass();
        sq0 sq0Var = this.X;
        if (sq0Var == null) {
            ya.p(this, " when getView() is null i.e., before onCreateView() or after onDestroyView()", "Can't access the Fragment View's LifecycleOwner for ");
            return;
        }
        hw2 hw2Var = this.e0;
        hw2Var.getClass();
        sq0Var.d();
        new StackScreenAppearanceEventsEmitter(sq0Var.l, hw2Var.getEventEmitter$react_native_screens_release());
    }

    @Override // defpackage.dp0
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.g0 = new PreventNativeDismissCallback(this, this.e0);
        b a = Q().a();
        PreventNativeDismissCallback preventNativeDismissCallback = this.g0;
        if (preventNativeDismissCallback == null) {
            w82.r("[RNScreens] Attempt to require nullish OnBackPressedCallback");
            return;
        }
        a.getClass();
        a.b(preventNativeDismissCallback);
        cp0 k = k();
        Boolean bool = Boolean.TRUE;
        k.m = bool;
        k().l = bool;
        k().g = new ws2(5);
        k().i = new ws2(3);
        k().h = new ws2(5);
        k().j = new ws2(3);
    }
}
