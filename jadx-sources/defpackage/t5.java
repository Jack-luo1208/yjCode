package defpackage;

import android.os.Handler;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class t5 implements Runnable {
    public final /* synthetic */ int h;

    public /* synthetic */ t5(int i) {
        this.h = i;
    }

    public /* synthetic */ t5(int i, Object obj) {
        this.h = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                ConcurrentHashMap concurrentHashMap = u5.d;
                float andSet = u5.a.getAndSet(0);
                float andSet2 = u5.b.getAndSet(0);
                float andSet3 = u5.c.getAndSet(0);
                float f = andSet + andSet2 + andSet3;
                if (f > 0.0f) {
                    float f2 = andSet / f;
                    float f3 = andSet3 / f;
                    if (andSet2 / f > 0.25f || f3 > 0.1f) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            u5.a((wq0) entry.getKey(), -((Number) entry.getValue()).intValue());
                        }
                    } else if (f2 > 0.98f) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            u5.a((wq0) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                        }
                    }
                    concurrentHashMap.clear();
                }
                ((Handler) u5.e.getValue()).postDelayed(u5.f, 2000L);
                return;
            case 1:
                long currentTimeMillis = System.currentTimeMillis() - 10000;
                ConcurrentHashMap concurrentHashMap2 = uq0.f;
                Date date = new Date(currentTimeMillis);
                ConcurrentHashMap concurrentHashMap3 = uq0.f;
                synchronized (concurrentHashMap3) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry3 : concurrentHashMap3.entrySet()) {
                            if (((da3) entry3.getValue()).b.compareTo(date) < 0) {
                                linkedHashMap.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                            ((da3) entry4.getValue()).a.a();
                            uq0.f.remove(entry4.getKey());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((Handler) u5.e.getValue()).postDelayed(u5.g, 10000L);
                return;
            case 2:
                throw null;
            case 3:
                return;
            case 4:
                throw null;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
                return;
        }
    }
}
