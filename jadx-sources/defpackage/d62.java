package defpackage;

import com.facebook.react.bridge.Callback;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class d62 implements Callback {
    public final /* synthetic */ f62 h;
    public final /* synthetic */ int i;
    public final /* synthetic */ String[] j;
    public final /* synthetic */ int[] k;

    public /* synthetic */ d62(f62 f62Var, int i, String[] strArr, int[] iArr) {
        this.h = f62Var;
        this.i = i;
        this.j = strArr;
        this.k = iArr;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object[] objArr) {
        f62 f62Var = this.h;
        ax1 ax1Var = f62Var.c;
        if (ax1Var == null || !ax1Var.onRequestPermissionsResult(this.i, this.j, this.k)) {
            return;
        }
        f62Var.c = null;
    }
}
