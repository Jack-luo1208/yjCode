package defpackage;

import com.facebook.react.bridge.UiThreadUtil;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class t62 implements Runnable {
    public final /* synthetic */ int h = 1;
    public final /* synthetic */ v62 i;

    public /* synthetic */ t62(v62 v62Var) {
        this.i = v62Var;
    }

    public /* synthetic */ t62(v62 v62Var, op opVar) {
        this.i = v62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        v62 v62Var = this.i;
        switch (i) {
            case 0:
                UiThreadUtil.assertOnUiThread();
                v62Var.a = new tw2(5);
                return;
            default:
                synchronized (v62Var.b) {
                    v62Var.c();
                }
                return;
        }
    }
}
