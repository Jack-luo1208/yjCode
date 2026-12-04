package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface t92 {
    boolean canOverrideExistingModule() default false;

    boolean isCxxModule() default false;

    String name();

    boolean needsEagerInit() default false;
}
