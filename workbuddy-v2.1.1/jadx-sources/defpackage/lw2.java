package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lw2 extends pf implements fc3 {
    @Override // defpackage.fc3
    public final void a() {
        ((EventDispatcher) this.c).a(new jw2(a21.C((ReactContext) this.b), this.a, "topDidDisappear", "onDidDisappear"));
    }

    @Override // defpackage.fc3
    public final void b() {
        ((EventDispatcher) this.c).a(new jw2(a21.C((ReactContext) this.b), this.a, "topWillAppear", "onWillAppear"));
    }

    @Override // defpackage.fc3
    public final void c() {
        ((EventDispatcher) this.c).a(new jw2(a21.C((ReactContext) this.b), this.a, "topWillDisappear", "onWillDisappear"));
    }

    @Override // defpackage.fc3
    public final void d() {
        ((EventDispatcher) this.c).a(new jw2(a21.C((ReactContext) this.b), this.a, "topDidAppear", "onDidAppear"));
    }
}
