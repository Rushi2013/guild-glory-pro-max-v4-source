package androidx.compose.ui.semantics;
/* compiled from: SemanticsConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0013J\u001d\u0010\u0014\u001a\u00020\b\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0004H\u0086\u0002J\r\u0010\u0017\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0018J\u0006\u0010\u0019\u001a\u00020\u0000J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0096\u0002J\"\u0010\u001c\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0004H\u0086\u0002¢\u0006\u0002\u0010\u001dJ-\u0010\u001e\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00150 ¢\u0006\u0002\u0010!J1\u0010\"\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u00042\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00150 ¢\u0006\u0002\u0010!J\b\u0010#\u001a\u00020$H\u0016J!\u0010%\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030&H\u0096\u0002J\u0015\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0000H\u0000¢\u0006\u0002\b)J*\u0010*\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u00042\u0006\u0010+\u001a\u0002H\u0015H\u0096\u0002¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020.H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u000e\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsConfiguration;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "()V", "isClearingSemantics", "", "()Z", "setClearingSemantics", "(Z)V", "isMergingSemanticsOfDescendants", "setMergingSemanticsOfDescendants", "props", "", "collapsePeer", "", "peer", "collapsePeer$ui_release", "contains", "T", "key", "containsImportantForAccessibility", "containsImportantForAccessibility$ui_release", "copy", "equals", "other", "get", "(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;", "getOrElse", "defaultValue", "Lkotlin/Function0;", "(Landroidx/compose/ui/semantics/SemanticsPropertyKey;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getOrElseNullable", "hashCode", "", "iterator", "", "mergeChild", "child", "mergeChild$ui_release", "set", "value", "(Landroidx/compose/ui/semantics/SemanticsPropertyKey;Ljava/lang/Object;)V", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsConfiguration implements androidx.compose.ui.semantics.SemanticsPropertyReceiver, java.lang.Iterable<java.util.Map.Entry<? extends androidx.compose.ui.semantics.SemanticsPropertyKey<?>, ? extends java.lang.Object>>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private boolean isClearingSemantics;
    private boolean isMergingSemanticsOfDescendants;
    private final java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> props;

    static {
            return
    }

    public SemanticsConfiguration() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.props = r0
            return
    }

    public final void collapsePeer$ui_release(androidx.compose.ui.semantics.SemanticsConfiguration r7) {
            r6 = this;
            boolean r0 = r7.isMergingSemanticsOfDescendants
            r1 = 1
            if (r0 == 0) goto L7
            r6.isMergingSemanticsOfDescendants = r1
        L7:
            boolean r0 = r7.isClearingSemantics
            if (r0 == 0) goto Ld
            r6.isClearingSemantics = r1
        Ld:
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r7 = r7.props
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L17:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r1
            java.lang.Object r0 = r0.getValue()
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r2 = r6.props
            boolean r2 = r2.containsKey(r1)
            if (r2 != 0) goto L3b
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r2 = r6.props
            r2.put(r1, r0)
            goto L17
        L3b:
            boolean r2 = r0 instanceof androidx.compose.ui.semantics.AccessibilityAction
            if (r2 == 0) goto L17
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r2 = r6.props
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            androidx.compose.ui.semantics.AccessibilityAction r2 = (androidx.compose.ui.semantics.AccessibilityAction) r2
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r3 = r6.props
            androidx.compose.ui.semantics.AccessibilityAction r4 = new androidx.compose.ui.semantics.AccessibilityAction
            java.lang.String r5 = r2.getLabel()
            if (r5 != 0) goto L5d
            r5 = r0
            androidx.compose.ui.semantics.AccessibilityAction r5 = (androidx.compose.ui.semantics.AccessibilityAction) r5
            java.lang.String r5 = r5.getLabel()
        L5d:
            kotlin.Function r2 = r2.getAction()
            if (r2 != 0) goto L69
            androidx.compose.ui.semantics.AccessibilityAction r0 = (androidx.compose.ui.semantics.AccessibilityAction) r0
            kotlin.Function r2 = r0.getAction()
        L69:
            r4.<init>(r5, r2)
            r3.put(r1, r4)
            goto L17
        L70:
            return
    }

    public final <T> boolean contains(androidx.compose.ui.semantics.SemanticsPropertyKey<T> r2) {
            r1 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r1.props
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    public final boolean containsImportantForAccessibility$ui_release() {
            r3 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r3.props
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L17
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L17
            goto L2e
        L17:
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r1
            boolean r1 = r1.isImportantForAccessibility$ui_release()
            if (r1 == 0) goto L1b
            r2 = 1
        L2e:
            return r2
    }

    public final androidx.compose.ui.semantics.SemanticsConfiguration copy() {
            r3 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r0.<init>()
            boolean r1 = r3.isMergingSemanticsOfDescendants
            r0.isMergingSemanticsOfDescendants = r1
            boolean r1 = r3.isClearingSemantics
            r0.isClearingSemantics = r1
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r1 = r0.props
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r2 = r3.props
            r1.putAll(r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.semantics.SemanticsConfiguration
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r1 = r4.props
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = (androidx.compose.ui.semantics.SemanticsConfiguration) r5
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r3 = r5.props
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.isMergingSemanticsOfDescendants
            boolean r3 = r5.isMergingSemanticsOfDescendants
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.isClearingSemantics
            boolean r5 = r5.isClearingSemantics
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final <T> T get(androidx.compose.ui.semantics.SemanticsPropertyKey<T> r4) {
            r3 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r3.props
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L9
            return r0
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Key not present: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " - consider getOrElse or getOrNull"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final <T> T getOrElse(androidx.compose.ui.semantics.SemanticsPropertyKey<T> r2, kotlin.jvm.functions.Function0<? extends T> r3) {
            r1 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r1.props
            java.lang.Object r2 = r0.get(r2)
            if (r2 != 0) goto Lc
            java.lang.Object r2 = r3.invoke()
        Lc:
            return r2
    }

    public final <T> T getOrElseNullable(androidx.compose.ui.semantics.SemanticsPropertyKey<T> r2, kotlin.jvm.functions.Function0<? extends T> r3) {
            r1 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r1.props
            java.lang.Object r2 = r0.get(r2)
            if (r2 != 0) goto Lc
            java.lang.Object r2 = r3.invoke()
        Lc:
            return r2
    }

    public int hashCode() {
            r2 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r2.props
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.isMergingSemanticsOfDescendants
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isClearingSemantics
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final boolean isClearingSemantics() {
            r1 = this;
            boolean r0 = r1.isClearingSemantics
            return r0
    }

    public final boolean isMergingSemanticsOfDescendants() {
            r1 = this;
            boolean r0 = r1.isMergingSemanticsOfDescendants
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<java.util.Map.Entry<? extends androidx.compose.ui.semantics.SemanticsPropertyKey<?>, ? extends java.lang.Object>> iterator() {
            r1 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r1.props
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final void mergeChild$ui_release(androidx.compose.ui.semantics.SemanticsConfiguration r5) {
            r4 = this;
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r5 = r5.props
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        La:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r1
            java.lang.Object r0 = r0.getValue()
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r2 = r4.props
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            java.lang.Object r0 = r1.merge(r2, r0)
            if (r0 == 0) goto La
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r2 = r4.props
            r2.put(r1, r0)
            goto La
        L37:
            return
    }

    @Override // androidx.compose.ui.semantics.SemanticsPropertyReceiver
    public <T> void set(androidx.compose.ui.semantics.SemanticsPropertyKey<T> r5, T r6) {
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.ui.semantics.AccessibilityAction
            if (r0 == 0) goto L38
            boolean r0 = r4.contains(r5)
            if (r0 == 0) goto L38
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r4.props
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.semantics.AccessibilityAction r0 = (androidx.compose.ui.semantics.AccessibilityAction) r0
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r1 = r4.props
            androidx.compose.ui.semantics.AccessibilityAction r2 = new androidx.compose.ui.semantics.AccessibilityAction
            androidx.compose.ui.semantics.AccessibilityAction r6 = (androidx.compose.ui.semantics.AccessibilityAction) r6
            java.lang.String r3 = r6.getLabel()
            if (r3 != 0) goto L27
            java.lang.String r3 = r0.getLabel()
        L27:
            kotlin.Function r6 = r6.getAction()
            if (r6 != 0) goto L31
            kotlin.Function r6 = r0.getAction()
        L31:
            r2.<init>(r3, r6)
            r1.put(r5, r2)
            goto L3d
        L38:
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r0 = r4.props
            r0.put(r5, r6)
        L3d:
            return
    }

    public final void setClearingSemantics(boolean r1) {
            r0 = this;
            r0.isClearingSemantics = r1
            return
    }

    public final void setMergingSemanticsOfDescendants(boolean r1) {
            r0 = this;
            r0.isMergingSemanticsOfDescendants = r1
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = r6.isMergingSemanticsOfDescendants
            java.lang.String r2 = ", "
            if (r1 == 0) goto L12
            java.lang.String r1 = "mergeDescendants=true"
            r0.append(r1)
            r1 = r2
            goto L14
        L12:
            java.lang.String r1 = ""
        L14:
            boolean r3 = r6.isClearingSemantics
            if (r3 == 0) goto L21
            r0.append(r1)
            java.lang.String r1 = "isClearingSemantics=true"
            r0.append(r1)
            r1 = r2
        L21:
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r3 = r6.props
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L2b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L55
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r5
            java.lang.Object r4 = r4.getValue()
            r0.append(r1)
            java.lang.String r1 = r5.getName()
            r0.append(r1)
            java.lang.String r1 = " : "
            r0.append(r1)
            r0.append(r4)
            r1 = r2
            goto L2b
        L55:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            java.lang.String r2 = androidx.compose.ui.platform.JvmActuals_jvmKt.simpleIdentityToString(r6, r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "{ "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " }"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
