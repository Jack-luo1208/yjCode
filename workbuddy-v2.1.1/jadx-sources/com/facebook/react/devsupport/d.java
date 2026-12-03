package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import defpackage.fe2;
import defpackage.wa2;
import defpackage.xi2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d extends wa2 {
    public final /* synthetic */ CxxInspectorPackagerConnection.DelegateImpl m;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate n;

    public d(CxxInspectorPackagerConnection.DelegateImpl delegateImpl, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.m = delegateImpl;
        this.n = webSocketDelegate;
    }

    @Override // defpackage.wa2
    public final void I(fe2 fe2Var, int i, String str) {
        fe2Var.getClass();
        str.getClass();
        this.m.scheduleCallback(new c(this.n, 0), 0L);
    }

    @Override // defpackage.wa2
    public final void K(fe2 fe2Var, Exception exc) {
        this.m.scheduleCallback(new b(exc, this.n), 0L);
    }

    @Override // defpackage.wa2
    public final void M(fe2 fe2Var, String str) {
        fe2Var.getClass();
        this.m.scheduleCallback(new b(str, this.n), 0L);
    }

    @Override // defpackage.wa2
    public final void N(fe2 fe2Var, xi2 xi2Var) {
        this.m.scheduleCallback(new c(this.n, 1), 0L);
    }
}
