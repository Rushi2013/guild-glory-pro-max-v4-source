package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/Invalidation;", "", "scope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "location", "", "instances", "(Landroidx/compose/runtime/RecomposeScopeImpl;ILjava/lang/Object;)V", "getInstances", "()Ljava/lang/Object;", "setInstances", "(Ljava/lang/Object;)V", "getLocation", "()I", "getScope", "()Landroidx/compose/runtime/RecomposeScopeImpl;", "isInvalid", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Invalidation {
    private java.lang.Object instances;
    private final int location;
    private final androidx.compose.runtime.RecomposeScopeImpl scope;

    public Invalidation(androidx.compose.runtime.RecomposeScopeImpl r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.scope = r1
            r0.location = r2
            r0.instances = r3
            return
    }

    public final java.lang.Object getInstances() {
            r1 = this;
            java.lang.Object r0 = r1.instances
            return r0
    }

    public final int getLocation() {
            r1 = this;
            int r0 = r1.location
            return r0
    }

    public final androidx.compose.runtime.RecomposeScopeImpl getScope() {
            r1 = this;
            androidx.compose.runtime.RecomposeScopeImpl r0 = r1.scope
            return r0
    }

    public final boolean isInvalid() {
            r2 = this;
            androidx.compose.runtime.RecomposeScopeImpl r0 = r2.scope
            java.lang.Object r1 = r2.instances
            boolean r0 = r0.isInvalidFor(r1)
            return r0
    }

    public final void setInstances(java.lang.Object r1) {
            r0 = this;
            r0.instances = r1
            return
    }
}
