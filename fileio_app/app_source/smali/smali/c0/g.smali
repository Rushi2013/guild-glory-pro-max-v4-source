.class public final Lc0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/d;


# instance fields
.field public final b:LZ/q;

.field public final c:Lb0/b;

.field public final d:Landroid/graphics/RenderNode;

.field public e:J

.field public f:Landroid/graphics/Matrix;

.field public g:Z

.field public h:F

.field public final i:I

.field public j:F

.field public k:F

.field public l:F

.field public m:F

.field public n:F

.field public o:J

.field public p:J

.field public q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:I


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    new-instance v0, LZ/q;

    .line 2
    .line 3
    invoke-direct {v0}, LZ/q;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lb0/b;

    .line 7
    .line 8
    invoke-direct {v1}, Lb0/b;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lc0/g;->b:LZ/q;

    .line 15
    .line 16
    iput-object v1, p0, Lc0/g;->c:Lb0/b;

    .line 17
    .line 18
    invoke-static {}, LZ/r;->a()Landroid/graphics/RenderNode;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 23
    .line 24
    const-wide/16 v1, 0x0

    .line 25
    .line 26
    iput-wide v1, p0, Lc0/g;->e:J

    .line 27
    .line 28
    invoke-static {v0}, LZ/r;->B(Landroid/graphics/RenderNode;)V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {v0, v1}, Lc0/g;->h(Landroid/graphics/RenderNode;I)V

    .line 33
    .line 34
    .line 35
    const/high16 v0, 0x3f800000    # 1.0f

    .line 36
    .line 37
    iput v0, p0, Lc0/g;->h:F

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    iput v2, p0, Lc0/g;->i:I

    .line 41
    .line 42
    iput v0, p0, Lc0/g;->j:F

    .line 43
    .line 44
    iput v0, p0, Lc0/g;->k:F

    .line 45
    .line 46
    sget-wide v2, LZ/t;->b:J

    .line 47
    .line 48
    iput-wide v2, p0, Lc0/g;->o:J

    .line 49
    .line 50
    iput-wide v2, p0, Lc0/g;->p:J

    .line 51
    .line 52
    const/high16 v0, 0x41000000    # 8.0f

    .line 53
    .line 54
    iput v0, p0, Lc0/g;->t:F

    .line 55
    .line 56
    iput v1, p0, Lc0/g;->x:I

    .line 57
    .line 58
    return-void
.end method

