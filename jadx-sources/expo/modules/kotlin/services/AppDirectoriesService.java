package expo.modules.kotlin.services;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/kotlin/services/AppDirectoriesService;", "Lexpo/modules/kotlin/services/Service;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class AppDirectoriesService implements Service {
    public final WeakReference a;

    public AppDirectoriesService(Context context) {
        context.getClass();
        this.a = new WeakReference(context);
    }
}
