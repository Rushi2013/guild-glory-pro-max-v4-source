package org.jetbrains.annotations;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class Async {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR, java.lang.annotation.ElementType.PARAMETER})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public @interface Execute {
    }

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR, java.lang.annotation.ElementType.PARAMETER})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public @interface Schedule {
    }

    private Async() {
            r2 = this;
            r2.<init>()
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "Async should not be instantiated"
            r0.<init>(r1)
            throw r0
    }
}
