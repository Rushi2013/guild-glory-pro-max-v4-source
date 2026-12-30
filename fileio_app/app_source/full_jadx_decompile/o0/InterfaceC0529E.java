package o0;
/* renamed from: o0.E  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface InterfaceC0529E {
    default int a(o0.InterfaceC0561m r9, java.util.List r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L24
            java.lang.Object r4 = r10.get(r3)
            o0.D r4 = (o0.InterfaceC0528D) r4
            o0.j r5 = new o0.j
            r6 = 1
            r7 = 0
            r5.<init>(r4, r6, r6, r7)
            r0.add(r5)
            int r3 = r3 + 1
            goto Lf
        L24:
            r10 = 7
            long r10 = F1.a.b(r2, r11, r10)
            o0.o r1 = new o0.o
            L0.k r2 = r9.getLayoutDirection()
            r1.<init>(r9, r2)
            o0.F r9 = r8.c(r1, r0, r10)
            int r9 = r9.f()
            return r9
    }

    o0.InterfaceC0530F c(o0.InterfaceC0531G r1, java.util.List r2, long r3);

    default int f(o0.InterfaceC0561m r9, java.util.List r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L24
            java.lang.Object r4 = r10.get(r3)
            o0.D r4 = (o0.InterfaceC0528D) r4
            o0.j r5 = new o0.j
            r6 = 2
            r7 = 0
            r5.<init>(r4, r6, r6, r7)
            r0.add(r5)
            int r3 = r3 + 1
            goto Lf
        L24:
            r10 = 13
            long r10 = F1.a.b(r11, r2, r10)
            o0.o r1 = new o0.o
            L0.k r2 = r9.getLayoutDirection()
            r1.<init>(r9, r2)
            o0.F r9 = r8.c(r1, r0, r10)
            int r9 = r9.h()
            return r9
    }

    default int g(o0.InterfaceC0561m r10, java.util.List r11, int r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            int r1 = r11.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L25
            java.lang.Object r4 = r11.get(r3)
            o0.D r4 = (o0.InterfaceC0528D) r4
            o0.j r5 = new o0.j
            r6 = 2
            r7 = 1
            r8 = 0
            r5.<init>(r4, r7, r6, r8)
            r0.add(r5)
            int r3 = r3 + 1
            goto Lf
        L25:
            r11 = 13
            long r11 = F1.a.b(r12, r2, r11)
            o0.o r1 = new o0.o
            L0.k r2 = r10.getLayoutDirection()
            r1.<init>(r10, r2)
            o0.F r10 = r9.c(r1, r0, r11)
            int r10 = r10.h()
            return r10
    }

    default int h(o0.InterfaceC0561m r10, java.util.List r11, int r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            int r1 = r11.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L25
            java.lang.Object r4 = r11.get(r3)
            o0.D r4 = (o0.InterfaceC0528D) r4
            o0.j r5 = new o0.j
            r6 = 2
            r7 = 1
            r8 = 0
            r5.<init>(r4, r6, r7, r8)
            r0.add(r5)
            int r3 = r3 + 1
            goto Lf
        L25:
            r11 = 7
            long r11 = F1.a.b(r2, r12, r11)
            o0.o r1 = new o0.o
            L0.k r2 = r10.getLayoutDirection()
            r1.<init>(r10, r2)
            o0.F r10 = r9.c(r1, r0, r11)
            int r10 = r10.f()
            return r10
    }
}
