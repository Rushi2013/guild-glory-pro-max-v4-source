package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewRequester.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;", "Landroidx/compose/ui/Modifier$Node;", "requester", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;)V", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "disposeRequester", "", "onAttach", "onDetach", "updateRequester", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BringIntoViewRequesterNode extends androidx.compose.ui.Modifier.Node {
    public static final int $stable = 8;
    private androidx.compose.foundation.relocation.BringIntoViewRequester requester;
    private final boolean shouldAutoInvalidate;

    static {
            return
    }

    public BringIntoViewRequesterNode(androidx.compose.foundation.relocation.BringIntoViewRequester r1) {
            r0 = this;
            r0.<init>()
            r0.requester = r1
            return
    }

    private final void disposeRequester() {
            r2 = this;
            androidx.compose.foundation.relocation.BringIntoViewRequester r0 = r2.requester
            boolean r1 = r0 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl
            if (r1 == 0) goto L14
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl) r0
            androidx.compose.runtime.collection.MutableVector r0 = r0.getModifiers()
            r0.remove(r2)
        L14:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewRequester r0 = r1.requester
            r1.updateRequester(r0)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r0 = this;
            r0.disposeRequester()
            return
    }

    public final void updateRequester(androidx.compose.foundation.relocation.BringIntoViewRequester r2) {
            r1 = this;
            r1.disposeRequester()
            boolean r0 = r2 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl
            if (r0 == 0) goto L11
            r0 = r2
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl) r0
            androidx.compose.runtime.collection.MutableVector r0 = r0.getModifiers()
            r0.add(r1)
        L11:
            r1.requester = r2
            return
    }
}
