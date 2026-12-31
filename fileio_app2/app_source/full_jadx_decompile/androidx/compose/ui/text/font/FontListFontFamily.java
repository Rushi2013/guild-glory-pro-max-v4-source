package androidx.compose.ui.text.font;
/* compiled from: FontFamily.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0015\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\u0010\u0005J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0096\u0003J\u0017\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\u0011\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\tH\u0096\u0003J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0011\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u0019\u001a\u00020\rH\u0096\u0001J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u0096\u0003J\u0011\u0010\u001c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0003H\u0096\u0001J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0096\u0001J\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u0010\u0016\u001a\u00020\tH\u0096\u0001J\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH\u0096\u0001J\b\u0010\"\u001a\u00020#H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006$"}, d2 = {"Landroidx/compose/ui/text/font/FontListFontFamily;", "Landroidx/compose/ui/text/font/FileBasedFontFamily;", "", "Landroidx/compose/ui/text/font/Font;", "fonts", "(Ljava/util/List;)V", "getFonts", "()Ljava/util/List;", "size", "", "getSize", "()I", "contains", "", "element", "containsAll", "elements", "", "equals", "other", "", "get", "index", "hashCode", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontListFontFamily extends androidx.compose.ui.text.font.FileBasedFontFamily implements java.util.List<androidx.compose.ui.text.font.Font>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 0;
    private final java.util.List<androidx.compose.ui.text.font.Font> fonts;

    static {
            return
    }

    public FontListFontFamily(java.util.List<? extends androidx.compose.ui.text.font.Font> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.fonts = r2
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lf
            return
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "At least one font should be passed to FontFamily"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    /* renamed from: add  reason: avoid collision after fix types in other method */
    public void add2(int r1, androidx.compose.ui.text.font.Font r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, androidx.compose.ui.text.font.Font r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    public boolean add(androidx.compose.ui.text.font.Font r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public boolean addAll(int r1, java.util.Collection<? extends androidx.compose.ui.text.font.Font> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends androidx.compose.ui.text.font.Font> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public boolean contains(androidx.compose.ui.text.font.Font r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.text.font.Font
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.ui.text.font.Font r2 = (androidx.compose.ui.text.font.Font) r2
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.font.FontListFontFamily
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.List<androidx.compose.ui.text.font.Font> r1 = r3.fonts
            androidx.compose.ui.text.font.FontListFontFamily r4 = (androidx.compose.ui.text.font.FontListFontFamily) r4
            java.util.List<androidx.compose.ui.text.font.Font> r4 = r4.fonts
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.ui.text.font.Font get(int r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.text.font.Font r2 = (androidx.compose.ui.text.font.Font) r2
            return r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.text.font.Font get(int r1) {
            r0 = this;
            androidx.compose.ui.text.font.Font r1 = r0.get(r1)
            return r1
    }

    public final java.util.List<androidx.compose.ui.text.font.Font> getFonts() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            return r0
    }

    public int getSize() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            int r0 = r0.hashCode()
            return r0
    }

    public int indexOf(androidx.compose.ui.text.font.Font r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            int r2 = r0.indexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.text.font.Font
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.ui.text.font.Font r2 = (androidx.compose.ui.text.font.Font) r2
            int r2 = r1.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<androidx.compose.ui.text.font.Font> iterator() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public int lastIndexOf(androidx.compose.ui.text.font.Font r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            int r2 = r0.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.text.font.Font
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.ui.text.font.Font r2 = (androidx.compose.ui.text.font.Font) r2
            int r2 = r1.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.ui.text.font.Font> listIterator() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            java.util.ListIterator r0 = r0.listIterator()
            return r0
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.ui.text.font.Font> listIterator(int r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            java.util.ListIterator r2 = r0.listIterator(r2)
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.ui.text.font.Font remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.text.font.Font remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public void replaceAll(java.util.function.UnaryOperator<androidx.compose.ui.text.font.Font> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    /* renamed from: set  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.text.font.Font set2(int r1, androidx.compose.ui.text.font.Font r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.text.font.Font set(int r1, androidx.compose.ui.text.font.Font r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.List
    public void sort(java.util.Comparator<? super androidx.compose.ui.text.font.Font> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public java.util.List<androidx.compose.ui.text.font.Font> subList(int r2, int r3) {
            r1 = this;
            java.util.List<androidx.compose.ui.text.font.Font> r0 = r1.fonts
            java.util.List r2 = r0.subList(r2, r3)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public java.lang.Object[] toArray() {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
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
            java.lang.String r1 = "FontListFontFamily(fonts="
            r0.<init>(r1)
            java.util.List<androidx.compose.ui.text.font.Font> r1 = r2.fonts
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
