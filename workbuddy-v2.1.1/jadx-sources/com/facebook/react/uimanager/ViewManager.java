package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import defpackage.ad2;
import defpackage.fd3;
import defpackage.hd3;
import defpackage.ir0;
import defpackage.jd3;
import defpackage.kj3;
import defpackage.mj1;
import defpackage.mx2;
import defpackage.pd3;
import defpackage.qb2;
import defpackage.qs2;
import defpackage.ub2;
import defpackage.v23;
import defpackage.wg0;
import defpackage.x21;
import defpackage.xd3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ViewManager<T extends View, C extends qb2> extends BaseJavaModule {
    private static final String TAG = "ViewManager";
    private fd3 mDelegate;
    private Map<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    public ViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    private fd3 getOrCreateViewManagerDelegate() {
        fd3 fd3Var = this.mDelegate;
        if (fd3Var != null) {
            return fd3Var;
        }
        fd3 delegate = getDelegate();
        this.mDelegate = delegate;
        return delegate;
    }

    private Stack<T> getRecyclableViewStack(int i, boolean z) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map == null) {
            return null;
        }
        if (z && !map.containsKey(Integer.valueOf(i))) {
            this.mRecyclableViews.put(Integer.valueOf(i), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i));
    }

    public void addEventEmitters(v23 v23Var, T t) {
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return createShadowNodeInstance();
    }

    public T createView(int i, v23 v23Var, ub2 ub2Var, mx2 mx2Var, x21 x21Var) {
        T createViewInstance = createViewInstance(i, v23Var, ub2Var, mx2Var);
        if (createViewInstance instanceof ad2) {
            ((ad2) createViewInstance).setOnInterceptTouchEventListener(x21Var);
        }
        return createViewInstance;
    }

    public T createViewInstance(int i, v23 v23Var, ub2 ub2Var, mx2 mx2Var) {
        T createViewInstance;
        Object updateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(v23Var.b, true);
        if (recyclableViewStack == null || recyclableViewStack.empty()) {
            createViewInstance = createViewInstance(v23Var);
        } else {
            T pop = recyclableViewStack.pop();
            if (ir0.d.enableViewRecycling() && pop.getParent() != null) {
                ((ViewGroup) pop.getParent()).removeView(pop);
            }
            createViewInstance = recycleView(v23Var, pop);
        }
        createViewInstance.setId(i);
        addEventEmitters(v23Var, createViewInstance);
        if (ub2Var != null) {
            updateProperties(createViewInstance, ub2Var);
        }
        if (mx2Var != null && (updateState = updateState(createViewInstance, ub2Var, mx2Var)) != null) {
            updateExtraData(createViewInstance, updateState);
        }
        return createViewInstance;
    }

    public abstract T createViewInstance(v23 v23Var);

    public boolean experimental_isPrefetchingEnabled() {
        return ir0.d.enableImagePrefetchingAndroid();
    }

    public void experimental_prefetchResources(int i, v23 v23Var, mj1 mj1Var) {
    }

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    public fd3 getDelegate() {
        if (this instanceof pd3) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        qs2 qs2Var = new qs2();
        qs2Var.h = this;
        HashMap hashMap = jd3.a;
        qs2Var.i = jd3.c(getClass());
        return qs2Var;
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        Class<?> cls = getClass();
        Class<? extends C> shadowNodeClass = getShadowNodeClass();
        HashMap hashMap = jd3.a;
        HashMap hashMap2 = new HashMap();
        for (xd3 xd3Var : jd3.c(cls).a.values()) {
            hashMap2.put(xd3Var.a, xd3Var.b);
        }
        if (shadowNodeClass != null) {
            HashMap hashMap3 = jd3.b;
            hd3 hd3Var = (hd3) hashMap3.get(shadowNodeClass);
            if (hd3Var == null) {
                hd3Var = (hd3) jd3.b(shadowNodeClass);
                if (hd3Var == null) {
                    hd3Var = new hd3(shadowNodeClass);
                }
                hashMap3.put(shadowNodeClass, hd3Var);
            }
            for (xd3 xd3Var2 : hd3Var.a.values()) {
                hashMap2.put(xd3Var2.a, xd3Var2.b);
            }
        }
        return hashMap2;
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, kj3 kj3Var, float f2, kj3 kj3Var2, float[] fArr) {
        return 0L;
    }

    public void onAfterUpdateTransaction(T t) {
    }

    public void onDropViewInstance(T t) {
        T prepareToRecycleView;
        Context context = t.getContext();
        if (context == null) {
            wg0.g(TAG, "onDropViewInstance: view [" + t.getId() + "] has a null context");
            return;
        }
        if (!(context instanceof v23)) {
            wg0.g(TAG, "onDropViewInstance: view [" + t.getId() + "] has a context that is not a ThemedReactContext: " + context);
            return;
        }
        v23 v23Var = (v23) context;
        Stack<T> recyclableViewStack = getRecyclableViewStack(v23Var.b, false);
        if (recyclableViewStack == null || (prepareToRecycleView = prepareToRecycleView(v23Var, t)) == null) {
            return;
        }
        recyclableViewStack.push(prepareToRecycleView);
    }

    public void onSurfaceStopped(int i) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map != null) {
            map.remove(Integer.valueOf(i));
        }
    }

    public abstract T prepareToRecycleView(v23 v23Var, T t);

    @Deprecated
    public void receiveCommand(T t, int i, ReadableArray readableArray) {
    }

    public void receiveCommand(T t, String str, ReadableArray readableArray) {
        getOrCreateViewManagerDelegate().L(t, str, readableArray);
    }

    public T recycleView(v23 v23Var, T t) {
        return t;
    }

    public void setPadding(T t, int i, int i2, int i3, int i4) {
    }

    public void setupViewRecycling() {
        if (ir0.d.enableViewRecycling()) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public abstract void updateExtraData(T t, Object obj);

    public void updateProperties(T t, ub2 ub2Var) {
        fd3 orCreateViewManagerDelegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> entryIterator = ub2Var.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            orCreateViewManagerDelegate.e0(t, next.getKey(), next.getValue());
        }
        onAfterUpdateTransaction(t);
    }

    public Object updateState(T t, ub2 ub2Var, mx2 mx2Var) {
        return null;
    }
}
