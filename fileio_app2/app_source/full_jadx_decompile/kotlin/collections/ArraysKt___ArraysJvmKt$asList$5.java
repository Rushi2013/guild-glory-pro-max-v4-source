package kotlin.collections;
/* compiled from: _ArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"kotlin/collections/ArraysKt___ArraysJvmKt$asList$5", "Lkotlin/collections/AbstractList;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "get", "index", "(I)Ljava/lang/Float;", "indexOf", "isEmpty", "lastIndexOf", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ArraysKt___ArraysJvmKt$asList$5 extends kotlin.collections.AbstractList<java.lang.Float> implements java.util.RandomAccess {
    final /* synthetic */ float[] $this_asList;

    ArraysKt___ArraysJvmKt$asList$5(float[] r1) {
            r0 = this;
            r0.$this_asList = r1
            r0.<init>()
            return
    }

    public boolean contains(float r7) {
            r6 = this;
            float[] r0 = r6.$this_asList
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            int r4 = java.lang.Float.floatToIntBits(r4)
            int r5 = java.lang.Float.floatToIntBits(r7)
            if (r4 != r5) goto L15
            r2 = 1
            goto L18
        L15:
            int r3 = r3 + 1
            goto L5
        L18:
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Float
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.lang.Float get(int r2) {
            r1 = this;
            float[] r0 = r1.$this_asList
            r2 = r0[r2]
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            java.lang.Float r1 = r0.get(r1)
            return r1
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            float[] r0 = r1.$this_asList
            int r0 = r0.length
            return r0
    }

    public int indexOf(float r6) {
            r5 = this;
            float[] r0 = r5.$this_asList
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            int r3 = java.lang.Float.floatToIntBits(r3)
            int r4 = java.lang.Float.floatToIntBits(r6)
            if (r3 != r4) goto L13
            goto L17
        L13:
            int r2 = r2 + 1
            goto L4
        L16:
            r2 = -1
        L17:
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Float
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = r1.indexOf(r2)
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            float[] r0 = r1.$this_asList
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public int lastIndexOf(float r7) {
            r6 = this;
            float[] r0 = r6.$this_asList
            int r1 = r0.length
            r2 = -1
            int r1 = r1 + r2
            if (r1 < 0) goto L1c
        L7:
            int r3 = r1 + (-1)
            r4 = r0[r1]
            int r4 = java.lang.Float.floatToIntBits(r4)
            int r5 = java.lang.Float.floatToIntBits(r7)
            if (r4 != r5) goto L17
            r2 = r1
            goto L1c
        L17:
            if (r3 >= 0) goto L1a
            goto L1c
        L1a:
            r1 = r3
            goto L7
        L1c:
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Float
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = r1.lastIndexOf(r2)
            return r2
    }
}
