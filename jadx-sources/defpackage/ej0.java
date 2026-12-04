package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.a;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.fetch.NativeResponse;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ej0 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej0(int i, pw pwVar, Object obj) {
        super(2, pwVar);
        this.h = i;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej0(Object obj, Object obj2, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                return new ej0((ri0) this.i, (fj0) obj2, pwVar, 0);
            case 1:
                return new ej0((FileSystemFile) this.i, (String) obj2, pwVar, 1);
            case 2:
                return new ej0((FileSystemFileHandle) this.i, (byte[]) obj2, pwVar, 2);
            case 3:
                return new ej0((FrameTimingsObserver) this.i, (dr0) obj2, pwVar, 3);
            case 4:
                ej0 ej0Var = new ej0(4, pwVar, (jr0) obj2);
                ej0Var.i = obj;
                return ej0Var;
            case BinaryTag.DOUBLE /* 5 */:
                ej0 ej0Var2 = new ej0(5, pwVar, (LifecycleCoroutineScopeImpl) obj2);
                ej0Var2.i = obj;
                return ej0Var2;
            default:
                return new ej0((NativeResponse) this.i, (aj2) obj2, pwVar, 6);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
            case 0:
                ((ej0) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
                break;
        }
        return ((ej0) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        xi2 f;
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        byte[] encodeScreenshot;
        AtomicBoolean atomicBoolean;
        AtomicReference atomicReference;
        byte[] encodeScreenshot2;
        int i;
        switch (this.h) {
            case 0:
                f73.f0(obj);
                ri0 ri0Var = (ri0) this.i;
                DownloadOptionsLegacy downloadOptionsLegacy = ri0Var.a;
                vd2 vd2Var = ri0Var.b;
                File file = ri0Var.c;
                boolean z = ri0Var.d;
                h02 h02Var = ri0Var.e;
                try {
                    f = vd2Var.f();
                    yi2 yi2Var = f.o;
                    yi2Var.getClass();
                    bufferedInputStream = new BufferedInputStream(yi2Var.b());
                    fileOutputStream = new FileOutputStream(file, z);
                    bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
                } catch (Exception e) {
                    if (vd2Var.s) {
                        h02Var.resolve((Object) null);
                    } else {
                        String message = e.getMessage();
                        if (message != null) {
                            new Integer(Log.e(gj0.a, message));
                        }
                        h02Var.reject(gj0.a, e.getMessage(), e);
                    }
                }
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        Bundle bundle = new Bundle();
                        fj0 fj0Var = (fj0) this.j;
                        bundle.putString("uri", Uri.fromFile(file).toString());
                        bundle.putInt("status", f.l);
                        bundle.putBundle("headers", fj0.j(fj0Var, f.n));
                        boolean md5 = downloadOptionsLegacy.getMd5();
                        Boolean valueOf = Boolean.valueOf(md5);
                        if (!md5) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            bundle.putString("md5", fj0.i(fj0Var, file));
                        }
                        f.close();
                        h02Var.resolve(bundle);
                        return null;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            case 1:
                f73.f0(obj);
                return ((FileSystemFile) this.i).V((String) this.j);
            case 2:
                f73.f0(obj);
                ((FileSystemFileHandle) this.i).write((byte[]) this.j);
                return Unit.INSTANCE;
            case 3:
                dr0 dr0Var = (dr0) this.j;
                FrameTimingsObserver frameTimingsObserver = (FrameTimingsObserver) this.i;
                f73.f0(obj);
                try {
                    encodeScreenshot = frameTimingsObserver.encodeScreenshot(dr0Var.a);
                    frameTimingsObserver.emitFrameEvent(dr0Var.b, dr0Var.c, dr0Var.d, dr0Var.e, encodeScreenshot, dr0Var.f);
                    dr0Var.a.recycle();
                    atomicBoolean = frameTimingsObserver.encodingInProgress;
                    atomicBoolean.set(false);
                    atomicReference = frameTimingsObserver.lastFrameBuffer;
                    dr0Var = (dr0) atomicReference.getAndSet(null);
                    if (dr0Var != null) {
                        try {
                            Bitmap bitmap = dr0Var.a;
                            encodeScreenshot2 = frameTimingsObserver.encodeScreenshot(bitmap);
                            frameTimingsObserver.emitFrameEvent(dr0Var.b, dr0Var.c, dr0Var.d, dr0Var.e, encodeScreenshot2, dr0Var.f);
                            bitmap.recycle();
                        } finally {
                        }
                    }
                    return Unit.INSTANCE;
                } finally {
                }
            case 4:
                f73.f0(obj);
                vx i2 = ((ey) this.i).getI();
                jr0 jr0Var = (jr0) this.j;
                try {
                    b33 b33Var = new b33();
                    u41 u41Var = (u41) i2.get(is1.q);
                    if (u41Var == null) {
                        throw new IllegalStateException(("Current context doesn't contain Job in it: " + i2).toString());
                    }
                    b33Var.p = f73.I(u41Var, true, b33Var);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b33.q;
                    try {
                        do {
                            i = atomicIntegerFieldUpdater.get(b33Var);
                            if (i != 0) {
                                if (i != 2 && i != 3) {
                                    b33.u(i);
                                    throw null;
                                }
                            }
                            return jr0Var.invoke();
                        } while (!atomicIntegerFieldUpdater.compareAndSet(b33Var, i, 0));
                        return jr0Var.invoke();
                    } finally {
                        b33Var.t();
                    }
                } catch (InterruptedException e2) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e2);
                }
            case BinaryTag.DOUBLE /* 5 */:
                f73.f0(obj);
                ey eyVar = (ey) this.i;
                LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) this.j;
                a aVar = lifecycleCoroutineScopeImpl.h;
                if (aVar.d.compareTo(if1.i) >= 0) {
                    aVar.a(lifecycleCoroutineScopeImpl);
                } else {
                    u41 u41Var2 = (u41) eyVar.getI().get(is1.q);
                    if (u41Var2 != null) {
                        u41Var2.r(null);
                    }
                }
                return Unit.INSTANCE;
            default:
                f73.f0(obj);
                at.X(((NativeResponse) this.i).m, new q(10, (aj2) this.j));
                return Unit.INSTANCE;
        }
    }
}
