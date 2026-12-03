package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yo2 implements TextView.OnEditorActionListener {
    public final /* synthetic */ fz a;

    public yo2(fz fzVar) {
        this.a = fzVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        this.a.q();
        return true;
    }
}
