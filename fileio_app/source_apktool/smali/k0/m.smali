.class public final Lk0/m;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/p0;
.implements Lq0/k0;
.implements Lq0/k;


# instance fields
.field public q:Z

.field public r:Z


# virtual methods
.method public final N()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk0/m;->y0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final W(Lk0/i;Lk0/j;J)V
    .locals 0

    .line 1
    sget-object p3, Lk0/j;->e:Lk0/j;

    .line 2
    .line 3
    if-ne p2, p3, :cond_1

    .line 4
    .line 5
    iget p2, p1, Lk0/i;->c:I

    .line 6
    .line 7
    const/4 p3, 0x4

    .line 8
    invoke-static {p2, p3}, Lk0/q;->d(II)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lk0/m;->r:Z

    .line 16
    .line 17
    invoke-virtual {p0}, Lk0/m;->x0()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget p1, p1, Lk0/i;->c:I

    .line 22
    .line 23
    const/4 p2, 0x5

    .line 24
    invoke-static {p1, p2}, Lk0/q;->d(II)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lk0/m;->y0()V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void
.end method

.method public final p0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk0/m;->y0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final bridge synthetic t()Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "androidx.compose.ui.input.pointer.PointerHoverIcon"

    .line 2
    .line 3
    return-object v0
.end method

.method public final w0()V
    .locals 4

    .line 1
    sget-object v0, Lw/N;->b:Lk0/a;

    .line 2
    .line 3
    new-instance v1, LD1/t;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lk0/l;

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    invoke-direct {v2, v1, v3}, Lk0/l;-><init>(LD1/t;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, v2}, Lq0/f;->w(Lk0/m;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v1, LD1/t;->d:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lk0/m;

    .line 20
    .line 21
    sget-object v1, Lr0/m0;->s:LG/T0;

    .line 22
    .line 23
    invoke-static {p0, v1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lk0/p;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    check-cast v1, Lr0/t;

    .line 32
    .line 33
    sget-object v2, Lr0/O;->a:Lr0/O;

    .line 34
    .line 35
    iget-object v1, v1, Lr0/t;->a:Lr0/w;

    .line 36
    .line 37
    invoke-virtual {v2, v1, v0}, Lr0/O;->a(Landroid/view/View;Lk0/o;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public final x0()V
    .locals 2

    .line 1
    new-instance v0, LD1/p;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, LD1/p;->d:Z

    .line 8
    .line 9
    iget-boolean v1, p0, Lk0/m;->q:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LV/d;

    .line 14
    .line 15
    invoke-direct {v1, v0}, LV/d;-><init>(LD1/p;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v1}, Lq0/f;->x(Lq0/p0;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-boolean v0, v0, LD1/p;->d:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lk0/m;->w0()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final y0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lk0/m;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lk0/m;->r:Z

    .line 7
    .line 8
    iget-boolean v0, p0, LS/p;->p:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    new-instance v0, LD1/t;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lk0/l;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, v0, v2}, Lk0/l;-><init>(LD1/t;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1}, Lq0/f;->w(Lk0/m;Lkotlin/jvm/functions/Function1;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, LD1/t;->d:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lk0/m;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, Lk0/m;->w0()V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    if-nez v0, :cond_1

    .line 40
    .line 41
    sget-object v0, Lr0/m0;->s:LG/T0;

    .line 42
    .line 43
    invoke-static {p0, v0}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lk0/p;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    check-cast v0, Lr0/t;

    .line 52
    .line 53
    sget-object v1, Lk0/o;->a:Lk0/n;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    sget-object v1, Lk0/q;->a:Lk0/a;

    .line 59
    .line 60
    sget-object v2, Lr0/O;->a:Lr0/O;

    .line 61
    .line 62
    iget-object v0, v0, Lr0/t;->a:Lr0/w;

    .line 63
    .line 64
    invoke-virtual {v2, v0, v1}, Lr0/O;->a(Landroid/view/View;Lk0/o;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void
.end method
