package defpackage;

import com.facebook.jni.HybridData;
import expo.modules.kotlin.jni.JNIDeallocator;
import java.lang.ref.Reference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r21 extends Thread {
    public final /* synthetic */ JNIDeallocator h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r21(JNIDeallocator jNIDeallocator) {
        super("Expo JNI deallocator");
        this.h = jNIDeallocator;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        JNIDeallocator jNIDeallocator = this.h;
        while (!isInterrupted()) {
            try {
                Reference remove = jNIDeallocator.h.remove();
                HybridData hybridData = (HybridData) jNIDeallocator.i.get(remove);
                if (hybridData != null) {
                    hybridData.resetNative();
                }
                synchronized (jNIDeallocator) {
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
