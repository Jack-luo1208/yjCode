package com.facebook.react.modules.image;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import defpackage.ak2;
import defpackage.aq1;
import defpackage.bz0;
import defpackage.cy0;
import defpackage.da2;
import defpackage.h90;
import defpackage.ha3;
import defpackage.ln;
import defpackage.m83;
import defpackage.my0;
import defpackage.ni2;
import defpackage.ny0;
import defpackage.oy0;
import defpackage.py0;
import defpackage.ry0;
import defpackage.s62;
import defpackage.sz;
import defpackage.t92;
import defpackage.uy0;
import defpackage.uz;
import defpackage.v;
import defpackage.xy0;
import defpackage.yy0;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001NB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u000eJ#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#H\u0002¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b+\u0010 J+\u0010.\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b.\u0010/J)\u00102\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u00101\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00182\u0006\u0010\"\u001a\u000200H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u00182\u0006\u00107\u001a\u0002062\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010$0#0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010ER\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bF\u0010GR$\u0010\u000b\u001a\u00020\n2\u0006\u0010H\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/facebook/react/modules/image/ImageLoaderModule;", "Lcom/facebook/fbreact/specs/NativeImageLoaderAndroidSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "callerContext", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/Object;)V", "Lry0;", "imagePipeline", "Ls62;", "callerContextFactory", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lry0;Ls62;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Luz;", "Lj10;", "Lzl1;", "createSizeSubscriber", "(Lcom/facebook/react/bridge/Promise;)Luz;", "Landroid/net/Uri;", "uri", "", "resolveDataUriSize", "(Landroid/net/Uri;Lcom/facebook/react/bridge/Promise;)V", "Lhs;", "createDecodedSizeSubscriber", "", "name", "resolveResourceSize", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "", "requestId", "Lsz;", "Ljava/lang/Void;", "request", "registerRequest", "(ILsz;)V", "removeRequest", "(I)Lsz;", "uriString", "getSize", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "getSizeWithHeaders", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "", "requestIdAsDouble", "prefetchImage", "(Ljava/lang/String;DLcom/facebook/react/bridge/Promise;)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/ReadableArray;", "uris", "queryCache", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "onHostResume", "()V", "onHostPause", "onHostDestroy", "_imagePipeline", "Lry0;", "enqueuedRequestMonitor", "Ljava/lang/Object;", "Landroid/util/SparseArray;", "enqueuedRequests", "Landroid/util/SparseArray;", "Ls62;", "getCallerContext", "()Ljava/lang/Object;", "value", "getImagePipeline", "()Lry0;", "setImagePipeline", "(Lry0;)V", "Companion", "my0", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "ImageLoader")
/* loaded from: classes.dex */
public final class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    public static final my0 Companion = new my0();
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private ry0 _imagePipeline;
    private final Object callerContext;
    private s62 callerContextFactory;
    private final Object enqueuedRequestMonitor;
    private final SparseArray<sz> enqueuedRequests;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, Object obj) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, ry0 ry0Var, s62 s62Var) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        ry0Var.getClass();
        s62Var.getClass();
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        setImagePipeline(ry0Var);
        this.callerContext = null;
    }

    private final uz createDecodedSizeSubscriber(Promise promise) {
        return new ny0(promise, 0);
    }

    private final uz createSizeSubscriber(Promise promise) {
        return new ny0(promise, 1);
    }

    private final Object getCallerContext() {
        return this.callerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ry0 getImagePipeline() {
        ry0 ry0Var = this._imagePipeline;
        if (ry0Var != null) {
            return ry0Var;
        }
        uy0 uy0Var = uy0.q;
        aq1.o("ImagePipelineFactory was not initialized!", uy0Var);
        ry0 c = uy0Var.c();
        c.getClass();
        return c;
    }

    private final void registerRequest(int requestId, sz request) {
        synchronized (this.enqueuedRequestMonitor) {
            this.enqueuedRequests.put(requestId, request);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sz removeRequest(int requestId) {
        sz szVar;
        synchronized (this.enqueuedRequestMonitor) {
            szVar = this.enqueuedRequests.get(requestId);
            this.enqueuedRequests.remove(requestId);
        }
        return szVar;
    }

    private final void resolveDataUriSize(Uri uri, Promise promise) {
        yy0 d = yy0.d(uri);
        d.e = ak2.b;
        d.m = h90.j;
        getImagePipeline().a(d.a(), getCallerContext(), null, null, null).l(createDecodedSizeSubscriber(promise), ln.h);
    }

    private final void resolveResourceSize(String name, Promise promise) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        try {
            Drawable a = ni2.a(reactApplicationContext, name);
            if (a == null) {
                promise.reject(ERROR_GET_SIZE_FAILURE, "Could not resolve drawable resource: " + name);
                return;
            }
            int intrinsicWidth = a.getIntrinsicWidth();
            int intrinsicHeight = a.getIntrinsicHeight();
            if (intrinsicWidth < 0 || intrinsicHeight < 0) {
                promise.reject(ERROR_GET_SIZE_FAILURE, "Drawable resource has no intrinsic size: " + name);
            } else {
                WritableMap createMap = Arguments.createMap();
                ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                readableMapBuilder.put("width", intrinsicWidth);
                readableMapBuilder.put("height", intrinsicHeight);
                promise.resolve(createMap);
            }
        } catch (Exception e) {
            promise.reject(ERROR_GET_SIZE_FAILURE, e);
        }
    }

    private final void setImagePipeline(ry0 ry0Var) {
        this._imagePipeline = ry0Var;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void abortRequest(double requestId) {
        sz removeRequest = removeRequest((int) requestId);
        if (removeRequest != null) {
            removeRequest.close();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSize(String uriString, Promise promise) {
        promise.getClass();
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        bz0 bz0Var = new bz0(reactApplicationContext, uriString, null, 28);
        if (bz0Var.e) {
            resolveResourceSize(uriString, promise);
            return;
        }
        Uri uri = bz0Var.c;
        if ("data".equals(ha3.b(uri))) {
            resolveDataUriSize(uri, promise);
            return;
        }
        yy0 d = yy0.d(uri);
        d.e = ak2.c;
        getImagePipeline().b(d.a(), getCallerContext()).l(createSizeSubscriber(promise), ln.h);
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSizeWithHeaders(String uriString, ReadableMap headers, Promise promise) {
        promise.getClass();
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        bz0 bz0Var = new bz0(reactApplicationContext, uriString, null, 28);
        if (bz0Var.e) {
            resolveResourceSize(uriString, promise);
            return;
        }
        Uri uri = bz0Var.c;
        if ("data".equals(ha3.b(uri))) {
            resolveDataUriSize(uri, promise);
            return;
        }
        yy0 d = yy0.d(uri);
        d.e = ak2.c;
        getImagePipeline().b(new da2(d, headers, cy0.h), getCallerContext()).l(createSizeSubscriber(promise), ln.h);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        synchronized (this.enqueuedRequestMonitor) {
            try {
                int size = this.enqueuedRequests.size();
                int i = 0;
                while (true) {
                    SparseArray<sz> sparseArray = this.enqueuedRequests;
                    if (i < size) {
                        sz valueAt = sparseArray.valueAt(i);
                        valueAt.getClass();
                        valueAt.close();
                        i++;
                    } else {
                        sparseArray.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void prefetchImage(String uriString, double requestIdAsDouble, Promise promise) {
        v G;
        promise.getClass();
        int i = (int) requestIdAsDouble;
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        xy0 a = yy0.d(Uri.parse(uriString)).a();
        ry0 imagePipeline = getImagePipeline();
        Object callerContext = getCallerContext();
        imagePipeline.getClass();
        if (((Boolean) imagePipeline.b.get()).booleanValue()) {
            try {
                G = imagePipeline.f(imagePipeline.a.b(a), a, callerContext);
            } catch (Exception e) {
                G = m83.G(e);
            }
        } else {
            G = m83.G(ry0.k);
        }
        oy0 oy0Var = new oy0(this, i, promise);
        registerRequest(i, G);
        G.l(oy0Var, ln.h);
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void queryCache(ReadableArray uris, Promise promise) {
        uris.getClass();
        promise.getClass();
        new py0(promise, this, uris, getReactApplicationContext()).executeOnExecutor(GuardedAsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
