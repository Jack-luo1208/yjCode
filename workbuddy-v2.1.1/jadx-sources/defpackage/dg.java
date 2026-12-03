package defpackage;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dg implements View.OnFocusChangeListener {
    public View.OnFocusChangeListener a;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        View.OnFocusChangeListener onFocusChangeListener = this.a;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
        int C = a21.C(view.getContext());
        if (C != -1 && (view.getContext() instanceof v23)) {
            EventDispatcher x = a21.x((v23) view.getContext());
            if (z) {
                x.a(new z90(C, view.getId(), 2));
            } else {
                x.a(new hi(C, view.getId()));
            }
        }
    }
}
