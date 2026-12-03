package defpackage;

import android.app.ActivityManager;
import android.content.Context;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e10 implements sy2 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ e10(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sy2
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                int min = Math.min(((ActivityManager) obj).getMemoryClass() * 1048576, Integer.MAX_VALUE);
                return new wl1(min < 33554432 ? 4194304 : min < 67108864 ? 6291456 : min / 4, 256, Integer.MAX_VALUE, Integer.MAX_VALUE);
            case 1:
                Context context = ((m70) obj).j;
                context.getClass();
                return context.getApplicationContext().getCacheDir();
            default:
                return obj;
        }
    }
}
