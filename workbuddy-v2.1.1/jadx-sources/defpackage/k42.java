package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class k42 implements View.OnLongClickListener {
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Context context = view.getContext();
        context.getClass();
        Object systemService = context.getSystemService("accessibility");
        systemService.getClass();
        if (((AccessibilityManager) systemService).isTouchExplorationEnabled()) {
            return view.performAccessibilityAction(32, null);
        }
        return false;
    }
}
