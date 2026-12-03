package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cc0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = s43.a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (ac0.k != null) {
                ac0.a().c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            int i2 = s43.a;
            Trace.endSection();
            throw th;
        }
    }
}
