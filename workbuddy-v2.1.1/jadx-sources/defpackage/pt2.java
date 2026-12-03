package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class pt2 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ View i;

    public /* synthetic */ pt2(View view, int i) {
        this.h = i;
        this.i = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        View view = this.i;
        switch (i) {
            case 0:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            default:
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                break;
        }
    }
}
