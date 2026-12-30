.class public final Ls/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Ljava/util/List;

.field public final c:LS/c;

.field public final d:LL0/k;

.field public final e:Z

.field public final f:I

.field public final g:J

.field public final h:Ljava/lang/Object;

.field public final i:Ljava/lang/Object;

.field public final j:Landroidx/compose/foundation/lazy/layout/a;

.field public k:I

.field public final l:I

.field public final m:I

.field public final n:I

.field public o:I

.field public final p:[I


# direct methods
.method public constructor <init>(ILjava/util/List;LS/c;LS/h;LL0/k;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/a;J)V
    .locals 9

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    move v2, p1

    .line 7
    iput v2, v0, Ls/m;->a:I

    .line 8
    .line 9
    iput-object v1, v0, Ls/m;->b:Ljava/util/List;

    .line 10
    .line 11
    move-object v2, p3

    .line 12
    iput-object v2, v0, Ls/m;->c:LS/c;

    .line 13
    .line 14
    move-object v2, p5

    .line 15
    iput-object v2, v0, Ls/m;->d:LL0/k;

    .line 16
    .line 17
    move v2, p6

    .line 18
    iput-boolean v2, v0, Ls/m;->e:Z

    .line 19
    .line 20
    move/from16 v2, p9

    .line 21
    .line 22
    iput v2, v0, Ls/m;->f:I

    .line 23
    .line 24
    move-wide/from16 v2, p10

    .line 25
    .line 26
    iput-wide v2, v0, Ls/m;->g:J

    .line 27
    .line 28
    move-object/from16 v2, p12

    .line 29
    .line 30
    iput-object v2, v0, Ls/m;->h:Ljava/lang/Object;

    .line 31
    .line 32
    move-object/from16 v2, p13

    .line 33
    .line 34
    iput-object v2, v0, Ls/m;->i:Ljava/lang/Object;

    .line 35
    .line 36
    move-object/from16 v2, p14

    .line 37
    .line 38
    iput-object v2, v0, Ls/m;->j:Landroidx/compose/foundation/lazy/layout/a;

    .line 39
    .line 40
    const/high16 v2, -0x80000000

    .line 41
    .line 42
    iput v2, v0, Ls/m;->o:I

    .line 43
    .line 44
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x0

    .line 49
    move v4, v3

    .line 50
    move v5, v4

    .line 51
    move v6, v5

    .line 52
    :goto_0
    if-ge v4, v2, :cond_0

    .line 53
    .line 54
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Lo0/M;

    .line 59
    .line 60
    iget v8, v7, Lo0/M;->e:I

    .line 61
    .line 62
    add-int/2addr v5, v8

    .line 63
    iget v7, v7, Lo0/M;->d:I

    .line 64
    .line 65
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    add-int/lit8 v4, v4, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iput v5, v0, Ls/m;->l:I

    .line 73
    .line 74
    iget v1, v0, Ls/m;->f:I

    .line 75
    .line 76
    add-int/2addr v5, v1

    .line 77
    if-gez v5, :cond_1

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    move v3, v5

    .line 81
    :goto_1
    iput v3, v0, Ls/m;->m:I

    .line 82
    .line 83
    iput v6, v0, Ls/m;->n:I

    .line 84
    .line 85
    iget-object v1, v0, Ls/m;->b:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    mul-int/lit8 v1, v1, 0x2

    .line 92
    .line 93
    new-array v1, v1, [I

    .line 94
    .line 95
    iput-object v1, v0, Ls/m;->p:[I

    .line 96
    .line 97
    return-void
.end method


# virtual methods
.method public final a(I)J
    .locals 2

    .line 1
    mul-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Ls/m;->p:[I

    .line 4
    .line 5
    aget v1, v0, p1

    .line 6
    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    aget p1, v0, p1

    .line 10
    .line 11
    invoke-static {v1, p1}, La/a;->d(II)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public final b(Lo0/L;)V
    .locals 9

    .line 1
    iget v0, p0, Ls/m;->o:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Ls/m;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    .line 16
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Lo0/M;

    .line 21
    .line 22
    iget v4, v3, Lo0/M;->e:I

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Ls/m;->a(I)J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    iget-object v6, p0, Ls/m;->h:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v7, p0, Ls/m;->j:Landroidx/compose/foundation/lazy/layout/a;

    .line 31
    .line 32
    iget-object v7, v7, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 33
    .line 34
    invoke-virtual {v7, v6}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    invoke-static {v6}, LA/m;->m(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-boolean v6, p0, Ls/m;->e:Z

    .line 42
    .line 43
    if-eqz v6, :cond_0

    .line 44
    .line 45
    const/16 v6, 0x20

    .line 46
    .line 47
    shr-long v6, v4, v6

    .line 48
    .line 49
    long-to-int v6, v6

    .line 50
    const-wide v7, 0xffffffffL

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    and-long/2addr v4, v7

    .line 56
    long-to-int v4, v4

    .line 57
    iget v5, p0, Ls/m;->o:I

    .line 58
    .line 59
    sub-int/2addr v5, v4

    .line 60
    iget v4, v3, Lo0/M;->e:I

    .line 61
    .line 62
    sub-int/2addr v5, v4

    .line 63
    invoke-static {v6, v5}, La/a;->d(II)J

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    :cond_0
    iget-wide v6, p0, Ls/m;->g:J

    .line 68
    .line 69
    invoke-static {v4, v5, v6, v7}, LL0/h;->c(JJ)J

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    sget-object v6, Lo0/N;->f:Lo0/N;

    .line 74
    .line 75
    sget v7, Lo0/O;->b:I

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-static {p1, v3}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 81
    .line 82
    .line 83
    iget-wide v7, v3, Lo0/M;->h:J

    .line 84
    .line 85
    invoke-static {v4, v5, v7, v8}, LL0/h;->c(JJ)J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    const/4 v7, 0x0

    .line 90
    invoke-virtual {v3, v4, v5, v7, v6}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    return-void

    .line 97
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 98
    .line 99
    const-string v0, "position() should be called first"

    .line 100
    .line 101
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p1
.end method

.method public final c(III)V
    .locals 7

    .line 1
    iput p1, p0, Ls/m;->k:I

    .line 2
    .line 3
    iput p3, p0, Ls/m;->o:I

    .line 4
    .line 5
    iget-object p3, p0, Ls/m;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lo0/M;

    .line 19
    .line 20
    mul-int/lit8 v3, v1, 0x2

    .line 21
    .line 22
    iget-object v4, p0, Ls/m;->c:LS/c;

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    iget v5, v2, Lo0/M;->d:I

    .line 27
    .line 28
    iget-object v6, p0, Ls/m;->d:LL0/k;

    .line 29
    .line 30
    invoke-interface {v4, v5, p2, v6}, LS/c;->a(IILL0/k;)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    iget-object v5, p0, Ls/m;->p:[I

    .line 35
    .line 36
    aput v4, v5, v3

    .line 37
    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    aput p1, v5, v3

    .line 41
    .line 42
    iget v2, v2, Lo0/M;->e:I

    .line 43
    .line 44
    add-int/2addr p1, v2

    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string p2, "null horizontalAlignment when isVertical == true"

    .line 51
    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_1
    return-void
.end method
