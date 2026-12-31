package org.intellij.lang.annotations;
@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.LOCAL_VARIABLE, java.lang.annotation.ElementType.ANNOTATION_TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public @interface Language {
    java.lang.String prefix() default "";

    java.lang.String suffix() default "";

    java.lang.String value();
}
