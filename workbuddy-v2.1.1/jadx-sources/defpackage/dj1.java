package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dj1 extends pk2 {
    public final WeakReference a;
    public final WeakReference b;
    public JSIContext c;
    public final xn1 d;
    public final JNIDeallocator e;
    public final i9 f;
    public final sq g;

    public dj1(xa xaVar, WeakReference weakReference) {
        this.a = weakReference;
        WeakReference weakReference2 = new WeakReference(xaVar);
        this.b = weakReference2;
        nx nxVar = new nx();
        nxVar.a = weakReference2;
        this.d = new xn1(nxVar, null);
        this.e = new JNIDeallocator();
        this.f = new i9(this);
        this.g = new sq(0);
    }

    @Override // defpackage.pk2
    public final xa a() {
        return (xa) this.b.get();
    }

    @Override // defpackage.pk2
    public final sq b() {
        return this.g;
    }

    @Override // defpackage.pk2
    public final JNIDeallocator c() {
        return this.e;
    }

    @Override // defpackage.pk2
    public final JSIContext d() {
        JSIContext jSIContext = this.c;
        if (jSIContext != null) {
            return jSIContext;
        }
        a21.Z("jsiContext");
        throw null;
    }

    @Override // defpackage.pk2
    public final i9 e() {
        return this.f;
    }

    public final ReactApplicationContext f() {
        return (ReactApplicationContext) this.a.get();
    }
}
