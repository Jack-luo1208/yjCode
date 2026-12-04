package defpackage;

import android.view.View;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.modules.toast.ToastModule;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class o32 implements Runnable {
    public final /* synthetic */ int h = 1;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ o32(int i, int i2, of2 of2Var, View view) {
        this.i = i;
        this.j = i2;
        this.k = of2Var;
        this.l = view;
    }

    public /* synthetic */ o32(ToastModule toastModule, String str, int i, int i2) {
        this.k = toastModule;
        this.l = str;
        this.i = i;
        this.j = i2;
    }

    public /* synthetic */ o32(PseudoSelectorManager pseudoSelectorManager, int i, int i2, PseudoSelectorCallback pseudoSelectorCallback) {
        this.k = pseudoSelectorManager;
        this.i = i;
        this.j = i2;
        this.l = pseudoSelectorCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = this.j;
        int i3 = this.i;
        Object obj = this.l;
        Object obj2 = this.k;
        switch (i) {
            case 0:
                PseudoSelectorManager.attach$lambda$3((PseudoSelectorManager) obj2, i3, i2, (PseudoSelectorCallback) obj);
                break;
            case 1:
                SurfaceMountingManager.removeViewAt$lambda$12(i3, i2, (of2) obj2, (View) obj);
                break;
            default:
                ToastModule.showWithGravity$lambda$1((ToastModule) obj2, (String) obj, i3, i2);
                break;
        }
    }
}
