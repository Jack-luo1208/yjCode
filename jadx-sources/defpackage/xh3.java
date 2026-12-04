package defpackage;

import android.view.View;
import android.view.Window;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import io.github.expo.kolibri.binary.StringScratchKt;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class xh3 extends f73 {
    public final Window e;
    public final uz1 f;

    public xh3(Window window, uz1 uz1Var) {
        this.e = window;
        this.f = uz1Var;
    }

    @Override // defpackage.f73
    public final void E(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    n0(4);
                } else if (i2 == 2) {
                    n0(2);
                } else if (i2 == 8) {
                    ((uz1) this.f.i).l();
                }
            }
        }
    }

    @Override // defpackage.f73
    public final boolean J() {
        return (this.e.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // defpackage.f73
    public final void U(boolean z) {
        if (!z) {
            o0(8192);
            return;
        }
        Window window = this.e;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        n0(8192);
    }

    @Override // defpackage.f73
    public final void X() {
        this.e.getDecorView().setTag(356039078, 2);
        o0(2048);
        n0(StringScratchKt.MAX_RETAINED_STRING_UNITS);
    }

    @Override // defpackage.f73
    public final void Y(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    o0(4);
                    this.e.clearFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
                } else if (i2 == 2) {
                    o0(2);
                } else if (i2 == 8) {
                    ((uz1) this.f.i).q();
                }
            }
        }
    }

    public final void n0(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void o0(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
