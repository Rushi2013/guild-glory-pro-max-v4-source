package androidx.core.view;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public interface MenuHost {
    void addMenuProvider(androidx.core.view.MenuProvider r1);

    void addMenuProvider(androidx.core.view.MenuProvider r1, androidx.lifecycle.LifecycleOwner r2);

    void addMenuProvider(androidx.core.view.MenuProvider r1, androidx.lifecycle.LifecycleOwner r2, androidx.lifecycle.Lifecycle.State r3);

    void invalidateMenu();

    void removeMenuProvider(androidx.core.view.MenuProvider r1);
}
