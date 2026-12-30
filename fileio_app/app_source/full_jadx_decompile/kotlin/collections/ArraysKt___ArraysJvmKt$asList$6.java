package kotlin.collections;
/* compiled from: _ArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"kotlin/collections/ArraysKt___ArraysJvmKt$asList$6", "Lkotlin/collections/AbstractList;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "get", "index", "(I)Ljava/lang/Double;", "indexOf", "isEmpty", "lastIndexOf", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class ArraysKt___ArraysJvmKt$asList$6 extends kotlin.collections.AbstractList<java.lang.Double> implements java.util.RandomAccess {
    final /* synthetic */ double[] $this_asList;

    ArraysKt___ArraysJvmKt$asList$6(double[] r1) {
            r0 = this;
            r0.$this_asList = r1
            r0.<init>()
            return
    }

    public boolean contains(double r16) {
            r15 = this;
            r0 = r15
            double[] r1 = r0.$this_asList
            r2 = 0
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L7:
            if (r5 >= r3) goto L24
            r6 = r1[r5]
            r8 = r6
            r10 = 0
            long r11 = java.lang.Double.doubleToLongBits(r8)
            long r13 = java.lang.Double.doubleToLongBits(r16)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            r12 = 1
            if (r11 != 0) goto L1c
            r11 = r12
            goto L1d
        L1c:
            r11 = r4
        L1d:
            if (r11 == 0) goto L21
            r4 = r12
            goto L25
        L21:
            int r5 = r5 + 1
            goto L7
        L24:
        L25:
            return r4
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r0 = r3
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            boolean r0 = r2.contains(r0)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.lang.Double get(int r4) {
            r3 = this;
            double[] r0 = r3.$this_asList
            r1 = r0[r4]
            java.lang.Double r0 = java.lang.Double.valueOf(r1)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r2) {
            r1 = this;
            java.lang.Double r0 = r1.get(r2)
            return r0
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            double[] r0 = r1.$this_asList
            int r0 = r0.length
            return r0
    }

    public int indexOf(double r12) {
            r11 = this;
            double[] r0 = r11.$this_asList
            r1 = 0
            r2 = 0
            int r3 = r0.length
        L5:
            if (r2 >= r3) goto L1f
            r4 = r0[r2]
            r6 = 0
            long r7 = java.lang.Double.doubleToLongBits(r4)
            long r9 = java.lang.Double.doubleToLongBits(r12)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L18
            r7 = 1
            goto L19
        L18:
            r7 = 0
        L19:
            if (r7 == 0) goto L1c
            goto L20
        L1c:
            int r2 = r2 + 1
            goto L5
        L1f:
            r2 = -1
        L20:
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            r0 = r3
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            int r0 = r2.indexOf(r0)
            return r0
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

    public int lastIndexOf(double r13) {
            r12 = this;
            double[] r0 = r12.$this_asList
            r1 = 0
            int r2 = r0.length
            r3 = -1
            int r2 = r2 + r3
            if (r2 < 0) goto L22
        L8:
            r4 = r2
            int r2 = r2 + r3
            r5 = r0[r4]
            r7 = 0
            long r8 = java.lang.Double.doubleToLongBits(r5)
            long r10 = java.lang.Double.doubleToLongBits(r13)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 != 0) goto L1b
            r8 = 1
            goto L1c
        L1b:
            r8 = 0
        L1c:
            if (r8 == 0) goto L20
            r3 = r4
            goto L23
        L20:
            if (r2 >= 0) goto L8
        L22:
        L23:
            return r3
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            r0 = r3
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            int r0 = r2.lastIndexOf(r0)
            return r0
    }
}
