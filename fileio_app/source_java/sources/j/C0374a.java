package j;
/* renamed from: j.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0374a extends java.util.AbstractSet {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j.C0379f f4251d;

    public C0374a(j.C0379f r1) {
            r0 = this;
            r0.f4251d = r1
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r2 = this;
            j.d r0 = new j.d
            j.f r1 = r2.f4251d
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r1 = this;
            j.f r0 = r1.f4251d
            int r0 = r0.f4247f
            return r0
    }
}
