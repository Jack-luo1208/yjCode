package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ea extends zk2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ WeakReference j;
    public final /* synthetic */ ja k;

    public ea(ja jaVar, int i, int i2, WeakReference weakReference) {
        this.k = jaVar;
        this.h = i;
        this.i = i2;
        this.j = weakReference;
    }

    @Override // defpackage.zk2
    public final void A(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.h) != -1) {
            typeface = ia.a(typeface, i, (this.i & 2) != 0);
        }
        ja jaVar = this.k;
        if (jaVar.m) {
            jaVar.l = typeface;
            TextView textView = (TextView) this.j.get();
            if (textView != null) {
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i2 = jaVar.j;
                if (isAttachedToWindow) {
                    textView.post(new fa(textView, typeface, i2));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    @Override // defpackage.zk2
    public final void z(int i) {
    }
}
