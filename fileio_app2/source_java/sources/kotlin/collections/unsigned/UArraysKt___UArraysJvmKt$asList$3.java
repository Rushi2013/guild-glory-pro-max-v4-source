package kotlin.collections.unsigned;
/* compiled from: _UArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0015\u001a\u00020\nH\u0016J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0018"}, d2 = {"kotlin/collections/unsigned/UArraysKt___UArraysJvmKt$asList$3", "Lkotlin/collections/AbstractList;", "Lkotlin/UByte;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "contains-7apg3OU", "(B)Z", "get", "index", "get-w2LRezQ", "(I)B", "indexOf", "indexOf-7apg3OU", "(B)I", "isEmpty", "lastIndexOf", "lastIndexOf-7apg3OU", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class UArraysKt___UArraysJvmKt$asList$3 extends kotlin.collections.AbstractList<kotlin.UByte> implements java.util.RandomAccess {
    final /* synthetic */ byte[] $this_asList;

    UArraysKt___UArraysJvmKt$asList$3(byte[] r1) {
            r0 = this;
            r0.$this_asList = r1
            r0.<init>()
            return
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof kotlin.UByte
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            kotlin.UByte r2 = (kotlin.UByte) r2
            byte r2 = r2.m6690unboximpl()
            boolean r2 = r1.m7139contains7apg3OU(r2)
            return r2
    }

    /* renamed from: contains-7apg3OU  reason: not valid java name */
    public boolean m7139contains7apg3OU(byte r2) {
            r1 = this;
            byte[] r0 = r1.$this_asList
            boolean r2 = kotlin.UByteArray.m6695contains7apg3OU(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            byte r1 = r0.m7140getw2LRezQ(r1)
            kotlin.UByte r1 = kotlin.UByte.m6634boximpl(r1)
            return r1
    }

    /* renamed from: get-w2LRezQ  reason: not valid java name */
    public byte m7140getw2LRezQ(int r2) {
            r1 = this;
            byte[] r0 = r1.$this_asList
            byte r2 = kotlin.UByteArray.m6699getw2LRezQ(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            byte[] r0 = r1.$this_asList
            int r0 = kotlin.UByteArray.m6700getSizeimpl(r0)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof kotlin.UByte
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            kotlin.UByte r2 = (kotlin.UByte) r2
            byte r2 = r2.m6690unboximpl()
            int r2 = r1.m7141indexOf7apg3OU(r2)
            return r2
    }

    /* renamed from: indexOf-7apg3OU  reason: not valid java name */
    public int m7141indexOf7apg3OU(byte r2) {
            r1 = this;
            byte[] r0 = r1.$this_asList
            int r2 = kotlin.collections.ArraysKt.indexOf(r0, r2)
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            byte[] r0 = r1.$this_asList
            boolean r0 = kotlin.UByteArray.m6702isEmptyimpl(r0)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof kotlin.UByte
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            kotlin.UByte r2 = (kotlin.UByte) r2
            byte r2 = r2.m6690unboximpl()
            int r2 = r1.m7142lastIndexOf7apg3OU(r2)
            return r2
    }

    /* renamed from: lastIndexOf-7apg3OU  reason: not valid java name */
    public int m7142lastIndexOf7apg3OU(byte r2) {
            r1 = this;
            byte[] r0 = r1.$this_asList
            int r2 = kotlin.collections.ArraysKt.lastIndexOf(r0, r2)
            return r2
    }
}
