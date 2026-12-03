package defpackage;

import android.view.View;
import expo.modules.webview.DomWebView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zc3 {
    public final WeakReference a;

    public zc3(DomWebView domWebView) {
        this.a = new WeakReference(domWebView);
    }

    public final ie a(DomWebView domWebView, v91 v91Var) {
        v91Var.getClass();
        View view = (View) this.a.get();
        if (view != null) {
            return new ie(view, v91Var.getName());
        }
        w82.r(jv1.g("Can't send the '", v91Var.getName(), "' event from the view that is deallocated"));
        return null;
    }
}
