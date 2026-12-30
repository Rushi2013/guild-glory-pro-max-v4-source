.class public abstract Lq0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lq0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq0/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq0/d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq0/f;->a:Lq0/d;

    .line 8
    .line 9
    return-void
.end method

.method public static final a(FZ)J
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long v0, p0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-wide/16 p0, 0x1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-wide/16 p0, 0x0

    .line 12
    .line 13
    :goto_0
    const/16 v2, 0x20

    .line 14
    .line 15
    shl-long/2addr v0, v2

    .line 16
    const-wide v2, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p0, v2

    .line 22
    or-long/2addr p0, v0

    .line 23
    return-wide p0
.end method

.method public static final b(LI/d;LS/p;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lq0/D;->v()LI/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget v0, p1, LI/d;->f:I

    .line 10
    .line 11
    if-lez v0, :cond_1

    .line 12
    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 14
    .line 15
    iget-object p1, p1, LI/d;->d:[Ljava/lang/Object;

    .line 16
    .line 17
    :cond_0
    aget-object v1, p1, v0

    .line 18
    .line 19
    check-cast v1, Lq0/D;

    .line 20
    .line 21
    iget-object v1, v1, Lq0/D;->y:LG/t;

    .line 22
    .line 23
    iget-object v1, v1, LG/t;->f:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, LS/p;

    .line 26
    .line 27
    invoke-virtual {p0, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, v0, -0x1

    .line 31
    .line 32
    if-gez v0, :cond_0

    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public static final c(Lq0/N;Lo0/l;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lq0/N;->n0()Lq0/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Lq0/N;->r0()Lo0/F;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Lo0/F;->i()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/high16 v2, -0x80000000

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/N;->r0()Lo0/F;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Lo0/F;->i()Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Ljava/lang/Integer;

    .line 36
    .line 37
    if-eqz p0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {v0, p1}, Lq0/N;->m0(Lo0/l;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-ne v1, v2, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v2, 0x1

    .line 52
    iput-boolean v2, v0, Lq0/N;->j:Z

    .line 53
    .line 54
    iput-boolean v2, p0, Lq0/N;->k:Z

    .line 55
    .line 56
    invoke-virtual {p0}, Lq0/N;->v0()V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    iput-boolean v2, v0, Lq0/N;->j:Z

    .line 61
    .line 62
    iput-boolean v2, p0, Lq0/N;->k:Z

    .line 63
    .line 64
    instance-of p0, p1, Lo0/l;

    .line 65
    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Lq0/N;->t0()J

    .line 69
    .line 70
    .line 71
    move-result-wide p0

    .line 72
    const-wide v2, 0xffffffffL

    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    and-long/2addr p0, v2

    .line 78
    :goto_0
    long-to-int p0, p0

    .line 79
    add-int/2addr v1, p0

    .line 80
    move v2, v1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-virtual {v0}, Lq0/N;->t0()J

    .line 83
    .line 84
    .line 85
    move-result-wide p0

    .line 86
    const/16 v0, 0x20

    .line 87
    .line 88
    shr-long/2addr p0, v0

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    :goto_1
    return v2

    .line 91
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v0, "Child of "

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p0, " cannot be null when calculating alignment line"

    .line 102
    .line 103
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const/4 p0, 0x0

    .line 114
    throw p0
.end method

.method public static final d(Lq0/c;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lq0/D;->y:LG/t;

    .line 6
    .line 7
    iget-object p0, p0, LG/t;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lq0/n0;

    .line 10
    .line 11
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode"

    .line 12
    .line 13
    invoke-static {p0, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p0, p0, Lq0/n0;->q:Z

    .line 17
    .line 18
    return p0
.end method

.method public static final e(Lq0/l;I)LS/p;
    .locals 3

    .line 1
    check-cast p0, LS/p;

    .line 2
    .line 3
    iget-object p0, p0, LS/p;->d:LS/p;

    .line 4
    .line 5
    iget-object p0, p0, LS/p;->i:LS/p;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget v1, p0, LS/p;->g:I

    .line 12
    .line 13
    and-int/2addr v1, p1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    if-eqz p0, :cond_4

    .line 18
    .line 19
    iget v1, p0, LS/p;->f:I

    .line 20
    .line 21
    and-int/lit8 v2, v1, 0x2

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    and-int/2addr v1, p1

    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    move-object v0, p0

    .line 30
    goto :goto_1

    .line 31
    :cond_3
    iget-object p0, p0, LS/p;->i:LS/p;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_4
    :goto_1
    return-object v0
.end method

.method public static final f(LI/d;)LS/p;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, LI/d;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, LI/d;->f:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LI/d;->n(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LS/p;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 22
    :goto_1
    return-object p0
.end method

.method public static final g(LS/p;)Lq0/w;
    .locals 2

    .line 1
    iget v0, p0, LS/p;->f:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    instance-of v0, p0, Lq0/w;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p0, Lq0/w;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    instance-of v0, p0, Lq0/m;

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    check-cast p0, Lq0/m;

    .line 20
    .line 21
    iget-object p0, p0, Lq0/m;->r:LS/p;

    .line 22
    .line 23
    :goto_0
    if-eqz p0, :cond_3

    .line 24
    .line 25
    instance-of v0, p0, Lq0/w;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    check-cast p0, Lq0/w;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    instance-of v0, p0, Lq0/m;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget v0, p0, LS/p;->f:I

    .line 37
    .line 38
    and-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    check-cast p0, Lq0/m;

    .line 43
    .line 44
    iget-object p0, p0, Lq0/m;->r:LS/p;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object p0, p0, LS/p;->i:LS/p;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    return-object v1
.end method

.method public static final h(JJ)I
    .locals 5

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long v2, p0, v0

    .line 7
    .line 8
    long-to-int v2, v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    move v2, v4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v2, v3

    .line 16
    :goto_0
    and-long/2addr v0, p2

    .line 17
    long-to-int v0, v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    move v3, v4

    .line 21
    :cond_1
    if-eq v2, v3, :cond_3

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    const/4 v4, -0x1

    .line 26
    :cond_2
    return v4

    .line 27
    :cond_3
    const/16 v0, 0x20

    .line 28
    .line 29
    shr-long/2addr p0, v0

    .line 30
    long-to-int p0, p0

    .line 31
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    shr-long p1, p2, v0

    .line 36
    .line 37
    long-to-int p1, p1

    .line 38
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    sub-float/2addr p0, p1

    .line 43
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    float-to-int p0, p0

    .line 48
    return p0
.end method

.method public static final i(Lq0/k;LG/p0;)Ljava/lang/Object;
    .locals 1

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v0, v0, LS/p;->p:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object p0, p0, Lq0/D;->w:LG/w;

    .line 15
    .line 16
    check-cast p0, LO/r;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p1}, LG/d;->K(LG/n0;LG/p0;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    const-string p0, "Cannot read CompositionLocal because the Modifier node is not currently attached."

    .line 27
    .line 28
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    throw p0
.end method

.method public static final j(Lq0/l;Ljava/lang/Object;)Lq0/p0;
    .locals 9

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v1, v0, LS/p;->p:Z

    .line 7
    .line 8
    if-eqz v1, :cond_b

    .line 9
    .line 10
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 11
    .line 12
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    const/4 v1, 0x0

    .line 17
    if-eqz p0, :cond_a

    .line 18
    .line 19
    iget-object v2, p0, Lq0/D;->y:LG/t;

    .line 20
    .line 21
    iget-object v2, v2, LG/t;->f:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, LS/p;

    .line 24
    .line 25
    iget v2, v2, LS/p;->g:I

    .line 26
    .line 27
    const/high16 v3, 0x40000

    .line 28
    .line 29
    and-int/2addr v2, v3

    .line 30
    if-eqz v2, :cond_8

    .line 31
    .line 32
    :goto_1
    if-eqz v0, :cond_8

    .line 33
    .line 34
    iget v2, v0, LS/p;->f:I

    .line 35
    .line 36
    and-int/2addr v2, v3

    .line 37
    if-eqz v2, :cond_7

    .line 38
    .line 39
    move-object v2, v0

    .line 40
    move-object v4, v1

    .line 41
    :goto_2
    if-eqz v2, :cond_7

    .line 42
    .line 43
    instance-of v5, v2, Lq0/p0;

    .line 44
    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    check-cast v2, Lq0/p0;

    .line 48
    .line 49
    invoke-interface {v2}, Lq0/p0;->t()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {p1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_6

    .line 58
    .line 59
    return-object v2

    .line 60
    :cond_0
    iget v5, v2, LS/p;->f:I

    .line 61
    .line 62
    and-int/2addr v5, v3

    .line 63
    if-eqz v5, :cond_6

    .line 64
    .line 65
    instance-of v5, v2, Lq0/m;

    .line 66
    .line 67
    if-eqz v5, :cond_6

    .line 68
    .line 69
    move-object v5, v2

    .line 70
    check-cast v5, Lq0/m;

    .line 71
    .line 72
    iget-object v5, v5, Lq0/m;->r:LS/p;

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    :goto_3
    const/4 v7, 0x1

    .line 76
    if-eqz v5, :cond_5

    .line 77
    .line 78
    iget v8, v5, LS/p;->f:I

    .line 79
    .line 80
    and-int/2addr v8, v3

    .line 81
    if-eqz v8, :cond_4

    .line 82
    .line 83
    add-int/lit8 v6, v6, 0x1

    .line 84
    .line 85
    if-ne v6, v7, :cond_1

    .line 86
    .line 87
    move-object v2, v5

    .line 88
    goto :goto_4

    .line 89
    :cond_1
    if-nez v4, :cond_2

    .line 90
    .line 91
    new-instance v4, LI/d;

    .line 92
    .line 93
    const/16 v7, 0x10

    .line 94
    .line 95
    new-array v7, v7, [LS/p;

    .line 96
    .line 97
    invoke-direct {v4, v7}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    if-eqz v2, :cond_3

    .line 101
    .line 102
    invoke-virtual {v4, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    move-object v2, v1

    .line 106
    :cond_3
    invoke-virtual {v4, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    :goto_4
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    if-ne v6, v7, :cond_6

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_6
    invoke-static {v4}, Lq0/f;->f(LI/d;)LS/p;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    goto :goto_2

    .line 120
    :cond_7
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_8
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    if-eqz p0, :cond_9

    .line 128
    .line 129
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 130
    .line 131
    if-eqz v0, :cond_9

    .line 132
    .line 133
    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lq0/n0;

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_9
    move-object v0, v1

    .line 139
    goto :goto_0

    .line 140
    :cond_a
    return-object v1

    .line 141
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 142
    .line 143
    const-string p1, "visitAncestors called on an unattached node"

    .line 144
    .line 145
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p0
.end method

.method public static final k(Lq0/p0;)Lq0/p0;
    .locals 10

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v1, v0, LS/p;->p:Z

    .line 7
    .line 8
    if-eqz v1, :cond_b

    .line 9
    .line 10
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 11
    .line 12
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_a

    .line 18
    .line 19
    iget-object v3, v1, Lq0/D;->y:LG/t;

    .line 20
    .line 21
    iget-object v3, v3, LG/t;->f:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v3, LS/p;

    .line 24
    .line 25
    iget v3, v3, LS/p;->g:I

    .line 26
    .line 27
    const/high16 v4, 0x40000

    .line 28
    .line 29
    and-int/2addr v3, v4

    .line 30
    if-eqz v3, :cond_8

    .line 31
    .line 32
    :goto_1
    if-eqz v0, :cond_8

    .line 33
    .line 34
    iget v3, v0, LS/p;->f:I

    .line 35
    .line 36
    and-int/2addr v3, v4

    .line 37
    if-eqz v3, :cond_7

    .line 38
    .line 39
    move-object v3, v0

    .line 40
    move-object v5, v2

    .line 41
    :goto_2
    if-eqz v3, :cond_7

    .line 42
    .line 43
    instance-of v6, v3, Lq0/p0;

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    check-cast v3, Lq0/p0;

    .line 48
    .line 49
    invoke-interface {p0}, Lq0/p0;->t()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-interface {v3}, Lq0/p0;->t()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-static {v6, v7}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    invoke-static {p0, v3}, LS/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-eqz v6, :cond_6

    .line 68
    .line 69
    return-object v3

    .line 70
    :cond_0
    iget v6, v3, LS/p;->f:I

    .line 71
    .line 72
    and-int/2addr v6, v4

    .line 73
    if-eqz v6, :cond_6

    .line 74
    .line 75
    instance-of v6, v3, Lq0/m;

    .line 76
    .line 77
    if-eqz v6, :cond_6

    .line 78
    .line 79
    move-object v6, v3

    .line 80
    check-cast v6, Lq0/m;

    .line 81
    .line 82
    iget-object v6, v6, Lq0/m;->r:LS/p;

    .line 83
    .line 84
    const/4 v7, 0x0

    .line 85
    :goto_3
    const/4 v8, 0x1

    .line 86
    if-eqz v6, :cond_5

    .line 87
    .line 88
    iget v9, v6, LS/p;->f:I

    .line 89
    .line 90
    and-int/2addr v9, v4

    .line 91
    if-eqz v9, :cond_4

    .line 92
    .line 93
    add-int/lit8 v7, v7, 0x1

    .line 94
    .line 95
    if-ne v7, v8, :cond_1

    .line 96
    .line 97
    move-object v3, v6

    .line 98
    goto :goto_4

    .line 99
    :cond_1
    if-nez v5, :cond_2

    .line 100
    .line 101
    new-instance v5, LI/d;

    .line 102
    .line 103
    const/16 v8, 0x10

    .line 104
    .line 105
    new-array v8, v8, [LS/p;

    .line 106
    .line 107
    invoke-direct {v5, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    if-eqz v3, :cond_3

    .line 111
    .line 112
    invoke-virtual {v5, v3}, LI/d;->b(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    move-object v3, v2

    .line 116
    :cond_3
    invoke-virtual {v5, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_4
    :goto_4
    iget-object v6, v6, LS/p;->i:LS/p;

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_5
    if-ne v7, v8, :cond_6

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_6
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    goto :goto_2

    .line 130
    :cond_7
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_8
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-eqz v1, :cond_9

    .line 138
    .line 139
    iget-object v0, v1, Lq0/D;->y:LG/t;

    .line 140
    .line 141
    if-eqz v0, :cond_9

    .line 142
    .line 143
    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, Lq0/n0;

    .line 146
    .line 147
    goto/16 :goto_0

    .line 148
    .line 149
    :cond_9
    move-object v0, v2

    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_a
    return-object v2

    .line 153
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    const-string v0, "visitAncestors called on an unattached node"

    .line 156
    .line 157
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw p0
.end method

.method public static final l([I)I
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    aget v0, p0, v0

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aget v1, p0, v1

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    const/4 v1, 0x3

    .line 9
    aget v1, p0, v1

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aget p0, p0, v2

    .line 13
    .line 14
    sub-int/2addr v1, p0

    .line 15
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final m(Lq0/o;)V
    .locals 1

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v0, v0, LS/p;->p:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {p0, v0}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lq0/Z;->O0()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static final n(Lq0/w;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lq0/D;->A()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final o(Lq0/m0;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lq0/D;->B()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final p(Lq0/D;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->f:Lq0/D;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lq0/D;->f:Lq0/D;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, Lq0/D;->z:Lq0/K;

    .line 18
    .line 19
    iget-boolean p0, p0, Lq0/K;->b:Z

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    :cond_1
    const/4 p0, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    const/4 p0, 0x0

    .line 26
    :goto_1
    return p0
.end method

.method public static final q(LS/p;Lkotlin/jvm/functions/Function0;)V
    .locals 2

    .line 1
    iget-object v0, p0, LS/p;->j:Lq0/c0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lq0/c0;

    .line 6
    .line 7
    move-object v1, p0

    .line 8
    check-cast v1, Lq0/b0;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lq0/c0;-><init>(Lq0/b0;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LS/p;->j:Lq0/c0;

    .line 14
    .line 15
    :cond_0
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lr0/w;

    .line 20
    .line 21
    invoke-virtual {p0}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v1, Lq0/e;->j:Lq0/e;

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1, p1}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static final r(Lq0/l;I)Lq0/Z;
    .locals 2

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-object v0, v0, LS/p;->k:Lq0/Z;

    .line 7
    .line 8
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lq0/Z;->I0()LS/p;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eq v1, p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p1}, Lq0/a0;->h(I)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    iget-object v0, v0, Lq0/Z;->p:Lq0/Z;

    .line 25
    .line 26
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static final s(Lq0/l;)Lq0/Z;
    .locals 2

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v0, v0, LS/p;->p:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-static {p0, v0}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-boolean v0, v0, LS/p;->p:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    const-string p0, "LayoutCoordinates is not attached."

    .line 26
    .line 27
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v1

    .line 31
    :cond_1
    const-string p0, "Cannot get LayoutCoordinates, Modifier.Node is not attached."

    .line 32
    .line 33
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v1
.end method

.method public static final t(Lq0/l;)Lq0/D;
    .locals 0

    .line 1
    check-cast p0, LS/p;

    .line 2
    .line 3
    iget-object p0, p0, LS/p;->d:LS/p;

    .line 4
    .line 5
    iget-object p0, p0, LS/p;->k:Lq0/Z;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lq0/Z;->o:Lq0/D;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "Cannot obtain node coordinator. Is the Modifier.Node attached?"

    .line 13
    .line 14
    invoke-static {p0}, LY/h;->J(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static final u(Lq0/l;)Lq0/f0;
    .locals 0

    .line 1
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lq0/D;->l:Lr0/w;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "This node does not have an owner."

    .line 11
    .line 12
    invoke-static {p0}, LY/h;->J(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    throw p0
.end method

.method public static final v(Lq0/l;)Landroid/view/View;
    .locals 1

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v0, v0, LS/p;->p:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Landroid/view/View;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    const-string p0, "Cannot get View because the Modifier node is not currently attached."

    .line 22
    .line 23
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    throw p0
.end method

.method public static final w(Lk0/m;Lkotlin/jvm/functions/Function1;)V
    .locals 11

    .line 1
    iget-object v0, p0, LS/p;->d:LS/p;

    .line 2
    .line 3
    iget-boolean v1, v0, LS/p;->p:Z

    .line 4
    .line 5
    if-eqz v1, :cond_e

    .line 6
    .line 7
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 8
    .line 9
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :goto_0
    if-eqz v1, :cond_d

    .line 14
    .line 15
    iget-object v2, v1, Lq0/D;->y:LG/t;

    .line 16
    .line 17
    iget-object v2, v2, LG/t;->f:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, LS/p;

    .line 20
    .line 21
    iget v2, v2, LS/p;->g:I

    .line 22
    .line 23
    const/high16 v3, 0x40000

    .line 24
    .line 25
    and-int/2addr v2, v3

    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v2, :cond_b

    .line 28
    .line 29
    :goto_1
    if-eqz v0, :cond_b

    .line 30
    .line 31
    iget v2, v0, LS/p;->f:I

    .line 32
    .line 33
    and-int/2addr v2, v3

    .line 34
    if-eqz v2, :cond_a

    .line 35
    .line 36
    move-object v2, v0

    .line 37
    move-object v5, v4

    .line 38
    :goto_2
    if-eqz v2, :cond_a

    .line 39
    .line 40
    instance-of v6, v2, Lq0/p0;

    .line 41
    .line 42
    const/4 v7, 0x1

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    check-cast v2, Lq0/p0;

    .line 46
    .line 47
    invoke-interface {v2}, Lq0/p0;->t()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    const-string v8, "androidx.compose.ui.input.pointer.PointerHoverIcon"

    .line 52
    .line 53
    invoke-virtual {v8, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_0

    .line 58
    .line 59
    invoke-static {p0, v2}, LS/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_0

    .line 64
    .line 65
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    :cond_0
    if-nez v7, :cond_9

    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    iget v6, v2, LS/p;->f:I

    .line 79
    .line 80
    and-int/2addr v6, v3

    .line 81
    const/4 v8, 0x0

    .line 82
    if-eqz v6, :cond_2

    .line 83
    .line 84
    move v6, v7

    .line 85
    goto :goto_3

    .line 86
    :cond_2
    move v6, v8

    .line 87
    :goto_3
    if-eqz v6, :cond_9

    .line 88
    .line 89
    instance-of v6, v2, Lq0/m;

    .line 90
    .line 91
    if-eqz v6, :cond_9

    .line 92
    .line 93
    move-object v6, v2

    .line 94
    check-cast v6, Lq0/m;

    .line 95
    .line 96
    iget-object v6, v6, Lq0/m;->r:LS/p;

    .line 97
    .line 98
    move v9, v8

    .line 99
    :goto_4
    if-eqz v6, :cond_8

    .line 100
    .line 101
    iget v10, v6, LS/p;->f:I

    .line 102
    .line 103
    and-int/2addr v10, v3

    .line 104
    if-eqz v10, :cond_3

    .line 105
    .line 106
    move v10, v7

    .line 107
    goto :goto_5

    .line 108
    :cond_3
    move v10, v8

    .line 109
    :goto_5
    if-eqz v10, :cond_7

    .line 110
    .line 111
    add-int/lit8 v9, v9, 0x1

    .line 112
    .line 113
    if-ne v9, v7, :cond_4

    .line 114
    .line 115
    move-object v2, v6

    .line 116
    goto :goto_6

    .line 117
    :cond_4
    if-nez v5, :cond_5

    .line 118
    .line 119
    new-instance v5, LI/d;

    .line 120
    .line 121
    const/16 v10, 0x10

    .line 122
    .line 123
    new-array v10, v10, [LS/p;

    .line 124
    .line 125
    invoke-direct {v5, v10}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_5
    if-eqz v2, :cond_6

    .line 129
    .line 130
    invoke-virtual {v5, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    move-object v2, v4

    .line 134
    :cond_6
    invoke-virtual {v5, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_6
    iget-object v6, v6, LS/p;->i:LS/p;

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_8
    if-ne v9, v7, :cond_9

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_9
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    goto :goto_2

    .line 148
    :cond_a
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_b
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    if-eqz v1, :cond_c

    .line 156
    .line 157
    iget-object v0, v1, Lq0/D;->y:LG/t;

    .line 158
    .line 159
    if-eqz v0, :cond_c

    .line 160
    .line 161
    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v0, Lq0/n0;

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_c
    move-object v0, v4

    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_d
    return-void

    .line 171
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    const-string p1, "visitAncestors called on an unattached node"

    .line 174
    .line 175
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p0
.end method

.method public static final x(Lq0/p0;Lkotlin/jvm/functions/Function1;)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v1, v0, LS/p;->p:Z

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_e

    .line 10
    .line 11
    new-instance v1, LI/d;

    .line 12
    .line 13
    const/16 v3, 0x10

    .line 14
    .line 15
    new-array v4, v3, [LS/p;

    .line 16
    .line 17
    invoke-direct {v1, v4}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v4, v0, LS/p;->i:LS/p;

    .line 21
    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    invoke-static {v1, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v1, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    invoke-virtual {v1}, LI/d;->l()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_d

    .line 36
    .line 37
    iget v0, v1, LI/d;->f:I

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    sub-int/2addr v0, v4

    .line 41
    invoke-virtual {v1, v0}, LI/d;->n(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, LS/p;

    .line 46
    .line 47
    iget v5, v0, LS/p;->g:I

    .line 48
    .line 49
    const/high16 v6, 0x40000

    .line 50
    .line 51
    and-int/2addr v5, v6

    .line 52
    if-eqz v5, :cond_c

    .line 53
    .line 54
    move-object v5, v0

    .line 55
    :goto_1
    if-eqz v5, :cond_c

    .line 56
    .line 57
    iget v7, v5, LS/p;->f:I

    .line 58
    .line 59
    and-int/2addr v7, v6

    .line 60
    if-eqz v7, :cond_b

    .line 61
    .line 62
    move-object v8, v2

    .line 63
    move-object v7, v5

    .line 64
    :goto_2
    if-eqz v7, :cond_b

    .line 65
    .line 66
    instance-of v9, v7, Lq0/p0;

    .line 67
    .line 68
    if-eqz v9, :cond_4

    .line 69
    .line 70
    check-cast v7, Lq0/p0;

    .line 71
    .line 72
    invoke-interface {p0}, Lq0/p0;->t()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-interface {v7}, Lq0/p0;->t()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    invoke-static {v9, v10}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_2

    .line 85
    .line 86
    invoke-static {p0, v7}, LS/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_2

    .line 91
    .line 92
    invoke-interface {p1, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    check-cast v7, Lq0/o0;

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_2
    sget-object v7, Lq0/o0;->d:Lq0/o0;

    .line 100
    .line 101
    :goto_3
    sget-object v9, Lq0/o0;->f:Lq0/o0;

    .line 102
    .line 103
    if-ne v7, v9, :cond_3

    .line 104
    .line 105
    return-void

    .line 106
    :cond_3
    sget-object v9, Lq0/o0;->e:Lq0/o0;

    .line 107
    .line 108
    if-eq v7, v9, :cond_1

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_4
    iget v9, v7, LS/p;->f:I

    .line 112
    .line 113
    and-int/2addr v9, v6

    .line 114
    if-eqz v9, :cond_a

    .line 115
    .line 116
    instance-of v9, v7, Lq0/m;

    .line 117
    .line 118
    if-eqz v9, :cond_a

    .line 119
    .line 120
    move-object v9, v7

    .line 121
    check-cast v9, Lq0/m;

    .line 122
    .line 123
    iget-object v9, v9, Lq0/m;->r:LS/p;

    .line 124
    .line 125
    const/4 v10, 0x0

    .line 126
    :goto_4
    if-eqz v9, :cond_9

    .line 127
    .line 128
    iget v11, v9, LS/p;->f:I

    .line 129
    .line 130
    and-int/2addr v11, v6

    .line 131
    if-eqz v11, :cond_8

    .line 132
    .line 133
    add-int/lit8 v10, v10, 0x1

    .line 134
    .line 135
    if-ne v10, v4, :cond_5

    .line 136
    .line 137
    move-object v7, v9

    .line 138
    goto :goto_5

    .line 139
    :cond_5
    if-nez v8, :cond_6

    .line 140
    .line 141
    new-instance v8, LI/d;

    .line 142
    .line 143
    new-array v11, v3, [LS/p;

    .line 144
    .line 145
    invoke-direct {v8, v11}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_6
    if-eqz v7, :cond_7

    .line 149
    .line 150
    invoke-virtual {v8, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    move-object v7, v2

    .line 154
    :cond_7
    invoke-virtual {v8, v9}, LI/d;->b(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_8
    :goto_5
    iget-object v9, v9, LS/p;->i:LS/p;

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_9
    if-ne v10, v4, :cond_a

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_a
    :goto_6
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    goto :goto_2

    .line 168
    :cond_b
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_c
    invoke-static {v1, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 172
    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :cond_d
    return-void

    .line 177
    :cond_e
    const-string p0, "visitSubtreeIf called on an unattached node"

    .line 178
    .line 179
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw v2
.end method
