package defpackage;

import android.view.View;
import com.facebook.react.bridge.WritableNativeMap;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class yn0 implements au1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ yn0(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.au1
    public final wh3 c(View view, wh3 wh3Var) {
        wh3 onApplyWindowInsetsListener;
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                yb ybVar = (yb) obj;
                view.getClass();
                sh3 sh3Var = wh3Var.a;
                ybVar.b = sh3Var.h(647).b;
                ybVar.c = sh3Var.h(647).d;
                ybVar.i();
                return wh3Var;
            case 1:
                view.getClass();
                return (wh3) ((pt) obj).invoke(view, wh3Var);
            case 2:
                ya2 ya2Var = (ya2) obj;
                view.getClass();
                m01 h = wh3Var.a.h(647);
                h.getClass();
                mx2 mx2Var = ya2Var.i;
                if (mx2Var != null) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("left", jo0.b0(h.a));
                    writableNativeMap.putDouble("top", jo0.b0(h.b));
                    writableNativeMap.putDouble("bottom", jo0.b0(h.d));
                    writableNativeMap.putDouble("right", jo0.b0(h.c));
                    mx2Var.updateState(writableNativeMap);
                } else {
                    v23 v23Var = ya2Var.h;
                    v23Var.runOnNativeModulesQueueThread(new xa2(ya2Var, h, v23Var));
                }
                return wh3.b;
            case 3:
                view.getClass();
                ((SheetDelegate) obj).f(wh3Var);
                return wh3Var;
            case 4:
                view.getClass();
                ((ScreenStackFragment) obj).g0(wh3Var);
                return wh3Var;
            default:
                onApplyWindowInsetsListener = ((WindowsInsetsManager) obj).onApplyWindowInsetsListener(view, wh3Var);
                return onApplyWindowInsetsListener;
        }
    }
}
