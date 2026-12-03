package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.Trace;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.a;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.fabric.ViewTransitionSnapshotManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.views.view.WindowUtilKt;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.swmansion.reanimated.Utils;
import com.swmansion.rnscreens.NativeProxy;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ek1 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ek1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public /* synthetic */ ek1(jz1 jz1Var, Runnable runnable) {
        this.h = 5;
        this.i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        y92 y92Var;
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                MaterialButton.a((MaterialButton) obj);
                break;
            case 1:
                MessageQueueThreadImpl.Companion.startNewBackgroundThread$lambda$0((SimpleSettableFuture) obj);
                break;
            case 2:
                pm2 pm2Var = (pm2) obj;
                ConcurrentHashMap concurrentHashMap = NativeProxy.a;
                pm2Var.y = true;
                if (!pm2Var.z) {
                    pm2Var.z = true;
                    pm2Var.e(pm2Var);
                    break;
                }
                break;
            case 3:
                ((vd2) obj).d();
                break;
            case 4:
                ((lw1) obj).a(false);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                Runnable runnable = (Runnable) obj;
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
                runnable.run();
                break;
            case BinaryTag.LIST /* 6 */:
                mz1 mz1Var = (mz1) obj;
                a aVar = mz1Var.m;
                if (mz1Var.i == 0) {
                    mz1Var.j = true;
                    aVar.d(hf1.ON_PAUSE);
                }
                if (mz1Var.h == 0 && mz1Var.j) {
                    aVar.d(hf1.ON_STOP);
                    mz1Var.k = true;
                    break;
                }
                break;
            case BinaryTag.MAP /* 7 */:
                ((wa) obj).invoke();
                break;
            case 8:
                ((m52) obj).k();
                break;
            case 9:
                f62 f62Var = (f62) obj;
                String mainComponentName = f62Var.getMainComponentName();
                Bundle composeLaunchOptions = f62Var.composeLaunchOptions();
                Activity activity = f62Var.a;
                if (activity != null && (window = activity.getWindow()) != null) {
                    WindowUtilKt.updateEdgeToEdgeFeatureFlag(activity);
                    if (Build.VERSION.SDK_INT >= 26 && f62Var.isWideColorGamutEnabled()) {
                        window.setColorMode(1);
                    }
                }
                if (ir0.d.enableBridgelessArchitecture()) {
                    f62Var.e = new e72(f62Var.getPlainActivity(), f62Var.getReactHost(), composeLaunchOptions);
                } else {
                    Activity plainActivity = f62Var.getPlainActivity();
                    y92 reactNativeHost = f62Var.getReactNativeHost();
                    f62Var.isFabricEnabled();
                    f62Var.e = new e62(f62Var, plainActivity, reactNativeHost, composeLaunchOptions);
                }
                if (mainComponentName != null) {
                    f62Var.getPlainActivity().getClass();
                    f62Var.loadApp(mainComponentName);
                    break;
                }
                break;
            case 10:
                e72 e72Var = (e72) obj;
                y92 y92Var2 = e72Var.e;
                if (y92Var2 != null && y92Var2.c()) {
                    y92 y92Var3 = e72Var.e;
                    if ((y92Var3 != null ? y92Var3.a() : null) != null && (y92Var = e72Var.e) != null) {
                        i92 a = y92Var.a();
                        f73.h(a.n, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call.");
                        a.c();
                        break;
                    }
                }
                break;
            case 11:
                int i2 = ReactInstance.h;
                Trace.beginSection(f00.p0("initializeEagerTurboModules"));
                TurboModuleManager turboModuleManager = ((ReactInstance) obj).b;
                Iterator<String> it = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it.hasNext()) {
                    turboModuleManager.getModule(it.next());
                }
                Trace.endSection();
                break;
            case 12:
                xb2 xb2Var = (xb2) ((wb2) obj).c.get();
                if (xb2Var != null) {
                    xb2Var.removeAllViews();
                    xb2Var.setId(-1);
                    break;
                }
                break;
            case 13:
                ((tm2) obj).g();
                break;
            case 14:
                en2 en2Var = (en2) obj;
                if (en2Var != null) {
                    ((ScreenFragment) en2Var).a0().bringToFront();
                    break;
                }
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                bj bjVar = (bj) obj;
                bjVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) bjVar.e;
                xc3 xc3Var = sideSheetBehavior.i;
                if (xc3Var != null && xc3Var.g()) {
                    bjVar.a(bjVar.b);
                    break;
                } else if (sideSheetBehavior.h == 2) {
                    sideSheetBehavior.x(bjVar.b);
                    break;
                }
                break;
            case 16:
                ((qu2) obj).e();
                break;
            case 17:
                dw2 dw2Var = (dw2) obj;
                dw2Var.l = false;
                dw2Var.measure(View.MeasureSpec.makeMeasureSpec(dw2Var.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(dw2Var.getHeight(), 1073741824));
                dw2Var.layout(dw2Var.getLeft(), dw2Var.getTop(), dw2Var.getRight(), dw2Var.getBottom());
                break;
            case 18:
                SurfaceMountingManager.stopSurface$lambda$7((SurfaceMountingManager) obj);
                break;
            case 19:
                ru ruVar = (ru) obj;
                ruVar.a = false;
                ((iu1) ruVar.d).invoke();
                break;
            case 20:
                ((a13) obj).m();
                break;
            case 21:
                ((TextInputLayout) obj).l.requestLayout();
                break;
            case 22:
                Utils.combineRunnables$lambda$0((Runnable[]) obj);
                break;
            case 23:
                ((kd3) obj).invoke();
                break;
            case 24:
                ((kd3) obj).invoke();
                break;
            case 25:
                ((ld3) obj).invoke();
                break;
            default:
                ViewTransitionSnapshotManager.clearPendingSnapshots$lambda$7((ViewTransitionSnapshotManager) obj);
                break;
        }
    }
}
