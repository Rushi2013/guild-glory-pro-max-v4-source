package androidx.startup;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public interface Initializer<T> {
    T create(android.content.Context r1);

    java.util.List<java.lang.Class<? extends androidx.startup.Initializer<?>>> dependencies();
}
