.class public final LA/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw/Z;


# instance fields
.field public final synthetic a:LA/b0;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(LA/b0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA/Y;->a:LA/b0;

    .line 5
    .line 6
    iput-boolean p2, p0, LA/Y;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LA/Y;->a:LA/b0;

    .line 2
    .line 3
    iget-object v1, v0, LA/b0;->o:LG/j0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, v0, LA/b0;->p:LG/j0;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {v0, v1}, LA/b0;->p(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, LA/Y;->a:LA/b0;

    .line 2
    .line 3
    iget-object v1, v0, LA/b0;->o:LG/j0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, v0, LA/b0;->p:LG/j0;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {v0, v1}, LA/b0;->p(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final c(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(J)V
    .locals 9

    .line 1
    iget-object v8, p0, LA/Y;->a:LA/b0;

    .line 2
    .line 3
    iget-wide v0, v8, LA/b0;->n:J

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2}, LY/c;->h(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    iput-wide p1, v8, LA/b0;->n:J

    .line 10
    .line 11
    iget-wide v0, v8, LA/b0;->l:J

    .line 12
    .line 13
    invoke-static {v0, v1, p1, p2}, LY/c;->h(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    new-instance v0, LY/c;

    .line 18
    .line 19
    invoke-direct {v0, p1, p2}, LY/c;-><init>(J)V

    .line 20
    .line 21
    .line 22
    iget-object p1, v8, LA/b0;->p:LG/j0;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v8}, LA/b0;->j()LF0/y;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v8}, LA/b0;->g()LY/c;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object v6, LA/t;->g:LA/s;

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    iget-boolean v5, p0, LA/Y;->b:Z

    .line 42
    .line 43
    iget-wide v2, p1, LY/c;->a:J

    .line 44
    .line 45
    const/4 v7, 0x1

    .line 46
    move-object v0, v8

    .line 47
    invoke-static/range {v0 .. v7}, LA/b0;->a(LA/b0;LF0/y;JZZLA/s;Z)J

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-virtual {v8, p1}, LA/b0;->p(Z)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LA/Y;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lw/F;->e:Lw/F;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lw/F;->f:Lw/F;

    .line 9
    .line 10
    :goto_0
    iget-object v2, p0, LA/Y;->a:LA/b0;

    .line 11
    .line 12
    iget-object v3, v2, LA/b0;->o:LG/j0;

    .line 13
    .line 14
    invoke-virtual {v3, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v0}, LA/b0;->i(Z)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    sget v3, LA/G;->a:F

    .line 22
    .line 23
    invoke-static {v0, v1}, LY/c;->d(J)F

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-static {v0, v1}, LY/c;->e(J)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/high16 v1, 0x3f800000    # 1.0f

    .line 32
    .line 33
    sub-float/2addr v0, v1

    .line 34
    invoke-static {v3, v0}, LY/d;->z(FF)J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    iget-object v3, v2, LA/b0;->d:Lw/Q;

    .line 39
    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {v3}, Lw/Q;->d()Lw/p0;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-nez v3, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-virtual {v3, v0, v1}, Lw/p0;->e(J)J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, v2, LA/b0;->l:J

    .line 54
    .line 55
    new-instance v3, LY/c;

    .line 56
    .line 57
    invoke-direct {v3, v0, v1}, LY/c;-><init>(J)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v2, LA/b0;->p:LG/j0;

    .line 61
    .line 62
    invoke-virtual {v0, v3}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 v0, 0x0

    .line 66
    .line 67
    iput-wide v0, v2, LA/b0;->n:J

    .line 68
    .line 69
    const/4 v0, -0x1

    .line 70
    iput v0, v2, LA/b0;->q:I

    .line 71
    .line 72
    iget-object v0, v2, LA/b0;->d:Lw/Q;

    .line 73
    .line 74
    if-nez v0, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    iget-object v0, v0, Lw/Q;->q:LG/j0;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    const/4 v0, 0x0

    .line 85
    invoke-virtual {v2, v0}, LA/b0;->p(Z)V

    .line 86
    .line 87
    .line 88
    :cond_3
    :goto_2
    return-void
.end method

.method public final onCancel()V
    .locals 0

    .line 1
    return-void
.end method
