package defpackage;

import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class nb implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ String i;

    public /* synthetic */ nb(String str, int i) {
        this.h = i;
        this.i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        String str = this.i;
        switch (i) {
            case 0:
                AppearanceModule.setColorScheme$lambda$1(str);
                break;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                l8.l(a21.h(str, "dark") ? 2 : a21.h(str, "light") ? 1 : -1);
                break;
        }
    }
}
