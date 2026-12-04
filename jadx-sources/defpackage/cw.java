package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cw implements bw, dw {
    public final /* synthetic */ int h = 0;
    public ClipData i;
    public int j;
    public int k;
    public Uri l;
    public Bundle m;

    public /* synthetic */ cw() {
    }

    public cw(cw cwVar) {
        ClipData clipData = cwVar.i;
        clipData.getClass();
        this.i = clipData;
        int i = cwVar.j;
        if (i < 0) {
            Locale locale = Locale.US;
            ya.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            ya.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.j = i;
        int i2 = cwVar.k;
        if ((i2 & 1) == i2) {
            this.k = i2;
            this.l = cwVar.l;
            this.m = cwVar.m;
            return;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
    }

    @Override // defpackage.bw
    public ew build() {
        return new ew(new cw(this));
    }

    @Override // defpackage.dw
    public ClipData c() {
        return this.i;
    }

    @Override // defpackage.dw
    public int d() {
        return this.j;
    }

    @Override // defpackage.dw
    public int l() {
        return this.k;
    }

    @Override // defpackage.dw
    public ContentInfo m() {
        return null;
    }

    @Override // defpackage.bw
    public void o(Uri uri) {
        this.l = uri;
    }

    @Override // defpackage.bw
    public void setExtras(Bundle bundle) {
        this.m = bundle;
    }

    @Override // defpackage.bw
    public void t(int i) {
        this.k = i;
    }

    public String toString() {
        String str;
        switch (this.h) {
            case 1:
                Uri uri = this.l;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.i.getDescription());
                sb.append(", source=");
                int i = this.j;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.k;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return st2.o(sb, this.m != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }
}
