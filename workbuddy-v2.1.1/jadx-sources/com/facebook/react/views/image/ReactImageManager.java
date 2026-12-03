package com.facebook.react.views.image;

import android.graphics.PorterDuff;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import defpackage.a92;
import defpackage.b0;
import defpackage.df1;
import defpackage.du0;
import defpackage.e92;
import defpackage.ef1;
import defpackage.f00;
import defpackage.f73;
import defpackage.fr0;
import defpackage.jj1;
import defpackage.mx1;
import defpackage.ni;
import defpackage.nx1;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.s62;
import defpackage.t92;
import defpackage.uj1;
import defpackage.v23;
import defpackage.wg0;
import defpackage.z82;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\r\b\u0007\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001ZB=\b\u0007\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB-\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rB7\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J!\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010'J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b,\u0010+J!\u0010,\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b,\u0010'J!\u0010/\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b2\u00100J\u001f\u00104\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00103\u001a\u00020!H\u0007¢\u0006\u0004\b4\u0010$J'\u00107\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00105\u001a\u00020-2\u0006\u00106\u001a\u00020(H\u0007¢\u0006\u0004\b7\u00108J'\u00107\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00105\u001a\u00020-2\u0006\u00109\u001a\u00020!H\u0007¢\u0006\u0004\b7\u0010:J!\u0010<\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b<\u0010'J!\u0010>\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b>\u0010'J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010?\u001a\u00020!H\u0007¢\u0006\u0004\b@\u0010$J!\u0010B\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\bB\u00100J\u001f\u0010D\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bD\u0010\u001bJ\u001f\u0010F\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010E\u001a\u00020-H\u0007¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u0017H\u0007¢\u0006\u0004\bI\u0010\u001bJ!\u0010L\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010JH\u0007¢\u0006\u0004\bL\u0010MJ\u001b\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0NH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\bQ\u0010RJ\u0019\u0010S\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bS\u0010TR&\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010UR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010VR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010WR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010X¨\u0006["}, d2 = {"Lcom/facebook/react/views/image/ReactImageManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Le92;", "Lb0;", "draweeControllerBuilder", "Ldu0;", "globalImageLoadListener", "Ls62;", "callerContextFactory", "<init>", "(Lb0;Ldu0;Ls62;)V", "", "callerContext", "(Lb0;Ljava/lang/Object;)V", "(Lb0;Ldu0;Ljava/lang/Object;)V", "Lv23;", "context", "createViewInstance", "(Lv23;)Le92;", "", "getName", "()Ljava/lang/String;", "view", "", "accessible", "", "setAccessible", "(Le92;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSrc", "(Le92;Lcom/facebook/react/bridge/ReadableArray;)V", "setSource", "", "blurRadius", "setBlurRadius", "(Le92;F)V", "analyticTag", "setInternal_AnalyticsTag", "(Le92;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "source", "setDefaultSource", "(Le92;Lcom/facebook/react/bridge/Dynamic;)V", "setLoadingIndicatorSource", "", "borderColor", "setBorderColor", "(Le92;Ljava/lang/Integer;)V", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", "index", "rawBorderRadius", "setBorderRadius", "(Le92;ILcom/facebook/react/bridge/Dynamic;)V", "borderRadius", "(Le92;IF)V", "resizeMode", "setResizeMode", "resizeMethod", "setResizeMethod", "resizeMultiplier", "setResizeMultiplier", "tintColor", "setTintColor", "enabled", "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "(Le92;I)V", "shouldNotifyLoadEvents", "setLoadHandlersRegistered", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(Le92;Lcom/facebook/react/bridge/ReadableMap;)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "(Le92;)V", "imageSourceUri", "(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/String;", "Lb0;", "Ldu0;", "Ls62;", "Ljava/lang/Object;", "Companion", "z82", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactImageManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactImageManager extends SimpleViewManager<e92> {
    public static final z82 Companion = new z82();
    private static final String ON_ERROR = "onError";
    private static final String ON_LOAD = "onLoad";
    private static final String ON_LOAD_END = "onLoadEnd";
    private static final String ON_LOAD_START = "onLoadStart";
    private static final String ON_PROGRESS = "onProgress";
    public static final String REACT_CLASS = "RCTImageView";
    private static final String REGISTRATION_NAME = "registrationName";
    private Object callerContext;
    private final s62 callerContextFactory;
    private final b0 draweeControllerBuilder;
    private final du0 globalImageLoadListener;

    public ReactImageManager() {
        this(null, null, null, 7, null);
    }

    public ReactImageManager(b0 b0Var) {
        this(b0Var, null, null, 6, null);
    }

    public ReactImageManager(b0 b0Var, du0 du0Var) {
        this(b0Var, du0Var, null, 4, null);
    }

    public ReactImageManager(b0 b0Var, du0 du0Var, Object obj) {
        this(b0Var, du0Var, (s62) null);
        this.callerContext = obj;
    }

    public ReactImageManager(b0 b0Var, du0 du0Var, s62 s62Var) {
        this.draweeControllerBuilder = b0Var;
    }

    public /* synthetic */ ReactImageManager(b0 b0Var, du0 du0Var, s62 s62Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : b0Var, (i & 2) != 0 ? null : du0Var, (i & 4) != 0 ? null : s62Var);
    }

    public ReactImageManager(b0 b0Var, Object obj) {
        this(b0Var, (du0) null, (s62) null);
        this.callerContext = obj;
    }

    private final String imageSourceUri(Dynamic source) {
        ReadableMap asMap;
        int i = a92.a[source.getType().ordinal()];
        if (i == 1) {
            return source.asString();
        }
        if (i == 2 && (asMap = source.asMap()) != null) {
            return asMap.getString("uri");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public e92 createViewInstance(v23 context) {
        context.getClass();
        Object obj = this.callerContext;
        if (obj == null) {
            obj = null;
        }
        b0 b0Var = this.draweeControllerBuilder;
        if (b0Var == null) {
            nx1 nx1Var = fr0.a;
            nx1Var.getClass();
            b0Var = new mx1(nx1Var.a, nx1Var.c, nx1Var.b);
        }
        return new e92(context, b0Var, obj);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put(f73.w(4), uj1.k0(new Pair(REGISTRATION_NAME, ON_LOAD_START)));
        exportedCustomDirectEventTypeConstants.put(f73.w(5), uj1.k0(new Pair(REGISTRATION_NAME, ON_PROGRESS)));
        exportedCustomDirectEventTypeConstants.put("topLoad", uj1.k0(new Pair(REGISTRATION_NAME, ON_LOAD)));
        exportedCustomDirectEventTypeConstants.put("topError", uj1.k0(new Pair(REGISTRATION_NAME, ON_ERROR)));
        exportedCustomDirectEventTypeConstants.put("topLoadEnd", uj1.k0(new Pair(REGISTRATION_NAME, ON_LOAD_END)));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(e92 view) {
        view.getClass();
        super.onAfterUpdateTransaction((ReactImageManager) view);
        view.e();
    }

    @qa2(name = "accessible")
    public final void setAccessible(e92 view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @qa2(name = "blurRadius")
    public final void setBlurRadius(e92 view, float blurRadius) {
        view.getClass();
        view.setBlurRadius(blurRadius);
    }

    @qa2(customType = "Color", name = "borderColor")
    public final void setBorderColor(e92 view, Integer borderColor) {
        view.getClass();
        f00.b0(view, qi1.i, borderColor);
    }

    public final void setBorderRadius(e92 view, int index, float borderRadius) {
        view.getClass();
        f00.c0(view, ni.values()[index], Float.isNaN(borderRadius) ? null : new df1(borderRadius, ef1.h));
    }

    @ra2(names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(e92 view, int index, Dynamic rawBorderRadius) {
        view.getClass();
        rawBorderRadius.getClass();
        f00.c0(view, ni.values()[index], jj1.u(rawBorderRadius, false));
    }

    @qa2(name = "borderWidth")
    public final void setBorderWidth(e92 view, float borderWidth) {
        view.getClass();
        f00.e0(view, qi1.i, Float.valueOf(borderWidth));
    }

    @qa2(name = "defaultSource")
    public final void setDefaultSource(e92 view, Dynamic source) {
        view.getClass();
        source.getClass();
        view.setDefaultSource(imageSourceUri(source));
    }

    public final void setDefaultSource(e92 view, String source) {
        view.getClass();
        view.setDefaultSource(source);
    }

    @qa2(name = "fadeDuration")
    public final void setFadeDuration(e92 view, int durationMs) {
        view.getClass();
        view.setFadeDuration(durationMs);
    }

    @qa2(name = "headers")
    public final void setHeaders(e92 view, ReadableMap headers) {
        view.getClass();
        if (headers != null) {
            view.setHeaders(headers);
        }
    }

    @qa2(name = "internal_analyticTag")
    public final void setInternal_AnalyticsTag(e92 view, String analyticTag) {
        view.getClass();
    }

    @qa2(name = "shouldNotifyLoadEvents")
    public final void setLoadHandlersRegistered(e92 view, boolean shouldNotifyLoadEvents) {
        view.getClass();
        view.setShouldNotifyLoadEvents(shouldNotifyLoadEvents);
    }

    @qa2(name = "loadingIndicatorSrc")
    public final void setLoadingIndicatorSource(e92 view, Dynamic source) {
        view.getClass();
        source.getClass();
        view.setLoadingIndicatorSource(imageSourceUri(source));
    }

    public final void setLoadingIndicatorSource(e92 view, String source) {
        view.getClass();
        view.setLoadingIndicatorSource(source);
    }

    @qa2(customType = "Color", name = "overlayColor")
    public final void setOverlayColor(e92 view, Integer overlayColor) {
        view.getClass();
        if (overlayColor == null) {
            view.setOverlayColor(0);
        } else {
            view.setOverlayColor(overlayColor.intValue());
        }
    }

    @qa2(name = "progressiveRenderingEnabled")
    public final void setProgressiveRenderingEnabled(e92 view, boolean enabled) {
        view.getClass();
        view.setProgressiveRenderingEnabled(enabled);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r4.equals("auto") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (r4.equals("") == false) goto L30;
     */
    @defpackage.qa2(name = "resizeMethod")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResizeMethod(defpackage.e92 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            is1 r2 = defpackage.zy0.h
            r2.getClass()
            zy0 r2 = defpackage.zy0.i
            if (r4 == 0) goto L74
            int r0 = r4.hashCode()
            r1 = -934437708(0xffffffffc84d9cb4, float:-210546.81)
            if (r0 == r1) goto L51
            if (r0 == 0) goto L48
            r1 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r0 == r1) goto L3f
            r1 = 3387192(0x33af38, float:4.746467E-39)
            if (r0 == r1) goto L33
            r1 = 109250890(0x683094a, float:4.929037E-35)
            if (r0 == r1) goto L27
            goto L59
        L27:
            java.lang.String r0 = "scale"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L30
            goto L59
        L30:
            zy0 r2 = defpackage.zy0.k
            goto L74
        L33:
            java.lang.String r0 = "none"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L3c
            goto L59
        L3c:
            zy0 r2 = defpackage.zy0.l
            goto L74
        L3f:
            java.lang.String r0 = "auto"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L74
            goto L59
        L48:
            java.lang.String r0 = ""
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L74
            goto L59
        L51:
            java.lang.String r0 = "resize"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L72
        L59:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid resize method: '"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "'"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r4)
            goto L74
        L72:
            zy0 r2 = defpackage.zy0.j
        L74:
            r3.setResizeMethod(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageManager.setResizeMethod(e92, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0031, code lost:
    
        if (r13.equals("cover") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x003a, code lost:
    
        if (r13.equals("none") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0041, code lost:
    
        if (r13.equals("repeat") == false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @defpackage.qa2(name = "resizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResizeMode(defpackage.e92 r12, java.lang.String r13) {
        /*
            r11 = this;
            r12.getClass()
            fm2 r11 = defpackage.fm2.g
            fm2 r0 = defpackage.fm2.i
            java.lang.String r1 = "'"
            java.lang.String r2 = "Invalid resize mode: '"
            java.lang.String r3 = "ReactNative"
            java.lang.String r4 = "stretch"
            java.lang.String r5 = "center"
            java.lang.String r6 = "repeat"
            java.lang.String r7 = "none"
            java.lang.String r8 = "cover"
            java.lang.String r9 = "contain"
            if (r13 == 0) goto L58
            int r10 = r13.hashCode()
            switch(r10) {
                case -1881872635: goto L4e;
                case -1364013995: goto L44;
                case -934531685: goto L3d;
                case 3387192: goto L36;
                case 94852023: goto L2d;
                case 951526612: goto L23;
                default: goto L22;
            }
        L22:
            goto L58
        L23:
            boolean r11 = r13.equals(r9)
            if (r11 != 0) goto L2a
            goto L58
        L2a:
            fm2 r11 = defpackage.fm2.k
            goto L6d
        L2d:
            boolean r11 = r13.equals(r8)
            if (r11 != 0) goto L34
            goto L58
        L34:
            r11 = r0
            goto L6d
        L36:
            boolean r10 = r13.equals(r7)
            if (r10 != 0) goto L6d
            goto L58
        L3d:
            boolean r10 = r13.equals(r6)
            if (r10 != 0) goto L6d
            goto L58
        L44:
            boolean r11 = r13.equals(r5)
            if (r11 != 0) goto L4b
            goto L58
        L4b:
            fm2 r11 = defpackage.fm2.j
            goto L6d
        L4e:
            boolean r11 = r13.equals(r4)
            if (r11 != 0) goto L55
            goto L58
        L55:
            fm2 r11 = defpackage.fm2.l
            goto L6d
        L58:
            if (r13 == 0) goto L34
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r2)
            r11.append(r13)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            defpackage.wg0.t(r3, r11)
            goto L34
        L6d:
            r12.setScaleType(r11)
            boolean r11 = r9.equals(r13)
            if (r11 != 0) goto Laf
            boolean r11 = r8.equals(r13)
            if (r11 != 0) goto Laf
            boolean r11 = r4.equals(r13)
            if (r11 != 0) goto Laf
            boolean r11 = r5.equals(r13)
            if (r11 != 0) goto Laf
            boolean r11 = r7.equals(r13)
            if (r11 == 0) goto L8f
            goto Laf
        L8f:
            boolean r11 = r6.equals(r13)
            if (r11 == 0) goto L98
            android.graphics.Shader$TileMode r11 = android.graphics.Shader.TileMode.REPEAT
            goto Lb1
        L98:
            if (r13 == 0) goto Lac
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r2)
            r11.append(r13)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            defpackage.wg0.t(r3, r11)
        Lac:
            android.graphics.Shader$TileMode r11 = android.graphics.Shader.TileMode.CLAMP
            goto Lb1
        Laf:
            android.graphics.Shader$TileMode r11 = android.graphics.Shader.TileMode.CLAMP
        Lb1:
            r12.setTileMode(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageManager.setResizeMode(e92, java.lang.String):void");
    }

    @qa2(name = "resizeMultiplier")
    public final void setResizeMultiplier(e92 view, float resizeMultiplier) {
        view.getClass();
        if (resizeMultiplier < 0.01f) {
            wg0.t("ReactNative", "Invalid resize multiplier: '" + resizeMultiplier + "'");
        }
        view.setResizeMultiplier(resizeMultiplier);
    }

    @qa2(name = "source")
    public final void setSource(e92 view, ReadableArray sources) {
        view.getClass();
        view.setSource(sources);
    }

    @qa2(name = "src")
    public final void setSrc(e92 view, ReadableArray sources) {
        view.getClass();
        setSource(view, sources);
    }

    @qa2(customType = "Color", name = "tintColor")
    public final void setTintColor(e92 view, Integer tintColor) {
        view.getClass();
        if (tintColor == null) {
            view.clearColorFilter();
        } else {
            view.setColorFilter(tintColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }
}
