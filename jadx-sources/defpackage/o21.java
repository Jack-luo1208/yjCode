package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o21 extends sf {
    public final int c;
    public ds2 d;

    public o21(int i) {
        if (i > 0) {
            this.c = i;
        } else {
            ya.i("Failed requirement.");
            throw null;
        }
    }

    @Override // defpackage.sf, defpackage.py1
    public final gm b() {
        if (this.d == null) {
            this.d = new ds2(String.format(null, "i%dr%d", Arrays.copyOf(new Object[]{2, Integer.valueOf(this.c)}, 2)));
        }
        return this.d;
    }

    @Override // defpackage.sf
    public final void c(Bitmap bitmap) {
        NativeBlurFilter.a(this.c, bitmap);
    }
}
