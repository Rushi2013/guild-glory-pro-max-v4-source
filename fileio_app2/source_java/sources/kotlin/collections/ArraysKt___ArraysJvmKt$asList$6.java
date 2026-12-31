package kotlin.collections;
/* compiled from: _ArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"kotlin/collections/ArraysKt___ArraysJvmKt$asList$6", "Lkotlin/collections/AbstractList;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "get", "index", "(I)Ljava/lang/Double;", "indexOf", "isEmpty", "lastIndexOf", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ArraysKt___ArraysJvmKt$asList$6 extends kotlin.collections.AbstractList<java.lang.Double> implements java.util.RandomAccess {
    final /* synthetic */ double[] $this_asList;

    ArraysKt___ArraysJvmKt$asList$6(double[] r1) {
            r0 = this;
            r0.$this_asList = r1
            r0.<init>()
            return
    }

    public boolean contains(double r9) {
            r8 = this;
            double[] r0 = r8.$this_asList
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r1) goto L1a
            r4 = r0[r3]
            long r4 = java.lang.Double.doubleToLongBits(r4)
            long r6 = java.lang.Double.doubleToLongBits(r9)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L17
            r2 = 1
            goto L1a
        L17:
            int r3 = r3 + 1
            goto L5
        L1a:
            return r2
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 != 0) goto L6
            r3 = 0
            return r3
        L6:
            java.lang.Number r3 = (java.lang.Number) r3
            double r0 = r3.doubleValue()
            boolean r3 = r2.contains(r0)
            return r3
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.lang.Double get(int r4) {
            r3 = this;
            double[] r0 = r3.$this_asList
            r1 = r0[r4]
            java.lang.Double r4 = java.lang.Double.valueOf(r1)
            return r4
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            java.lang.Double r1 = r0.get(r1)
            return r1
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            double[] r0 = r1.$this_asList
            int r0 = r0.length
            return r0
    }

    public int indexOf(double r8) {
            r7 = this;
            double[] r0 = r7.$this_asList
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            long r3 = java.lang.Double.doubleToLongBits(r3)
            long r5 = java.lang.Double.doubleToLongBits(r8)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L15
            goto L19
        L15:
            int r2 = r2 + 1
            goto L4
        L18:
            r2 = -1
        L19:
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 != 0) goto L6
            r3 = -1
            return r3
        L6:
            java.lang.Number r3 = (java.lang.Number) r3
            double r0 = r3.doubleValue()
            int r3 = r2.indexOf(r0)
            return r3
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            double[] r0 = r1.$this_asList
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public int lastIndexOf(double r9) {
            r8 = this;
            double[] r0 = r8.$this_asList
            int r1 = r0.length
            r2 = -1
            int r1 = r1 + r2
            if (r1 < 0) goto L1e
        L7:
            int r3 = r1 + (-1)
            r4 = r0[r1]
            long r4 = java.lang.Double.doubleToLongBits(r4)
            long r6 = java.lang.Double.doubleToLongBits(r9)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L19
            r2 = r1
            goto L1e
        L19:
            if (r3 >= 0) goto L1c
            goto L1e
        L1c:
            r1 = r3
            goto L7
        L1e:
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 != 0) goto L6
            r3 = -1
            return r3
        L6:
            java.lang.Number r3 = (java.lang.Number) r3
            double r0 = r3.doubleValue()
            int r3 = r2.lastIndexOf(r0)
            return r3
    }
}
