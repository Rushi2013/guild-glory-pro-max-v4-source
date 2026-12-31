package androidx.compose.ui.text.intl;
/* compiled from: LocaleList.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0003\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0007\"\u00020\u0002¢\u0006\u0002\u0010\bB\u0013\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\u0015\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016J\u0013\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\u0011\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000fH\u0086\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0096\u0002J\b\u0010 \u001a\u00020\u0004H\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/intl/LocaleList;", "", "Landroidx/compose/ui/text/intl/Locale;", "languageTags", "", "(Ljava/lang/String;)V", "locales", "", "([Landroidx/compose/ui/text/intl/Locale;)V", "localeList", "", "(Ljava/util/List;)V", "getLocaleList", "()Ljava/util/List;", "size", "", "getSize", "()I", "contains", "", "element", "containsAll", "elements", "equals", "other", "", "get", "i", "hashCode", "isEmpty", "iterator", "", "toString", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LocaleList implements java.util.Collection<androidx.compose.ui.text.intl.Locale>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.intl.LocaleList.Companion Companion = null;
    private static final androidx.compose.ui.text.intl.LocaleList Empty = null;
    private final java.util.List<androidx.compose.ui.text.intl.Locale> localeList;
    private final int size;

    /* compiled from: LocaleList.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/intl/LocaleList$Companion;", "", "()V", "Empty", "Landroidx/compose/ui/text/intl/LocaleList;", "getEmpty", "()Landroidx/compose/ui/text/intl/LocaleList;", "current", "getCurrent", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.text.intl.LocaleList getCurrent() {
                r1 = this;
                androidx.compose.ui.text.intl.PlatformLocaleDelegate r0 = androidx.compose.ui.text.intl.PlatformLocaleKt.getPlatformLocaleDelegate()
                androidx.compose.ui.text.intl.LocaleList r0 = r0.getCurrent()
                return r0
        }

        public final androidx.compose.ui.text.intl.LocaleList getEmpty() {
                r1 = this;
                androidx.compose.ui.text.intl.LocaleList r0 = androidx.compose.ui.text.intl.LocaleList.access$getEmpty$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.intl.LocaleList$Companion r0 = new androidx.compose.ui.text.intl.LocaleList$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.intl.LocaleList.Companion = r0
            androidx.compose.ui.text.intl.LocaleList r0 = new androidx.compose.ui.text.intl.LocaleList
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r0.<init>(r1)
            androidx.compose.ui.text.intl.LocaleList.Empty = r0
            return
    }

    public LocaleList(java.lang.String r8) {
            r7 = this;
            r0 = r8
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r8 = 1
            java.lang.String[] r1 = new java.lang.String[r8]
            java.lang.String r8 = ","
            r6 = 0
            r1[r6] = r8
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            java.util.List r8 = kotlin.text.StringsKt.split$default(r0, r1, r2, r3, r4, r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            int r1 = r8.size()
            r2 = r6
        L21:
            if (r2 >= r1) goto L3c
            java.lang.Object r3 = r8.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.String r3 = (java.lang.String) r3
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)
            java.lang.String r3 = r3.toString()
            r4.add(r3)
            int r2 = r2 + 1
            goto L21
        L3c:
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r8 = new java.util.ArrayList
            int r1 = r0.size()
            r8.<init>(r1)
            int r1 = r0.size()
        L4b:
            if (r6 >= r1) goto L61
            java.lang.Object r2 = r0.get(r6)
            r3 = r8
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.String r2 = (java.lang.String) r2
            androidx.compose.ui.text.intl.Locale r4 = new androidx.compose.ui.text.intl.Locale
            r4.<init>(r2)
            r3.add(r4)
            int r6 = r6 + 1
            goto L4b
        L61:
            java.util.List r8 = (java.util.List) r8
            r7.<init>(r8)
            return
    }

    public LocaleList(java.util.List<androidx.compose.ui.text.intl.Locale> r1) {
            r0 = this;
            r0.<init>()
            r0.localeList = r1
            int r1 = r1.size()
            r0.size = r1
            return
    }

    public LocaleList(androidx.compose.ui.text.intl.Locale... r1) {
            r0 = this;
            java.util.List r1 = kotlin.collections.ArraysKt.toList(r1)
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.intl.LocaleList access$getEmpty$cp() {
            androidx.compose.ui.text.intl.LocaleList r0 = androidx.compose.ui.text.intl.LocaleList.Empty
            return r0
    }

    /* renamed from: add  reason: avoid collision after fix types in other method */
    public boolean add2(androidx.compose.ui.text.intl.Locale r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(androidx.compose.ui.text.intl.Locale r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public boolean addAll(java.util.Collection<? extends androidx.compose.ui.text.intl.Locale> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public boolean contains(androidx.compose.ui.text.intl.Locale r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.text.intl.Locale
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.ui.text.intl.Locale r2 = (androidx.compose.ui.text.intl.Locale) r2
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // java.util.Collection
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.intl.LocaleList
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.List<androidx.compose.ui.text.intl.Locale> r1 = r3.localeList
            androidx.compose.ui.text.intl.LocaleList r4 = (androidx.compose.ui.text.intl.LocaleList) r4
            java.util.List<androidx.compose.ui.text.intl.Locale> r4 = r4.localeList
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final androidx.compose.ui.text.intl.Locale get(int r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.text.intl.Locale r2 = (androidx.compose.ui.text.intl.Locale) r2
            return r2
    }

    public final java.util.List<androidx.compose.ui.text.intl.Locale> getLocaleList() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            return r0
    }

    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    @Override // java.util.Collection
    public int hashCode() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public java.util.Iterator<androidx.compose.ui.text.intl.Locale> iterator() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.intl.Locale> r0 = r1.localeList
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    @Override // java.util.Collection
    public boolean remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public boolean removeIf(java.util.function.Predicate<? super androidx.compose.ui.text.intl.Locale> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.Collection
    public java.lang.Object[] toArray() {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
            return r0
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] r2) {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LocaleList(localeList="
            r0.<init>(r1)
            java.util.List<androidx.compose.ui.text.intl.Locale> r1 = r2.localeList
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
