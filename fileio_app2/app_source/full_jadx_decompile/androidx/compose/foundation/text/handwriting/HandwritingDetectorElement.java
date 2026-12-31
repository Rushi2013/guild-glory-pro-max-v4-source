package androidx.compose.foundation.text.handwriting;
/* compiled from: HandwritingDetector.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\f\u0010\u0010\u001a\u00020\u0005*\u00020\u0011H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/handwriting/HandwritingDetectorElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/handwriting/HandwritingDetectorNode;", "callback", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "create", "equals", "", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class HandwritingDetectorElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.handwriting.HandwritingDetectorNode> {
    private final kotlin.jvm.functions.Function0<kotlin.Unit> callback;

    public HandwritingDetectorElement(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.callback = r1
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.handwriting.HandwritingDetectorNode create() {
            r2 = this;
            androidx.compose.foundation.text.handwriting.HandwritingDetectorNode r0 = new androidx.compose.foundation.text.handwriting.HandwritingDetectorNode
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.callback
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.handwriting.HandwritingDetectorNode create() {
            r1 = this;
            androidx.compose.foundation.text.handwriting.HandwritingDetectorNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            r1 = 0
            if (r4 != r5) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r3 = r5 instanceof androidx.compose.foundation.text.handwriting.HandwritingDetectorElement
            if (r3 == 0) goto L14
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r4.callback
            androidx.compose.foundation.text.handwriting.HandwritingDetectorElement r5 = (androidx.compose.foundation.text.handwriting.HandwritingDetectorElement) r5
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r5.callback
            if (r3 != r5) goto L14
            goto L15
        L14:
            r0 = r1
        L15:
            r5 = r2 | r0
            return r5
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.callback
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = "handwritingDetector"
            r3.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            java.lang.String r0 = "callback"
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.callback
            r3.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.handwriting.HandwritingDetectorNode r2) {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.callback
            r2.setCallback(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.handwriting.HandwritingDetectorNode r1) {
            r0 = this;
            androidx.compose.foundation.text.handwriting.HandwritingDetectorNode r1 = (androidx.compose.foundation.text.handwriting.HandwritingDetectorNode) r1
            r0.update2(r1)
            return
    }
}
