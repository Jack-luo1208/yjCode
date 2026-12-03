package defpackage;

import android.os.Build;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mn2 extends tg3 {
    public final /* synthetic */ SheetDelegate a;
    public final /* synthetic */ ScreenStackFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(SheetDelegate sheetDelegate, ScreenStackFragment screenStackFragment) {
        super(0);
        this.a = sheetDelegate;
        this.b = screenStackFragment;
    }

    @Override // defpackage.tg3
    public final void onEnd(ah3 ah3Var) {
        if ((ah3Var.a.c() & 8) != 0) {
            pm2 pm2Var = this.a.h;
            pm2Var.getSheetAnimationCoordinator$react_native_screens_release().b = Math.max(0, r0.b - 1);
            an2 footer = pm2Var.getFooter();
            if (footer != null) {
                footer.F = false;
            }
        }
        this.b.a0().d();
    }

    @Override // defpackage.tg3
    public final void onPrepare(ah3 ah3Var) {
        ah3Var.getClass();
        super.onPrepare(ah3Var);
        if ((ah3Var.a.c() & 8) != 0) {
            pm2 pm2Var = this.a.h;
            rr2 sheetAnimationCoordinator$react_native_screens_release = pm2Var.getSheetAnimationCoordinator$react_native_screens_release();
            sheetAnimationCoordinator$react_native_screens_release.b++;
            sheetAnimationCoordinator$react_native_screens_release.d();
            an2 footer = pm2Var.getFooter();
            if (footer != null) {
                footer.F = true;
            }
        }
    }

    @Override // defpackage.tg3
    public final wh3 onProgress(wh3 wh3Var, List list) {
        wh3Var.getClass();
        list.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            this.a.f(wh3Var);
        }
        return wh3Var;
    }
}
