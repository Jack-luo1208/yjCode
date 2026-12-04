package defpackage;

import expo.modules.webview.DomWebView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a90 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ DomWebView i;
    public final /* synthetic */ boolean j;

    public /* synthetic */ a90(DomWebView domWebView, boolean z, int i) {
        this.h = i;
        this.i = domWebView;
        this.j = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                this.i.getWebView().setHorizontalScrollBarEnabled(this.j);
                break;
            default:
                this.i.getWebView().setVerticalScrollBarEnabled(this.j);
                break;
        }
    }
}
