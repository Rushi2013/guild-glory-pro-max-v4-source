package androidx.core.graphics;
/* compiled from: Region.kt */
@kotlin.Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\b\u001a\u00020\u0004H\u0096\u0002J\t\u0010\t\u001a\u00020\u0002H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"androidx/core/graphics/RegionKt$iterator$1", "", "Landroid/graphics/Rect;", "hasMore", "", "iterator", "Landroid/graphics/RegionIterator;", "rect", "hasNext", "next", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RegionKt$iterator$1 implements java.util.Iterator<android.graphics.Rect>, kotlin.jvm.internal.markers.KMappedMarker {
    private boolean hasMore;
    private final android.graphics.RegionIterator iterator;
    private final android.graphics.Rect rect;

    RegionKt$iterator$1(android.graphics.Region r2) {
            r1 = this;
            r1.<init>()
            android.graphics.RegionIterator r0 = new android.graphics.RegionIterator
            r0.<init>(r2)
            r1.iterator = r0
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.rect = r2
            boolean r2 = r0.next(r2)
            r1.hasMore = r2
            return
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            boolean r0 = r1.hasMore
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public android.graphics.Rect next() {
            r3 = this;
            boolean r0 = r3.hasMore
            if (r0 == 0) goto L16
            android.graphics.Rect r0 = new android.graphics.Rect
            android.graphics.Rect r1 = r3.rect
            r0.<init>(r1)
            android.graphics.RegionIterator r1 = r3.iterator
            android.graphics.Rect r2 = r3.rect
            boolean r1 = r1.next(r2)
            r3.hasMore = r1
            return r0
        L16:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ android.graphics.Rect next() {
            r1 = this;
            android.graphics.Rect r0 = r1.next()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
