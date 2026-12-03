package com.swmansion.reanimated.sensor;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.reanimated.nativeProxy.SensorSetter;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020%R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/swmansion/reanimated/sensor/ReanimatedSensor;", "", "reactContext", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "sensorType", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorType;", "listenerInterval", "", "setter", "Lcom/swmansion/reanimated/nativeProxy/SensorSetter;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/swmansion/reanimated/sensor/ReanimatedSensorType;ILcom/swmansion/reanimated/nativeProxy/SensorSetter;)V", "getSensorType", "()Lcom/swmansion/reanimated/sensor/ReanimatedSensorType;", "listener", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorListener;", "getListener", "()Lcom/swmansion/reanimated/sensor/ReanimatedSensorListener;", "setListener", "(Lcom/swmansion/reanimated/sensor/ReanimatedSensorListener;)V", "sensorManager", "Landroid/hardware/SensorManager;", "getSensorManager", "()Landroid/hardware/SensorManager;", "sensor", "Landroid/hardware/Sensor;", "getSensor", "()Landroid/hardware/Sensor;", "setSensor", "(Landroid/hardware/Sensor;)V", "interval", "getInterval", "()I", "initialize", "", "cancel", "", "Companion", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReanimatedSensor {
    private static final int DEFAULT_INTERVAL = 8;
    private final int interval;
    private ReanimatedSensorListener listener;
    private final int listenerInterval;
    private final WeakReference<ReactApplicationContext> reactContext;
    private Sensor sensor;
    private final SensorManager sensorManager;
    private final ReanimatedSensorType sensorType;
    private final SensorSetter setter;

    public ReanimatedSensor(WeakReference<ReactApplicationContext> weakReference, ReanimatedSensorType reanimatedSensorType, int i, SensorSetter sensorSetter) {
        weakReference.getClass();
        reanimatedSensorType.getClass();
        sensorSetter.getClass();
        this.reactContext = weakReference;
        this.sensorType = reanimatedSensorType;
        this.listenerInterval = i;
        this.setter = sensorSetter;
        ReactApplicationContext reactApplicationContext = weakReference.get();
        reactApplicationContext.getClass();
        Object systemService = reactApplicationContext.getSystemService("sensor");
        systemService.getClass();
        this.sensorManager = (SensorManager) systemService;
        this.interval = i == -1 ? 8 : i;
    }

    public final void cancel() {
        this.sensorManager.unregisterListener(this.listener, this.sensor);
    }

    public final int getInterval() {
        return this.interval;
    }

    public final ReanimatedSensorListener getListener() {
        return this.listener;
    }

    public final Sensor getSensor() {
        return this.sensor;
    }

    public final SensorManager getSensorManager() {
        return this.sensorManager;
    }

    public final ReanimatedSensorType getSensorType() {
        return this.sensorType;
    }

    public final boolean initialize() {
        Sensor defaultSensor;
        ReactApplicationContext reactApplicationContext = this.reactContext.get();
        reactApplicationContext.getClass();
        Object systemService = reactApplicationContext.getSystemService("display");
        systemService.getClass();
        Display display = ((DisplayManager) systemService).getDisplay(0);
        if (display == null || (defaultSensor = this.sensorManager.getDefaultSensor(this.sensorType.getType())) == null) {
            return false;
        }
        this.sensor = defaultSensor;
        ReanimatedSensorListener reanimatedSensorListener = new ReanimatedSensorListener(this.setter, this.listenerInterval, display, this.sensorType);
        this.listener = reanimatedSensorListener;
        this.sensorManager.registerListener(reanimatedSensorListener, this.sensor, this.interval * WorkletsWebSocket.CLOSE_NORMAL);
        return true;
    }

    public final void setListener(ReanimatedSensorListener reanimatedSensorListener) {
        this.listener = reanimatedSensorListener;
    }

    public final void setSensor(Sensor sensor) {
        this.sensor = sensor;
    }
}
