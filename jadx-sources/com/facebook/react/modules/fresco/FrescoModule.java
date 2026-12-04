package com.facebook.react.modules.fresco;

import android.content.Context;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.aq1;
import defpackage.bq1;
import defpackage.fr0;
import defpackage.fs2;
import defpackage.hr0;
import defpackage.ir0;
import defpackage.js1;
import defpackage.ks1;
import defpackage.ls1;
import defpackage.nx1;
import defpackage.ry0;
import defpackage.sk;
import defpackage.sy0;
import defpackage.t70;
import defpackage.t92;
import defpackage.tw2;
import defpackage.ty0;
import defpackage.uy0;
import defpackage.wg0;
import defpackage.ya;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0017\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001$B)\b\u0007\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/facebook/react/modules/fresco/FrescoModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "clearOnDestroy", "Lty0;", "imagePipelineConfig", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;ZLty0;)V", "Lry0;", "imagePipeline", "hasBeenInitializedExternally", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lry0;ZZ)V", "", "initialize", "()V", "", "getName", "()Ljava/lang/String;", "clearSensitiveData", "onHostResume", "onHostPause", "onHostDestroy", "invalidate", "Z", "config", "Lty0;", "pipeline", "Lry0;", "getImagePipeline", "()Lry0;", "Companion", "hr0", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = FrescoModule.NAME, needsEagerInit = true)
/* loaded from: classes.dex */
public class FrescoModule extends ReactContextBaseJavaModule implements LifecycleEventListener, TurboModule {
    public static final hr0 Companion = new hr0();
    public static final String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;
    private ty0 config;
    private ry0 pipeline;

    public FrescoModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, ry0 ry0Var) {
        this(reactApplicationContext, ry0Var, false, false, 12, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, ry0 ry0Var, boolean z) {
        this(reactApplicationContext, ry0Var, z, false, 8, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, ry0 ry0Var, boolean z, boolean z2) {
        this(reactApplicationContext, z, null, 4, null);
        this.pipeline = ry0Var;
        if (z2) {
            hasBeenInitialized = true;
        }
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, ry0 ry0Var, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, ry0Var, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z) {
        this(reactApplicationContext, z, null, 4, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, ty0 ty0Var) {
        super(reactApplicationContext);
        this.clearOnDestroy = z;
        this.config = ty0Var;
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, ty0 ty0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : ty0Var);
    }

    public static final sy0 getDefaultConfigBuilder(ReactContext reactContext) {
        Companion.getClass();
        return hr0.a(reactContext);
    }

    private final ry0 getImagePipeline() {
        if (this.pipeline == null) {
            uy0 uy0Var = uy0.q;
            aq1.o("ImagePipelineFactory was not initialized!", uy0Var);
            this.pipeline = uy0Var.c();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        Companion.getClass();
        return hasBeenInitialized;
    }

    public void clearSensitiveData() {
        ry0 imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            ya yaVar = new ya();
            imagePipeline.f.s(yaVar);
            imagePipeline.g.s(yaVar);
            Object obj = imagePipeline.c.get();
            obj.getClass();
            t70 t70Var = (t70) obj;
            t70Var.b().a();
            t70Var.c().a();
            Iterator it = t70Var.a().entrySet().iterator();
            while (it.hasNext()) {
                ((sk) ((Map.Entry) it.next()).getValue()).a();
            }
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        boolean z;
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        reactApplicationContext.addLifecycleEventListener(this);
        Companion.getClass();
        boolean z2 = hasBeenInitialized;
        ty0 ty0Var = this.config;
        if (!z2) {
            if (ty0Var == null) {
                ty0Var = new ty0(hr0.a(reactApplicationContext));
            }
            ls1 ls1Var = new ls1(17);
            Context applicationContext = reactApplicationContext.getApplicationContext();
            tw2 tw2Var = new tw2(ls1Var);
            ir0.d0();
            if (fr0.b) {
                wg0.a.getClass();
                if (js1.k(5)) {
                    js1.n(fr0.class.getSimpleName(), 5, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
                }
            } else {
                fr0.b = true;
            }
            synchronized (bq1.class) {
                z = bq1.a != null;
            }
            if (!z) {
                ir0.d0();
                try {
                    try {
                        try {
                            try {
                                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, applicationContext);
                            } catch (NoSuchMethodException unused) {
                                bq1.D(new ks1(29));
                            }
                        } catch (IllegalAccessException unused2) {
                            bq1.D(new ks1(29));
                        }
                    } catch (ClassNotFoundException unused3) {
                        bq1.D(new ks1(29));
                    } catch (InvocationTargetException unused4) {
                        bq1.D(new ks1(29));
                    }
                } finally {
                    ir0.d0();
                }
            }
            Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (uy0.class) {
                try {
                    if (uy0.q != null) {
                        wg0.a.getClass();
                        if (js1.k(6)) {
                            js1.n(uy0.class.getSimpleName(), 6, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
                        }
                    }
                    uy0.q = new uy0(ty0Var);
                } finally {
                }
            }
            ir0.d0();
            fr0.a = new nx1(applicationContext2, tw2Var);
            int i = fs2.o;
            ir0.d0();
            ir0.d0();
            hasBeenInitialized = true;
        } else if (ty0Var != null) {
            wg0.t("ReactNative", "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        ry0 imagePipeline;
        Companion.getClass();
        if (hasBeenInitialized && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            ya yaVar = new ya();
            imagePipeline.f.s(yaVar);
            imagePipeline.g.s(yaVar);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
