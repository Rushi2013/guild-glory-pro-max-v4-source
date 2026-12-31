package androidx.compose.ui.semantics;
/* compiled from: SemanticsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\b\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a#\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0002\b\u000f\u001a-\u0010\u0010\u001a\u00020\u000b*\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0002\b\u000f\"\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"lastIdentifier", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/compose/ui/platform/AtomicInt;", "generateSemanticsId", "", "addSemanticsPropertiesFrom", "", "Landroidx/compose/ui/platform/InspectorInfo;", "semanticsConfiguration", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "clearAndSetSemantics", "Landroidx/compose/ui/Modifier;", "properties", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "Lkotlin/ExtensionFunctionType;", "semantics", "mergeDescendants", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsModifierKt {
    private static java.util.concurrent.atomic.AtomicInteger lastIdentifier;

    static {
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.semantics.SemanticsModifierKt.lastIdentifier = r0
            return
    }

    public static final /* synthetic */ void access$addSemanticsPropertiesFrom(androidx.compose.ui.platform.InspectorInfo r0, androidx.compose.ui.semantics.SemanticsConfiguration r1) {
            addSemanticsPropertiesFrom(r0, r1)
            return
    }

    private static final void addSemanticsPropertiesFrom(androidx.compose.ui.platform.InspectorInfo r3, androidx.compose.ui.semantics.SemanticsConfiguration r4) {
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
            r1 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Map r1 = (java.util.Map) r1
            java.util.Iterator r4 = r4.iterator()
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r2
            java.lang.Object r0 = r0.getValue()
            java.lang.String r2 = r2.getName()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            java.lang.Object r2 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r1.put(r2, r0)
            goto L21
        L4b:
            java.lang.String r4 = "properties"
            r3.set(r4, r1)
            return
    }

    public static final androidx.compose.ui.Modifier clearAndSetSemantics(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r2) {
            androidx.compose.ui.semantics.ClearAndSetSemanticsElement r0 = new androidx.compose.ui.semantics.ClearAndSetSemanticsElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static final int generateSemanticsId() {
            java.util.concurrent.atomic.AtomicInteger r0 = androidx.compose.ui.semantics.SemanticsModifierKt.lastIdentifier
            r1 = 1
            int r0 = r0.addAndGet(r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier semantics(androidx.compose.ui.Modifier r1, boolean r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r3) {
            androidx.compose.ui.semantics.AppendedSemanticsElement r0 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r0.<init>(r2, r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier semantics$default(androidx.compose.ui.Modifier r0, boolean r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.Modifier r0 = semantics(r0, r1, r2)
            return r0
    }
}
