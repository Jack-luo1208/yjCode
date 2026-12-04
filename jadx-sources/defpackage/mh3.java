package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class mh3 extends lh3 {
    public mh3(wh3 wh3Var, WindowInsets windowInsets) {
        super(wh3Var, windowInsets);
    }

    @Override // defpackage.sh3
    public wh3 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.c.consumeDisplayCutout();
        return wh3.g(null, consumeDisplayCutout);
    }

    @Override // defpackage.kh3, defpackage.sh3
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mh3)) {
            return false;
        }
        mh3 mh3Var = (mh3) obj;
        return Objects.equals(this.c, mh3Var.c) && Objects.equals(this.g, mh3Var.g) && kh3.L(this.h, mh3Var.h);
    }

    @Override // defpackage.sh3
    public l80 g() {
        DisplayCutout displayCutout;
        displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new l80(displayCutout);
    }

    @Override // defpackage.sh3
    public int hashCode() {
        return this.c.hashCode();
    }
}
