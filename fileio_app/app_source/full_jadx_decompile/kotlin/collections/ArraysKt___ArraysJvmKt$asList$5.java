package kotlin.collections;
/* compiled from: _ArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"kotlin/collections/ArraysKt___ArraysJvmKt$asList$5", "Lkotlin/collections/AbstractList;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "get", "index", "(I)Ljava/lang/Float;", "indexOf", "isEmpty", "lastIndexOf", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class ArraysKt___ArraysJvmKt$asList$5 extends kotlin.collections.AbstractList<java.lang.Float> implements java.util.RandomAccess {
    final /* synthetic */ float[] $this_asList;

    ArraysKt___ArraysJvmKt$asList$5(float[] r1) {
            r0 = this;
            r0.$this_asList = r1
            r0.<init>()
            return
    }

    public boolean contains(float r12) {
            r11 = this;
            float[] r0 = r11.$this_asList
            r1 = 0
            int r2 = r0.length
            r3 = 0
            r4 = r3
        L6:
            if (r4 >= r2) goto L21
            r5 = r0[r4]
            r6 = r5
            r7 = 0
            int r8 = java.lang.Float.floatToIntBits(r6)
            int r9 = java.lang.Float.floatToIntBits(r12)
            r10 = 1
            if (r8 != r9) goto L19
            r8 = r10
            goto L1a
        L19:
            r8 = r3
        L1a:
            if (r8 == 0) goto L1e
            r3 = r10
            goto L22
        L1e:
            int r4 = r4 + 1
            goto L6
        L21:
        L22:
            return r3
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Float
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            boolean r0 = r1.contains(r0)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.lang.Float get(int r2) {
            r1 = this;
            float[] r0 = r1.$this_asList
            r0 = r0[r2]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r2) {
            r1 = this;
            java.lang.Float r0 = r1.get(r2)
            return r0
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            float[] r0 = r1.$this_asList
            int r0 = r0.length
            return r0
    }

    public int indexOf(float r9) {
            r8 = this;
            float[] r0 = r8.$this_asList
            r1 = 0
            r2 = 0
            int r3 = r0.length
        L5:
            if (r2 >= r3) goto L1d
            r4 = r0[r2]
            r5 = 0
            int r6 = java.lang.Float.floatToIntBits(r4)
            int r7 = java.lang.Float.floatToIntBits(r9)
            if (r6 != r7) goto L16
            r6 = 1
            goto L17
        L16:
            r6 = 0
        L17:
            if (r6 == 0) goto L1a
            goto L1e
        L1a:
            int r2 = r2 + 1
            goto L5
        L1d:
            r2 = -1
        L1e:
            return r2
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Float
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = r1.indexOf(r0)
            return r0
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

    public int lastIndexOf(float r10) {
            r9 = this;
            float[] r0 = r9.$this_asList
            r1 = 0
            int r2 = r0.length
            r3 = -1
            int r2 = r2 + r3
            if (r2 < 0) goto L20
        L8:
            r4 = r2
            int r2 = r2 + r3
            r5 = r0[r4]
            r6 = 0
            int r7 = java.lang.Float.floatToIntBits(r5)
            int r8 = java.lang.Float.floatToIntBits(r10)
            if (r7 != r8) goto L19
            r7 = 1
            goto L1a
        L19:
            r7 = 0
        L1a:
            if (r7 == 0) goto L1e
            r3 = r4
            goto L21
        L1e:
            if (r2 >= 0) goto L8
        L20:
        L21:
            return r3
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Float
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = r1.lastIndexOf(r0)
            return r0
    }
}
