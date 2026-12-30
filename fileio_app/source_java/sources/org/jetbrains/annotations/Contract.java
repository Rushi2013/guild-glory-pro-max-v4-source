package org.jetbrains.annotations;
@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public @interface Contract {
    boolean pure() default false;

    java.lang.String value() default "";
}
