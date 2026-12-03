package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.a21;
import defpackage.cd3;
import defpackage.dp0;
import defpackage.g03;
import defpackage.il0;
import defpackage.s03;
import defpackage.t03;
import defpackage.u03;
import defpackage.z90;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenFragment;", "Ldp0;", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TabsScreenFragment extends dp0 {
    public final s03 e0;
    public final int f0;

    public TabsScreenFragment(s03 s03Var) {
        s03Var.getClass();
        this.e0 = s03Var;
        il0 il0Var = cd3.a;
        il0 il0Var2 = cd3.a;
        int i = il0Var2.h;
        int i2 = i + 2;
        il0Var2.h = i2;
        if (i2 % 10 == 1) {
            il0Var2.h = i + 4;
        }
        this.f0 = i;
    }

    @Override // defpackage.dp0
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return this.e0;
    }

    @Override // defpackage.dp0
    public final void H() {
        u03 eventEmitter$react_native_screens_release = this.e0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new z90(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, 27));
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void J() {
        u03 eventEmitter$react_native_screens_release = this.e0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new z90(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, 24));
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void L() {
        u03 eventEmitter$react_native_screens_release = this.e0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new z90(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, 26));
        this.M = true;
    }

    @Override // defpackage.dp0
    public final void M() {
        u03 eventEmitter$react_native_screens_release = this.e0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new z90(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, 25));
        this.M = true;
    }

    @Override // defpackage.dp0, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.M = true;
        s03 s03Var = this.e0;
        s03Var.getClass();
        t03 t03Var = (t03) s03Var.i.get();
        if (t03Var != null) {
            ((g03) t03Var).onConfigurationChanged(configuration);
        }
    }
}
