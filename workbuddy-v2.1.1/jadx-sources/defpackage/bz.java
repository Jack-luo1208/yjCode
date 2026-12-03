package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bz extends kd0 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bz(jd0 jd0Var, int i) {
        super(jd0Var);
        this.e = i;
    }

    @Override // defpackage.kd0
    public void q() {
        switch (this.e) {
            case 0:
                jd0 jd0Var = this.b;
                jd0Var.v = null;
                CheckableImageButton checkableImageButton = jd0Var.n;
                checkableImageButton.setOnLongClickListener(null);
                wa2.c0(checkableImageButton, null);
                break;
        }
    }
}
