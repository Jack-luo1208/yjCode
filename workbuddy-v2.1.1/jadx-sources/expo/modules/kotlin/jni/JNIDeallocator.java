package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import defpackage.r21;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lexpo/modules/kotlin/jni/JNIDeallocator;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lexpo/modules/kotlin/jni/Destructible;", "destructible", "", "addReference", "(Lexpo/modules/kotlin/jni/Destructible;)V", "r21", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JNIDeallocator implements AutoCloseable {
    public final ReferenceQueue h = new ReferenceQueue();
    public final LinkedHashMap i = new LinkedHashMap();
    public final r21 j;

    public JNIDeallocator() {
        r21 r21Var = new r21(this);
        r21Var.start();
        this.j = r21Var;
    }

    public final void addReference(Destructible destructible) {
        destructible.getClass();
        synchronized (this) {
            this.i.put(new PhantomReference(destructible, this.h), destructible.getMHybridData());
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                Iterator it = this.i.values().iterator();
                while (it.hasNext()) {
                    ((HybridData) it.next()).resetNative();
                }
                this.i.clear();
                r21 r21Var = this.j;
                if (r21Var != null) {
                    r21Var.interrupt();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        b();
    }
}
