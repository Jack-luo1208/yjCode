package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n01 extends tg3 {
    public final View a;
    public int b;
    public int c;
    public final int[] d;

    public n01(View view) {
        super(0);
        this.d = new int[2];
        this.a = view;
    }

    @Override // defpackage.tg3
    public final void onEnd(ah3 ah3Var) {
        this.a.setTranslationY(0.0f);
    }

    @Override // defpackage.tg3
    public final void onPrepare(ah3 ah3Var) {
        View view = this.a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        this.b = iArr[1];
    }

    @Override // defpackage.tg3
    public final wh3 onProgress(wh3 wh3Var, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((ah3) it.next()).a.c() & 8) != 0) {
                this.a.setTranslationY(c6.c(this.c, 0, r0.a.b()));
                break;
            }
        }
        return wh3Var;
    }

    @Override // defpackage.tg3
    public final sg3 onStart(ah3 ah3Var, sg3 sg3Var) {
        View view = this.a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        int i = this.b - iArr[1];
        this.c = i;
        view.setTranslationY(i);
        return sg3Var;
    }
}
