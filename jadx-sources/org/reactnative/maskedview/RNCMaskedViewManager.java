package org.reactnative.maskedview;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.c42;
import defpackage.qa2;
import defpackage.v23;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class RNCMaskedViewManager extends ViewGroupManager<c42> {
    private static final String REACT_CLASS = "RNCMaskedView";

    @Override // com.facebook.react.uimanager.ViewManager
    public c42 createViewInstance(v23 v23Var) {
        c42 c42Var = new c42(v23Var);
        c42Var.D = null;
        c42Var.E = false;
        c42Var.H = 2;
        c42Var.F = new Paint(1);
        c42Var.G = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        return c42Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @qa2(name = "androidRenderingMode")
    public void setAndroidRenderingMode(c42 c42Var, String str) {
        if (str != null) {
            c42Var.setRenderingMode(str);
        }
    }
}
