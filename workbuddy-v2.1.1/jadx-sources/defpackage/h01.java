package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h01 implements i01 {
    public final InputContentInfo h;

    public h01(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.h = new InputContentInfo(uri, clipDescription, uri2);
    }

    public h01(Object obj) {
        this.h = (InputContentInfo) obj;
    }

    @Override // defpackage.i01
    public final ClipDescription b() {
        return this.h.getDescription();
    }

    @Override // defpackage.i01
    public final Object g() {
        return this.h;
    }

    @Override // defpackage.i01
    public final Uri h() {
        return this.h.getContentUri();
    }

    @Override // defpackage.i01
    public final void j() {
        this.h.requestPermission();
    }

    @Override // defpackage.i01
    public final Uri k() {
        return this.h.getLinkUri();
    }
}
