package defpackage;

import com.facebook.react.modules.devloading.DevLoadingModule;
import io.github.expo.modules.v2.async.AsyncContext;
import io.github.expo.modules.v2.events.Event;
import io.github.expo.modules.v2.types.TypeDescriptor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class c60 implements Runnable {
    public final /* synthetic */ int h = 0;
    public final /* synthetic */ String i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ c60(DevLoadingModule devLoadingModule, String str, Double d, Double d2, Boolean bool) {
        this.j = devLoadingModule;
        this.i = str;
        this.k = d;
        this.l = d2;
        this.m = bool;
    }

    public /* synthetic */ c60(AsyncContext asyncContext, Event event, String str, TypeDescriptor typeDescriptor, Object obj) {
        this.j = asyncContext;
        this.k = event;
        this.i = str;
        this.l = typeDescriptor;
        this.m = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.m;
        Object obj2 = this.l;
        String str = this.i;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (i) {
            case 0:
                DevLoadingModule.showMessage$lambda$0((DevLoadingModule) obj4, str, (Double) obj3, (Double) obj2, (Boolean) obj);
                break;
            default:
                Event.emit$lambda$1((AsyncContext) obj4, (Event) obj3, str, (TypeDescriptor) obj2, obj);
                break;
        }
    }
}
