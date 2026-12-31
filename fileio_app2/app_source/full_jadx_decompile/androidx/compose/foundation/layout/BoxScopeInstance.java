package androidx.compose.foundation.layout;
/* compiled from: Box.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\f\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0017¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/layout/BoxScopeInstance;", "Landroidx/compose/foundation/layout/BoxScope;", "()V", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment;", "matchParentSize", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BoxScopeInstance implements androidx.compose.foundation.layout.BoxScope {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.layout.BoxScopeInstance INSTANCE = null;

    static {
            androidx.compose.foundation.layout.BoxScopeInstance r0 = new androidx.compose.foundation.layout.BoxScopeInstance
            r0.<init>()
            androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE = r0
            return
    }

    private BoxScopeInstance() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r4, androidx.compose.ui.Alignment r5) {
            r3 = this;
            androidx.compose.foundation.layout.BoxChildDataElement r0 = new androidx.compose.foundation.layout.BoxChildDataElement
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L10
            androidx.compose.foundation.layout.BoxScopeInstance$align$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.layout.BoxScopeInstance$align$$inlined$debugInspectorInfo$1
            r1.<init>(r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r2 = 0
            r0.<init>(r5, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r4 = r4.then(r0)
            return r4
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public androidx.compose.ui.Modifier matchParentSize(androidx.compose.ui.Modifier r5) {
            r4 = this;
            androidx.compose.foundation.layout.BoxChildDataElement r0 = new androidx.compose.foundation.layout.BoxChildDataElement
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            boolean r2 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r2 == 0) goto L16
            androidx.compose.foundation.layout.BoxScopeInstance$matchParentSize$$inlined$debugInspectorInfo$1 r2 = new androidx.compose.foundation.layout.BoxScopeInstance$matchParentSize$$inlined$debugInspectorInfo$1
            r2.<init>()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            goto L1a
        L16:
            kotlin.jvm.functions.Function1 r2 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L1a:
            r3 = 1
            r0.<init>(r1, r3, r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r5 = r5.then(r0)
            return r5
    }
}
