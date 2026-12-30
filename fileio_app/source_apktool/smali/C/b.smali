.class public final LC/b;
.super LC/y;
.source "SourceFile"

# interfaces
.implements LC/s;


# instance fields
.field public A:LC/r;

.field public B:LC/u;


# virtual methods
.method public final Q()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LC/b;->B:LC/u;

    .line 3
    .line 4
    invoke-static {p0}, Lq0/f;->m(Lq0/o;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final p0()V
    .locals 5

    .line 1
    iget-object v0, p0, LC/b;->A:LC/r;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LC/b;->Q()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LC/r;->g:Ly/s;

    .line 9
    .line 10
    iget-object v2, v1, Ly/s;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, LC/u;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, LC/u;->c()V

    .line 23
    .line 24
    .line 25
    iget-object v3, v1, Ly/s;->e:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v3, Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, LC/u;

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    iget-object v1, v1, Ly/s;->f:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Ljava/util/LinkedHashMap;

    .line 40
    .line 41
    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, LC/s;

    .line 46
    .line 47
    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    iget-object v0, v0, LC/r;->f:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public final w0(Lq/k;JF)V
    .locals 11

    .line 1
    iget-object v0, p0, LC/b;->A:LC/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LG/T0;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/view/View;

    .line 13
    .line 14
    invoke-static {v0}, LC/C;->b(Landroid/view/View;)Landroid/view/ViewGroup;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, LC/C;->a(Landroid/view/ViewGroup;)LC/r;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, LC/b;->A:LC/r;

    .line 23
    .line 24
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {v0, p0}, LC/r;->a(LC/s;)LC/u;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p4}, LF1/a;->a0(F)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    iget-object p4, p0, LC/y;->t:LA/Z;

    .line 36
    .line 37
    invoke-virtual {p4}, LA/Z;->u()J

    .line 38
    .line 39
    .line 40
    move-result-wide v7

    .line 41
    iget-object p4, p0, LC/y;->u:LD/J;

    .line 42
    .line 43
    invoke-virtual {p4}, LD/J;->invoke()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    check-cast p4, LC/h;

    .line 48
    .line 49
    new-instance v10, LA/K;

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    invoke-direct {v10, v1, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-boolean v3, p0, LC/y;->r:Z

    .line 56
    .line 57
    iget v9, p4, LC/h;->d:F

    .line 58
    .line 59
    move-object v1, v0

    .line 60
    move-object v2, p1

    .line 61
    move-wide v4, p2

    .line 62
    invoke-virtual/range {v1 .. v10}, LC/u;->b(Lq/k;ZJIJFLkotlin/jvm/functions/Function0;)V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, LC/b;->B:LC/u;

    .line 66
    .line 67
    invoke-static {p0}, Lq0/f;->m(Lq0/o;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final x0(Lq0/F;)V
    .locals 7

    .line 1
    iget-object p1, p1, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    iget-object p1, p1, Lb0/b;->e:LF0/n;

    .line 4
    .line 5
    invoke-virtual {p1}, LF0/n;->h()LZ/p;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v6, p0, LC/b;->B:LC/u;

    .line 10
    .line 11
    if-eqz v6, :cond_0

    .line 12
    .line 13
    iget-wide v1, p0, LC/y;->x:J

    .line 14
    .line 15
    iget-object v0, p0, LC/y;->t:LA/Z;

    .line 16
    .line 17
    invoke-virtual {v0}, LA/Z;->u()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    iget-object v0, p0, LC/y;->u:LD/J;

    .line 22
    .line 23
    invoke-virtual {v0}, LD/J;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LC/h;

    .line 28
    .line 29
    iget v5, v0, LC/h;->d:F

    .line 30
    .line 31
    move-object v0, v6

    .line 32
    invoke-virtual/range {v0 .. v5}, LC/u;->e(JJF)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v6, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final z0(Lq/k;)V
    .locals 0

    .line 1
    iget-object p1, p0, LC/b;->B:LC/u;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, LC/u;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
