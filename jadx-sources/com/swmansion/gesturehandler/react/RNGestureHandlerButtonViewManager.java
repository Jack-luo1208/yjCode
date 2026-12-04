package com.swmansion.gesturehandler.react;

import ai.workbuddy.mobile.R;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.ay1;
import defpackage.f00;
import defpackage.fd3;
import defpackage.jj1;
import defpackage.jo0;
import defpackage.ks1;
import defpackage.n4;
import defpackage.n42;
import defpackage.ni;
import defpackage.o42;
import defpackage.oq1;
import defpackage.pd3;
import defpackage.pi;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.qq1;
import defpackage.t92;
import defpackage.v23;
import defpackage.x42;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0090\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0014H\u0017¢\u0006\u0004\b \u0010\u0017J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0014H\u0017¢\u0006\u0004\b&\u0010\u0017J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!H\u0017¢\u0006\u0004\b(\u0010$J\u001f\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0014H\u0017¢\u0006\u0004\b*\u0010\u0017J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0014H\u0017¢\u0006\u0004\b,\u0010\u0017J\u001f\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0017¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b2\u00100J\u001f\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b3\u00100J\u001f\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b4\u00100J\u001f\u00105\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b5\u00100J\u001f\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b6\u00100J\u001f\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b7\u00100J!\u00109\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b;\u0010:J!\u0010<\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b<\u0010:J!\u0010=\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b=\u0010:J!\u0010>\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b>\u0010:J!\u0010?\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b?\u0010:J!\u0010@\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b@\u0010:J!\u0010A\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bA\u0010:J!\u0010B\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bB\u0010:J!\u0010C\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bC\u0010:J!\u0010E\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\bE\u0010\u001aJ!\u0010G\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\bG\u0010\u001aJ\u001f\u0010I\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bK\u0010JJ\u001f\u0010L\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bL\u0010JJ\u001f\u0010M\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bM\u0010JJ\u001f\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bN\u0010JJ\u001f\u0010O\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bO\u0010JJ\u001f\u0010P\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bP\u0010JJ\u001f\u0010Q\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bQ\u0010JJ\u001f\u0010R\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bR\u0010JJ\u001f\u0010S\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bS\u0010JJ\u001f\u0010T\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bT\u0010JJ\u001f\u0010U\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bU\u0010JJ\u001f\u0010V\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bV\u0010JJ!\u0010X\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010W\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bX\u0010:J\u001f\u0010Z\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020!H\u0017¢\u0006\u0004\bZ\u0010$J\u001f\u0010\\\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010[\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\\\u0010\u0017J\u001f\u0010^\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010]\u001a\u00020\u0014H\u0017¢\u0006\u0004\b^\u0010\u0017J\u001f\u0010_\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\b_\u0010$J\u001f\u0010`\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\b`\u0010$J\u001f\u0010a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\ba\u0010$J\u001f\u0010b\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0014H\u0017¢\u0006\u0004\bb\u0010\u0017J\u001f\u0010c\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\bc\u0010$J\u001f\u0010d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0014H\u0017¢\u0006\u0004\bd\u0010\u0017J\u001f\u0010f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010e\u001a\u00020-H\u0017¢\u0006\u0004\bf\u00100J\u001f\u0010h\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010g\u001a\u00020-H\u0017¢\u0006\u0004\bh\u00100J\u001f\u0010j\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010i\u001a\u00020-H\u0017¢\u0006\u0004\bj\u00100J\u001f\u0010l\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010k\u001a\u00020-H\u0017¢\u0006\u0004\bl\u00100J!\u0010n\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010m\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bn\u0010:J\u001f\u0010p\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010o\u001a\u00020-H\u0017¢\u0006\u0004\bp\u00100J\u001f\u0010r\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010q\u001a\u00020-H\u0017¢\u0006\u0004\br\u00100J\u001f\u0010t\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010s\u001a\u00020-H\u0017¢\u0006\u0004\bt\u00100J\u001f\u0010v\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010u\u001a\u00020-H\u0017¢\u0006\u0004\bv\u00100J\u001f\u0010x\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010w\u001a\u00020-H\u0017¢\u0006\u0004\bx\u00100J\u001f\u0010y\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\by\u0010$J\u001f\u0010z\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\bz\u0010$J!\u0010|\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010{\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b|\u0010\u001aJ\u0017\u0010}\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b}\u0010\u000fJ\u0018\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010~H\u0014¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J,\u0010\u0087\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0006\u00101\u001a\u00020HH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u000fJ\u0019\u0010\u008a\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u000fJ\u001b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001d\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ln42;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "context", "createViewInstance", "(Lv23;)Ln42;", "view", "", "onDropViewInstance", "(Ln42;)V", "", "handlerTag", "setHandlerTag", "(Ln42;D)V", "", "cancelOnLeave", "setCancelOnLeave", "(Ln42;Z)V", "gestureTestID", "setGestureTestID", "(Ln42;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "gestureHitSlop", "setGestureHitSlop", "(Ln42;Lcom/facebook/react/bridge/ReadableMap;)V", "hasLongPressHandler", "setHasLongPressHandler", "", "moduleId", "setModuleId", "(Ln42;I)V", "useDrawableOnForeground", "setForeground", "backgroundColor", "setBackgroundColor", "useBorderlessDrawable", "setBorderless", "enabled", "setEnabled", "", "borderWidth", "setBorderWidth", "(Ln42;F)V", "value", "setBorderLeftWidth", "setBorderRightWidth", "setBorderTopWidth", "setBorderBottomWidth", "setBorderStartWidth", "setBorderEndWidth", "borderColor", "setBorderColor", "(Ln42;Ljava/lang/Integer;)V", "setBorderLeftColor", "setBorderRightColor", "setBorderTopColor", "setBorderBottomColor", "setBorderStartColor", "setBorderEndColor", "setBorderBlockColor", "setBorderBlockEndColor", "setBorderBlockStartColor", "borderStyle", "setBorderStyle", "overflow", "setOverflow", "Lcom/facebook/react/bridge/Dynamic;", "setBorderRadius", "(Ln42;Lcom/facebook/react/bridge/Dynamic;)V", "setBorderTopLeftRadius", "setBorderTopRightRadius", "setBorderBottomRightRadius", "setBorderBottomLeftRadius", "setBorderTopStartRadius", "setBorderTopEndRadius", "setBorderBottomStartRadius", "setBorderBottomEndRadius", "setBorderEndEndRadius", "setBorderEndStartRadius", "setBorderStartEndRadius", "setBorderStartStartRadius", "rippleColor", "setRippleColor", "rippleRadius", "setRippleRadius", "exclusive", "setExclusive", "touchSoundDisabled", "setTouchSoundDisabled", "setTapAnimationInDuration", "setTapAnimationOutDuration", "setLongPressDuration", "setImmediatePressOut", "setLongPressAnimationOutDuration", "setNeedsOffscreenAlphaCompositing", "defaultOpacity", "setDefaultOpacity", "targetOpacity", "setActiveOpacity", "defaultScale", "setDefaultScale", "activeScale", "setActiveScale", "underlayColor", "setUnderlayColor", "defaultUnderlayOpacity", "setDefaultUnderlayOpacity", "activeUnderlayOpacity", "setActiveUnderlayOpacity", "hoverOpacity", "setHoverOpacity", "hoverScale", "setHoverScale", "hoverUnderlayOpacity", "setHoverUnderlayOpacity", "setHoverAnimationInDuration", "setHoverAnimationOutDuration", "pointerEvents", "setPointerEvents", "onAfterUpdateTransaction", "Lfd3;", "getDelegate", "()Lfd3;", "hitSlop", "Lqq1;", "parseHitSlop", "(Lcom/facebook/react/bridge/ReadableMap;)Lqq1;", "Lni;", "prop", "setBorderRadiusInternal", "(Ln42;Lni;Lcom/facebook/react/bridge/Dynamic;)V", "updateManagedHandler", "dropManagedHandler", "Loq1;", "buildManagedHandlerConfig", "(Ln42;)Loq1;", "mDelegate", "Lfd3;", "Companion", "o42", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<n42> implements pd3 {
    public static final o42 Companion = new o42();
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final fd3 mDelegate;

    public RNGestureHandlerButtonViewManager() {
        super(null, 1, null);
        this.mDelegate = new n4(this, 6);
    }

    private final oq1 buildManagedHandlerConfig(n42 view) {
        boolean isEnabled = view.isEnabled();
        Boolean managedHandlerCancelOnLeave = view.getManagedHandlerCancelOnLeave();
        return new oq1(isEnabled, managedHandlerCancelOnLeave != null ? managedHandlerCancelOnLeave.booleanValue() : true, view.getManagedHandlerHitSlop(), view.getManagedHandlerTestID());
    }

    private final void dropManagedHandler(n42 view) {
        Integer managedHandlerTag = view.getManagedHandlerTag();
        if (managedHandlerTag != null) {
            int intValue = managedHandlerTag.intValue();
            view.setManagedHandlerTag(null);
            Integer moduleId = view.getModuleId();
            if (moduleId != null) {
                int intValue2 = moduleId.intValue();
                RNGestureHandlerModule.Companion.getClass();
                RNGestureHandlerModule a = x42.a(intValue2);
                if (a != null) {
                    a.dropGestureHandler(intValue);
                }
            }
        }
    }

    private final qq1 parseHitSlop(ReadableMap hitSlop) {
        return new qq1(parseHitSlop$edge(hitSlop, "left"), parseHitSlop$edge(hitSlop, "top"), parseHitSlop$edge(hitSlop, "right"), parseHitSlop$edge(hitSlop, "bottom"));
    }

    private static final float parseHitSlop$edge(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return jo0.c0((float) readableMap.getDouble(str));
        }
        return Float.NaN;
    }

    private final void setBorderRadiusInternal(n42 view, ni prop, Dynamic value) {
        f00.c0(view, prop, jj1.u(value, false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r3 > 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateManagedHandler(defpackage.n42 r15) {
        /*
            r14 = this;
            java.lang.Integer r0 = r15.getModuleId()
            if (r0 == 0) goto Lc5
            int r1 = r0.intValue()
            boolean r2 = r15.getManagedHandlerNeedsUpdate()
            if (r2 != 0) goto L12
            goto Lc5
        L12:
            r2 = 0
            r15.setManagedHandlerNeedsUpdate(r2)
            java.lang.Double r3 = r15.getPendingHandlerTag()
            r4 = 0
            if (r3 == 0) goto L29
            double r5 = r3.doubleValue()
            int r3 = (int) r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            if (r3 <= 0) goto L29
            goto L2a
        L29:
            r5 = r4
        L2a:
            if (r5 != 0) goto L30
            r14.dropManagedHandler(r15)
            return
        L30:
            x42 r3 = com.swmansion.gesturehandler.react.RNGestureHandlerModule.Companion
            r3.getClass()
            com.swmansion.gesturehandler.react.RNGestureHandlerModule r6 = defpackage.x42.a(r1)
            if (r6 != 0) goto L3d
            goto Lc5
        L3d:
            java.lang.Integer r1 = r15.getManagedHandlerTag()
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L58
            r14.dropManagedHandler(r15)
            int r3 = r5.intValue()
            double r7 = (double) r3
            com.facebook.react.bridge.WritableMap r3 = com.facebook.react.bridge.Arguments.createMap()
            java.lang.String r9 = "NativeViewGestureHandler"
            r6.createGestureHandler(r9, r7, r3)
        L58:
            java.util.Map r3 = com.swmansion.gesturehandler.react.RNGestureHandlerModule.access$getRegistries$cp()
            java.lang.Object r0 = r3.get(r0)
            z42 r0 = (defpackage.z42) r0
            if (r0 == 0) goto L6d
            int r3 = r5.intValue()
            ut0 r0 = r0.f(r3)
            goto L6e
        L6d:
            r0 = r4
        L6e:
            boolean r3 = r0 instanceof defpackage.uq1
            if (r3 == 0) goto L76
            uq1 r0 = (defpackage.uq1) r0
            r7 = r0
            goto L77
        L76:
            r7 = r4
        L77:
            if (r7 == 0) goto Lb1
            oq1 r14 = r14.buildManagedHandlerConfig(r15)
            r14.getClass()
            boolean r0 = r14.a
            r7.E(r0)
            boolean r0 = r14.b
            r7.E = r0
            java.lang.String r0 = r14.d
            r7.e = r0
            qq1 r0 = r14.c
            if (r0 == 0) goto La1
            float r8 = r0.a
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.d
            r12 = 2143289344(0x7fc00000, float:NaN)
            r13 = 2143289344(0x7fc00000, float:NaN)
            r7.F(r8, r9, r10, r11, r12, r13)
            goto La3
        La1:
            r7.w = r4
        La3:
            r7.S = r2
            boolean r0 = r14.e
            r7.T = r0
            boolean r0 = r14.f
            r7.U = r0
            java.lang.Boolean r14 = r14.g
            r7.V = r14
        Lb1:
            if (r1 != 0) goto Lc5
            int r14 = r5.intValue()
            double r7 = (double) r14
            int r14 = r15.getId()
            double r9 = (double) r14
            r11 = 0
            r6.attachGestureHandler(r7, r9, r11)
            r15.setManagedHandlerTag(r5)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.updateManagedHandler(n42):void");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public n42 createViewInstance(v23 context) {
        context.getClass();
        return new n42(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(n42 view) {
        view.getClass();
        super.onAfterUpdateTransaction((RNGestureHandlerButtonViewManager) view);
        updateManagedHandler(view);
        view.B();
        Object tag = view.getTag(R.id.accessibility_actions);
        ReadableArray readableArray = tag instanceof ReadableArray ? (ReadableArray) tag : null;
        boolean z = false;
        if (readableArray != null) {
            int size = readableArray.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                ReadableMap map = readableArray.getMap(i);
                if (a21.h(map != null ? map.getString("name") : null, "longpress")) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        view.setOnLongClickListener(z ? n42.v0 : null);
        view.setLongClickable(z);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(n42 view) {
        view.getClass();
        dropManagedHandler(view);
        view.setPendingHandlerTag(null);
        view.setManagedHandlerCancelOnLeave(null);
        view.setManagedHandlerTestID(null);
        view.setManagedHandlerHitSlop(null);
        view.setModuleId(null);
        view.setImmediatePressOut(true);
        view.d0 = false;
        view.h0 = false;
        view.e0 = false;
        view.f0 = null;
        view.setManagedHandlerNeedsUpdate(false);
        super.onDropViewInstance((RNGestureHandlerButtonViewManager) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setActiveOpacity(View view, float f) {
        setActiveOpacity((n42) view, f);
    }

    @qa2(name = "activeOpacity")
    public void setActiveOpacity(n42 view, float targetOpacity) {
        view.getClass();
        view.setActiveOpacity(targetOpacity);
    }

    public /* bridge */ void setActiveScale(View view, float f) {
        setActiveScale((n42) view, f);
    }

    @qa2(name = "activeScale")
    public void setActiveScale(n42 view, float activeScale) {
        view.getClass();
        view.setActiveScale(activeScale);
    }

    public /* bridge */ void setActiveUnderlayOpacity(View view, float f) {
        setActiveUnderlayOpacity((n42) view, f);
    }

    @qa2(name = "activeUnderlayOpacity")
    public void setActiveUnderlayOpacity(n42 view, float activeUnderlayOpacity) {
        view.getClass();
        view.setActiveUnderlayOpacity(activeUnderlayOpacity);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @qa2(name = "backgroundColor")
    public void setBackgroundColor(n42 view, int backgroundColor) {
        view.getClass();
        f00.a0(view, Integer.valueOf(backgroundColor));
    }

    public /* bridge */ void setBorderBlockColor(View view, Integer num) {
        setBorderBlockColor((n42) view, num);
    }

    @qa2(name = "borderBlockColor")
    public void setBorderBlockColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.t, value);
    }

    public /* bridge */ void setBorderBlockEndColor(View view, Integer num) {
        setBorderBlockEndColor((n42) view, num);
    }

    @qa2(name = "borderBlockEndColor")
    public void setBorderBlockEndColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.s, value);
    }

    public /* bridge */ void setBorderBlockStartColor(View view, Integer num) {
        setBorderBlockStartColor((n42) view, num);
    }

    @qa2(name = "borderBlockStartColor")
    public void setBorderBlockStartColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.r, value);
    }

    public /* bridge */ void setBorderBottomColor(View view, Integer num) {
        setBorderBottomColor((n42) view, num);
    }

    @qa2(name = "borderBottomColor")
    public void setBorderBottomColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.m, value);
    }

    public /* bridge */ void setBorderBottomEndRadius(View view, Dynamic dynamic) {
        setBorderBottomEndRadius((n42) view, dynamic);
    }

    @qa2(name = "borderBottomEndRadius")
    public void setBorderBottomEndRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.p, value);
    }

    public /* bridge */ void setBorderBottomLeftRadius(View view, Dynamic dynamic) {
        setBorderBottomLeftRadius((n42) view, dynamic);
    }

    @qa2(name = "borderBottomLeftRadius")
    public void setBorderBottomLeftRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.l, value);
    }

    public /* bridge */ void setBorderBottomRightRadius(View view, Dynamic dynamic) {
        setBorderBottomRightRadius((n42) view, dynamic);
    }

    @qa2(name = "borderBottomRightRadius")
    public void setBorderBottomRightRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.k, value);
    }

    public /* bridge */ void setBorderBottomStartRadius(View view, Dynamic dynamic) {
        setBorderBottomStartRadius((n42) view, dynamic);
    }

    @qa2(name = "borderBottomStartRadius")
    public void setBorderBottomStartRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.o, value);
    }

    public /* bridge */ void setBorderBottomWidth(View view, float f) {
        setBorderBottomWidth((n42) view, f);
    }

    @qa2(name = "borderBottomWidth")
    public void setBorderBottomWidth(n42 view, float value) {
        view.getClass();
        f00.e0(view, qi1.m, Float.valueOf(value));
    }

    public /* bridge */ void setBorderColor(View view, Integer num) {
        setBorderColor((n42) view, num);
    }

    @qa2(name = "borderColor")
    public void setBorderColor(n42 view, Integer borderColor) {
        view.getClass();
        f00.b0(view, qi1.i, borderColor);
    }

    public /* bridge */ void setBorderEndColor(View view, Integer num) {
        setBorderEndColor((n42) view, num);
    }

    @qa2(name = "borderEndColor")
    public void setBorderEndColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.o, value);
    }

    public /* bridge */ void setBorderEndEndRadius(View view, Dynamic dynamic) {
        setBorderEndEndRadius((n42) view, dynamic);
    }

    @qa2(name = "borderEndEndRadius")
    public void setBorderEndEndRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.q, value);
    }

    public /* bridge */ void setBorderEndStartRadius(View view, Dynamic dynamic) {
        setBorderEndStartRadius((n42) view, dynamic);
    }

    @qa2(name = "borderEndStartRadius")
    public void setBorderEndStartRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.r, value);
    }

    public /* bridge */ void setBorderEndWidth(View view, float f) {
        setBorderEndWidth((n42) view, f);
    }

    @qa2(name = "borderEndWidth")
    public void setBorderEndWidth(n42 view, float value) {
        view.getClass();
        f00.e0(view, qi1.o, Float.valueOf(value));
    }

    public /* bridge */ void setBorderLeftColor(View view, Integer num) {
        setBorderLeftColor((n42) view, num);
    }

    @qa2(name = "borderLeftColor")
    public void setBorderLeftColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.j, value);
    }

    public /* bridge */ void setBorderLeftWidth(View view, float f) {
        setBorderLeftWidth((n42) view, f);
    }

    @qa2(name = "borderLeftWidth")
    public void setBorderLeftWidth(n42 view, float value) {
        view.getClass();
        f00.e0(view, qi1.j, Float.valueOf(value));
    }

    public /* bridge */ void setBorderRadius(View view, Dynamic dynamic) {
        setBorderRadius((n42) view, dynamic);
    }

    @qa2(name = "borderRadius")
    public void setBorderRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.h, value);
    }

    public /* bridge */ void setBorderRightColor(View view, Integer num) {
        setBorderRightColor((n42) view, num);
    }

    @qa2(name = "borderRightColor")
    public void setBorderRightColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.k, value);
    }

    public /* bridge */ void setBorderRightWidth(View view, float f) {
        setBorderRightWidth((n42) view, f);
    }

    @qa2(name = "borderRightWidth")
    public void setBorderRightWidth(n42 view, float value) {
        view.getClass();
        f00.e0(view, qi1.k, Float.valueOf(value));
    }

    public /* bridge */ void setBorderStartColor(View view, Integer num) {
        setBorderStartColor((n42) view, num);
    }

    @qa2(name = "borderStartColor")
    public void setBorderStartColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.n, value);
    }

    public /* bridge */ void setBorderStartEndRadius(View view, Dynamic dynamic) {
        setBorderStartEndRadius((n42) view, dynamic);
    }

    @qa2(name = "borderStartEndRadius")
    public void setBorderStartEndRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.s, value);
    }

    public /* bridge */ void setBorderStartStartRadius(View view, Dynamic dynamic) {
        setBorderStartStartRadius((n42) view, dynamic);
    }

    @qa2(name = "borderStartStartRadius")
    public void setBorderStartStartRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.t, value);
    }

    public /* bridge */ void setBorderStartWidth(View view, float f) {
        setBorderStartWidth((n42) view, f);
    }

    @qa2(name = "borderStartWidth")
    public void setBorderStartWidth(n42 view, float value) {
        view.getClass();
        f00.e0(view, qi1.n, Float.valueOf(value));
    }

    public /* bridge */ void setBorderStyle(View view, String str) {
        setBorderStyle((n42) view, str);
    }

    @qa2(name = "borderStyle")
    public void setBorderStyle(n42 view, String borderStyle) {
        pi k;
        view.getClass();
        if (borderStyle == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(borderStyle);
        }
        f00.d0(view, k);
    }

    public /* bridge */ void setBorderTopColor(View view, Integer num) {
        setBorderTopColor((n42) view, num);
    }

    @qa2(name = "borderTopColor")
    public void setBorderTopColor(n42 view, Integer value) {
        view.getClass();
        f00.b0(view, qi1.l, value);
    }

    public /* bridge */ void setBorderTopEndRadius(View view, Dynamic dynamic) {
        setBorderTopEndRadius((n42) view, dynamic);
    }

    @qa2(name = "borderTopEndRadius")
    public void setBorderTopEndRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.n, value);
    }

    public /* bridge */ void setBorderTopLeftRadius(View view, Dynamic dynamic) {
        setBorderTopLeftRadius((n42) view, dynamic);
    }

    @qa2(name = "borderTopLeftRadius")
    public void setBorderTopLeftRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.i, value);
    }

    public /* bridge */ void setBorderTopRightRadius(View view, Dynamic dynamic) {
        setBorderTopRightRadius((n42) view, dynamic);
    }

    @qa2(name = "borderTopRightRadius")
    public void setBorderTopRightRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.j, value);
    }

    public /* bridge */ void setBorderTopStartRadius(View view, Dynamic dynamic) {
        setBorderTopStartRadius((n42) view, dynamic);
    }

    @qa2(name = "borderTopStartRadius")
    public void setBorderTopStartRadius(n42 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, ni.m, value);
    }

    public /* bridge */ void setBorderTopWidth(View view, float f) {
        setBorderTopWidth((n42) view, f);
    }

    @qa2(name = "borderTopWidth")
    public void setBorderTopWidth(n42 view, float value) {
        view.getClass();
        f00.e0(view, qi1.l, Float.valueOf(value));
    }

    public /* bridge */ void setBorderWidth(View view, float f) {
        setBorderWidth((n42) view, f);
    }

    @qa2(name = "borderWidth")
    public void setBorderWidth(n42 view, float borderWidth) {
        view.getClass();
        f00.e0(view, qi1.i, Float.valueOf(borderWidth));
    }

    public /* bridge */ void setBorderless(View view, boolean z) {
        setBorderless((n42) view, z);
    }

    @qa2(name = "borderless")
    public void setBorderless(n42 view, boolean useBorderlessDrawable) {
        view.getClass();
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    public /* bridge */ void setCancelOnLeave(View view, boolean z) {
        setCancelOnLeave((n42) view, z);
    }

    @qa2(name = "cancelOnLeave")
    public void setCancelOnLeave(n42 view, boolean cancelOnLeave) {
        view.getClass();
        view.setManagedHandlerCancelOnLeave(Boolean.valueOf(cancelOnLeave));
    }

    public /* bridge */ void setDefaultOpacity(View view, float f) {
        setDefaultOpacity((n42) view, f);
    }

    @qa2(name = "defaultOpacity")
    public void setDefaultOpacity(n42 view, float defaultOpacity) {
        view.getClass();
        view.setDefaultOpacity(defaultOpacity);
    }

    public /* bridge */ void setDefaultScale(View view, float f) {
        setDefaultScale((n42) view, f);
    }

    @qa2(name = "defaultScale")
    public void setDefaultScale(n42 view, float defaultScale) {
        view.getClass();
        view.setDefaultScale(defaultScale);
    }

    public /* bridge */ void setDefaultUnderlayOpacity(View view, float f) {
        setDefaultUnderlayOpacity((n42) view, f);
    }

    @qa2(name = "defaultUnderlayOpacity")
    public void setDefaultUnderlayOpacity(n42 view, float defaultUnderlayOpacity) {
        view.getClass();
        view.setDefaultUnderlayOpacity(defaultUnderlayOpacity);
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((n42) view, z);
    }

    @qa2(name = "enabled")
    public void setEnabled(n42 view, boolean enabled) {
        view.getClass();
        view.setEnabled(enabled);
    }

    public /* bridge */ void setExclusive(View view, boolean z) {
        setExclusive((n42) view, z);
    }

    @qa2(name = "exclusive")
    public void setExclusive(n42 view, boolean exclusive) {
        view.getClass();
        view.setExclusive(exclusive);
    }

    public /* bridge */ void setForeground(View view, boolean z) {
        setForeground((n42) view, z);
    }

    @qa2(name = "foreground")
    public void setForeground(n42 view, boolean useDrawableOnForeground) {
        view.getClass();
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    public /* bridge */ void setGestureHitSlop(View view, ReadableMap readableMap) {
        setGestureHitSlop((n42) view, readableMap);
    }

    @qa2(name = "gestureHitSlop")
    public void setGestureHitSlop(n42 view, ReadableMap gestureHitSlop) {
        view.getClass();
        view.setManagedHandlerHitSlop(gestureHitSlop != null ? parseHitSlop(gestureHitSlop) : null);
    }

    public /* bridge */ void setGestureTestID(View view, String str) {
        setGestureTestID((n42) view, str);
    }

    @qa2(name = "gestureTestID")
    public void setGestureTestID(n42 view, String gestureTestID) {
        view.getClass();
        view.setManagedHandlerTestID(gestureTestID);
    }

    public /* bridge */ void setHandlerTag(View view, double d) {
        setHandlerTag((n42) view, d);
    }

    @qa2(name = "handlerTag")
    public void setHandlerTag(n42 view, double handlerTag) {
        view.getClass();
        view.setPendingHandlerTag(Double.valueOf(handlerTag));
    }

    public /* bridge */ void setHasLongPressHandler(View view, boolean z) {
        setHasLongPressHandler((n42) view, z);
    }

    @qa2(name = "hasLongPressHandler")
    public void setHasLongPressHandler(n42 view, boolean hasLongPressHandler) {
        view.getClass();
        view.setHasLongPressHandler(hasLongPressHandler);
    }

    public /* bridge */ void setHoverAnimationInDuration(View view, int i) {
        setHoverAnimationInDuration((n42) view, i);
    }

    @qa2(name = "hoverAnimationInDuration")
    public void setHoverAnimationInDuration(n42 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setHoverAnimationInDuration(value);
    }

    public /* bridge */ void setHoverAnimationOutDuration(View view, int i) {
        setHoverAnimationOutDuration((n42) view, i);
    }

    @qa2(name = "hoverAnimationOutDuration")
    public void setHoverAnimationOutDuration(n42 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setHoverAnimationOutDuration(value);
    }

    public /* bridge */ void setHoverOpacity(View view, float f) {
        setHoverOpacity((n42) view, f);
    }

    @qa2(name = "hoverOpacity")
    public void setHoverOpacity(n42 view, float hoverOpacity) {
        view.getClass();
        view.setHoverOpacity(hoverOpacity);
    }

    public /* bridge */ void setHoverScale(View view, float f) {
        setHoverScale((n42) view, f);
    }

    @qa2(name = "hoverScale")
    public void setHoverScale(n42 view, float hoverScale) {
        view.getClass();
        view.setHoverScale(hoverScale);
    }

    public /* bridge */ void setHoverUnderlayOpacity(View view, float f) {
        setHoverUnderlayOpacity((n42) view, f);
    }

    @qa2(name = "hoverUnderlayOpacity")
    public void setHoverUnderlayOpacity(n42 view, float hoverUnderlayOpacity) {
        view.getClass();
        view.setHoverUnderlayOpacity(hoverUnderlayOpacity);
    }

    public /* bridge */ void setImmediatePressOut(View view, boolean z) {
        setImmediatePressOut((n42) view, z);
    }

    @qa2(name = "immediatePressOut")
    public void setImmediatePressOut(n42 view, boolean value) {
        view.getClass();
        view.setImmediatePressOut(value);
    }

    public /* bridge */ void setLongPressAnimationOutDuration(View view, int i) {
        setLongPressAnimationOutDuration((n42) view, i);
    }

    @qa2(name = "longPressAnimationOutDuration")
    public void setLongPressAnimationOutDuration(n42 view, int value) {
        view.getClass();
        view.setLongPressAnimationOutDuration(value);
    }

    public /* bridge */ void setLongPressDuration(View view, int i) {
        setLongPressDuration((n42) view, i);
    }

    @qa2(name = "longPressDuration")
    public void setLongPressDuration(n42 view, int value) {
        view.getClass();
        view.setLongPressDuration(value);
    }

    public /* bridge */ void setModuleId(View view, int i) {
        setModuleId((n42) view, i);
    }

    @qa2(name = "moduleId")
    public void setModuleId(n42 view, int moduleId) {
        view.getClass();
        view.setModuleId(Integer.valueOf(moduleId));
    }

    public /* bridge */ void setNeedsOffscreenAlphaCompositing(View view, boolean z) {
        setNeedsOffscreenAlphaCompositing((n42) view, z);
    }

    @qa2(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(n42 view, boolean value) {
        view.getClass();
        view.setNeedsOffscreenAlphaCompositing(value);
    }

    public /* bridge */ void setOverflow(View view, String str) {
        setOverflow((n42) view, str);
    }

    @qa2(name = "overflow")
    public void setOverflow(n42 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    public /* bridge */ void setPointerEvents(View view, String str) {
        setPointerEvents((n42) view, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "pointerEvents")
    public void setPointerEvents(n42 view, String pointerEvents) {
        view.getClass();
        ay1 ay1Var = ay1.l;
        if (pointerEvents != null) {
            switch (pointerEvents.hashCode()) {
                case -2089141766:
                    if (pointerEvents.equals("box-none")) {
                        ay1Var = ay1.j;
                        break;
                    }
                    break;
                case -2089112978:
                    if (pointerEvents.equals("box-only")) {
                        ay1Var = ay1.k;
                        break;
                    }
                    break;
                case 3005871:
                    pointerEvents.equals("auto");
                    break;
                case 3387192:
                    if (pointerEvents.equals("none")) {
                        ay1Var = ay1.i;
                        break;
                    }
                    break;
            }
        }
        view.setPointerEvents(ay1Var);
    }

    public /* bridge */ void setRippleColor(View view, Integer num) {
        setRippleColor((n42) view, num);
    }

    @qa2(name = "rippleColor")
    public void setRippleColor(n42 view, Integer rippleColor) {
        view.getClass();
        view.setRippleColor(rippleColor);
    }

    public /* bridge */ void setRippleRadius(View view, int i) {
        setRippleRadius((n42) view, i);
    }

    @qa2(name = "rippleRadius")
    public void setRippleRadius(n42 view, int rippleRadius) {
        view.getClass();
        view.setRippleRadius(Integer.valueOf(rippleRadius));
    }

    public /* bridge */ void setTapAnimationInDuration(View view, int i) {
        setTapAnimationInDuration((n42) view, i);
    }

    @qa2(name = "tapAnimationInDuration")
    public void setTapAnimationInDuration(n42 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setTapAnimationInDuration(value);
    }

    public /* bridge */ void setTapAnimationOutDuration(View view, int i) {
        setTapAnimationOutDuration((n42) view, i);
    }

    @qa2(name = "tapAnimationOutDuration")
    public void setTapAnimationOutDuration(n42 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setTapAnimationOutDuration(value);
    }

    public /* bridge */ void setTouchSoundDisabled(View view, boolean z) {
        setTouchSoundDisabled((n42) view, z);
    }

    @qa2(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(n42 view, boolean touchSoundDisabled) {
        view.getClass();
        view.setSoundEffectsEnabled(!touchSoundDisabled);
    }

    public /* bridge */ void setUnderlayColor(View view, Integer num) {
        setUnderlayColor((n42) view, num);
    }

    @qa2(name = "underlayColor")
    public void setUnderlayColor(n42 view, Integer underlayColor) {
        view.getClass();
        view.setUnderlayColor(underlayColor);
    }
}
