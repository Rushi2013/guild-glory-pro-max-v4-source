.class public final Lq0/J;
.super Lo0/M;
.source "SourceFile"

# interfaces
.implements Lo0/D;
.implements Lq0/a;
.implements Lq0/T;


# instance fields
.field public A:F

.field public B:Z

.field public C:Lkotlin/jvm/functions/Function1;

.field public D:J

.field public E:F

.field public final F:LA/g0;

.field public G:Z

.field public final synthetic H:Lq0/K;

.field public i:Z

.field public j:I

.field public k:I

.field public l:Z

.field public m:Z

.field public n:I

.field public o:J

.field public p:Lkotlin/jvm/functions/Function1;

.field public q:F

.field public r:Z

.field public s:Ljava/lang/Object;

.field public t:Z

.field public u:Z

.field public final v:Lq0/E;

.field public final w:LI/d;

.field public x:Z

.field public y:Z

.field public final z:LA/K;


# direct methods
.method public constructor <init>(Lq0/K;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    invoke-direct {p0}, Lo0/M;-><init>()V

    .line 4
    .line 5
    .line 6
    const v0, 0x7fffffff

    .line 7
    .line 8
    .line 9
    iput v0, p0, Lq0/J;->j:I

    .line 10
    .line 11
    iput v0, p0, Lq0/J;->k:I

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    iput v0, p0, Lq0/J;->n:I

    .line 15
    .line 16
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    iput-wide v0, p0, Lq0/J;->o:J

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    iput-boolean v2, p0, Lq0/J;->r:Z

    .line 22
    .line 23
    new-instance v3, Lq0/E;

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-direct {v3, p0, v4}, Lq0/E;-><init>(Lq0/a;I)V

    .line 27
    .line 28
    .line 29
    iput-object v3, p0, Lq0/J;->v:Lq0/E;

    .line 30
    .line 31
    new-instance v3, LI/d;

    .line 32
    .line 33
    const/16 v4, 0x10

    .line 34
    .line 35
    new-array v4, v4, [Lq0/J;

    .line 36
    .line 37
    invoke-direct {v3, v4}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object v3, p0, Lq0/J;->w:LI/d;

    .line 41
    .line 42
    iput-boolean v2, p0, Lq0/J;->x:Z

    .line 43
    .line 44
    new-instance v2, LA/K;

    .line 45
    .line 46
    const/16 v3, 0x17

    .line 47
    .line 48
    invoke-direct {v2, v3, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object v2, p0, Lq0/J;->z:LA/K;

    .line 52
    .line 53
    iput-wide v0, p0, Lq0/J;->D:J

    .line 54
    .line 55
    new-instance v0, LA/g0;

    .line 56
    .line 57
    const/4 v1, 0x6

    .line 58
    invoke-direct {v0, p1, v1, p0}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lq0/J;->F:LA/g0;

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final C(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v1, v1, Lq0/N;->i:Z

    .line 8
    .line 9
    if-eq p1, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-boolean v1, p1, Lq0/N;->i:Z

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lq0/J;->G:Z

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final G(LA/h0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, v0, LI/d;->f:I

    .line 10
    .line 11
    if-lez v1, :cond_1

    .line 12
    .line 13
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    :cond_0
    aget-object v3, v0, v2

    .line 17
    .line 18
    check-cast v3, Lq0/D;

    .line 19
    .line 20
    iget-object v3, v3, Lq0/D;->z:Lq0/K;

    .line 21
    .line 22
    iget-object v3, v3, Lq0/K;->r:Lq0/J;

    .line 23
    .line 24
    invoke-virtual {p1, v3}, LA/h0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    if-lt v2, v1, :cond_0

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final N(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/J;->o0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 5
    .line 6
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lo0/D;->N(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final O()Lq0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    iget-object v0, v0, Lq0/D;->y:LG/t;

    .line 6
    .line 7
    iget-object v0, v0, LG/t;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lq0/t;

    .line 10
    .line 11
    return-object v0
.end method

.method public final P()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    const/4 v1, 0x7

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v2, v1}, Lq0/D;->R(Lq0/D;ZI)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Q(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/J;->o0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 5
    .line 6
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lo0/D;->Q(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final R(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/J;->o0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 5
    .line 6
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lo0/D;->R(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final a(J)Lo0/M;
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    iget v2, v1, Lq0/D;->H:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    if-ne v2, v3, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lq0/D;->f()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 14
    .line 15
    invoke-static {v1}, Lq0/f;->p(Lq0/D;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 22
    .line 23
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput v3, v0, Lq0/I;->l:I

    .line 27
    .line 28
    invoke-virtual {v0, p1, p2}, Lq0/I;->a(J)Lo0/M;

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_6

    .line 36
    .line 37
    iget v2, p0, Lq0/J;->n:I

    .line 38
    .line 39
    if-eq v2, v3, :cond_3

    .line 40
    .line 41
    iget-boolean v1, v1, Lq0/D;->x:Z

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const-string p1, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    .line 47
    .line 48
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    throw p1

    .line 53
    :cond_3
    :goto_0
    iget-object v0, v0, Lq0/D;->z:Lq0/K;

    .line 54
    .line 55
    iget v1, v0, Lq0/K;->c:I

    .line 56
    .line 57
    invoke-static {v1}, Lm/g;->c(I)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    if-ne v1, v2, :cond_4

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    iget p2, v0, Lq0/K;->c:I

    .line 70
    .line 71
    invoke-static {p2}, LA/m;->q(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    const-string v0, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    .line 76
    .line 77
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_5
    const/4 v2, 0x1

    .line 86
    :goto_1
    iput v2, p0, Lq0/J;->n:I

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_6
    iput v3, p0, Lq0/J;->n:I

    .line 90
    .line 91
    :goto_2
    invoke-virtual {p0, p1, p2}, Lq0/J;->r0(J)Z

    .line 92
    .line 93
    .line 94
    return-object p0
.end method

.method public final c(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/J;->o0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 5
    .line 6
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lo0/D;->c(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final c0(JFLkotlin/jvm/functions/Function1;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lq0/J;->u:Z

    .line 3
    .line 4
    iget-wide v1, p0, Lq0/J;->o:J

    .line 5
    .line 6
    invoke-static {p1, p2, v1, v2}, LL0/h;->a(JJ)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    iget-object v3, p0, Lq0/J;->H:Lq0/K;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-boolean v1, p0, Lq0/J;->G:Z

    .line 16
    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    :cond_0
    iget-boolean v1, v3, Lq0/K;->m:Z

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    iget-boolean v1, v3, Lq0/K;->l:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    iget-boolean v1, p0, Lq0/J;->G:Z

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    :cond_1
    iput-boolean v0, v3, Lq0/K;->e:Z

    .line 32
    .line 33
    iput-boolean v2, p0, Lq0/J;->G:Z

    .line 34
    .line 35
    :cond_2
    invoke-virtual {p0}, Lq0/J;->n0()V

    .line 36
    .line 37
    .line 38
    :cond_3
    iget-object v0, v3, Lq0/K;->a:Lq0/D;

    .line 39
    .line 40
    invoke-static {v0}, Lq0/f;->p(Lq0/D;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_7

    .line 45
    .line 46
    invoke-virtual {v3}, Lq0/K;->a()Lq0/Z;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 51
    .line 52
    iget-object v1, v3, Lq0/K;->a:Lq0/D;

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    iget-object v0, v0, Lq0/N;->l:Lo0/B;

    .line 57
    .line 58
    if-nez v0, :cond_5

    .line 59
    .line 60
    :cond_4
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lr0/w;

    .line 65
    .line 66
    invoke-virtual {v0}, Lr0/w;->getPlacementScope()Lo0/L;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_5
    iget-object v4, v3, Lq0/K;->s:Lq0/I;

    .line 71
    .line 72
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    iget-object v1, v1, Lq0/D;->z:Lq0/K;

    .line 82
    .line 83
    iput v2, v1, Lq0/K;->j:I

    .line 84
    .line 85
    :cond_6
    const v1, 0x7fffffff

    .line 86
    .line 87
    .line 88
    iput v1, v4, Lq0/I;->k:I

    .line 89
    .line 90
    const/16 v1, 0x20

    .line 91
    .line 92
    shr-long v1, p1, v1

    .line 93
    .line 94
    long-to-int v1, v1

    .line 95
    const-wide v5, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    and-long/2addr v5, p1

    .line 101
    long-to-int v2, v5

    .line 102
    invoke-static {v0, v4, v1, v2}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 103
    .line 104
    .line 105
    :cond_7
    iget-object v0, v3, Lq0/K;->s:Lq0/I;

    .line 106
    .line 107
    if-eqz v0, :cond_9

    .line 108
    .line 109
    iget-boolean v0, v0, Lq0/I;->m:Z

    .line 110
    .line 111
    if-eqz v0, :cond_8

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_8
    const-string p1, "Error: Placement happened before lookahead."

    .line 115
    .line 116
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/4 p1, 0x0

    .line 120
    throw p1

    .line 121
    :cond_9
    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lq0/J;->q0(JFLkotlin/jvm/functions/Function1;)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final f()Lq0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lq0/D;->z:Lq0/K;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return-object v0
.end method

.method public final h()V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lq0/J;->y:Z

    .line 3
    .line 4
    iget-object v1, p0, Lq0/J;->v:Lq0/E;

    .line 5
    .line 6
    invoke-virtual {v1}, Lq0/E;->h()V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Lq0/J;->H:Lq0/K;

    .line 10
    .line 11
    iget-boolean v3, v2, Lq0/K;->e:Z

    .line 12
    .line 13
    const/4 v4, 0x3

    .line 14
    const/4 v5, 0x0

    .line 15
    iget-object v6, v2, Lq0/K;->a:Lq0/D;

    .line 16
    .line 17
    if-eqz v3, :cond_5

    .line 18
    .line 19
    invoke-virtual {v6}, Lq0/D;->v()LI/d;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget v7, v3, LI/d;->f:I

    .line 24
    .line 25
    if-lez v7, :cond_5

    .line 26
    .line 27
    iget-object v3, v3, LI/d;->d:[Ljava/lang/Object;

    .line 28
    .line 29
    move v8, v5

    .line 30
    :cond_0
    aget-object v9, v3, v8

    .line 31
    .line 32
    check-cast v9, Lq0/D;

    .line 33
    .line 34
    iget-object v10, v9, Lq0/D;->z:Lq0/K;

    .line 35
    .line 36
    iget-boolean v11, v10, Lq0/K;->d:Z

    .line 37
    .line 38
    if-eqz v11, :cond_4

    .line 39
    .line 40
    iget-object v10, v10, Lq0/K;->r:Lq0/J;

    .line 41
    .line 42
    iget v11, v10, Lq0/J;->n:I

    .line 43
    .line 44
    if-ne v11, v0, :cond_4

    .line 45
    .line 46
    iget-boolean v11, v10, Lq0/J;->l:Z

    .line 47
    .line 48
    if-eqz v11, :cond_1

    .line 49
    .line 50
    iget-wide v10, v10, Lo0/M;->g:J

    .line 51
    .line 52
    new-instance v12, LL0/a;

    .line 53
    .line 54
    invoke-direct {v12, v10, v11}, LL0/a;-><init>(J)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v12, 0x0

    .line 59
    :goto_0
    if-eqz v12, :cond_3

    .line 60
    .line 61
    iget v10, v9, Lq0/D;->H:I

    .line 62
    .line 63
    if-ne v10, v4, :cond_2

    .line 64
    .line 65
    invoke-virtual {v9}, Lq0/D;->f()V

    .line 66
    .line 67
    .line 68
    :cond_2
    iget-object v9, v9, Lq0/D;->z:Lq0/K;

    .line 69
    .line 70
    iget-object v9, v9, Lq0/K;->r:Lq0/J;

    .line 71
    .line 72
    iget-wide v10, v12, LL0/a;->a:J

    .line 73
    .line 74
    invoke-virtual {v9, v10, v11}, Lq0/J;->r0(J)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move v9, v5

    .line 80
    :goto_1
    if-eqz v9, :cond_4

    .line 81
    .line 82
    const/4 v9, 0x7

    .line 83
    invoke-static {v6, v5, v9}, Lq0/D;->R(Lq0/D;ZI)V

    .line 84
    .line 85
    .line 86
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 87
    .line 88
    if-lt v8, v7, :cond_0

    .line 89
    .line 90
    :cond_5
    iget-boolean v0, v2, Lq0/K;->f:Z

    .line 91
    .line 92
    if-nez v0, :cond_6

    .line 93
    .line 94
    invoke-virtual {p0}, Lq0/J;->O()Lq0/t;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-boolean v0, v0, Lq0/N;->k:Z

    .line 99
    .line 100
    if-nez v0, :cond_8

    .line 101
    .line 102
    iget-boolean v0, v2, Lq0/K;->e:Z

    .line 103
    .line 104
    if-eqz v0, :cond_8

    .line 105
    .line 106
    :cond_6
    iput-boolean v5, v2, Lq0/K;->e:Z

    .line 107
    .line 108
    iget v0, v2, Lq0/K;->c:I

    .line 109
    .line 110
    iput v4, v2, Lq0/K;->c:I

    .line 111
    .line 112
    invoke-virtual {v2, v5}, Lq0/K;->e(Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {v6}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    check-cast v3, Lr0/w;

    .line 120
    .line 121
    invoke-virtual {v3}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iget-object v4, v3, Lq0/h0;->e:Lq0/e;

    .line 126
    .line 127
    iget-object v7, p0, Lq0/J;->z:LA/K;

    .line 128
    .line 129
    invoke-virtual {v3, v6, v4, v7}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 130
    .line 131
    .line 132
    iput v0, v2, Lq0/K;->c:I

    .line 133
    .line 134
    invoke-virtual {p0}, Lq0/J;->O()Lq0/t;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iget-boolean v0, v0, Lq0/N;->k:Z

    .line 139
    .line 140
    if-eqz v0, :cond_7

    .line 141
    .line 142
    iget-boolean v0, v2, Lq0/K;->l:Z

    .line 143
    .line 144
    if-eqz v0, :cond_7

    .line 145
    .line 146
    invoke-virtual {p0}, Lq0/J;->requestLayout()V

    .line 147
    .line 148
    .line 149
    :cond_7
    iput-boolean v5, v2, Lq0/K;->f:Z

    .line 150
    .line 151
    :cond_8
    iget-boolean v0, v1, Lq0/E;->b:Z

    .line 152
    .line 153
    if-eqz v0, :cond_9

    .line 154
    .line 155
    invoke-virtual {v1}, Lq0/E;->e()Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_9

    .line 160
    .line 161
    invoke-virtual {v1}, Lq0/E;->g()V

    .line 162
    .line 163
    .line 164
    :cond_9
    iput-boolean v5, p0, Lq0/J;->y:Z

    .line 165
    .line 166
    return-void
.end method

.method public final i()Lq0/E;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/J;->v:Lq0/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k0()Ljava/util/List;
    .locals 9

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    invoke-virtual {v1}, Lq0/D;->Y()V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lq0/J;->x:Z

    .line 9
    .line 10
    iget-object v2, p0, Lq0/J;->w:LI/d;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, LI/d;->f()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget v3, v1, LI/d;->f:I

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    if-lez v3, :cond_3

    .line 29
    .line 30
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 31
    .line 32
    move v5, v4

    .line 33
    :cond_1
    aget-object v6, v1, v5

    .line 34
    .line 35
    check-cast v6, Lq0/D;

    .line 36
    .line 37
    iget v7, v2, LI/d;->f:I

    .line 38
    .line 39
    if-gt v7, v5, :cond_2

    .line 40
    .line 41
    iget-object v6, v6, Lq0/D;->z:Lq0/K;

    .line 42
    .line 43
    iget-object v6, v6, Lq0/K;->r:Lq0/J;

    .line 44
    .line 45
    invoke-virtual {v2, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v6, v6, Lq0/D;->z:Lq0/K;

    .line 50
    .line 51
    iget-object v6, v6, Lq0/K;->r:Lq0/J;

    .line 52
    .line 53
    iget-object v7, v2, LI/d;->d:[Ljava/lang/Object;

    .line 54
    .line 55
    aget-object v8, v7, v5

    .line 56
    .line 57
    aput-object v6, v7, v5

    .line 58
    .line 59
    :goto_0
    add-int/lit8 v5, v5, 0x1

    .line 60
    .line 61
    if-lt v5, v3, :cond_1

    .line 62
    .line 63
    :cond_3
    invoke-virtual {v0}, Lq0/D;->n()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, LI/a;

    .line 68
    .line 69
    iget-object v0, v0, LI/a;->d:LI/d;

    .line 70
    .line 71
    iget v0, v0, LI/d;->f:I

    .line 72
    .line 73
    iget v1, v2, LI/d;->f:I

    .line 74
    .line 75
    invoke-virtual {v2, v0, v1}, LI/d;->o(II)V

    .line 76
    .line 77
    .line 78
    iput-boolean v4, p0, Lq0/J;->x:Z

    .line 79
    .line 80
    invoke-virtual {v2}, LI/d;->f()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lq0/J;->t:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l0()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lq0/J;->t:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lq0/J;->t:Z

    .line 5
    .line 6
    iget-object v2, p0, Lq0/J;->H:Lq0/K;

    .line 7
    .line 8
    iget-object v2, v2, Lq0/K;->a:Lq0/D;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, v2, Lq0/D;->z:Lq0/K;

    .line 13
    .line 14
    iget-boolean v3, v0, Lq0/K;->d:Z

    .line 15
    .line 16
    const/4 v4, 0x6

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-static {v2, v1, v4}, Lq0/D;->R(Lq0/D;ZI)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-boolean v0, v0, Lq0/K;->g:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-static {v2, v1, v4}, Lq0/D;->P(Lq0/D;ZI)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    iget-object v0, v2, Lq0/D;->y:LG/t;

    .line 31
    .line 32
    iget-object v1, v0, LG/t;->d:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Lq0/Z;

    .line 35
    .line 36
    iget-object v0, v0, LG/t;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lq0/t;

    .line 39
    .line 40
    iget-object v0, v0, Lq0/Z;->p:Lq0/Z;

    .line 41
    .line 42
    :goto_1
    invoke-static {v1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_3

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iget-boolean v3, v1, Lq0/Z;->F:Z

    .line 51
    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-virtual {v1}, Lq0/Z;->O0()V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v1, v1, Lq0/Z;->p:Lq0/Z;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-virtual {v2}, Lq0/D;->v()LI/d;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget v1, v0, LI/d;->f:I

    .line 65
    .line 66
    if-lez v1, :cond_6

    .line 67
    .line 68
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    :cond_4
    aget-object v3, v0, v2

    .line 72
    .line 73
    check-cast v3, Lq0/D;

    .line 74
    .line 75
    invoke-virtual {v3}, Lq0/D;->t()I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    const v5, 0x7fffffff

    .line 80
    .line 81
    .line 82
    if-eq v4, v5, :cond_5

    .line 83
    .line 84
    iget-object v4, v3, Lq0/D;->z:Lq0/K;

    .line 85
    .line 86
    iget-object v4, v4, Lq0/K;->r:Lq0/J;

    .line 87
    .line 88
    invoke-virtual {v4}, Lq0/J;->l0()V

    .line 89
    .line 90
    .line 91
    invoke-static {v3}, Lq0/D;->S(Lq0/D;)V

    .line 92
    .line 93
    .line 94
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    if-lt v2, v1, :cond_4

    .line 97
    .line 98
    :cond_6
    return-void
.end method

.method public final m0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lq0/J;->t:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lq0/J;->t:Z

    .line 7
    .line 8
    iget-object v1, p0, Lq0/J;->H:Lq0/K;

    .line 9
    .line 10
    iget-object v2, v1, Lq0/K;->a:Lq0/D;

    .line 11
    .line 12
    iget-object v2, v2, Lq0/D;->y:LG/t;

    .line 13
    .line 14
    iget-object v3, v2, LG/t;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Lq0/Z;

    .line 17
    .line 18
    iget-object v2, v2, LG/t;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lq0/t;

    .line 21
    .line 22
    iget-object v2, v2, Lq0/Z;->p:Lq0/Z;

    .line 23
    .line 24
    :goto_0
    invoke-static {v3, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-object v4, v3, Lq0/Z;->G:Lq0/e0;

    .line 33
    .line 34
    if-eqz v4, :cond_0

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-virtual {v3, v4, v0}, Lq0/Z;->d1(Lkotlin/jvm/functions/Function1;Z)V

    .line 38
    .line 39
    .line 40
    iget-object v4, v3, Lq0/Z;->o:Lq0/D;

    .line 41
    .line 42
    invoke-virtual {v4, v0}, Lq0/D;->Q(Z)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v3, v3, Lq0/Z;->p:Lq0/Z;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v1, v1, Lq0/K;->a:Lq0/D;

    .line 49
    .line 50
    invoke-virtual {v1}, Lq0/D;->v()LI/d;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iget v2, v1, LI/d;->f:I

    .line 55
    .line 56
    if-lez v2, :cond_3

    .line 57
    .line 58
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 59
    .line 60
    :cond_2
    aget-object v3, v1, v0

    .line 61
    .line 62
    check-cast v3, Lq0/D;

    .line 63
    .line 64
    iget-object v3, v3, Lq0/D;->z:Lq0/K;

    .line 65
    .line 66
    iget-object v3, v3, Lq0/K;->r:Lq0/J;

    .line 67
    .line 68
    invoke-virtual {v3}, Lq0/J;->m0()V

    .line 69
    .line 70
    .line 71
    add-int/lit8 v0, v0, 0x1

    .line 72
    .line 73
    if-lt v0, v2, :cond_2

    .line 74
    .line 75
    :cond_3
    return-void
.end method

.method public final n0()V
    .locals 7

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget v1, v0, Lq0/K;->n:I

    .line 4
    .line 5
    if-lez v1, :cond_3

    .line 6
    .line 7
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 8
    .line 9
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, v0, LI/d;->f:I

    .line 14
    .line 15
    if-lez v1, :cond_3

    .line 16
    .line 17
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    move v3, v2

    .line 21
    :cond_0
    aget-object v4, v0, v3

    .line 22
    .line 23
    check-cast v4, Lq0/D;

    .line 24
    .line 25
    iget-object v5, v4, Lq0/D;->z:Lq0/K;

    .line 26
    .line 27
    iget-boolean v6, v5, Lq0/K;->l:Z

    .line 28
    .line 29
    if-nez v6, :cond_1

    .line 30
    .line 31
    iget-boolean v6, v5, Lq0/K;->m:Z

    .line 32
    .line 33
    if-eqz v6, :cond_2

    .line 34
    .line 35
    :cond_1
    iget-boolean v6, v5, Lq0/K;->e:Z

    .line 36
    .line 37
    if-nez v6, :cond_2

    .line 38
    .line 39
    invoke-virtual {v4, v2}, Lq0/D;->Q(Z)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v4, v5, Lq0/K;->r:Lq0/J;

    .line 43
    .line 44
    invoke-virtual {v4}, Lq0/J;->n0()V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    if-lt v3, v1, :cond_0

    .line 50
    .line 51
    :cond_3
    return-void
.end method

.method public final o0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v1, v3, v2}, Lq0/D;->R(Lq0/D;ZI)V

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 11
    .line 12
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    iget v2, v0, Lq0/D;->H:I

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    if-ne v2, v3, :cond_2

    .line 22
    .line 23
    iget-object v2, v1, Lq0/D;->z:Lq0/K;

    .line 24
    .line 25
    iget v2, v2, Lq0/K;->c:I

    .line 26
    .line 27
    invoke-static {v2}, Lm/g;->c(I)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    iget v3, v1, Lq0/D;->H:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v3, 0x1

    .line 40
    :cond_1
    :goto_0
    iput v3, v0, Lq0/D;->H:I

    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final p0()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lq0/J;->B:Z

    .line 3
    .line 4
    iget-object v1, p0, Lq0/J;->H:Lq0/K;

    .line 5
    .line 6
    iget-object v2, v1, Lq0/K;->a:Lq0/D;

    .line 7
    .line 8
    invoke-virtual {v2}, Lq0/D;->s()Lq0/D;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, Lq0/J;->O()Lq0/t;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget v3, v3, Lq0/Z;->A:F

    .line 17
    .line 18
    iget-object v1, v1, Lq0/K;->a:Lq0/D;

    .line 19
    .line 20
    iget-object v1, v1, Lq0/D;->y:LG/t;

    .line 21
    .line 22
    iget-object v4, v1, LG/t;->d:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, Lq0/Z;

    .line 25
    .line 26
    :goto_0
    iget-object v5, v1, LG/t;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v5, Lq0/t;

    .line 29
    .line 30
    if-eq v4, v5, :cond_0

    .line 31
    .line 32
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    .line 33
    .line 34
    invoke-static {v4, v5}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast v4, Lq0/y;

    .line 38
    .line 39
    iget v5, v4, Lq0/Z;->A:F

    .line 40
    .line 41
    add-float/2addr v3, v5

    .line 42
    iget-object v4, v4, Lq0/Z;->p:Lq0/Z;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget v1, p0, Lq0/J;->A:F

    .line 46
    .line 47
    cmpg-float v1, v3, v1

    .line 48
    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iput v3, p0, Lq0/J;->A:F

    .line 53
    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v2}, Lq0/D;->K()V

    .line 57
    .line 58
    .line 59
    :cond_2
    if-eqz v2, :cond_3

    .line 60
    .line 61
    invoke-virtual {v2}, Lq0/D;->y()V

    .line 62
    .line 63
    .line 64
    :cond_3
    :goto_1
    iget-boolean v1, p0, Lq0/J;->t:Z

    .line 65
    .line 66
    const/4 v3, 0x0

    .line 67
    if-nez v1, :cond_5

    .line 68
    .line 69
    if-eqz v2, :cond_4

    .line 70
    .line 71
    invoke-virtual {v2}, Lq0/D;->y()V

    .line 72
    .line 73
    .line 74
    :cond_4
    invoke-virtual {p0}, Lq0/J;->l0()V

    .line 75
    .line 76
    .line 77
    iget-boolean v1, p0, Lq0/J;->i:Z

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    if-eqz v2, :cond_5

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Lq0/D;->Q(Z)V

    .line 84
    .line 85
    .line 86
    :cond_5
    if-eqz v2, :cond_7

    .line 87
    .line 88
    iget-boolean v1, p0, Lq0/J;->i:Z

    .line 89
    .line 90
    if-nez v1, :cond_8

    .line 91
    .line 92
    iget-object v1, v2, Lq0/D;->z:Lq0/K;

    .line 93
    .line 94
    iget v2, v1, Lq0/K;->c:I

    .line 95
    .line 96
    const/4 v3, 0x3

    .line 97
    if-ne v2, v3, :cond_8

    .line 98
    .line 99
    iget v2, p0, Lq0/J;->k:I

    .line 100
    .line 101
    const v3, 0x7fffffff

    .line 102
    .line 103
    .line 104
    if-ne v2, v3, :cond_6

    .line 105
    .line 106
    iget v2, v1, Lq0/K;->k:I

    .line 107
    .line 108
    iput v2, p0, Lq0/J;->k:I

    .line 109
    .line 110
    add-int/2addr v2, v0

    .line 111
    iput v2, v1, Lq0/K;->k:I

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    const-string v0, "Place was called on a node which was placed already"

    .line 115
    .line 116
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/4 v0, 0x0

    .line 120
    throw v0

    .line 121
    :cond_7
    iput v3, p0, Lq0/J;->k:I

    .line 122
    .line 123
    :cond_8
    :goto_2
    invoke-virtual {p0}, Lq0/J;->h()V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    iget-boolean v2, v1, Lq0/D;->G:Z

    .line 6
    .line 7
    if-nez v2, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    iput v2, v0, Lq0/K;->c:I

    .line 11
    .line 12
    iput-wide p1, p0, Lq0/J;->o:J

    .line 13
    .line 14
    iput p3, p0, Lq0/J;->q:F

    .line 15
    .line 16
    iput-object p4, p0, Lq0/J;->p:Lkotlin/jvm/functions/Function1;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iput-boolean v2, p0, Lq0/J;->m:Z

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iput-boolean v2, p0, Lq0/J;->B:Z

    .line 23
    .line 24
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-boolean v3, v0, Lq0/K;->e:Z

    .line 29
    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    iget-boolean v3, p0, Lq0/J;->t:Z

    .line 33
    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-wide v2, v1, Lo0/M;->h:J

    .line 41
    .line 42
    invoke-static {p1, p2, v2, v3}, LL0/h;->c(JJ)J

    .line 43
    .line 44
    .line 45
    move-result-wide p1

    .line 46
    invoke-virtual {v1, p1, p2, p3, p4}, Lq0/Z;->V0(JFLkotlin/jvm/functions/Function1;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lq0/J;->p0()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v3, p0, Lq0/J;->v:Lq0/E;

    .line 54
    .line 55
    iput-boolean v2, v3, Lq0/E;->e:Z

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Lq0/K;->d(Z)V

    .line 58
    .line 59
    .line 60
    iput-object p4, p0, Lq0/J;->C:Lkotlin/jvm/functions/Function1;

    .line 61
    .line 62
    iput-wide p1, p0, Lq0/J;->D:J

    .line 63
    .line 64
    iput p3, p0, Lq0/J;->E:F

    .line 65
    .line 66
    check-cast v1, Lr0/w;

    .line 67
    .line 68
    invoke-virtual {v1}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object p2, p1, Lq0/h0;->f:Lq0/e;

    .line 73
    .line 74
    iget-object p3, v0, Lq0/K;->a:Lq0/D;

    .line 75
    .line 76
    iget-object p4, p0, Lq0/J;->F:LA/g0;

    .line 77
    .line 78
    invoke-virtual {p1, p3, p2, p4}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    const/4 p1, 0x5

    .line 82
    iput p1, v0, Lq0/K;->c:I

    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    const-string p1, "place is called on a deactivated node"

    .line 86
    .line 87
    invoke-static {p1}, LY/h;->H(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const/4 p1, 0x0

    .line 91
    throw p1
.end method

.method public final r0(J)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    iget-boolean v2, v1, Lq0/D;->G:Z

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_a

    .line 9
    .line 10
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, v0, Lq0/K;->a:Lq0/D;

    .line 15
    .line 16
    invoke-virtual {v2}, Lq0/D;->s()Lq0/D;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    iget-boolean v5, v2, Lq0/D;->x:Z

    .line 21
    .line 22
    const/4 v6, 0x1

    .line 23
    const/4 v7, 0x0

    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    iget-boolean v4, v4, Lq0/D;->x:Z

    .line 29
    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v4, v7

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    move v4, v6

    .line 36
    :goto_1
    iput-boolean v4, v2, Lq0/D;->x:Z

    .line 37
    .line 38
    iget-object v4, v2, Lq0/D;->z:Lq0/K;

    .line 39
    .line 40
    iget-boolean v4, v4, Lq0/K;->d:Z

    .line 41
    .line 42
    if-nez v4, :cond_3

    .line 43
    .line 44
    iget-wide v4, p0, Lo0/M;->g:J

    .line 45
    .line 46
    invoke-static {v4, v5, p1, p2}, LL0/a;->b(JJ)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    check-cast v1, Lr0/w;

    .line 54
    .line 55
    invoke-virtual {v1, v2, v7}, Lr0/w;->l(Lq0/D;Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Lq0/D;->T()V

    .line 59
    .line 60
    .line 61
    return v7

    .line 62
    :cond_3
    :goto_2
    iget-object v1, p0, Lq0/J;->v:Lq0/E;

    .line 63
    .line 64
    iput-boolean v7, v1, Lq0/E;->d:Z

    .line 65
    .line 66
    invoke-virtual {v2}, Lq0/D;->v()LI/d;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget v4, v1, LI/d;->f:I

    .line 71
    .line 72
    if-lez v4, :cond_5

    .line 73
    .line 74
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 75
    .line 76
    move v5, v7

    .line 77
    :cond_4
    aget-object v8, v1, v5

    .line 78
    .line 79
    check-cast v8, Lq0/D;

    .line 80
    .line 81
    iget-object v8, v8, Lq0/D;->z:Lq0/K;

    .line 82
    .line 83
    iget-object v8, v8, Lq0/K;->r:Lq0/J;

    .line 84
    .line 85
    iget-object v8, v8, Lq0/J;->v:Lq0/E;

    .line 86
    .line 87
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    add-int/lit8 v5, v5, 0x1

    .line 91
    .line 92
    if-lt v5, v4, :cond_4

    .line 93
    .line 94
    :cond_5
    iput-boolean v6, p0, Lq0/J;->l:Z

    .line 95
    .line 96
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-wide v4, v1, Lo0/M;->f:J

    .line 101
    .line 102
    invoke-virtual {p0, p1, p2}, Lo0/M;->h0(J)V

    .line 103
    .line 104
    .line 105
    iget v1, v0, Lq0/K;->c:I

    .line 106
    .line 107
    const/4 v8, 0x5

    .line 108
    if-ne v1, v8, :cond_9

    .line 109
    .line 110
    iput v6, v0, Lq0/K;->c:I

    .line 111
    .line 112
    iput-boolean v7, v0, Lq0/K;->d:Z

    .line 113
    .line 114
    iput-wide p1, v0, Lq0/K;->t:J

    .line 115
    .line 116
    invoke-static {v2}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Lr0/w;

    .line 121
    .line 122
    invoke-virtual {p1}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget-object p2, p1, Lq0/h0;->c:Lq0/e;

    .line 127
    .line 128
    iget-object v1, v0, Lq0/K;->u:LA/K;

    .line 129
    .line 130
    invoke-virtual {p1, v2, p2, v1}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 131
    .line 132
    .line 133
    iget p1, v0, Lq0/K;->c:I

    .line 134
    .line 135
    if-ne p1, v6, :cond_6

    .line 136
    .line 137
    iput-boolean v6, v0, Lq0/K;->e:Z

    .line 138
    .line 139
    iput-boolean v6, v0, Lq0/K;->f:Z

    .line 140
    .line 141
    iput v8, v0, Lq0/K;->c:I

    .line 142
    .line 143
    :cond_6
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iget-wide p1, p1, Lo0/M;->f:J

    .line 148
    .line 149
    invoke-static {p1, p2, v4, v5}, LL0/j;->a(JJ)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_8

    .line 154
    .line 155
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iget p1, p1, Lo0/M;->d:I

    .line 160
    .line 161
    iget p2, p0, Lo0/M;->d:I

    .line 162
    .line 163
    if-ne p1, p2, :cond_8

    .line 164
    .line 165
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iget p1, p1, Lo0/M;->e:I

    .line 170
    .line 171
    iget p2, p0, Lo0/M;->e:I

    .line 172
    .line 173
    if-eq p1, p2, :cond_7

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_7
    move v6, v7

    .line 177
    :cond_8
    :goto_3
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    iget p1, p1, Lo0/M;->d:I

    .line 182
    .line 183
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    iget p2, p2, Lo0/M;->e:I

    .line 188
    .line 189
    invoke-static {p1, p2}, Li0/c;->c(II)J

    .line 190
    .line 191
    .line 192
    move-result-wide p1

    .line 193
    invoke-virtual {p0, p1, p2}, Lo0/M;->g0(J)V

    .line 194
    .line 195
    .line 196
    return v6

    .line 197
    :cond_9
    const-string p1, "layout state is not idle before measure starts"

    .line 198
    .line 199
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v3

    .line 203
    :cond_a
    const-string p1, "measure is called on a deactivated node"

    .line 204
    .line 205
    invoke-static {p1}, LY/h;->H(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw v3
.end method

.method public final requestLayout()V
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/J;->H:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lq0/D;->Q(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/J;->s:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
