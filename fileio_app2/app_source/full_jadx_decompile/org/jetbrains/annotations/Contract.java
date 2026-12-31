package org.jetbrains.annotations;
@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public @interface Contract {
    java.lang.String mutates() default "";

    boolean pure() default false;

    java.lang.String value() default "";
}
