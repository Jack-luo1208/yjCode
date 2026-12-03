package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.network.NetworkingModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class as1 {
    public long a = System.nanoTime();
    public final /* synthetic */ ReactApplicationContext b;
    public final /* synthetic */ int c;

    public as1(ReactApplicationContext reactApplicationContext, int i) {
        this.b = reactApplicationContext;
        this.c = i;
    }

    public final void a(long j, long j2, boolean z) {
        long nanoTime = System.nanoTime();
        if (!z) {
            tr1 tr1Var = NetworkingModule.Companion;
            long j3 = this.a;
            tr1Var.getClass();
            if (j3 + 100000000 >= nanoTime) {
                return;
            }
        }
        ReactApplicationContext reactApplicationContext = this.b;
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(this.c);
            readableArrayBuilder.add((int) j);
            readableArrayBuilder.add((int) j2);
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", createArray);
        }
        this.a = nanoTime;
    }
}
