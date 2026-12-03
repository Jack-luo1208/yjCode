package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.react.modules.statusbar.StatusBarModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class xn2 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Activity i;
    public final /* synthetic */ String j;

    public /* synthetic */ xn2(Activity activity, String str, int i) {
        this.h = i;
        this.i = activity;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        String str = this.j;
        Activity activity = this.i;
        switch (i) {
            case 0:
                View decorView = activity.getWindow().getDecorView();
                decorView.getClass();
                Window window = activity.getWindow();
                uz1 uz1Var = new uz1(decorView);
                int i2 = Build.VERSION.SDK_INT;
                (i2 >= 35 ? new ai3(window, uz1Var) : i2 >= 30 ? new zh3(window, uz1Var) : i2 >= 26 ? new yh3(window, uz1Var) : new xh3(window, uz1Var)).U(str.equals("dark"));
                break;
            default:
                StatusBarModule.setStyle$lambda$4(activity, str);
                break;
        }
    }
}
