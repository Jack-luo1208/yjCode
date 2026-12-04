package defpackage;

import android.window.OnBackInvokedCallback;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class r8 implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((z8) obj).E();
                break;
            case 1:
                ((zj1) obj).a();
                break;
            case 2:
                ((jr0) obj).invoke();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
