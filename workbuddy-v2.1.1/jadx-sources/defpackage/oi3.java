package defpackage;

import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oi3 extends pk2 {
    public JSIContext a;
    public final WeakReference b;
    public final i9 c = new i9(this);
    public final sq d = new sq(0);
    public final JNIDeallocator e = new JNIDeallocator();

    public oi3(xa xaVar, WeakReference weakReference) {
        this.b = new WeakReference(xaVar);
    }

    @Override // defpackage.pk2
    public final xa a() {
        return (xa) this.b.get();
    }

    @Override // defpackage.pk2
    public final sq b() {
        return this.d;
    }

    @Override // defpackage.pk2
    public final JNIDeallocator c() {
        return this.e;
    }

    @Override // defpackage.pk2
    public final JSIContext d() {
        JSIContext jSIContext = this.a;
        if (jSIContext != null) {
            return jSIContext;
        }
        a21.Z("jsiContext");
        throw null;
    }

    @Override // defpackage.pk2
    public final i9 e() {
        return this.c;
    }
}
