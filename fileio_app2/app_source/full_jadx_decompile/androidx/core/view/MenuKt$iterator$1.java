package androidx.core.view;
/* compiled from: Menu.kt */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0005\u001a\u00020\u0006H\u0096\u0002J\t\u0010\u0007\u001a\u00020\u0002H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"androidx/core/view/MenuKt$iterator$1", "", "Landroid/view/MenuItem;", "index", "", "hasNext", "", "next", "remove", "", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class MenuKt$iterator$1 implements java.util.Iterator<android.view.MenuItem>, kotlin.jvm.internal.markers.KMutableIterator {
    final /* synthetic */ android.view.Menu $this_iterator;
    private int index;

    MenuKt$iterator$1(android.view.Menu r1) {
            r0 = this;
            r0.$this_iterator = r1
            r0.<init>()
            return
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.index
            android.view.Menu r1 = r2.$this_iterator
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public android.view.MenuItem next() {
            r3 = this;
            android.view.Menu r0 = r3.$this_iterator
            int r1 = r3.index
            int r2 = r1 + 1
            r3.index = r2
            android.view.MenuItem r0 = r0.getItem(r1)
            if (r0 == 0) goto Lf
            return r0
        Lf:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ android.view.MenuItem next() {
            r1 = this;
            android.view.MenuItem r0 = r1.next()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            android.view.Menu r0 = r2.$this_iterator
            int r1 = r2.index
            int r1 = r1 + (-1)
            r2.index = r1
            android.view.MenuItem r1 = r0.getItem(r1)
            if (r1 == 0) goto L18
            int r1 = r1.getItemId()
            r0.removeItem(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 == 0) goto L1c
            return
        L1c:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            r0.<init>()
            throw r0
    }
}
