package expo.modules.kotlin.sharedobjects;

import io.github.expo.modules.v2.jsi.AttachedRuntime;
import java.nio.channels.FileChannel;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedRef;", "RefType", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class SharedRef<RefType> extends SharedObject {
    public final FileChannel j;
    public final String k;

    public SharedRef(FileChannel fileChannel) {
        super(null);
        this.j = fileChannel;
        this.k = AttachedRuntime.DEFAULT_ENGINE_NAME;
    }
}