.method public static h(Landroid/graphics/RenderNode;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, LY/h;->n(II)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, LZ/r;->o(Landroid/graphics/RenderNode;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LZ/r;->s(Landroid/graphics/RenderNode;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x2

    .line 16
    invoke-static {p1, v0}, LY/h;->n(II)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-static {p0}, LZ/r;->v(Landroid/graphics/RenderNode;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0}, LZ/r;->x(Landroid/graphics/RenderNode;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {p0}, LZ/r;->v(Landroid/graphics/RenderNode;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, LZ/r;->s(Landroid/graphics/RenderNode;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method


# virtual methods
.method public final A()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->n:F

    .line 2
    .line 3
    return v0
.end method

.method public final B(Landroid/graphics/Outline;J)V
    .locals 0

    .line 1
    iget-object p2, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    invoke-static {p2, p1}, LZ/r;->i(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iput-boolean p1, p0, Lc0/g;->g:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lc0/g;->f()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final C()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->k:F

    .line 2
    .line 3
    return v0
.end method

.method public final D()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->t:F

    .line 2
    .line 3
    return v0
.end method

.method public final E()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->s:F

    .line 2
    .line 3
    return v0
.end method

.method public final F(LL0/b;LL0/k;Lc0/b;LA/h0;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lc0/g;->c:Lb0/b;

    .line 2
    .line 3
    iget-object v1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v1}, Lc0/f;->d(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :try_start_0
    iget-object v2, p0, Lc0/g;->b:LZ/q;

    .line 10
    .line 11
    iget-object v3, v2, LZ/q;->a:LZ/c;

    .line 12
    .line 13
    iget-object v4, v3, LZ/c;->a:Landroid/graphics/Canvas;

    .line 14
    .line 15
    iput-object v1, v3, LZ/c;->a:Landroid/graphics/Canvas;

    .line 16
    .line 17
    iget-object v1, v0, Lb0/b;->e:LF0/n;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, LF0/n;->x(LL0/b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p2}, LF0/n;->z(LL0/k;)V

    .line 23
    .line 24
    .line 25
    iput-object p3, v1, LF0/n;->a:Ljava/lang/Object;

    .line 26
    .line 27
    iget-wide p1, p0, Lc0/g;->e:J

    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, LF0/n;->A(J)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v3}, LF0/n;->w(LZ/p;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p4, v0}, LA/h0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget-object p1, v2, LZ/q;->a:LZ/c;

    .line 39
    .line 40
    iput-object v4, p1, LZ/c;->a:Landroid/graphics/Canvas;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    iget-object p1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 43
    .line 44
    invoke-static {p1}, Lc0/f;->g(Landroid/graphics/RenderNode;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    iget-object p2, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 50
    .line 51
    invoke-static {p2}, Lc0/f;->g(Landroid/graphics/RenderNode;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final G()I
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public final H(J)V
    .locals 2

    .line 1
    invoke-static {p1, p2}, LY/d;->c0(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 8
    .line 9
    invoke-static {p1}, LZ/r;->z(Landroid/graphics/RenderNode;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 14
    .line 15
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {v0, v1}, LZ/r;->A(Landroid/graphics/RenderNode;F)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 23
    .line 24
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {v0, p1}, LZ/r;->C(Landroid/graphics/RenderNode;F)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public final I()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lc0/g;->o:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final J()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->l:F

    .line 2
    .line 3
    return v0
.end method

.method public final K(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc0/g;->u:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lc0/g;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final L()I
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public final M()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->q:F

    .line 2
    .line 3
    return v0
.end method

.method public final a()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->h:F

    .line 2
    .line 3
    return v0
.end method

.method public final b(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->r:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lc0/f;->t(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->l:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lc0/f;->h(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->h:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, LZ/r;->p(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final e(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->k:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, LZ/r;->g(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lc0/g;->u:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v3, p0, Lc0/g;->g:Z

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    move v3, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v3, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-boolean v0, p0, Lc0/g;->g:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    move v1, v2

    .line 21
    :cond_1
    iget-boolean v0, p0, Lc0/g;->v:Z

    .line 22
    .line 23
    if-eq v3, v0, :cond_2

    .line 24
    .line 25
    iput-boolean v3, p0, Lc0/g;->v:Z

    .line 26
    .line 27
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 28
    .line 29
    invoke-static {v0, v3}, Lc0/f;->l(Landroid/graphics/RenderNode;Z)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-boolean v0, p0, Lc0/g;->w:Z

    .line 33
    .line 34
    if-eq v1, v0, :cond_3

    .line 35
    .line 36
    iput-boolean v1, p0, Lc0/g;->w:Z

    .line 37
    .line 38
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 39
    .line 40
    invoke-static {v0, v1}, LZ/r;->j(Landroid/graphics/RenderNode;Z)V

    .line 41
    .line 42
    .line 43
    :cond_3
    return-void
.end method

.method public final g()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lc0/n;->a:Lc0/n;

    .line 8
    .line 9
    iget-object v1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Lc0/n;->a(Landroid/graphics/RenderNode;LZ/K;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final i(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->s:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lc0/f;->x(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final j(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->m:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lc0/f;->A(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final k(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->t:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, LZ/r;->D(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    invoke-static {v0}, LZ/r;->l(Landroid/graphics/RenderNode;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final m(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->j:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, LZ/r;->t(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final n(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->q:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, LZ/r;->y(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    invoke-static {v0}, LZ/r;->f(Landroid/graphics/RenderNode;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p(I)V
    .locals 2

    .line 1
    iput p1, p0, Lc0/g;->x:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, LY/h;->n(II)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    iget v1, p0, Lc0/g;->i:I

    .line 12
    .line 13
    invoke-static {v1, p1}, LZ/J;->m(II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 20
    .line 21
    iget v0, p0, Lc0/g;->x:I

    .line 22
    .line 23
    invoke-static {p1, v0}, Lc0/g;->h(Landroid/graphics/RenderNode;I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 28
    .line 29
    invoke-static {p1, v0}, Lc0/g;->h(Landroid/graphics/RenderNode;I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public final q(J)V
    .locals 1

    .line 1
    iput-wide p1, p0, Lc0/g;->p:J

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {p1, p2}, LZ/J;->B(J)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lc0/f;->u(Landroid/graphics/RenderNode;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final r()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->j:F

    .line 2
    .line 3
    return v0
.end method

.method public final s()Landroid/graphics/Matrix;
    .locals 2

    .line 1
    iget-object v0, p0, Lc0/g;->f:Landroid/graphics/Matrix;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Matrix;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lc0/g;->f:Landroid/graphics/Matrix;

    .line 11
    .line 12
    :cond_0
    iget-object v1, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 13
    .line 14
    invoke-static {v1, v0}, LZ/r;->h(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final t(F)V
    .locals 1

    .line 1
    iput p1, p0, Lc0/g;->n:F

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {v0, p1}, LZ/r;->w(Landroid/graphics/RenderNode;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final u()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->m:F

    .line 2
    .line 3
    return v0
.end method

.method public final v(LZ/p;)V
    .locals 1

    .line 1
    invoke-static {p1}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 6
    .line 7
    invoke-static {p1, v0}, Lc0/f;->f(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final w(IIJ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    shr-long v1, p3, v1

    .line 6
    .line 7
    long-to-int v1, v1

    .line 8
    add-int/2addr v1, p1

    .line 9
    const-wide v2, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    and-long/2addr v2, p3

    .line 15
    long-to-int v2, v2

    .line 16
    add-int/2addr v2, p2

    .line 17
    invoke-static {v0, p1, p2, v1, v2}, Lc0/f;->k(Landroid/graphics/RenderNode;IIII)V

    .line 18
    .line 19
    .line 20
    invoke-static {p3, p4}, Li0/c;->I(J)J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    iput-wide p1, p0, Lc0/g;->e:J

    .line 25
    .line 26
    return-void
.end method

.method public final x()F
    .locals 1

    .line 1
    iget v0, p0, Lc0/g;->r:F

    .line 2
    .line 3
    return v0
.end method

.method public final y()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lc0/g;->p:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final z(J)V
    .locals 1

    .line 1
    iput-wide p1, p0, Lc0/g;->o:J

    .line 2
    .line 3
    iget-object v0, p0, Lc0/g;->d:Landroid/graphics/RenderNode;

    .line 4
    .line 5
    invoke-static {p1, p2}, LZ/J;->B(J)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Lc0/f;->i(Landroid/graphics/RenderNode;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
