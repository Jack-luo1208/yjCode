package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xn0 {
    public static final /* synthetic */ v91[] j = {ah2.a.d(new cp1(xn0.class, "eventEmitter", "getEventEmitter$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDialogEventEmitter;", 0))};
    public pn0 a = new pn0(false, zc0.h, false, 0, -1.0f, null);
    public final qn0 b;
    public final wn0 c;
    public final FrameLayout d;
    public final j80 e;
    public final on0 f;
    public final yb g;
    public final go0 h;
    public final li i;

    public xn0(Context context, sn0 sn0Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_Material3_DayNight_NoActionBar);
        qn0 qn0Var = new qn0(contextThemeWrapper, sn0Var);
        this.b = qn0Var;
        TypedValue typedValue = new TypedValue();
        wn0 wn0Var = new wn0(contextThemeWrapper, contextThemeWrapper.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
        wn0Var.q = true;
        wn0Var.r = true;
        wn0Var.w = new cj(0, wn0Var);
        wn0Var.e().g(1);
        TypedArray obtainStyledAttributes = wn0Var.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        wn0Var.u = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = wn0Var.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        wn0Var.u = obtainStyledAttributes2.getBoolean(0, false);
        obtainStyledAttributes2.recycle();
        wn0Var.setContentView(qn0Var);
        wn0Var.setCanceledOnTouchOutside(false);
        this.c = wn0Var;
        FrameLayout frameLayout = (FrameLayout) wn0Var.findViewById(R.id.design_bottom_sheet);
        this.d = frameLayout;
        j80 j80Var = frameLayout != null ? new j80(frameLayout, new q(4, this)) : null;
        this.e = j80Var;
        ie ieVar = new ie(context, wn0Var);
        on0 on0Var = new on0(frameLayout);
        this.f = on0Var;
        yb ybVar = new yb(wn0Var, qn0Var, frameLayout, j80Var);
        this.g = ybVar;
        go0 go0Var = new go0(wn0Var, frameLayout, ieVar, new c7(12, this));
        this.h = go0Var;
        this.i = new li(3, this);
        if (frameLayout != null) {
            BottomSheetBehavior.D(frameLayout).w(new cj(2, ieVar));
        }
        rz rzVar = go0Var.j;
        ((wn0) rzVar.i).setOnCancelListener(new do0(0, rzVar));
        ((c70) ((ie) rzVar.j).k).setOnClickListener(new fr(4, rzVar));
        if (on0Var.h && frameLayout != null) {
            frameLayout.setClipToOutline(true);
        }
        yn0 yn0Var = new yn0(0, ybVar);
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(qn0Var, yn0Var);
        if (frameLayout != null) {
            if (!frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
                frameLayout.addOnLayoutChangeListener(new zn0());
            } else {
                tc3.r(frameLayout, null);
            }
        }
        if (j80Var != null) {
            ((BottomSheetBehavior) j80Var.e).w((cj) j80Var.f);
        }
    }
}
