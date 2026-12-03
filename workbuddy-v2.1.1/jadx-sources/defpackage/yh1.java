package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yh1 extends Dialog {
    public final View h;

    public yh1(Activity activity, View view) {
        super(activity, R.style.Theme_Catalyst_LogBox);
        this.h = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.h;
        if (view != null) {
            yn0 yn0Var = new yn0(1, new pt(15));
            WeakHashMap weakHashMap = tc3.a;
            lc3.c(view, yn0Var);
        }
    }
}
