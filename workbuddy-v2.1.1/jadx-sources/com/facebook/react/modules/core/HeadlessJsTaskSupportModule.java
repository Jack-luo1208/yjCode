package com.facebook.react.modules.core;

import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeHeadlessJsTaskSupportSpec;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.bv0;
import defpackage.g00;
import defpackage.n20;
import defpackage.t92;
import defpackage.wg0;
import defpackage.zu0;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/react/modules/core/HeadlessJsTaskSupportModule;", "Lcom/facebook/fbreact/specs/NativeHeadlessJsTaskSupportSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "taskIdDouble", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "", "notifyTaskRetry", "(DLcom/facebook/react/bridge/Promise;)V", "notifyTaskFinished", "(D)V", "Companion", "bv0", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "HeadlessJsTaskSupport")
/* loaded from: classes.dex */
public class HeadlessJsTaskSupportModule extends NativeHeadlessJsTaskSupportSpec {
    public static final bv0 Companion = new bv0();
    public static final String NAME = "HeadlessJsTaskSupport";

    public HeadlessJsTaskSupportModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.fbreact.specs.NativeHeadlessJsTaskSupportSpec
    public void notifyTaskFinished(double taskIdDouble) {
        boolean contains;
        int i = (int) taskIdDouble;
        WeakHashMap weakHashMap = zu0.e;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        zu0 G = n20.G(reactApplicationContext);
        synchronized (G) {
            contains = G.b.contains(Integer.valueOf(i));
        }
        if (!contains) {
            wg0.r(HeadlessJsTaskSupportModule.class, "Tried to finish non-active task with id %d. Did it time out?", Integer.valueOf(i));
            return;
        }
        synchronized (G) {
            boolean remove = G.b.remove(Integer.valueOf(i));
            G.c.remove(Integer.valueOf(i));
            SparseArray sparseArray = G.d;
            Runnable runnable = (Runnable) sparseArray.get(i);
            if (runnable != null) {
                UiThreadUtil.removeOnUiThread(runnable);
                sparseArray.remove(i);
            }
            if (remove) {
                UiThreadUtil.runOnUiThread(new g00(i, 1, G));
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeHeadlessJsTaskSupportSpec
    public void notifyTaskRetry(double taskIdDouble, Promise promise) {
        boolean contains;
        promise.getClass();
        int i = (int) taskIdDouble;
        WeakHashMap weakHashMap = zu0.e;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        zu0 G = n20.G(reactApplicationContext);
        synchronized (G) {
            contains = G.b.contains(Integer.valueOf(i));
        }
        if (!contains) {
            wg0.r(HeadlessJsTaskSupportModule.class, "Tried to retry non-active task with id %d. Did it time out?", Integer.valueOf(i));
            promise.resolve(Boolean.FALSE);
            return;
        }
        synchronized (G) {
            throw new IllegalStateException(("Tried to retrieve non-existent task config with id " + i + ".").toString());
        }
    }
}
