package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000¢\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0000\u001a\u0010\u0010<\u001a\u00020=2\u0006\u0010:\u001a\u00020;H\u0000\u001a(\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00042\b\u0010@\u001a\u0004\u0018\u00010\u00042\b\u0010A\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\b\u0010B\u001a\u00020/H\u0007\u001a1\u0010C\u001a\u000e\u0012\u0004\u0012\u0002HE\u0012\u0004\u0012\u0002HF0D\"\u0004\b\u0000\u0010E\"\b\b\u0001\u0010F*\u00020\u00042\u0006\u0010G\u001a\u00020\nH\u0002¢\u0006\u0002\u0010H\u001a\u0010\u0010I\u001a\u0002092\u0006\u0010?\u001a\u00020/H\u0000\u001a*\u0010I\u001a\u0002092\u0006\u0010?\u001a\u00020/2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020;0KH\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001\u001a\u0018\u0010L\u001a\u0002092\u0006\u0010M\u001a\u00020N2\u0006\u0010L\u001a\u00020;H\u0007\u001a\u0010\u0010O\u001a\u0002092\u0006\u0010M\u001a\u00020NH\u0007\u001a \u0010P\u001a\u0002092\u0006\u0010M\u001a\u00020N2\u0006\u0010Q\u001a\u00020\n2\u0006\u0010L\u001a\u00020;H\u0007\u001a\b\u0010R\u001a\u000209H\u0007\u001a(\u0010S\u001a\u0002092\u0006\u0010Q\u001a\u00020\n2\u0006\u0010T\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020;H\u0007\u001a\u0018\u0010S\u001a\u0002092\u0006\u0010Q\u001a\u00020\n2\u0006\u0010V\u001a\u00020;H\u0007\u001a\f\u0010W\u001a\u00020/*\u00020\nH\u0002\u001a\f\u0010X\u001a\u00020\n*\u00020/H\u0002\u001a3\u0010Y\u001a\u0002HZ\"\u0004\b\u0000\u0010Z*\u00020N2\u0006\u0010[\u001a\u00020/2\u0011\u0010\\\u001a\r\u0012\u0004\u0012\u0002HZ0K¢\u0006\u0002\b]H\u0087\b¢\u0006\u0002\u0010^\u001a\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040`*\u00020a2\u0006\u0010b\u001a\u00020cH\u0002\u001a\u0014\u0010d\u001a\u000209*\u0002022\u0006\u0010e\u001a\u00020fH\u0000\u001a\u001c\u0010g\u001a\u00020\n*\u0002002\u0006\u0010h\u001a\u00020\n2\u0006\u0010i\u001a\u00020\nH\u0002\u001a(\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00020k*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\nH\u0002\u001a\u001a\u0010n\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010o\u001a\u00020\nH\u0002\u001a\u001a\u0010p\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010o\u001a\u00020\nH\u0002\u001a$\u0010q\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\nH\u0002\u001a,\u0010r\u001a\u000209*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010o\u001a\u00020\n2\u0006\u0010s\u001a\u00020t2\b\u0010u\u001a\u0004\u0018\u00010\u0004H\u0002\u001a$\u0010v\u001a\u00020\n*\u0002002\u0006\u0010w\u001a\u00020\n2\u0006\u0010x\u001a\u00020\n2\u0006\u0010y\u001a\u00020\nH\u0002\u001a\u0014\u0010z\u001a\u000209*\u0002022\u0006\u0010e\u001a\u00020fH\u0000\u001a&\u0010{\u001a\u000209*\u0002022\u0006\u0010|\u001a\u00020\n2\u0006\u0010h\u001a\u00020\n2\b\u0010}\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\u001c\u0010~\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010o\u001a\u00020\nH\u0002\u001a\"\u0010\u007f\u001a\u000209*\b\u0012\u0004\u0012\u00020\u00020k2\u0006\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\nH\u0002\u001a<\u0010\u0080\u0001\u001a\u000209\"\u0005\b\u0000\u0010\u0081\u0001*\u0002022\b\u0010b\u001a\u0004\u0018\u00010c2\u001b\u0010\u0082\u0001\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0005\u0012\u0003H\u0081\u00010\u0083\u0001H\u0080\b\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0016\u0010\t\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0006\"\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0006\"\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010\u0011\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0016\u0010\u0014\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0006\"\u000e\u0010\u0016\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010\u0017\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0016\u0010\u001a\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u001b\u0010\u0006\"\u001c\u0010\u001c\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\"\u0016\u0010\u001f\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b \u0010\u0006\"\u001c\u0010!\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\b\"\u0016\u0010$\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b%\u0010\u0006\"\u001c\u0010&\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\b\"\u0016\u0010)\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b*\u0010\u0006\"\u0016\u0010+\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b,\u0010\u0006\"\u000e\u0010-\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010.\u001a\u00020/*\u0002008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u00101\"\u0018\u0010.\u001a\u00020/*\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u00103\"\u0018\u00104\u001a\u00020\u0004*\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006\u0084\u0001"}, d2 = {"InvalidationLocationAscending", "Ljava/util/Comparator;", "Landroidx/compose/runtime/Invalidation;", "compositionLocalMap", "", "getCompositionLocalMap$annotations", "()V", "getCompositionLocalMap", "()Ljava/lang/Object;", "compositionLocalMapKey", "", "getCompositionLocalMapKey$annotations", "compositionTracer", "Landroidx/compose/runtime/CompositionTracer;", "getCompositionTracer$annotations", "defaultsKey", "invalidGroupLocation", "invocation", "getInvocation$annotations", "getInvocation", "invocationKey", "getInvocationKey$annotations", "nodeKey", "provider", "getProvider$annotations", "getProvider", "providerKey", "getProviderKey$annotations", "providerMaps", "getProviderMaps$annotations", "getProviderMaps", "providerMapsKey", "getProviderMapsKey$annotations", "providerValues", "getProviderValues$annotations", "getProviderValues", "providerValuesKey", "getProviderValuesKey$annotations", "reference", "getReference$annotations", "getReference", "referenceKey", "getReferenceKey$annotations", "reuseKey", "getReuseKey$annotations", "rootKey", "isAfterFirstChild", "", "Landroidx/compose/runtime/SlotReader;", "(Landroidx/compose/runtime/SlotReader;)Z", "Landroidx/compose/runtime/SlotWriter;", "(Landroidx/compose/runtime/SlotWriter;)Z", "joinedKey", "Landroidx/compose/runtime/KeyInfo;", "getJoinedKey", "(Landroidx/compose/runtime/KeyInfo;)Ljava/lang/Object;", "composeImmediateRuntimeError", "", "message", "", "composeRuntimeError", "", "getKey", "value", "left", "right", "isTraceInProgress", "multiMap", "Landroidx/compose/runtime/MutableScatterMultiMap;", "K", "V", "initialCapacity", "(I)Landroidx/collection/MutableScatterMap;", "runtimeCheck", "lazyMessage", "Lkotlin/Function0;", "sourceInformation", "composer", "Landroidx/compose/runtime/Composer;", "sourceInformationMarkerEnd", "sourceInformationMarkerStart", "key", "traceEventEnd", "traceEventStart", "dirty1", "dirty2", "info", "asBool", "asInt", "cache", "T", "invalid", "block", "Landroidx/compose/runtime/DisallowComposableCalls;", "(Landroidx/compose/runtime/Composer;ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "collectNodesFrom", "", "Landroidx/compose/runtime/SlotTable;", "anchor", "Landroidx/compose/runtime/Anchor;", "deactivateCurrentGroup", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "distanceFrom", "index", "root", "filterToRange", "", "start", "end", "findInsertLocation", "location", "findLocation", "firstInRange", "insertIfMissing", "scope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "instance", "nearestCommonRootOf", "a", "b", "common", "removeCurrentGroup", "removeData", "group", "data", "removeLocation", "removeRange", "withAfterAnchorInfo", "R", "cb", "Lkotlin/Function2;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposerKt {
    private static final java.util.Comparator<androidx.compose.runtime.Invalidation> InvalidationLocationAscending = null;
    private static final java.lang.Object compositionLocalMap = null;
    public static final int compositionLocalMapKey = 202;
    private static androidx.compose.runtime.CompositionTracer compositionTracer = null;
    private static final int defaultsKey = -127;
    private static final int invalidGroupLocation = -2;
    private static final java.lang.Object invocation = null;
    public static final int invocationKey = 200;
    private static final int nodeKey = 125;
    private static final java.lang.Object provider = null;
    public static final int providerKey = 201;
    private static final java.lang.Object providerMaps = null;
    public static final int providerMapsKey = 204;
    private static final java.lang.Object providerValues = null;
    public static final int providerValuesKey = 203;
    private static final java.lang.Object reference = null;
    public static final int referenceKey = 206;
    public static final int reuseKey = 207;
    private static final int rootKey = 100;

    public static /* synthetic */ int $r8$lambda$UXSvu71fSZnFJDgYvdjYUFl0jX4(androidx.compose.runtime.Invalidation r0, androidx.compose.runtime.Invalidation r1) {
            int r0 = InvalidationLocationAscending$lambda$15(r0, r1)
            return r0
    }

    static {
            androidx.compose.runtime.OpaqueKey r0 = new androidx.compose.runtime.OpaqueKey
            java.lang.String r1 = "provider"
            r0.<init>(r1)
            androidx.compose.runtime.ComposerKt.invocation = r0
            androidx.compose.runtime.OpaqueKey r0 = new androidx.compose.runtime.OpaqueKey
            r0.<init>(r1)
            androidx.compose.runtime.ComposerKt.provider = r0
            androidx.compose.runtime.OpaqueKey r0 = new androidx.compose.runtime.OpaqueKey
            java.lang.String r1 = "compositionLocalMap"
            r0.<init>(r1)
            androidx.compose.runtime.ComposerKt.compositionLocalMap = r0
            androidx.compose.runtime.OpaqueKey r0 = new androidx.compose.runtime.OpaqueKey
            java.lang.String r1 = "providerValues"
            r0.<init>(r1)
            androidx.compose.runtime.ComposerKt.providerValues = r0
            androidx.compose.runtime.OpaqueKey r0 = new androidx.compose.runtime.OpaqueKey
            java.lang.String r1 = "providers"
            r0.<init>(r1)
            androidx.compose.runtime.ComposerKt.providerMaps = r0
            androidx.compose.runtime.OpaqueKey r0 = new androidx.compose.runtime.OpaqueKey
            java.lang.String r1 = "reference"
            r0.<init>(r1)
            androidx.compose.runtime.ComposerKt.reference = r0
            androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0
            r0.<init>()
            androidx.compose.runtime.ComposerKt.InvalidationLocationAscending = r0
            return
    }

    private static final int InvalidationLocationAscending$lambda$15(androidx.compose.runtime.Invalidation r0, androidx.compose.runtime.Invalidation r1) {
            int r0 = r0.getLocation()
            int r1 = r1.getLocation()
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$asBool(int r0) {
            boolean r0 = asBool(r0)
            return r0
    }

    public static final /* synthetic */ int access$asInt(boolean r0) {
            int r0 = asInt(r0)
            return r0
    }

    public static final /* synthetic */ java.util.List access$collectNodesFrom(androidx.compose.runtime.SlotTable r0, androidx.compose.runtime.Anchor r1) {
            java.util.List r0 = collectNodesFrom(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$filterToRange(java.util.List r0, int r1, int r2) {
            java.util.List r0 = filterToRange(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.Invalidation access$firstInRange(java.util.List r0, int r1, int r2) {
            androidx.compose.runtime.Invalidation r0 = firstInRange(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ java.util.Comparator access$getInvalidationLocationAscending$p() {
            java.util.Comparator<androidx.compose.runtime.Invalidation> r0 = androidx.compose.runtime.ComposerKt.InvalidationLocationAscending
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getJoinedKey(androidx.compose.runtime.KeyInfo r0) {
            java.lang.Object r0 = getJoinedKey(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getKey(java.lang.Object r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = getKey(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$insertIfMissing(java.util.List r0, int r1, androidx.compose.runtime.RecomposeScopeImpl r2, java.lang.Object r3) {
            insertIfMissing(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ androidx.collection.MutableScatterMap access$multiMap(int r0) {
            androidx.collection.MutableScatterMap r0 = multiMap(r0)
            return r0
    }

    public static final /* synthetic */ int access$nearestCommonRootOf(androidx.compose.runtime.SlotReader r0, int r1, int r2, int r3) {
            int r0 = nearestCommonRootOf(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.Invalidation access$removeLocation(java.util.List r0, int r1) {
            androidx.compose.runtime.Invalidation r0 = removeLocation(r0, r1)
            return r0
    }

    public static final /* synthetic */ void access$removeRange(java.util.List r0, int r1, int r2) {
            removeRange(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$setCompositionTracer$p(androidx.compose.runtime.CompositionTracer r0) {
            androidx.compose.runtime.ComposerKt.compositionTracer = r0
            return
    }

    private static final boolean asBool(int r0) {
            if (r0 == 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    private static final int asInt(boolean r0) {
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final <T> T cache(androidx.compose.runtime.Composer r1, boolean r2, kotlin.jvm.functions.Function0<? extends T> r3) {
            java.lang.Object r0 = r1.rememberedValue()
            if (r2 != 0) goto Le
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L15
        Le:
            java.lang.Object r0 = r3.invoke()
            r1.updateRememberedValue(r0)
        L15:
            return r0
    }

    private static final java.util.List<java.lang.Object> collectNodesFrom(androidx.compose.runtime.SlotTable r2, androidx.compose.runtime.Anchor r3) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            androidx.compose.runtime.SlotReader r1 = r2.openReader()
            int r2 = r2.anchorIndex(r3)     // Catch: java.lang.Throwable -> L18
            collectNodesFrom$lambda$10$collectFromGroup(r1, r0, r2)     // Catch: java.lang.Throwable -> L18
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
            r1.close()
            return r0
        L18:
            r2 = move-exception
            r1.close()
            throw r2
    }

    private static final void collectNodesFrom$lambda$10$collectFromGroup(androidx.compose.runtime.SlotReader r2, java.util.List<java.lang.Object> r3, int r4) {
            boolean r0 = r2.isNode(r4)
            if (r0 == 0) goto Le
            java.lang.Object r2 = r2.node(r4)
            r3.add(r2)
            goto L20
        Le:
            int r0 = r4 + 1
            int r1 = r2.groupSize(r4)
            int r4 = r4 + r1
        L15:
            if (r0 >= r4) goto L20
            collectNodesFrom$lambda$10$collectFromGroup(r2, r3, r0)
            int r1 = r2.groupSize(r0)
            int r0 = r0 + r1
            goto L15
        L20:
            return
    }

    public static final void composeImmediateRuntimeError(java.lang.String r3) {
            androidx.compose.runtime.ComposeRuntimeError r0 = new androidx.compose.runtime.ComposeRuntimeError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = "). Please report to Google or use https://goo.gle/compose-feedback"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final java.lang.Void composeRuntimeError(java.lang.String r3) {
            androidx.compose.runtime.ComposeRuntimeError r0 = new androidx.compose.runtime.ComposeRuntimeError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = "). Please report to Google or use https://goo.gle/compose-feedback"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void deactivateCurrentGroup(androidx.compose.runtime.SlotWriter r12, androidx.compose.runtime.RememberManager r13) {
            int r0 = r12.getCurrentGroup()
            int r1 = r12.getCurrentGroupEnd()
        L8:
            if (r0 >= r1) goto L93
            java.lang.Object r2 = r12.node(r0)
            boolean r3 = r2 instanceof androidx.compose.runtime.ComposeNodeLifecycleCallback
            r4 = -1
            if (r3 == 0) goto L21
            int r3 = r12.getSlotsSize()
            int r5 = r12.slotsStartIndex$runtime_release(r0)
            int r3 = r3 - r5
            androidx.compose.runtime.ComposeNodeLifecycleCallback r2 = (androidx.compose.runtime.ComposeNodeLifecycleCallback) r2
            r13.deactivating(r2, r3, r4, r4)
        L21:
            int r2 = androidx.compose.runtime.SlotWriter.access$groupIndexToAddress(r12, r0)
            int[] r3 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r12)
            int r2 = androidx.compose.runtime.SlotWriter.access$slotIndex(r12, r3, r2)
            int[] r3 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r12)
            int r5 = r0 + 1
            int r6 = androidx.compose.runtime.SlotWriter.access$groupIndexToAddress(r12, r5)
            int r3 = androidx.compose.runtime.SlotWriter.access$dataIndex(r12, r3, r6)
            r6 = r2
        L3c:
            if (r6 >= r3) goto L90
            int r7 = r6 - r2
            java.lang.Object[] r8 = androidx.compose.runtime.SlotWriter.access$getSlots$p(r12)
            int r9 = androidx.compose.runtime.SlotWriter.access$dataIndexToDataAddress(r12, r6)
            r8 = r8[r9]
            boolean r9 = r8 instanceof androidx.compose.runtime.RememberObserverHolder
            if (r9 == 0) goto L81
            r9 = r8
            androidx.compose.runtime.RememberObserverHolder r9 = (androidx.compose.runtime.RememberObserverHolder) r9
            androidx.compose.runtime.RememberObserver r10 = r9.getWrapped()
            boolean r11 = r10 instanceof androidx.compose.runtime.ReusableRememberObserver
            if (r11 != 0) goto L8d
            removeData(r12, r0, r7, r8)
            int r8 = r12.getSlotsSize()
            int r8 = r8 - r7
            androidx.compose.runtime.Anchor r7 = r9.getAfter()
            if (r7 == 0) goto L7b
            boolean r9 = r7.getValid()
            if (r9 == 0) goto L7b
            int r7 = r12.anchorIndex(r7)
            int r9 = r12.getSlotsSize()
            int r11 = r12.slotsEndAllIndex$runtime_release(r7)
            int r9 = r9 - r11
            goto L7d
        L7b:
            r7 = r4
            r9 = r7
        L7d:
            r13.forgetting(r10, r8, r7, r9)
            goto L8d
        L81:
            boolean r9 = r8 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r9 == 0) goto L8d
            removeData(r12, r0, r7, r8)
            androidx.compose.runtime.RecomposeScopeImpl r8 = (androidx.compose.runtime.RecomposeScopeImpl) r8
            r8.release()
        L8d:
            int r6 = r6 + 1
            goto L3c
        L90:
            r0 = r5
            goto L8
        L93:
            return
    }

    private static final int distanceFrom(androidx.compose.runtime.SlotReader r1, int r2, int r3) {
            r0 = 0
        L1:
            if (r2 <= 0) goto Lc
            if (r2 == r3) goto Lc
            int r2 = r1.parent(r2)
            int r0 = r0 + 1
            goto L1
        Lc:
            return r0
    }

    private static final java.util.List<androidx.compose.runtime.Invalidation> filterToRange(java.util.List<androidx.compose.runtime.Invalidation> r3, int r4, int r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            int r4 = findInsertLocation(r3, r4)
        Lb:
            int r1 = r3.size()
            if (r4 >= r1) goto L23
            java.lang.Object r1 = r3.get(r4)
            androidx.compose.runtime.Invalidation r1 = (androidx.compose.runtime.Invalidation) r1
            int r2 = r1.getLocation()
            if (r2 >= r5) goto L23
            r0.add(r1)
            int r4 = r4 + 1
            goto Lb
        L23:
            return r0
    }

    private static final int findInsertLocation(java.util.List<androidx.compose.runtime.Invalidation> r0, int r1) {
            int r0 = findLocation(r0, r1)
            if (r0 >= 0) goto L9
            int r0 = r0 + 1
            int r0 = -r0
        L9:
            return r0
    }

    private static final int findLocation(java.util.List<androidx.compose.runtime.Invalidation> r4, int r5) {
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 > r0) goto L26
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r4.get(r2)
            androidx.compose.runtime.Invalidation r3 = (androidx.compose.runtime.Invalidation) r3
            int r3 = r3.getLocation()
            int r3 = kotlin.jvm.internal.Intrinsics.compare(r3, r5)
            if (r3 >= 0) goto L20
            int r1 = r2 + 1
            goto L7
        L20:
            if (r3 <= 0) goto L25
            int r0 = r2 + (-1)
            goto L7
        L25:
            return r2
        L26:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    private static final androidx.compose.runtime.Invalidation firstInRange(java.util.List<androidx.compose.runtime.Invalidation> r1, int r2, int r3) {
            int r2 = findInsertLocation(r1, r2)
            int r0 = r1.size()
            if (r2 >= r0) goto L17
            java.lang.Object r1 = r1.get(r2)
            androidx.compose.runtime.Invalidation r1 = (androidx.compose.runtime.Invalidation) r1
            int r2 = r1.getLocation()
            if (r2 >= r3) goto L17
            return r1
        L17:
            r1 = 0
            return r1
    }

    public static final java.lang.Object getCompositionLocalMap() {
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.compositionLocalMap
            return r0
    }

    public static /* synthetic */ void getCompositionLocalMap$annotations() {
            return
    }

    public static /* synthetic */ void getCompositionLocalMapKey$annotations() {
            return
    }

    private static /* synthetic */ void getCompositionTracer$annotations() {
            return
    }

    public static final java.lang.Object getInvocation() {
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.invocation
            return r0
    }

    public static /* synthetic */ void getInvocation$annotations() {
            return
    }

    public static /* synthetic */ void getInvocationKey$annotations() {
            return
    }

    private static final java.lang.Object getJoinedKey(androidx.compose.runtime.KeyInfo r2) {
            java.lang.Object r0 = r2.getObjectKey()
            if (r0 == 0) goto L18
            androidx.compose.runtime.JoinedKey r0 = new androidx.compose.runtime.JoinedKey
            int r1 = r2.getKey()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r2.getObjectKey()
            r0.<init>(r1, r2)
            goto L20
        L18:
            int r2 = r2.getKey()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L20:
            return r0
    }

    private static final java.lang.Object getKey(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            boolean r0 = r2 instanceof androidx.compose.runtime.JoinedKey
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            androidx.compose.runtime.JoinedKey r0 = (androidx.compose.runtime.JoinedKey) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L34
            java.lang.Object r1 = r0.getLeft()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.getRight()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L21
            goto L33
        L21:
            java.lang.Object r2 = r0.getLeft()
            java.lang.Object r2 = getKey(r2, r3, r4)
            if (r2 != 0) goto L33
            java.lang.Object r2 = r0.getRight()
            java.lang.Object r2 = getKey(r2, r3, r4)
        L33:
            r1 = r2
        L34:
            return r1
    }

    public static final java.lang.Object getProvider() {
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.provider
            return r0
    }

    public static /* synthetic */ void getProvider$annotations() {
            return
    }

    public static /* synthetic */ void getProviderKey$annotations() {
            return
    }

    public static final java.lang.Object getProviderMaps() {
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.providerMaps
            return r0
    }

    public static /* synthetic */ void getProviderMaps$annotations() {
            return
    }

    public static /* synthetic */ void getProviderMapsKey$annotations() {
            return
    }

    public static final java.lang.Object getProviderValues() {
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.providerValues
            return r0
    }

    public static /* synthetic */ void getProviderValues$annotations() {
            return
    }

    public static /* synthetic */ void getProviderValuesKey$annotations() {
            return
    }

    public static final java.lang.Object getReference() {
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.reference
            return r0
    }

    public static /* synthetic */ void getReference$annotations() {
            return
    }

    public static /* synthetic */ void getReferenceKey$annotations() {
            return
    }

    public static /* synthetic */ void getReuseKey$annotations() {
            return
    }

    private static final void insertIfMissing(java.util.List<androidx.compose.runtime.Invalidation> r3, int r4, androidx.compose.runtime.RecomposeScopeImpl r5, java.lang.Object r6) {
            int r0 = findLocation(r3, r4)
            r1 = 0
            if (r0 >= 0) goto L19
            int r0 = r0 + 1
            int r0 = -r0
            boolean r2 = r6 instanceof androidx.compose.runtime.DerivedState
            if (r2 == 0) goto Lf
            goto L10
        Lf:
            r6 = r1
        L10:
            androidx.compose.runtime.Invalidation r1 = new androidx.compose.runtime.Invalidation
            r1.<init>(r5, r4, r6)
            r3.add(r0, r1)
            goto L42
        L19:
            java.lang.Object r3 = r3.get(r0)
            androidx.compose.runtime.Invalidation r3 = (androidx.compose.runtime.Invalidation) r3
            boolean r4 = r6 instanceof androidx.compose.runtime.DerivedState
            if (r4 == 0) goto L3f
            java.lang.Object r4 = r3.getInstances()
            if (r4 != 0) goto L2d
            r3.setInstances(r6)
            goto L42
        L2d:
            boolean r5 = r4 instanceof androidx.collection.MutableScatterSet
            if (r5 == 0) goto L37
            androidx.collection.MutableScatterSet r4 = (androidx.collection.MutableScatterSet) r4
            r4.add(r6)
            goto L42
        L37:
            androidx.collection.MutableScatterSet r4 = androidx.collection.ScatterSetKt.mutableScatterSetOf(r4, r6)
            r3.setInstances(r4)
            goto L42
        L3f:
            r3.setInstances(r1)
        L42:
            return
    }

    public static final boolean isAfterFirstChild(androidx.compose.runtime.SlotReader r2) {
            int r0 = r2.getCurrentGroup()
            int r2 = r2.getParent()
            r1 = 1
            int r2 = r2 + r1
            if (r0 <= r2) goto Ld
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public static final boolean isAfterFirstChild(androidx.compose.runtime.SlotWriter r2) {
            int r0 = r2.getCurrentGroup()
            int r2 = r2.getParent()
            r1 = 1
            int r2 = r2 + r1
            if (r0 <= r2) goto Ld
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final boolean isTraceInProgress() {
            androidx.compose.runtime.CompositionTracer r0 = androidx.compose.runtime.ComposerKt.compositionTracer
            if (r0 == 0) goto Lc
            boolean r0 = r0.isTraceInProgress()
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final <K, V> androidx.collection.MutableScatterMap<K, java.lang.Object> multiMap(int r1) {
            androidx.collection.MutableScatterMap r0 = new androidx.collection.MutableScatterMap
            r0.<init>(r1)
            androidx.collection.MutableScatterMap r1 = androidx.compose.runtime.MutableScatterMultiMap.m3314constructorimpl(r0)
            return r1
    }

    private static final int nearestCommonRootOf(androidx.compose.runtime.SlotReader r4, int r5, int r6, int r7) {
            if (r5 != r6) goto L3
            return r5
        L3:
            if (r5 == r7) goto L50
            if (r6 != r7) goto L8
            goto L50
        L8:
            int r0 = r4.parent(r5)
            if (r0 != r6) goto Lf
            return r6
        Lf:
            int r0 = r4.parent(r6)
            if (r0 != r5) goto L16
            return r5
        L16:
            int r0 = r4.parent(r5)
            int r1 = r4.parent(r6)
            if (r0 != r1) goto L25
            int r4 = r4.parent(r5)
            return r4
        L25:
            int r0 = distanceFrom(r4, r5, r7)
            int r7 = distanceFrom(r4, r6, r7)
            int r1 = r0 - r7
            r2 = 0
            r3 = r2
        L31:
            if (r3 >= r1) goto L3a
            int r5 = r4.parent(r5)
            int r3 = r3 + 1
            goto L31
        L3a:
            int r7 = r7 - r0
        L3b:
            if (r2 >= r7) goto L44
            int r6 = r4.parent(r6)
            int r2 = r2 + 1
            goto L3b
        L44:
            if (r5 == r6) goto L4f
            int r5 = r4.parent(r5)
            int r6 = r4.parent(r6)
            goto L44
        L4f:
            return r5
        L50:
            return r7
    }

    public static final void removeCurrentGroup(androidx.compose.runtime.SlotWriter r8, androidx.compose.runtime.RememberManager r9) {
            int r0 = r8.getCurrentGroup()
            int r0 = androidx.compose.runtime.SlotWriter.access$groupIndexToAddress(r8, r0)
            int[] r1 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r8)
            int r0 = androidx.compose.runtime.SlotWriter.access$dataIndex(r8, r1, r0)
            int[] r1 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r8)
            int r2 = r8.getCurrentGroup()
            int r3 = r8.getCurrentGroup()
            int r3 = r8.groupSize(r3)
            int r2 = r2 + r3
            int r2 = androidx.compose.runtime.SlotWriter.access$groupIndexToAddress(r8, r2)
            int r1 = androidx.compose.runtime.SlotWriter.access$dataIndex(r8, r1, r2)
        L29:
            if (r0 >= r1) goto L7f
            java.lang.Object[] r2 = androidx.compose.runtime.SlotWriter.access$getSlots$p(r8)
            int r3 = androidx.compose.runtime.SlotWriter.access$dataIndexToDataAddress(r8, r0)
            r2 = r2[r3]
            boolean r3 = r2 instanceof androidx.compose.runtime.ComposeNodeLifecycleCallback
            r4 = -1
            if (r3 == 0) goto L45
            int r3 = r8.getSlotsSize()
            int r3 = r3 - r0
            r5 = r2
            androidx.compose.runtime.ComposeNodeLifecycleCallback r5 = (androidx.compose.runtime.ComposeNodeLifecycleCallback) r5
            r9.releasing(r5, r3, r4, r4)
        L45:
            boolean r3 = r2 instanceof androidx.compose.runtime.RememberObserverHolder
            if (r3 == 0) goto L73
            int r3 = r8.getSlotsSize()
            int r3 = r3 - r0
            r5 = r2
            androidx.compose.runtime.RememberObserverHolder r5 = (androidx.compose.runtime.RememberObserverHolder) r5
            androidx.compose.runtime.Anchor r6 = r5.getAfter()
            if (r6 == 0) goto L6b
            boolean r7 = r6.getValid()
            if (r7 == 0) goto L6b
            int r4 = r8.anchorIndex(r6)
            int r6 = r8.getSlotsSize()
            int r7 = r8.slotsEndAllIndex$runtime_release(r4)
            int r6 = r6 - r7
            goto L6c
        L6b:
            r6 = r4
        L6c:
            androidx.compose.runtime.RememberObserver r5 = r5.getWrapped()
            r9.forgetting(r5, r3, r4, r6)
        L73:
            boolean r3 = r2 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r3 == 0) goto L7c
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            r2.release()
        L7c:
            int r0 = r0 + 1
            goto L29
        L7f:
            r8.removeGroup()
            return
    }

    private static final void removeData(androidx.compose.runtime.SlotWriter r1, int r2, int r3, java.lang.Object r4) {
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            java.lang.Object r1 = r1.set(r2, r3, r0)
            if (r4 != r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r1 != 0) goto L16
            java.lang.String r1 = "Slot table is out of sync"
            composeImmediateRuntimeError(r1)
        L16:
            return
    }

    private static final androidx.compose.runtime.Invalidation removeLocation(java.util.List<androidx.compose.runtime.Invalidation> r0, int r1) {
            int r1 = findLocation(r0, r1)
            if (r1 < 0) goto Ld
            java.lang.Object r0 = r0.remove(r1)
            androidx.compose.runtime.Invalidation r0 = (androidx.compose.runtime.Invalidation) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    private static final void removeRange(java.util.List<androidx.compose.runtime.Invalidation> r1, int r2, int r3) {
            int r2 = findInsertLocation(r1, r2)
        L4:
            int r0 = r1.size()
            if (r2 >= r0) goto L1a
            java.lang.Object r0 = r1.get(r2)
            androidx.compose.runtime.Invalidation r0 = (androidx.compose.runtime.Invalidation) r0
            int r0 = r0.getLocation()
            if (r0 >= r3) goto L1a
            r1.remove(r2)
            goto L4
        L1a:
            return
    }

    public static final void runtimeCheck(boolean r0) {
            if (r0 != 0) goto L7
            java.lang.String r0 = "Check failed"
            composeImmediateRuntimeError(r0)
        L7:
            return
    }

    public static final void runtimeCheck(boolean r0, kotlin.jvm.functions.Function0<java.lang.String> r1) {
            if (r0 != 0) goto Lb
            java.lang.Object r0 = r1.invoke()
            java.lang.String r0 = (java.lang.String) r0
            composeImmediateRuntimeError(r0)
        Lb:
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final void sourceInformation(androidx.compose.runtime.Composer r0, java.lang.String r1) {
            r0.sourceInformation(r1)
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final void sourceInformationMarkerEnd(androidx.compose.runtime.Composer r0) {
            r0.sourceInformationMarkerEnd()
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final void sourceInformationMarkerStart(androidx.compose.runtime.Composer r0, int r1, java.lang.String r2) {
            r0.sourceInformationMarkerStart(r1, r2)
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final void traceEventEnd() {
            androidx.compose.runtime.CompositionTracer r0 = androidx.compose.runtime.ComposerKt.compositionTracer
            if (r0 == 0) goto L7
            r0.traceEventEnd()
        L7:
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final void traceEventStart(int r1, int r2, int r3, java.lang.String r4) {
            androidx.compose.runtime.CompositionTracer r0 = androidx.compose.runtime.ComposerKt.compositionTracer
            if (r0 == 0) goto L7
            r0.traceEventStart(r1, r2, r3, r4)
        L7:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the overload with $dirty metadata instead", replaceWith = @kotlin.ReplaceWith(expression = "traceEventStart(key, dirty1, dirty2, info)", imports = {}))
    @androidx.compose.runtime.ComposeCompilerApi
    public static final /* synthetic */ void traceEventStart(int r1, java.lang.String r2) {
            r0 = -1
            traceEventStart(r1, r0, r0, r2)
            return
    }

    public static final <R> void withAfterAnchorInfo(androidx.compose.runtime.SlotWriter r1, androidx.compose.runtime.Anchor r2, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, ? extends R> r3) {
            if (r2 == 0) goto L16
            boolean r0 = r2.getValid()
            if (r0 == 0) goto L16
            int r2 = r1.anchorIndex(r2)
            int r0 = r1.getSlotsSize()
            int r1 = r1.slotsEndAllIndex$runtime_release(r2)
            int r0 = r0 - r1
            goto L18
        L16:
            r2 = -1
            r0 = r2
        L18:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3.invoke(r1, r2)
            return
    }
}
