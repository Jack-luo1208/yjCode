package com.swmansion.reanimated.sensor;

import android.hardware.SensorManager;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.reanimated.nativeProxy.SensorSetter;
import com.swmansion.reanimated.pseudoSelectors.ExtraWindowObserverBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/swmansion/reanimated/sensor/ReanimatedSensorContainer;", "", "reactContext", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "nextSensorId", "", "sensors", "Ljava/util/HashMap;", "Lcom/swmansion/reanimated/sensor/ReanimatedSensor;", "Lkotlin/collections/HashMap;", "isSensorAvailable", "", "sensorType", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorType;", "registerSensor", "interval", "setter", "Lcom/swmansion/reanimated/nativeProxy/SensorSetter;", "unregisterSensor", "", "sensorId", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReanimatedSensorContainer {
    private int nextSensorId;
    private final WeakReference<ReactApplicationContext> reactContext;
    private final HashMap<Integer, ReanimatedSensor> sensors;

    public ReanimatedSensorContainer(WeakReference<ReactApplicationContext> weakReference) {
        weakReference.getClass();
        this.reactContext = weakReference;
        this.sensors = new HashMap<>();
    }

    public final boolean isSensorAvailable(ReanimatedSensorType sensorType) {
        sensorType.getClass();
        ReactApplicationContext reactApplicationContext = this.reactContext.get();
        SensorManager sensorManager = (SensorManager) (reactApplicationContext != null ? reactApplicationContext.getSystemService("sensor") : null);
        return (sensorManager == null || sensorManager.getDefaultSensor(sensorType.getType()) == null) ? false : true;
    }

    public final int registerSensor(ReanimatedSensorType sensorType, int interval, SensorSetter setter) {
        sensorType.getClass();
        setter.getClass();
        ReanimatedSensor reanimatedSensor = new ReanimatedSensor(this.reactContext, sensorType, interval, setter);
        if (!reanimatedSensor.initialize()) {
            return -1;
        }
        int i = this.nextSensorId;
        this.nextSensorId = i + 1;
        this.sensors.put(Integer.valueOf(i), reanimatedSensor);
        return i;
    }

    public final void unregisterSensor(int sensorId) {
        ReanimatedSensor reanimatedSensor = this.sensors.get(Integer.valueOf(sensorId));
        if (reanimatedSensor == null) {
            Log.e(ExtraWindowObserverBridge.TAG, "Tried to unregister nonexistent sensor");
        } else {
            reanimatedSensor.cancel();
            this.sensors.remove(Integer.valueOf(sensorId));
        }
    }
}
