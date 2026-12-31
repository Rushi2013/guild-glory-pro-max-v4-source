package androidx.versionedparcelable;
@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public @interface ParcelField {
    java.lang.String defaultValue() default "";

    int value();
}
