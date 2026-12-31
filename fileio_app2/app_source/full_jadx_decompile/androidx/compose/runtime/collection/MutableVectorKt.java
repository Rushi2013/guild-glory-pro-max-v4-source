package androidx.compose.runtime.collection;
/* compiled from: MutableVector.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a!\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0086\b\u001a@\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00020\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002\u001a\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\u0086\b\u001a0\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\n\"\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\u000b\u001a\u0018\u0010\f\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u001a \u0010\u0010\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¨\u0006\u0013"}, d2 = {"MutableVector", "Landroidx/compose/runtime/collection/MutableVector;", "T", "capacity", "", "size", "init", "Lkotlin/Function1;", "mutableVectorOf", "elements", "", "([Ljava/lang/Object;)Landroidx/compose/runtime/collection/MutableVector;", "checkIndex", "", "", "index", "checkSubIndex", "fromIndex", "toIndex", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableVectorKt {
    public static final /* synthetic */ <T> androidx.compose.runtime.collection.MutableVector<T> MutableVector(int r3) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            java.lang.String r1 = "T?"
            r2 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r1)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r0.<init>(r3, r2)
            return r0
    }

    public static final /* synthetic */ <T> androidx.compose.runtime.collection.MutableVector<T> MutableVector(int r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends T> r4) {
            java.lang.String r0 = "T"
            r1 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r1, r0)
            java.lang.Object[] r0 = new java.lang.Object[r3]
        L8:
            if (r1 >= r3) goto L17
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r4.invoke(r2)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L8
        L17:
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r4.<init>(r0, r3)
            return r4
    }

    public static /* synthetic */ androidx.compose.runtime.collection.MutableVector MutableVector$default(int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 16
        L6:
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            java.lang.String r3 = "T?"
            r0 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r0, r3)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2.<init>(r1, r0)
            return r2
    }

    public static final /* synthetic */ void access$checkIndex(java.util.List r0, int r1) {
            checkIndex(r0, r1)
            return
    }

    public static final /* synthetic */ void access$checkSubIndex(java.util.List r0, int r1, int r2) {
            checkSubIndex(r0, r1, r2)
            return
    }

    private static final void checkIndex(java.util.List<?> r3, int r4) {
            int r3 = r3.size()
            if (r4 < 0) goto L9
            if (r4 >= r3) goto L9
            return
        L9:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " is out of bounds. The list has "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = " elements."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final void checkSubIndex(java.util.List<?> r2, int r3, int r4) {
            int r2 = r2.size()
            if (r3 > r4) goto L4c
            if (r3 < 0) goto L31
            if (r4 > r2) goto Lb
            return
        Lb:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = ") is more than than the list size ("
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r2 = r4.append(r2)
            r4 = 41
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L31:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "fromIndex ("
            r4.<init>(r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = ") is less than 0."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L4c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Indices are out of order. fromIndex ("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ") is greater than toIndex ("
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = ")."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static final /* synthetic */ <T> androidx.compose.runtime.collection.MutableVector<T> mutableVectorOf() {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            java.lang.String r1 = "T?"
            r2 = 0
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r1)
            r1 = 16
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            return r0
    }

    public static final /* synthetic */ <T> androidx.compose.runtime.collection.MutableVector<T> mutableVectorOf(T... r2) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            int r1 = r2.length
            r0.<init>(r2, r1)
            return r0
    }
}
