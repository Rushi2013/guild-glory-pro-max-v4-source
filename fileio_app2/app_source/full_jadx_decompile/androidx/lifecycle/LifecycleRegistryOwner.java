package androidx.lifecycle;
@java.lang.Deprecated
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public interface LifecycleRegistryOwner extends androidx.lifecycle.LifecycleOwner {
    @Override // androidx.lifecycle.LifecycleOwner
    /* bridge */ /* synthetic */ default androidx.lifecycle.Lifecycle getLifecycle() {
            r1 = this;
            androidx.lifecycle.LifecycleRegistry r0 = r1.getLifecycle()
            return r0
    }

    @Override // androidx.lifecycle.LifecycleOwner
    androidx.lifecycle.LifecycleRegistry getLifecycle();
}
