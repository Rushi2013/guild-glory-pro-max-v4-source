package kotlin.collections;
/* compiled from: _ArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"kotlin/collections/ArraysKt___ArraysJvmKt$asList$8", "Lkotlin/collections/AbstractList;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "get", "index", "(I)Ljava/lang/Character;", "indexOf", "isEmpty", "lastIndexOf", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ArraysKt___ArraysJvmKt$asList$8 extends kotlin.collections.AbstractList<java.lang.Character> implements java.util.RandomAccess {
    final /* synthetic */ char[] $this_asList;

    ArraysKt___ArraysJvmKt$asList$8(char[] r1) {
            r0 = this;
            r0.$this_asList = r1
            r0.<init>()
            return
    }

    public boolean contains(char r2) {
            r1 = this;
            char[] r0 = r1.$this_asList
            boolean r2 = kotlin.collections.ArraysKt.contains(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Character
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            java.lang.Character r2 = (java.lang.Character) r2
            char r2 = r2.charValue()
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.lang.Character get(int r2) {
            r1 = this;
            char[] r0 = r1.$this_asList
            char r2 = r0[r2]
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            java.lang.Character r1 = r0.get(r1)
            return r1
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            char[] r0 = r1.$this_asList
            int r0 = r0.length
            return r0
    }

    public int indexOf(char r2) {
            r1 = this;
            char[] r0 = r1.$this_asList
            int r2 = kotlin.collections.ArraysKt.indexOf(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Character
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            java.lang.Character r2 = (java.lang.Character) r2
            char r2 = r2.charValue()
            int r2 = r1.indexOf(r2)
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            char[] r0 = r1.$this_asList
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public int lastIndexOf(char r2) {
            r1 = this;
            char[] r0 = r1.$this_asList
            int r2 = kotlin.collections.ArraysKt.lastIndexOf(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Character
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            java.lang.Character r2 = (java.lang.Character) r2
            char r2 = r2.charValue()
            int r2 = r1.lastIndexOf(r2)
            return r2
    }
}
