package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.image.ImageLoaderModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class py0 extends GuardedAsyncTask {
    public final /* synthetic */ Promise a;
    public final /* synthetic */ ImageLoaderModule b;
    public final /* synthetic */ ReadableArray c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py0(Promise promise, ImageLoaderModule imageLoaderModule, ReadableArray readableArray, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.a = promise;
        this.b = imageLoaderModule;
        this.c = readableArray;
        reactApplicationContext.getClass();
    }

    @Override // com.facebook.react.bridge.GuardedAsyncTask
    public final void doInBackgroundGuarded(Object[] objArr) {
        ry0 imagePipeline;
        ((Void[]) objArr).getClass();
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        imagePipeline = this.b.getImagePipeline();
        ReadableArray readableArray = this.c;
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            String string = readableArray.getString(i);
            if (string != null && string.length() != 0) {
                Uri parse = Uri.parse(string);
                imagePipeline.getClass();
                if (parse == null ? false : imagePipeline.f.m(new ej(4, parse))) {
                    readableMapBuilder.put(string, "memory");
                } else if (imagePipeline.c(parse, vy0.h) || imagePipeline.c(parse, vy0.i) || imagePipeline.c(parse, vy0.j)) {
                    readableMapBuilder.put(string, "disk");
                }
            }
        }
        this.a.resolve(createMap);
    }
}
