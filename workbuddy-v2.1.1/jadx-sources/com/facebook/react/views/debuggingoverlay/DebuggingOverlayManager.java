package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.SimpleViewManager;
import defpackage.fd3;
import defpackage.h00;
import defpackage.i00;
import defpackage.jo0;
import defpackage.n4;
import defpackage.pd3;
import defpackage.t43;
import defpackage.t92;
import defpackage.v23;
import java.util.ArrayList;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lh00;", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "view", "Lcom/facebook/react/bridge/ReadableArray;", "updates", "", "highlightTraceUpdates", "(Lh00;Lcom/facebook/react/bridge/ReadableArray;)V", "elements", "highlightElements", "clearElementsHighlights", "(Lh00;)V", "Lv23;", "context", "createViewInstance", "(Lv23;)Lh00;", "", "getName", "()Ljava/lang/String;", "delegate", "Lfd3;", "Companion", "i00", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = DebuggingOverlayManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class DebuggingOverlayManager extends SimpleViewManager<h00> implements pd3 {
    public static final i00 Companion = new i00();
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final fd3 delegate = new n4(this, 4);

    public /* bridge */ void clearElementsHighlights(View view) {
        clearElementsHighlights((h00) view);
    }

    public void clearElementsHighlights(h00 view) {
        view.getClass();
        view.l.clear();
        view.invalidate();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public h00 createViewInstance(v23 context) {
        context.getClass();
        return new h00(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    public /* bridge */ void highlightElements(View view, ReadableArray readableArray) {
        highlightElements((h00) view, readableArray);
    }

    public void highlightElements(h00 view, ReadableArray elements) {
        view.getClass();
        elements.getClass();
        ArrayList arrayList = new ArrayList();
        int size = elements.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            ReadableMap map = elements.getMap(i);
            if (map != null) {
                try {
                    float f = (float) map.getDouble("x");
                    float f2 = (float) map.getDouble("y");
                    arrayList.add(new RectF(jo0.c0(f), jo0.c0(f2), jo0.c0((float) (f + map.getDouble("width"))), jo0.c0((float) (f2 + map.getDouble("height")))));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    z = false;
                }
            }
        }
        if (z) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    public /* bridge */ void highlightTraceUpdates(View view, ReadableArray readableArray) {
        highlightTraceUpdates((h00) view, readableArray);
    }

    public void highlightTraceUpdates(h00 view, ReadableArray updates) {
        view.getClass();
        updates.getClass();
        ArrayList arrayList = new ArrayList();
        int size = updates.size();
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z2 = z;
                break;
            }
            ReadableMap map = updates.getMap(i);
            if (map != null) {
                ReadableMap map2 = map.getMap("rectangle");
                if (map2 == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    break;
                }
                int i2 = map.getInt("id");
                int i3 = map.getInt("color");
                try {
                    float f = (float) map2.getDouble("x");
                    float f2 = (float) map2.getDouble("y");
                    arrayList.add(new t43(i2, new RectF(jo0.c0(f), jo0.c0(f2), jo0.c0((float) (f + map2.getDouble("width"))), jo0.c0((float) (f2 + map2.getDouble("height")))), i3));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                    z = false;
                }
            }
            i++;
        }
        if (z2) {
            view.setTraceUpdates(arrayList);
        }
    }
}
