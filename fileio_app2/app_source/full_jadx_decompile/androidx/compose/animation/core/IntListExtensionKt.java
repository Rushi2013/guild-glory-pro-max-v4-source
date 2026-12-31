package androidx.compose.animation.core;
/* compiled from: IntListExtension.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0001¨\u0006\u0006"}, d2 = {"binarySearch", "", "Landroidx/collection/IntList;", "element", "fromIndex", "toIndex", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntListExtensionKt {
    public static final int binarySearch(androidx.collection.IntList r6, int r7) {
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            int r6 = binarySearch$default(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final int binarySearch(androidx.collection.IntList r6, int r7, int r8) {
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            int r6 = binarySearch$default(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final int binarySearch(androidx.collection.IntList r3, int r4, int r5, int r6) {
            r0 = 1
            if (r5 > r6) goto L5
            r1 = r0
            goto L6
        L5:
            r1 = 0
        L6:
            if (r1 != 0) goto L2a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "fromIndex("
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r2 = ") > toIndex("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            r2 = 41
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            androidx.compose.animation.core.PreconditionsKt.throwIllegalArgumentException(r1)
        L2a:
            java.lang.String r1 = "Index out of range: "
            if (r5 < 0) goto L5f
            int r2 = r3.getSize()
            if (r6 > r2) goto L4c
            int r6 = r6 - r0
        L35:
            if (r5 > r6) goto L49
            int r1 = r5 + r6
            int r1 = r1 >>> r0
            int r2 = r3.get(r1)
            if (r2 >= r4) goto L43
            int r5 = r1 + 1
            goto L35
        L43:
            if (r2 <= r4) goto L48
            int r6 = r1 + (-1)
            goto L35
        L48:
            return r1
        L49:
            int r5 = r5 + r0
            int r3 = -r5
            return r3
        L4c:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L5f:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static /* synthetic */ int binarySearch$default(androidx.collection.IntList r0, int r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            int r3 = r0.getSize()
        Ld:
            int r0 = binarySearch(r0, r1, r2, r3)
            return r0
    }
}
