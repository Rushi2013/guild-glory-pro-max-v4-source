.class public final LG/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/q;


# instance fields
.field public final d:LG/r;

.field public final e:LF0/n;

.field public final f:Ljava/util/concurrent/atomic/AtomicReference;

.field public final g:Ljava/lang/Object;

.field public final h:Lj/B;

.field public final i:LG/F0;

.field public final j:LA/Z;

.field public final k:Lj/C;

.field public final l:Lj/C;

.field public final m:LA/Z;

.field public final n:LH/a;

.field public final o:LH/a;

.field public final p:LA/Z;

.field public q:LA/Z;

.field public r:Z

.field public final s:LG/x;

.field public final t:LG/p;

.field public u:Z


# direct methods
.method public constructor <init>(LG/r;LF0/n;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/u;->d:LG/r;

    .line 5
    .line 6
    iput-object p2, p0, LG/u;->e:LF0/n;

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 22
    .line 23
    new-instance v0, Lj/C;

    .line 24
    .line 25
    invoke-direct {v0}, Lj/C;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v5, Lj/B;

    .line 29
    .line 30
    invoke-direct {v5, v0}, Lj/B;-><init>(Lj/C;)V

    .line 31
    .line 32
    .line 33
    iput-object v5, p0, LG/u;->h:Lj/B;

    .line 34
    .line 35
    new-instance v4, LG/F0;

    .line 36
    .line 37
    invoke-direct {v4}, LG/F0;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, LG/r;->c()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    new-instance v0, Lj/r;

    .line 47
    .line 48
    invoke-direct {v0}, Lj/r;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, v4, LG/F0;->m:Lj/r;

    .line 52
    .line 53
    :cond_0
    invoke-virtual {p1}, LG/r;->e()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v4}, LG/F0;->b()V

    .line 60
    .line 61
    .line 62
    :cond_1
    iput-object v4, p0, LG/u;->i:LG/F0;

    .line 63
    .line 64
    new-instance v0, LA/Z;

    .line 65
    .line 66
    const/16 v1, 0x9

    .line 67
    .line 68
    invoke-direct {v0, v1}, LA/Z;-><init>(I)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, LG/u;->j:LA/Z;

    .line 72
    .line 73
    new-instance v0, Lj/C;

    .line 74
    .line 75
    invoke-direct {v0}, Lj/C;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, LG/u;->k:Lj/C;

    .line 79
    .line 80
    new-instance v0, Lj/C;

    .line 81
    .line 82
    invoke-direct {v0}, Lj/C;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, LG/u;->l:Lj/C;

    .line 86
    .line 87
    new-instance v0, LA/Z;

    .line 88
    .line 89
    invoke-direct {v0, v1}, LA/Z;-><init>(I)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, LG/u;->m:LA/Z;

    .line 93
    .line 94
    new-instance v6, LH/a;

    .line 95
    .line 96
    invoke-direct {v6}, LH/a;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v6, p0, LG/u;->n:LH/a;

    .line 100
    .line 101
    new-instance v7, LH/a;

    .line 102
    .line 103
    invoke-direct {v7}, LH/a;-><init>()V

    .line 104
    .line 105
    .line 106
    iput-object v7, p0, LG/u;->o:LH/a;

    .line 107
    .line 108
    new-instance v0, LA/Z;

    .line 109
    .line 110
    invoke-direct {v0, v1}, LA/Z;-><init>(I)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, LG/u;->p:LA/Z;

    .line 114
    .line 115
    new-instance v0, LA/Z;

    .line 116
    .line 117
    invoke-direct {v0, v1}, LA/Z;-><init>(I)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, LG/u;->q:LA/Z;

    .line 121
    .line 122
    new-instance v0, LG/x;

    .line 123
    .line 124
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 125
    .line 126
    .line 127
    const/4 v1, 0x0

    .line 128
    iput-boolean v1, v0, LG/x;->a:Z

    .line 129
    .line 130
    iput-object v0, p0, LG/u;->s:LG/x;

    .line 131
    .line 132
    new-instance v0, LG/p;

    .line 133
    .line 134
    move-object v1, v0

    .line 135
    move-object v2, p2

    .line 136
    move-object v3, p1

    .line 137
    move-object v8, p0

    .line 138
    invoke-direct/range {v1 .. v8}, LG/p;-><init>(LF0/n;LG/r;LG/F0;Lj/B;LH/a;LH/a;LG/u;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, v0}, LG/r;->k(LG/p;)V

    .line 142
    .line 143
    .line 144
    iput-object v0, p0, LG/u;->t:LG/p;

    .line 145
    .line 146
    instance-of p1, p1, LG/z0;

    .line 147
    .line 148
    sget-object p1, LG/i;->a:LO/o;

    .line 149
    .line 150
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LG/u;->n:LH/a;

    .line 8
    .line 9
    iget-object v0, v0, LH/a;->i:LH/D;

    .line 10
    .line 11
    invoke-virtual {v0}, LH/D;->Q()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LG/u;->o:LH/a;

    .line 15
    .line 16
    iget-object v0, v0, LH/a;->i:LH/D;

    .line 17
    .line 18
    invoke-virtual {v0}, LH/D;->Q()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LG/u;->h:Lj/B;

    .line 22
    .line 23
    iget-object v1, v0, Lj/B;->d:Lj/C;

    .line 24
    .line 25
    invoke-virtual {v1}, Lj/C;->g()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    new-instance v1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v1, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object v1, v0, Lj/B;->d:Lj/C;

    .line 52
    .line 53
    invoke-virtual {v1}, Lj/C;->g()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_1

    .line 58
    .line 59
    const-string v1, "Compose:abandons"

    .line 60
    .line 61
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :try_start_0
    invoke-virtual {v0}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    :goto_0
    move-object v1, v0

    .line 69
    check-cast v1, LK1/e;

    .line 70
    .line 71
    iget-object v1, v1, LK1/e;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, LK1/g;

    .line 74
    .line 75
    invoke-virtual {v1}, LK1/g;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_0

    .line 80
    .line 81
    move-object v1, v0

    .line 82
    check-cast v1, LK1/e;

    .line 83
    .line 84
    iget-object v1, v1, LK1/e;->e:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v1, LK1/g;

    .line 87
    .line 88
    invoke-virtual {v1}, LK1/g;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, LG/A0;

    .line 93
    .line 94
    move-object v2, v0

    .line 95
    check-cast v2, LK1/e;

    .line 96
    .line 97
    invoke-virtual {v2}, LK1/e;->remove()V

    .line 98
    .line 99
    .line 100
    invoke-interface {v1}, LG/A0;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    goto :goto_1

    .line 106
    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 111
    .line 112
    .line 113
    throw v0

    .line 114
    :cond_1
    :goto_2
    return-void
.end method

.method public final b(Ljava/lang/Object;Z)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LG/u;->j:LA/Z;

    .line 6
    .line 7
    iget-object v2, v2, LA/Z;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lj/z;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_7

    .line 16
    .line 17
    instance-of v3, v2, Lj/C;

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    iget-object v5, v0, LG/u;->k:Lj/C;

    .line 21
    .line 22
    iget-object v6, v0, LG/u;->l:Lj/C;

    .line 23
    .line 24
    iget-object v7, v0, LG/u;->p:LA/Z;

    .line 25
    .line 26
    if-eqz v3, :cond_5

    .line 27
    .line 28
    check-cast v2, Lj/C;

    .line 29
    .line 30
    iget-object v3, v2, Lj/C;->b:[Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v2, v2, Lj/C;->a:[J

    .line 33
    .line 34
    array-length v8, v2

    .line 35
    add-int/lit8 v8, v8, -0x2

    .line 36
    .line 37
    if-ltz v8, :cond_7

    .line 38
    .line 39
    const/4 v10, 0x0

    .line 40
    :goto_0
    aget-wide v11, v2, v10

    .line 41
    .line 42
    not-long v13, v11

    .line 43
    const/4 v15, 0x7

    .line 44
    shl-long/2addr v13, v15

    .line 45
    and-long/2addr v13, v11

    .line 46
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    and-long/2addr v13, v15

    .line 52
    cmp-long v13, v13, v15

    .line 53
    .line 54
    if-eqz v13, :cond_4

    .line 55
    .line 56
    sub-int v13, v10, v8

    .line 57
    .line 58
    not-int v13, v13

    .line 59
    ushr-int/lit8 v13, v13, 0x1f

    .line 60
    .line 61
    const/16 v14, 0x8

    .line 62
    .line 63
    rsub-int/lit8 v13, v13, 0x8

    .line 64
    .line 65
    const/4 v15, 0x0

    .line 66
    :goto_1
    if-ge v15, v13, :cond_3

    .line 67
    .line 68
    const-wide/16 v16, 0xff

    .line 69
    .line 70
    and-long v16, v11, v16

    .line 71
    .line 72
    const-wide/16 v18, 0x80

    .line 73
    .line 74
    cmp-long v16, v16, v18

    .line 75
    .line 76
    if-gez v16, :cond_2

    .line 77
    .line 78
    shl-int/lit8 v16, v10, 0x3

    .line 79
    .line 80
    add-int v16, v16, v15

    .line 81
    .line 82
    aget-object v16, v3, v16

    .line 83
    .line 84
    move-object/from16 v9, v16

    .line 85
    .line 86
    check-cast v9, LG/s0;

    .line 87
    .line 88
    invoke-virtual {v7, v1, v9}, LA/Z;->x(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v16

    .line 92
    if-nez v16, :cond_1

    .line 93
    .line 94
    invoke-virtual {v9, v1}, LG/s0;->c(Ljava/lang/Object;)I

    .line 95
    .line 96
    .line 97
    move-result v14

    .line 98
    if-eq v14, v4, :cond_1

    .line 99
    .line 100
    iget-object v14, v9, LG/s0;->g:Lj/z;

    .line 101
    .line 102
    if-eqz v14, :cond_0

    .line 103
    .line 104
    if-nez p2, :cond_0

    .line 105
    .line 106
    invoke-virtual {v6, v9}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_0
    invoke-virtual {v5, v9}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_1
    :goto_2
    const/16 v9, 0x8

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_2
    move v9, v14

    .line 117
    :goto_3
    shr-long/2addr v11, v9

    .line 118
    add-int/lit8 v15, v15, 0x1

    .line 119
    .line 120
    move v14, v9

    .line 121
    goto :goto_1

    .line 122
    :cond_3
    move v9, v14

    .line 123
    if-ne v13, v9, :cond_7

    .line 124
    .line 125
    :cond_4
    if-eq v10, v8, :cond_7

    .line 126
    .line 127
    add-int/lit8 v10, v10, 0x1

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_5
    check-cast v2, LG/s0;

    .line 131
    .line 132
    invoke-virtual {v7, v1, v2}, LA/Z;->x(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-nez v3, :cond_7

    .line 137
    .line 138
    invoke-virtual {v2, v1}, LG/s0;->c(Ljava/lang/Object;)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eq v1, v4, :cond_7

    .line 143
    .line 144
    iget-object v1, v2, LG/s0;->g:Lj/z;

    .line 145
    .line 146
    if-eqz v1, :cond_6

    .line 147
    .line 148
    if-nez p2, :cond_6

    .line 149
    .line 150
    invoke-virtual {v6, v2}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_6
    invoke-virtual {v5, v2}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    :cond_7
    :goto_4
    return-void
.end method

.method public final c(Ljava/util/Set;Z)V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    instance-of v3, v1, LI/f;

    .line 8
    .line 9
    iget-object v4, v0, LG/u;->m:LA/Z;

    .line 10
    .line 11
    const/4 v10, 0x7

    .line 12
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/16 v14, 0x8

    .line 18
    .line 19
    if-eqz v3, :cond_a

    .line 20
    .line 21
    check-cast v1, LI/f;

    .line 22
    .line 23
    iget-object v1, v1, LI/f;->d:Lj/C;

    .line 24
    .line 25
    iget-object v3, v1, Lj/C;->b:[Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v1, v1, Lj/C;->a:[J

    .line 28
    .line 29
    array-length v15, v1

    .line 30
    add-int/lit8 v15, v15, -0x2

    .line 31
    .line 32
    if-ltz v15, :cond_11

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    :goto_0
    aget-wide v5, v1, v13

    .line 36
    .line 37
    not-long v8, v5

    .line 38
    shl-long v7, v8, v10

    .line 39
    .line 40
    and-long/2addr v7, v5

    .line 41
    and-long/2addr v7, v11

    .line 42
    cmp-long v7, v7, v11

    .line 43
    .line 44
    if-eqz v7, :cond_9

    .line 45
    .line 46
    sub-int v7, v13, v15

    .line 47
    .line 48
    not-int v7, v7

    .line 49
    ushr-int/lit8 v7, v7, 0x1f

    .line 50
    .line 51
    rsub-int/lit8 v7, v7, 0x8

    .line 52
    .line 53
    const/4 v8, 0x0

    .line 54
    :goto_1
    if-ge v8, v7, :cond_8

    .line 55
    .line 56
    const-wide/16 v19, 0xff

    .line 57
    .line 58
    and-long v21, v5, v19

    .line 59
    .line 60
    const-wide/16 v17, 0x80

    .line 61
    .line 62
    cmp-long v9, v21, v17

    .line 63
    .line 64
    if-gez v9, :cond_7

    .line 65
    .line 66
    shl-int/lit8 v9, v13, 0x3

    .line 67
    .line 68
    add-int/2addr v9, v8

    .line 69
    aget-object v9, v3, v9

    .line 70
    .line 71
    instance-of v14, v9, LG/s0;

    .line 72
    .line 73
    if-eqz v14, :cond_1

    .line 74
    .line 75
    check-cast v9, LG/s0;

    .line 76
    .line 77
    const/4 v14, 0x0

    .line 78
    invoke-virtual {v9, v14}, LG/s0;->c(Ljava/lang/Object;)I

    .line 79
    .line 80
    .line 81
    :cond_0
    move-object/from16 p1, v3

    .line 82
    .line 83
    move-object/from16 v24, v4

    .line 84
    .line 85
    move/from16 v25, v7

    .line 86
    .line 87
    move/from16 v26, v8

    .line 88
    .line 89
    goto/16 :goto_4

    .line 90
    .line 91
    :cond_1
    invoke-virtual {v0, v9, v2}, LG/u;->b(Ljava/lang/Object;Z)V

    .line 92
    .line 93
    .line 94
    iget-object v14, v4, LA/Z;->e:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v14, Lj/z;

    .line 97
    .line 98
    invoke-virtual {v14, v9}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    if-eqz v9, :cond_0

    .line 103
    .line 104
    instance-of v14, v9, Lj/C;

    .line 105
    .line 106
    if-eqz v14, :cond_5

    .line 107
    .line 108
    check-cast v9, Lj/C;

    .line 109
    .line 110
    iget-object v14, v9, Lj/C;->b:[Ljava/lang/Object;

    .line 111
    .line 112
    iget-object v9, v9, Lj/C;->a:[J

    .line 113
    .line 114
    array-length v11, v9

    .line 115
    add-int/lit8 v11, v11, -0x2

    .line 116
    .line 117
    if-ltz v11, :cond_0

    .line 118
    .line 119
    move-object/from16 p1, v3

    .line 120
    .line 121
    move-object/from16 v24, v4

    .line 122
    .line 123
    const/4 v12, 0x0

    .line 124
    :goto_2
    aget-wide v3, v9, v12

    .line 125
    .line 126
    move/from16 v25, v7

    .line 127
    .line 128
    move/from16 v26, v8

    .line 129
    .line 130
    not-long v7, v3

    .line 131
    shl-long/2addr v7, v10

    .line 132
    and-long/2addr v7, v3

    .line 133
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    and-long v7, v7, v22

    .line 139
    .line 140
    cmp-long v7, v7, v22

    .line 141
    .line 142
    if-eqz v7, :cond_4

    .line 143
    .line 144
    sub-int v7, v12, v11

    .line 145
    .line 146
    not-int v7, v7

    .line 147
    ushr-int/lit8 v7, v7, 0x1f

    .line 148
    .line 149
    const/16 v8, 0x8

    .line 150
    .line 151
    rsub-int/lit8 v7, v7, 0x8

    .line 152
    .line 153
    const/4 v8, 0x0

    .line 154
    :goto_3
    if-ge v8, v7, :cond_3

    .line 155
    .line 156
    const-wide/16 v19, 0xff

    .line 157
    .line 158
    and-long v27, v3, v19

    .line 159
    .line 160
    const-wide/16 v17, 0x80

    .line 161
    .line 162
    cmp-long v27, v27, v17

    .line 163
    .line 164
    if-gez v27, :cond_2

    .line 165
    .line 166
    shl-int/lit8 v27, v12, 0x3

    .line 167
    .line 168
    add-int v27, v27, v8

    .line 169
    .line 170
    aget-object v27, v14, v27

    .line 171
    .line 172
    move-object/from16 v10, v27

    .line 173
    .line 174
    check-cast v10, LG/F;

    .line 175
    .line 176
    invoke-virtual {v0, v10, v2}, LG/u;->b(Ljava/lang/Object;Z)V

    .line 177
    .line 178
    .line 179
    :cond_2
    const/16 v10, 0x8

    .line 180
    .line 181
    shr-long/2addr v3, v10

    .line 182
    add-int/lit8 v8, v8, 0x1

    .line 183
    .line 184
    const/4 v10, 0x7

    .line 185
    goto :goto_3

    .line 186
    :cond_3
    const/16 v10, 0x8

    .line 187
    .line 188
    if-ne v7, v10, :cond_6

    .line 189
    .line 190
    :cond_4
    if-eq v12, v11, :cond_6

    .line 191
    .line 192
    add-int/lit8 v12, v12, 0x1

    .line 193
    .line 194
    move/from16 v7, v25

    .line 195
    .line 196
    move/from16 v8, v26

    .line 197
    .line 198
    const/4 v10, 0x7

    .line 199
    goto :goto_2

    .line 200
    :cond_5
    move-object/from16 p1, v3

    .line 201
    .line 202
    move-object/from16 v24, v4

    .line 203
    .line 204
    move/from16 v25, v7

    .line 205
    .line 206
    move/from16 v26, v8

    .line 207
    .line 208
    check-cast v9, LG/F;

    .line 209
    .line 210
    invoke-virtual {v0, v9, v2}, LG/u;->b(Ljava/lang/Object;Z)V

    .line 211
    .line 212
    .line 213
    :cond_6
    :goto_4
    const/16 v3, 0x8

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_7
    move-object/from16 p1, v3

    .line 217
    .line 218
    move-object/from16 v24, v4

    .line 219
    .line 220
    move/from16 v25, v7

    .line 221
    .line 222
    move/from16 v26, v8

    .line 223
    .line 224
    move v3, v14

    .line 225
    :goto_5
    shr-long/2addr v5, v3

    .line 226
    add-int/lit8 v8, v26, 0x1

    .line 227
    .line 228
    move v14, v3

    .line 229
    move-object/from16 v4, v24

    .line 230
    .line 231
    move/from16 v7, v25

    .line 232
    .line 233
    const/4 v10, 0x7

    .line 234
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    move-object/from16 v3, p1

    .line 240
    .line 241
    goto/16 :goto_1

    .line 242
    .line 243
    :cond_8
    move-object/from16 p1, v3

    .line 244
    .line 245
    move-object/from16 v24, v4

    .line 246
    .line 247
    move v3, v14

    .line 248
    move v14, v7

    .line 249
    if-ne v14, v3, :cond_11

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_9
    move-object/from16 p1, v3

    .line 253
    .line 254
    move-object/from16 v24, v4

    .line 255
    .line 256
    :goto_6
    if-eq v13, v15, :cond_11

    .line 257
    .line 258
    add-int/lit8 v13, v13, 0x1

    .line 259
    .line 260
    move-object/from16 v3, p1

    .line 261
    .line 262
    move-object/from16 v4, v24

    .line 263
    .line 264
    const/4 v10, 0x7

    .line 265
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    const/16 v14, 0x8

    .line 271
    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :cond_a
    move-object/from16 v24, v4

    .line 275
    .line 276
    check-cast v1, Ljava/lang/Iterable;

    .line 277
    .line 278
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    if-eqz v3, :cond_11

    .line 287
    .line 288
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    instance-of v4, v3, LG/s0;

    .line 293
    .line 294
    if-eqz v4, :cond_b

    .line 295
    .line 296
    check-cast v3, LG/s0;

    .line 297
    .line 298
    const/4 v4, 0x0

    .line 299
    invoke-virtual {v3, v4}, LG/s0;->c(Ljava/lang/Object;)I

    .line 300
    .line 301
    .line 302
    move-object/from16 v5, v24

    .line 303
    .line 304
    goto :goto_a

    .line 305
    :cond_b
    const/4 v4, 0x0

    .line 306
    invoke-virtual {v0, v3, v2}, LG/u;->b(Ljava/lang/Object;Z)V

    .line 307
    .line 308
    .line 309
    move-object/from16 v5, v24

    .line 310
    .line 311
    iget-object v6, v5, LA/Z;->e:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v6, Lj/z;

    .line 314
    .line 315
    invoke-virtual {v6, v3}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    if-eqz v3, :cond_10

    .line 320
    .line 321
    instance-of v6, v3, Lj/C;

    .line 322
    .line 323
    if-eqz v6, :cond_f

    .line 324
    .line 325
    check-cast v3, Lj/C;

    .line 326
    .line 327
    iget-object v6, v3, Lj/C;->b:[Ljava/lang/Object;

    .line 328
    .line 329
    iget-object v3, v3, Lj/C;->a:[J

    .line 330
    .line 331
    array-length v7, v3

    .line 332
    add-int/lit8 v7, v7, -0x2

    .line 333
    .line 334
    if-ltz v7, :cond_10

    .line 335
    .line 336
    const/4 v8, 0x0

    .line 337
    :goto_8
    aget-wide v9, v3, v8

    .line 338
    .line 339
    not-long v11, v9

    .line 340
    const/4 v13, 0x7

    .line 341
    shl-long/2addr v11, v13

    .line 342
    and-long/2addr v11, v9

    .line 343
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    and-long/2addr v11, v13

    .line 349
    cmp-long v11, v11, v13

    .line 350
    .line 351
    if-eqz v11, :cond_e

    .line 352
    .line 353
    sub-int v11, v8, v7

    .line 354
    .line 355
    not-int v11, v11

    .line 356
    ushr-int/lit8 v11, v11, 0x1f

    .line 357
    .line 358
    const/16 v12, 0x8

    .line 359
    .line 360
    rsub-int/lit8 v14, v11, 0x8

    .line 361
    .line 362
    const/4 v11, 0x0

    .line 363
    :goto_9
    if-ge v11, v14, :cond_d

    .line 364
    .line 365
    const-wide/16 v12, 0xff

    .line 366
    .line 367
    and-long v24, v9, v12

    .line 368
    .line 369
    const-wide/16 v12, 0x80

    .line 370
    .line 371
    cmp-long v15, v24, v12

    .line 372
    .line 373
    if-gez v15, :cond_c

    .line 374
    .line 375
    shl-int/lit8 v12, v8, 0x3

    .line 376
    .line 377
    add-int/2addr v12, v11

    .line 378
    aget-object v12, v6, v12

    .line 379
    .line 380
    check-cast v12, LG/F;

    .line 381
    .line 382
    invoke-virtual {v0, v12, v2}, LG/u;->b(Ljava/lang/Object;Z)V

    .line 383
    .line 384
    .line 385
    :cond_c
    const/16 v12, 0x8

    .line 386
    .line 387
    shr-long/2addr v9, v12

    .line 388
    add-int/lit8 v11, v11, 0x1

    .line 389
    .line 390
    goto :goto_9

    .line 391
    :cond_d
    const/16 v12, 0x8

    .line 392
    .line 393
    if-ne v14, v12, :cond_10

    .line 394
    .line 395
    :cond_e
    if-eq v8, v7, :cond_10

    .line 396
    .line 397
    add-int/lit8 v8, v8, 0x1

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :cond_f
    check-cast v3, LG/F;

    .line 401
    .line 402
    invoke-virtual {v0, v3, v2}, LG/u;->b(Ljava/lang/Object;Z)V

    .line 403
    .line 404
    .line 405
    :cond_10
    :goto_a
    move-object/from16 v24, v5

    .line 406
    .line 407
    goto :goto_7

    .line 408
    :cond_11
    const-string v3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"

    .line 409
    .line 410
    const-string v4, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"

    .line 411
    .line 412
    iget-object v5, v0, LG/u;->j:LA/Z;

    .line 413
    .line 414
    iget-object v6, v0, LG/u;->k:Lj/C;

    .line 415
    .line 416
    if-eqz v2, :cond_21

    .line 417
    .line 418
    iget-object v2, v0, LG/u;->l:Lj/C;

    .line 419
    .line 420
    invoke-virtual {v2}, Lj/C;->h()Z

    .line 421
    .line 422
    .line 423
    move-result v7

    .line 424
    if-eqz v7, :cond_21

    .line 425
    .line 426
    iget-object v5, v5, LA/Z;->e:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v5, Lj/z;

    .line 429
    .line 430
    iget-object v7, v5, Lj/z;->a:[J

    .line 431
    .line 432
    array-length v8, v7

    .line 433
    add-int/lit8 v8, v8, -0x2

    .line 434
    .line 435
    if-ltz v8, :cond_20

    .line 436
    .line 437
    const/4 v9, 0x0

    .line 438
    :goto_b
    aget-wide v10, v7, v9

    .line 439
    .line 440
    not-long v12, v10

    .line 441
    const/4 v14, 0x7

    .line 442
    shl-long/2addr v12, v14

    .line 443
    and-long/2addr v12, v10

    .line 444
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    and-long/2addr v12, v14

    .line 450
    cmp-long v12, v12, v14

    .line 451
    .line 452
    if-eqz v12, :cond_1f

    .line 453
    .line 454
    sub-int v12, v9, v8

    .line 455
    .line 456
    not-int v12, v12

    .line 457
    ushr-int/lit8 v12, v12, 0x1f

    .line 458
    .line 459
    const/16 v13, 0x8

    .line 460
    .line 461
    rsub-int/lit8 v14, v12, 0x8

    .line 462
    .line 463
    const/4 v12, 0x0

    .line 464
    :goto_c
    if-ge v12, v14, :cond_1e

    .line 465
    .line 466
    const-wide/16 v19, 0xff

    .line 467
    .line 468
    and-long v24, v10, v19

    .line 469
    .line 470
    const-wide/16 v16, 0x80

    .line 471
    .line 472
    cmp-long v13, v24, v16

    .line 473
    .line 474
    if-gez v13, :cond_1d

    .line 475
    .line 476
    shl-int/lit8 v13, v9, 0x3

    .line 477
    .line 478
    add-int/2addr v13, v12

    .line 479
    iget-object v15, v5, Lj/z;->b:[Ljava/lang/Object;

    .line 480
    .line 481
    aget-object v15, v15, v13

    .line 482
    .line 483
    iget-object v15, v5, Lj/z;->c:[Ljava/lang/Object;

    .line 484
    .line 485
    aget-object v15, v15, v13

    .line 486
    .line 487
    instance-of v1, v15, Lj/C;

    .line 488
    .line 489
    if-eqz v1, :cond_19

    .line 490
    .line 491
    invoke-static {v15, v4}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    check-cast v15, Lj/C;

    .line 495
    .line 496
    iget-object v1, v15, Lj/C;->b:[Ljava/lang/Object;

    .line 497
    .line 498
    iget-object v0, v15, Lj/C;->a:[J

    .line 499
    .line 500
    move-object/from16 v16, v7

    .line 501
    .line 502
    array-length v7, v0

    .line 503
    add-int/lit8 v7, v7, -0x2

    .line 504
    .line 505
    move-object/from16 v24, v4

    .line 506
    .line 507
    move/from16 p2, v8

    .line 508
    .line 509
    move/from16 v25, v9

    .line 510
    .line 511
    if-ltz v7, :cond_17

    .line 512
    .line 513
    const/4 v4, 0x0

    .line 514
    :goto_d
    aget-wide v8, v0, v4

    .line 515
    .line 516
    move-wide/from16 v26, v10

    .line 517
    .line 518
    not-long v10, v8

    .line 519
    const/16 v28, 0x7

    .line 520
    .line 521
    shl-long v10, v10, v28

    .line 522
    .line 523
    and-long/2addr v10, v8

    .line 524
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    and-long v10, v10, v22

    .line 530
    .line 531
    cmp-long v10, v10, v22

    .line 532
    .line 533
    if-eqz v10, :cond_16

    .line 534
    .line 535
    sub-int v10, v4, v7

    .line 536
    .line 537
    not-int v10, v10

    .line 538
    ushr-int/lit8 v10, v10, 0x1f

    .line 539
    .line 540
    const/16 v11, 0x8

    .line 541
    .line 542
    rsub-int/lit8 v10, v10, 0x8

    .line 543
    .line 544
    const/4 v11, 0x0

    .line 545
    :goto_e
    if-ge v11, v10, :cond_15

    .line 546
    .line 547
    const-wide/16 v19, 0xff

    .line 548
    .line 549
    and-long v29, v8, v19

    .line 550
    .line 551
    const-wide/16 v17, 0x80

    .line 552
    .line 553
    cmp-long v29, v29, v17

    .line 554
    .line 555
    if-gez v29, :cond_14

    .line 556
    .line 557
    shl-int/lit8 v29, v4, 0x3

    .line 558
    .line 559
    move-object/from16 v30, v0

    .line 560
    .line 561
    add-int v0, v29, v11

    .line 562
    .line 563
    aget-object v29, v1, v0

    .line 564
    .line 565
    move-object/from16 v31, v1

    .line 566
    .line 567
    move-object/from16 v1, v29

    .line 568
    .line 569
    check-cast v1, LG/s0;

    .line 570
    .line 571
    invoke-virtual {v2, v1}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v29

    .line 575
    if-nez v29, :cond_12

    .line 576
    .line 577
    invoke-virtual {v6, v1}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v1

    .line 581
    if-eqz v1, :cond_13

    .line 582
    .line 583
    :cond_12
    invoke-virtual {v15, v0}, Lj/C;->k(I)V

    .line 584
    .line 585
    .line 586
    :cond_13
    :goto_f
    const/16 v0, 0x8

    .line 587
    .line 588
    goto :goto_10

    .line 589
    :cond_14
    move-object/from16 v30, v0

    .line 590
    .line 591
    move-object/from16 v31, v1

    .line 592
    .line 593
    goto :goto_f

    .line 594
    :goto_10
    shr-long/2addr v8, v0

    .line 595
    add-int/lit8 v11, v11, 0x1

    .line 596
    .line 597
    move-object/from16 v0, v30

    .line 598
    .line 599
    move-object/from16 v1, v31

    .line 600
    .line 601
    goto :goto_e

    .line 602
    :cond_15
    move-object/from16 v30, v0

    .line 603
    .line 604
    move-object/from16 v31, v1

    .line 605
    .line 606
    const/16 v0, 0x8

    .line 607
    .line 608
    if-ne v10, v0, :cond_18

    .line 609
    .line 610
    goto :goto_11

    .line 611
    :cond_16
    move-object/from16 v30, v0

    .line 612
    .line 613
    move-object/from16 v31, v1

    .line 614
    .line 615
    :goto_11
    if-eq v4, v7, :cond_18

    .line 616
    .line 617
    add-int/lit8 v4, v4, 0x1

    .line 618
    .line 619
    move-wide/from16 v10, v26

    .line 620
    .line 621
    move-object/from16 v0, v30

    .line 622
    .line 623
    move-object/from16 v1, v31

    .line 624
    .line 625
    goto :goto_d

    .line 626
    :cond_17
    move-wide/from16 v26, v10

    .line 627
    .line 628
    :cond_18
    invoke-virtual {v15}, Lj/C;->g()Z

    .line 629
    .line 630
    .line 631
    move-result v0

    .line 632
    goto :goto_13

    .line 633
    :cond_19
    move-object/from16 v24, v4

    .line 634
    .line 635
    move-object/from16 v16, v7

    .line 636
    .line 637
    move/from16 p2, v8

    .line 638
    .line 639
    move/from16 v25, v9

    .line 640
    .line 641
    move-wide/from16 v26, v10

    .line 642
    .line 643
    invoke-static {v15, v3}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    check-cast v15, LG/s0;

    .line 647
    .line 648
    invoke-virtual {v2, v15}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 649
    .line 650
    .line 651
    move-result v0

    .line 652
    if-nez v0, :cond_1b

    .line 653
    .line 654
    invoke-virtual {v6, v15}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    move-result v0

    .line 658
    if-eqz v0, :cond_1a

    .line 659
    .line 660
    goto :goto_12

    .line 661
    :cond_1a
    const/4 v0, 0x0

    .line 662
    goto :goto_13

    .line 663
    :cond_1b
    :goto_12
    const/4 v0, 0x1

    .line 664
    :goto_13
    if-eqz v0, :cond_1c

    .line 665
    .line 666
    invoke-virtual {v5, v13}, Lj/z;->h(I)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    :cond_1c
    :goto_14
    const/16 v0, 0x8

    .line 670
    .line 671
    goto :goto_15

    .line 672
    :cond_1d
    move-object/from16 v24, v4

    .line 673
    .line 674
    move-object/from16 v16, v7

    .line 675
    .line 676
    move/from16 p2, v8

    .line 677
    .line 678
    move/from16 v25, v9

    .line 679
    .line 680
    move-wide/from16 v26, v10

    .line 681
    .line 682
    goto :goto_14

    .line 683
    :goto_15
    shr-long v10, v26, v0

    .line 684
    .line 685
    add-int/lit8 v12, v12, 0x1

    .line 686
    .line 687
    move-object/from16 v0, p0

    .line 688
    .line 689
    move/from16 v8, p2

    .line 690
    .line 691
    move-object/from16 v7, v16

    .line 692
    .line 693
    move-object/from16 v4, v24

    .line 694
    .line 695
    move/from16 v9, v25

    .line 696
    .line 697
    goto/16 :goto_c

    .line 698
    .line 699
    :cond_1e
    move-object/from16 v24, v4

    .line 700
    .line 701
    move-object/from16 v16, v7

    .line 702
    .line 703
    move/from16 p2, v8

    .line 704
    .line 705
    move/from16 v25, v9

    .line 706
    .line 707
    const/16 v0, 0x8

    .line 708
    .line 709
    if-ne v14, v0, :cond_20

    .line 710
    .line 711
    move/from16 v8, p2

    .line 712
    .line 713
    move/from16 v0, v25

    .line 714
    .line 715
    goto :goto_16

    .line 716
    :cond_1f
    move-object/from16 v24, v4

    .line 717
    .line 718
    move-object/from16 v16, v7

    .line 719
    .line 720
    move v0, v9

    .line 721
    :goto_16
    if-eq v0, v8, :cond_20

    .line 722
    .line 723
    add-int/lit8 v9, v0, 0x1

    .line 724
    .line 725
    move-object/from16 v0, p0

    .line 726
    .line 727
    move-object/from16 v7, v16

    .line 728
    .line 729
    move-object/from16 v4, v24

    .line 730
    .line 731
    goto/16 :goto_b

    .line 732
    .line 733
    :cond_20
    invoke-virtual {v2}, Lj/C;->b()V

    .line 734
    .line 735
    .line 736
    invoke-virtual/range {p0 .. p0}, LG/u;->h()V

    .line 737
    .line 738
    .line 739
    goto/16 :goto_24

    .line 740
    .line 741
    :cond_21
    move-object/from16 v24, v4

    .line 742
    .line 743
    invoke-virtual {v6}, Lj/C;->h()Z

    .line 744
    .line 745
    .line 746
    move-result v0

    .line 747
    if-eqz v0, :cond_30

    .line 748
    .line 749
    iget-object v0, v5, LA/Z;->e:Ljava/lang/Object;

    .line 750
    .line 751
    check-cast v0, Lj/z;

    .line 752
    .line 753
    iget-object v1, v0, Lj/z;->a:[J

    .line 754
    .line 755
    array-length v2, v1

    .line 756
    add-int/lit8 v2, v2, -0x2

    .line 757
    .line 758
    if-ltz v2, :cond_2f

    .line 759
    .line 760
    const/4 v4, 0x0

    .line 761
    :goto_17
    aget-wide v7, v1, v4

    .line 762
    .line 763
    not-long v9, v7

    .line 764
    const/4 v5, 0x7

    .line 765
    shl-long/2addr v9, v5

    .line 766
    and-long/2addr v9, v7

    .line 767
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    and-long/2addr v9, v11

    .line 773
    cmp-long v5, v9, v11

    .line 774
    .line 775
    if-eqz v5, :cond_2e

    .line 776
    .line 777
    sub-int v5, v4, v2

    .line 778
    .line 779
    not-int v5, v5

    .line 780
    ushr-int/lit8 v5, v5, 0x1f

    .line 781
    .line 782
    const/16 v9, 0x8

    .line 783
    .line 784
    rsub-int/lit8 v14, v5, 0x8

    .line 785
    .line 786
    const/4 v5, 0x0

    .line 787
    :goto_18
    if-ge v5, v14, :cond_2d

    .line 788
    .line 789
    const-wide/16 v9, 0xff

    .line 790
    .line 791
    and-long v11, v7, v9

    .line 792
    .line 793
    const-wide/16 v9, 0x80

    .line 794
    .line 795
    cmp-long v11, v11, v9

    .line 796
    .line 797
    if-gez v11, :cond_22

    .line 798
    .line 799
    const/4 v9, 0x1

    .line 800
    goto :goto_19

    .line 801
    :cond_22
    const/4 v9, 0x0

    .line 802
    :goto_19
    if-eqz v9, :cond_2c

    .line 803
    .line 804
    shl-int/lit8 v9, v4, 0x3

    .line 805
    .line 806
    add-int/2addr v9, v5

    .line 807
    iget-object v10, v0, Lj/z;->b:[Ljava/lang/Object;

    .line 808
    .line 809
    aget-object v10, v10, v9

    .line 810
    .line 811
    iget-object v10, v0, Lj/z;->c:[Ljava/lang/Object;

    .line 812
    .line 813
    aget-object v10, v10, v9

    .line 814
    .line 815
    instance-of v11, v10, Lj/C;

    .line 816
    .line 817
    if-eqz v11, :cond_2a

    .line 818
    .line 819
    move-object/from16 v11, v24

    .line 820
    .line 821
    invoke-static {v10, v11}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 822
    .line 823
    .line 824
    check-cast v10, Lj/C;

    .line 825
    .line 826
    iget-object v12, v10, Lj/C;->b:[Ljava/lang/Object;

    .line 827
    .line 828
    iget-object v13, v10, Lj/C;->a:[J

    .line 829
    .line 830
    array-length v15, v13

    .line 831
    add-int/lit8 v15, v15, -0x2

    .line 832
    .line 833
    move-object/from16 v16, v1

    .line 834
    .line 835
    move/from16 p2, v4

    .line 836
    .line 837
    move/from16 v24, v5

    .line 838
    .line 839
    if-ltz v15, :cond_28

    .line 840
    .line 841
    const/4 v1, 0x0

    .line 842
    :goto_1a
    aget-wide v4, v13, v1

    .line 843
    .line 844
    move-object/from16 v26, v13

    .line 845
    .line 846
    move/from16 v25, v14

    .line 847
    .line 848
    not-long v13, v4

    .line 849
    const/16 v27, 0x7

    .line 850
    .line 851
    shl-long v13, v13, v27

    .line 852
    .line 853
    and-long/2addr v13, v4

    .line 854
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    and-long v13, v13, v22

    .line 860
    .line 861
    cmp-long v13, v13, v22

    .line 862
    .line 863
    if-eqz v13, :cond_27

    .line 864
    .line 865
    sub-int v13, v1, v15

    .line 866
    .line 867
    not-int v13, v13

    .line 868
    ushr-int/lit8 v13, v13, 0x1f

    .line 869
    .line 870
    const/16 v14, 0x8

    .line 871
    .line 872
    rsub-int/lit8 v13, v13, 0x8

    .line 873
    .line 874
    const/4 v14, 0x0

    .line 875
    :goto_1b
    if-ge v14, v13, :cond_26

    .line 876
    .line 877
    const-wide/16 v19, 0xff

    .line 878
    .line 879
    and-long v28, v4, v19

    .line 880
    .line 881
    const-wide/16 v17, 0x80

    .line 882
    .line 883
    cmp-long v28, v28, v17

    .line 884
    .line 885
    if-gez v28, :cond_23

    .line 886
    .line 887
    const/16 v28, 0x1

    .line 888
    .line 889
    goto :goto_1c

    .line 890
    :cond_23
    const/16 v28, 0x0

    .line 891
    .line 892
    :goto_1c
    if-eqz v28, :cond_25

    .line 893
    .line 894
    shl-int/lit8 v28, v1, 0x3

    .line 895
    .line 896
    move-object/from16 v29, v11

    .line 897
    .line 898
    add-int v11, v28, v14

    .line 899
    .line 900
    aget-object v28, v12, v11

    .line 901
    .line 902
    move-object/from16 v30, v12

    .line 903
    .line 904
    move-object/from16 v12, v28

    .line 905
    .line 906
    check-cast v12, LG/s0;

    .line 907
    .line 908
    invoke-virtual {v6, v12}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 909
    .line 910
    .line 911
    move-result v12

    .line 912
    if-eqz v12, :cond_24

    .line 913
    .line 914
    invoke-virtual {v10, v11}, Lj/C;->k(I)V

    .line 915
    .line 916
    .line 917
    :cond_24
    :goto_1d
    const/16 v11, 0x8

    .line 918
    .line 919
    goto :goto_1e

    .line 920
    :cond_25
    move-object/from16 v29, v11

    .line 921
    .line 922
    move-object/from16 v30, v12

    .line 923
    .line 924
    goto :goto_1d

    .line 925
    :goto_1e
    shr-long/2addr v4, v11

    .line 926
    add-int/lit8 v14, v14, 0x1

    .line 927
    .line 928
    move-object/from16 v11, v29

    .line 929
    .line 930
    move-object/from16 v12, v30

    .line 931
    .line 932
    goto :goto_1b

    .line 933
    :cond_26
    move-object/from16 v29, v11

    .line 934
    .line 935
    move-object/from16 v30, v12

    .line 936
    .line 937
    const/16 v11, 0x8

    .line 938
    .line 939
    const-wide/16 v17, 0x80

    .line 940
    .line 941
    const-wide/16 v19, 0xff

    .line 942
    .line 943
    if-ne v13, v11, :cond_29

    .line 944
    .line 945
    goto :goto_1f

    .line 946
    :cond_27
    move-object/from16 v29, v11

    .line 947
    .line 948
    move-object/from16 v30, v12

    .line 949
    .line 950
    const-wide/16 v17, 0x80

    .line 951
    .line 952
    const-wide/16 v19, 0xff

    .line 953
    .line 954
    :goto_1f
    if-eq v1, v15, :cond_29

    .line 955
    .line 956
    add-int/lit8 v1, v1, 0x1

    .line 957
    .line 958
    move/from16 v14, v25

    .line 959
    .line 960
    move-object/from16 v13, v26

    .line 961
    .line 962
    move-object/from16 v11, v29

    .line 963
    .line 964
    move-object/from16 v12, v30

    .line 965
    .line 966
    goto :goto_1a

    .line 967
    :cond_28
    move-object/from16 v29, v11

    .line 968
    .line 969
    move/from16 v25, v14

    .line 970
    .line 971
    const-wide/16 v17, 0x80

    .line 972
    .line 973
    const-wide/16 v19, 0xff

    .line 974
    .line 975
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    const/16 v27, 0x7

    .line 981
    .line 982
    :cond_29
    invoke-virtual {v10}, Lj/C;->g()Z

    .line 983
    .line 984
    .line 985
    move-result v1

    .line 986
    goto :goto_20

    .line 987
    :cond_2a
    move-object/from16 v16, v1

    .line 988
    .line 989
    move/from16 p2, v4

    .line 990
    .line 991
    move/from16 v25, v14

    .line 992
    .line 993
    move-object/from16 v29, v24

    .line 994
    .line 995
    const-wide/16 v17, 0x80

    .line 996
    .line 997
    const-wide/16 v19, 0xff

    .line 998
    .line 999
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    const/16 v27, 0x7

    .line 1005
    .line 1006
    move/from16 v24, v5

    .line 1007
    .line 1008
    invoke-static {v10, v3}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1009
    .line 1010
    .line 1011
    check-cast v10, LG/s0;

    .line 1012
    .line 1013
    invoke-virtual {v6, v10}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 1014
    .line 1015
    .line 1016
    move-result v1

    .line 1017
    :goto_20
    if-eqz v1, :cond_2b

    .line 1018
    .line 1019
    invoke-virtual {v0, v9}, Lj/z;->h(I)Ljava/lang/Object;

    .line 1020
    .line 1021
    .line 1022
    :cond_2b
    :goto_21
    const/16 v1, 0x8

    .line 1023
    .line 1024
    goto :goto_22

    .line 1025
    :cond_2c
    move-object/from16 v16, v1

    .line 1026
    .line 1027
    move/from16 p2, v4

    .line 1028
    .line 1029
    move/from16 v25, v14

    .line 1030
    .line 1031
    move-object/from16 v29, v24

    .line 1032
    .line 1033
    const-wide/16 v17, 0x80

    .line 1034
    .line 1035
    const-wide/16 v19, 0xff

    .line 1036
    .line 1037
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    const/16 v27, 0x7

    .line 1043
    .line 1044
    move/from16 v24, v5

    .line 1045
    .line 1046
    goto :goto_21

    .line 1047
    :goto_22
    shr-long/2addr v7, v1

    .line 1048
    add-int/lit8 v5, v24, 0x1

    .line 1049
    .line 1050
    move/from16 v4, p2

    .line 1051
    .line 1052
    move-object/from16 v1, v16

    .line 1053
    .line 1054
    move/from16 v14, v25

    .line 1055
    .line 1056
    move-object/from16 v24, v29

    .line 1057
    .line 1058
    goto/16 :goto_18

    .line 1059
    .line 1060
    :cond_2d
    move-object/from16 v16, v1

    .line 1061
    .line 1062
    move/from16 p2, v4

    .line 1063
    .line 1064
    move-object/from16 v29, v24

    .line 1065
    .line 1066
    const/16 v1, 0x8

    .line 1067
    .line 1068
    const-wide/16 v17, 0x80

    .line 1069
    .line 1070
    const-wide/16 v19, 0xff

    .line 1071
    .line 1072
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    const/16 v27, 0x7

    .line 1078
    .line 1079
    if-ne v14, v1, :cond_2f

    .line 1080
    .line 1081
    move/from16 v4, p2

    .line 1082
    .line 1083
    goto :goto_23

    .line 1084
    :cond_2e
    move-object/from16 v16, v1

    .line 1085
    .line 1086
    move-object/from16 v29, v24

    .line 1087
    .line 1088
    const/16 v1, 0x8

    .line 1089
    .line 1090
    const-wide/16 v17, 0x80

    .line 1091
    .line 1092
    const-wide/16 v19, 0xff

    .line 1093
    .line 1094
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    const/16 v27, 0x7

    .line 1100
    .line 1101
    :goto_23
    if-eq v4, v2, :cond_2f

    .line 1102
    .line 1103
    add-int/lit8 v4, v4, 0x1

    .line 1104
    .line 1105
    move-object/from16 v1, v16

    .line 1106
    .line 1107
    move-object/from16 v24, v29

    .line 1108
    .line 1109
    goto/16 :goto_17

    .line 1110
    .line 1111
    :cond_2f
    invoke-virtual/range {p0 .. p0}, LG/u;->h()V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v6}, Lj/C;->b()V

    .line 1115
    .line 1116
    .line 1117
    :cond_30
    :goto_24
    return-void
.end method

.method public final d()V
    .locals 5

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/u;->n:LH/a;

    .line 5
    .line 6
    invoke-virtual {p0, v1}, LG/u;->e(LH/a;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LG/u;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    :try_start_1
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 16
    .line 17
    iget-object v2, v2, Lj/B;->d:Lj/C;

    .line 18
    .line 19
    invoke-virtual {v2}, Lj/C;->g()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 26
    .line 27
    new-instance v3, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v3, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v3, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v3, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v3, v2, Lj/B;->d:Lj/C;

    .line 48
    .line 49
    invoke-virtual {v3}, Lj/C;->g()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    const-string v3, "Compose:abandons"

    .line 56
    .line 57
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 58
    .line 59
    .line 60
    :try_start_2
    invoke-virtual {v2}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    :goto_0
    move-object v3, v2

    .line 65
    check-cast v3, LK1/e;

    .line 66
    .line 67
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v3, LK1/g;

    .line 70
    .line 71
    invoke-virtual {v3}, LK1/g;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_0

    .line 76
    .line 77
    move-object v3, v2

    .line 78
    check-cast v3, LK1/e;

    .line 79
    .line 80
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v3, LK1/g;

    .line 83
    .line 84
    invoke-virtual {v3}, LK1/g;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, LG/A0;

    .line 89
    .line 90
    move-object v4, v2

    .line 91
    check-cast v4, LK1/e;

    .line 92
    .line 93
    invoke-virtual {v4}, LK1/e;->remove()V

    .line 94
    .line 95
    .line 96
    invoke-interface {v3}, LG/A0;->c()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_1
    move-exception v1

    .line 101
    goto :goto_1

    .line 102
    :cond_0
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 107
    .line 108
    .line 109
    throw v1

    .line 110
    :catchall_2
    move-exception v1

    .line 111
    goto :goto_4

    .line 112
    :catch_0
    move-exception v1

    .line 113
    goto :goto_3

    .line 114
    :cond_1
    :goto_2
    throw v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 115
    :goto_3
    :try_start_4
    invoke-virtual {p0}, LG/u;->a()V

    .line 116
    .line 117
    .line 118
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 119
    :goto_4
    monitor-exit v0

    .line 120
    throw v1
.end method

.method public final e(LH/a;)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, LG/u;->e:LF0/n;

    .line 6
    .line 7
    iget-object v3, v1, LG/u;->o:LH/a;

    .line 8
    .line 9
    new-instance v4, LG/t;

    .line 10
    .line 11
    iget-object v5, v1, LG/u;->h:Lj/B;

    .line 12
    .line 13
    invoke-direct {v4, v5}, LG/t;-><init>(Lj/B;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v5, v0, LH/a;->i:LH/D;

    .line 17
    .line 18
    invoke-virtual {v5}, LH/D;->S()Z

    .line 19
    .line 20
    .line 21
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    iget-object v0, v3, LH/a;->i:LH/D;

    .line 25
    .line 26
    invoke-virtual {v0}, LH/D;->S()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v4}, LG/t;->d()V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    :cond_1
    :try_start_1
    const-string v5, "Compose:applyChanges"

    .line 37
    .line 38
    invoke-static {v5}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 39
    .line 40
    .line 41
    :try_start_2
    iget-object v5, v1, LG/u;->i:LG/F0;

    .line 42
    .line 43
    invoke-virtual {v5}, LG/F0;->d()LG/H0;

    .line 44
    .line 45
    .line 46
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 47
    const/4 v6, 0x0

    .line 48
    :try_start_3
    iget-object v0, v0, LH/a;->i:LH/D;

    .line 49
    .line 50
    invoke-virtual {v0, v2, v5, v4}, LH/D;->R(LF0/n;LG/H0;LG/t;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 51
    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    :try_start_4
    invoke-virtual {v5, v0}, LG/H0;->e(Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, LF0/n;->t()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 58
    .line 59
    .line 60
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4}, LG/t;->e()V

    .line 64
    .line 65
    .line 66
    iget-object v2, v4, LG/t;->e:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-nez v5, :cond_3

    .line 75
    .line 76
    const-string v5, "Compose:sideeffects"

    .line 77
    .line 78
    invoke-static {v5}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 79
    .line 80
    .line 81
    :try_start_6
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    move v7, v6

    .line 86
    :goto_0
    if-ge v7, v5, :cond_2

    .line 87
    .line 88
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    check-cast v8, Lkotlin/jvm/functions/Function0;

    .line 93
    .line 94
    invoke-interface {v8}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    add-int/lit8 v7, v7, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 103
    .line 104
    .line 105
    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 110
    .line 111
    .line 112
    throw v0

    .line 113
    :cond_3
    :goto_2
    iget-boolean v2, v1, LG/u;->r:Z

    .line 114
    .line 115
    if-eqz v2, :cond_12

    .line 116
    .line 117
    const-string v2, "Compose:unobserve"

    .line 118
    .line 119
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 120
    .line 121
    .line 122
    :try_start_8
    iput-boolean v6, v1, LG/u;->r:Z

    .line 123
    .line 124
    iget-object v2, v1, LG/u;->j:LA/Z;

    .line 125
    .line 126
    iget-object v2, v2, LA/Z;->e:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v2, Lj/z;

    .line 129
    .line 130
    iget-object v5, v2, Lj/z;->a:[J

    .line 131
    .line 132
    array-length v7, v5

    .line 133
    add-int/lit8 v7, v7, -0x2

    .line 134
    .line 135
    if-ltz v7, :cond_10

    .line 136
    .line 137
    move v8, v6

    .line 138
    :goto_3
    aget-wide v9, v5, v8

    .line 139
    .line 140
    not-long v11, v9

    .line 141
    const/4 v13, 0x7

    .line 142
    shl-long/2addr v11, v13

    .line 143
    and-long/2addr v11, v9

    .line 144
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    and-long/2addr v11, v14

    .line 150
    cmp-long v11, v11, v14

    .line 151
    .line 152
    if-eqz v11, :cond_f

    .line 153
    .line 154
    sub-int v11, v8, v7

    .line 155
    .line 156
    not-int v11, v11

    .line 157
    ushr-int/lit8 v11, v11, 0x1f

    .line 158
    .line 159
    const/16 v12, 0x8

    .line 160
    .line 161
    rsub-int/lit8 v11, v11, 0x8

    .line 162
    .line 163
    move v0, v6

    .line 164
    :goto_4
    if-ge v0, v11, :cond_e

    .line 165
    .line 166
    const-wide/16 v16, 0xff

    .line 167
    .line 168
    and-long v18, v9, v16

    .line 169
    .line 170
    const-wide/16 v20, 0x80

    .line 171
    .line 172
    cmp-long v18, v18, v20

    .line 173
    .line 174
    if-gez v18, :cond_d

    .line 175
    .line 176
    shl-int/lit8 v18, v8, 0x3

    .line 177
    .line 178
    add-int v6, v18, v0

    .line 179
    .line 180
    iget-object v12, v2, Lj/z;->b:[Ljava/lang/Object;

    .line 181
    .line 182
    aget-object v12, v12, v6

    .line 183
    .line 184
    iget-object v12, v2, Lj/z;->c:[Ljava/lang/Object;

    .line 185
    .line 186
    aget-object v12, v12, v6

    .line 187
    .line 188
    instance-of v14, v12, Lj/C;

    .line 189
    .line 190
    if-eqz v14, :cond_a

    .line 191
    .line 192
    const-string v14, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"

    .line 193
    .line 194
    invoke-static {v12, v14}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast v12, Lj/C;

    .line 198
    .line 199
    iget-object v14, v12, Lj/C;->b:[Ljava/lang/Object;

    .line 200
    .line 201
    iget-object v15, v12, Lj/C;->a:[J

    .line 202
    .line 203
    array-length v13, v15
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 204
    add-int/lit8 v13, v13, -0x2

    .line 205
    .line 206
    move-object/from16 v25, v4

    .line 207
    .line 208
    move-object/from16 v26, v5

    .line 209
    .line 210
    if-ltz v13, :cond_8

    .line 211
    .line 212
    const/4 v1, 0x0

    .line 213
    :goto_5
    :try_start_9
    aget-wide v4, v15, v1

    .line 214
    .line 215
    move/from16 v27, v7

    .line 216
    .line 217
    move/from16 v28, v8

    .line 218
    .line 219
    not-long v7, v4

    .line 220
    const/16 v24, 0x7

    .line 221
    .line 222
    shl-long v7, v7, v24

    .line 223
    .line 224
    and-long/2addr v7, v4

    .line 225
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    and-long v7, v7, v22

    .line 231
    .line 232
    cmp-long v7, v7, v22

    .line 233
    .line 234
    if-eqz v7, :cond_7

    .line 235
    .line 236
    sub-int v7, v1, v13

    .line 237
    .line 238
    not-int v7, v7

    .line 239
    ushr-int/lit8 v7, v7, 0x1f

    .line 240
    .line 241
    const/16 v8, 0x8

    .line 242
    .line 243
    rsub-int/lit8 v7, v7, 0x8

    .line 244
    .line 245
    const/4 v8, 0x0

    .line 246
    :goto_6
    if-ge v8, v7, :cond_6

    .line 247
    .line 248
    and-long v29, v4, v16

    .line 249
    .line 250
    cmp-long v29, v29, v20

    .line 251
    .line 252
    if-gez v29, :cond_5

    .line 253
    .line 254
    shl-int/lit8 v29, v1, 0x3

    .line 255
    .line 256
    move-object/from16 v30, v15

    .line 257
    .line 258
    add-int v15, v29, v8

    .line 259
    .line 260
    aget-object v29, v14, v15

    .line 261
    .line 262
    check-cast v29, LG/s0;

    .line 263
    .line 264
    invoke-virtual/range {v29 .. v29}, LG/s0;->b()Z

    .line 265
    .line 266
    .line 267
    move-result v29

    .line 268
    if-nez v29, :cond_4

    .line 269
    .line 270
    invoke-virtual {v12, v15}, Lj/C;->k(I)V

    .line 271
    .line 272
    .line 273
    goto :goto_7

    .line 274
    :catchall_1
    move-exception v0

    .line 275
    goto/16 :goto_d

    .line 276
    .line 277
    :cond_4
    :goto_7
    const/16 v15, 0x8

    .line 278
    .line 279
    goto :goto_8

    .line 280
    :cond_5
    move-object/from16 v30, v15

    .line 281
    .line 282
    goto :goto_7

    .line 283
    :goto_8
    shr-long/2addr v4, v15

    .line 284
    add-int/lit8 v8, v8, 0x1

    .line 285
    .line 286
    move-object/from16 v15, v30

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_6
    move-object/from16 v30, v15

    .line 290
    .line 291
    const/16 v15, 0x8

    .line 292
    .line 293
    if-ne v7, v15, :cond_9

    .line 294
    .line 295
    goto :goto_9

    .line 296
    :cond_7
    move-object/from16 v30, v15

    .line 297
    .line 298
    :goto_9
    if-eq v1, v13, :cond_9

    .line 299
    .line 300
    add-int/lit8 v1, v1, 0x1

    .line 301
    .line 302
    move/from16 v7, v27

    .line 303
    .line 304
    move/from16 v8, v28

    .line 305
    .line 306
    move-object/from16 v15, v30

    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_8
    move/from16 v27, v7

    .line 310
    .line 311
    move/from16 v28, v8

    .line 312
    .line 313
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    const/16 v24, 0x7

    .line 319
    .line 320
    :cond_9
    invoke-virtual {v12}, Lj/C;->g()Z

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    goto :goto_a

    .line 325
    :catchall_2
    move-exception v0

    .line 326
    move-object/from16 v25, v4

    .line 327
    .line 328
    goto/16 :goto_d

    .line 329
    .line 330
    :cond_a
    move-object/from16 v25, v4

    .line 331
    .line 332
    move-object/from16 v26, v5

    .line 333
    .line 334
    move/from16 v27, v7

    .line 335
    .line 336
    move/from16 v28, v8

    .line 337
    .line 338
    move/from16 v24, v13

    .line 339
    .line 340
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    const-string v1, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"

    .line 346
    .line 347
    invoke-static {v12, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    check-cast v12, LG/s0;

    .line 351
    .line 352
    invoke-virtual {v12}, LG/s0;->b()Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-nez v1, :cond_b

    .line 357
    .line 358
    const/4 v1, 0x1

    .line 359
    goto :goto_a

    .line 360
    :cond_b
    const/4 v1, 0x0

    .line 361
    :goto_a
    if-eqz v1, :cond_c

    .line 362
    .line 363
    invoke-virtual {v2, v6}, Lj/z;->h(I)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    :cond_c
    const/16 v1, 0x8

    .line 367
    .line 368
    goto :goto_b

    .line 369
    :cond_d
    move-object/from16 v25, v4

    .line 370
    .line 371
    move-object/from16 v26, v5

    .line 372
    .line 373
    move/from16 v27, v7

    .line 374
    .line 375
    move/from16 v28, v8

    .line 376
    .line 377
    move/from16 v24, v13

    .line 378
    .line 379
    move-wide/from16 v22, v14

    .line 380
    .line 381
    move v1, v12

    .line 382
    :goto_b
    shr-long/2addr v9, v1

    .line 383
    add-int/lit8 v0, v0, 0x1

    .line 384
    .line 385
    move v12, v1

    .line 386
    move-wide/from16 v14, v22

    .line 387
    .line 388
    move/from16 v13, v24

    .line 389
    .line 390
    move-object/from16 v4, v25

    .line 391
    .line 392
    move-object/from16 v5, v26

    .line 393
    .line 394
    move/from16 v7, v27

    .line 395
    .line 396
    move/from16 v8, v28

    .line 397
    .line 398
    const/4 v6, 0x0

    .line 399
    move-object/from16 v1, p0

    .line 400
    .line 401
    goto/16 :goto_4

    .line 402
    .line 403
    :cond_e
    move-object/from16 v25, v4

    .line 404
    .line 405
    move-object/from16 v26, v5

    .line 406
    .line 407
    move/from16 v27, v7

    .line 408
    .line 409
    move/from16 v28, v8

    .line 410
    .line 411
    move v1, v12

    .line 412
    if-ne v11, v1, :cond_11

    .line 413
    .line 414
    move/from16 v7, v27

    .line 415
    .line 416
    move/from16 v6, v28

    .line 417
    .line 418
    goto :goto_c

    .line 419
    :cond_f
    move-object/from16 v25, v4

    .line 420
    .line 421
    move-object/from16 v26, v5

    .line 422
    .line 423
    move v6, v8

    .line 424
    :goto_c
    if-eq v6, v7, :cond_11

    .line 425
    .line 426
    add-int/lit8 v8, v6, 0x1

    .line 427
    .line 428
    move-object/from16 v1, p0

    .line 429
    .line 430
    move-object/from16 v4, v25

    .line 431
    .line 432
    move-object/from16 v5, v26

    .line 433
    .line 434
    const/4 v0, 0x1

    .line 435
    const/4 v6, 0x0

    .line 436
    goto/16 :goto_3

    .line 437
    .line 438
    :cond_10
    move-object/from16 v25, v4

    .line 439
    .line 440
    :cond_11
    invoke-virtual/range {p0 .. p0}, LG/u;->h()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 441
    .line 442
    .line 443
    :try_start_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 444
    .line 445
    .line 446
    goto :goto_e

    .line 447
    :goto_d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 448
    .line 449
    .line 450
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 451
    :catchall_3
    move-exception v0

    .line 452
    goto :goto_12

    .line 453
    :catchall_4
    move-exception v0

    .line 454
    move-object/from16 v25, v4

    .line 455
    .line 456
    goto :goto_12

    .line 457
    :cond_12
    move-object/from16 v25, v4

    .line 458
    .line 459
    :goto_e
    iget-object v0, v3, LH/a;->i:LH/D;

    .line 460
    .line 461
    invoke-virtual {v0}, LH/D;->S()Z

    .line 462
    .line 463
    .line 464
    move-result v0

    .line 465
    if-eqz v0, :cond_13

    .line 466
    .line 467
    invoke-virtual/range {v25 .. v25}, LG/t;->d()V

    .line 468
    .line 469
    .line 470
    :cond_13
    return-void

    .line 471
    :catchall_5
    move-exception v0

    .line 472
    move-object/from16 v25, v4

    .line 473
    .line 474
    goto :goto_11

    .line 475
    :goto_f
    const/4 v1, 0x0

    .line 476
    goto :goto_10

    .line 477
    :catchall_6
    move-exception v0

    .line 478
    move-object/from16 v25, v4

    .line 479
    .line 480
    goto :goto_f

    .line 481
    :goto_10
    :try_start_b
    invoke-virtual {v5, v1}, LG/H0;->e(Z)V

    .line 482
    .line 483
    .line 484
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 485
    :catchall_7
    move-exception v0

    .line 486
    :goto_11
    :try_start_c
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 487
    .line 488
    .line 489
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 490
    :goto_12
    iget-object v1, v3, LH/a;->i:LH/D;

    .line 491
    .line 492
    invoke-virtual {v1}, LH/D;->S()Z

    .line 493
    .line 494
    .line 495
    move-result v1

    .line 496
    if-eqz v1, :cond_14

    .line 497
    .line 498
    invoke-virtual/range {v25 .. v25}, LG/t;->d()V

    .line 499
    .line 500
    .line 501
    :cond_14
    throw v0
.end method

.method public final f()V
    .locals 5

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/u;->o:LH/a;

    .line 5
    .line 6
    iget-object v1, v1, LH/a;->i:LH/D;

    .line 7
    .line 8
    invoke-virtual {v1}, LH/D;->T()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, LG/u;->o:LH/a;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, LG/u;->e(LH/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :goto_1
    :try_start_1
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 25
    .line 26
    iget-object v2, v2, Lj/B;->d:Lj/C;

    .line 27
    .line 28
    invoke-virtual {v2}, Lj/C;->g()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 35
    .line 36
    new-instance v3, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v3, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v3, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v3, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    iget-object v3, v2, Lj/B;->d:Lj/C;

    .line 57
    .line 58
    invoke-virtual {v3}, Lj/C;->g()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_2

    .line 63
    .line 64
    const-string v3, "Compose:abandons"

    .line 65
    .line 66
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 67
    .line 68
    .line 69
    :try_start_2
    invoke-virtual {v2}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :goto_2
    move-object v3, v2

    .line 74
    check-cast v3, LK1/e;

    .line 75
    .line 76
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v3, LK1/g;

    .line 79
    .line 80
    invoke-virtual {v3}, LK1/g;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_1

    .line 85
    .line 86
    move-object v3, v2

    .line 87
    check-cast v3, LK1/e;

    .line 88
    .line 89
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v3, LK1/g;

    .line 92
    .line 93
    invoke-virtual {v3}, LK1/g;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, LG/A0;

    .line 98
    .line 99
    move-object v4, v2

    .line 100
    check-cast v4, LK1/e;

    .line 101
    .line 102
    invoke-virtual {v4}, LK1/e;->remove()V

    .line 103
    .line 104
    .line 105
    invoke-interface {v3}, LG/A0;->c()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :catchall_1
    move-exception v1

    .line 110
    goto :goto_3

    .line 111
    :cond_1
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 112
    .line 113
    .line 114
    goto :goto_4

    .line 115
    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 116
    .line 117
    .line 118
    throw v1

    .line 119
    :catchall_2
    move-exception v1

    .line 120
    goto :goto_6

    .line 121
    :catch_0
    move-exception v1

    .line 122
    goto :goto_5

    .line 123
    :cond_2
    :goto_4
    throw v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 124
    :goto_5
    :try_start_4
    invoke-virtual {p0}, LG/u;->a()V

    .line 125
    .line 126
    .line 127
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 128
    :goto_6
    monitor-exit v0

    .line 129
    throw v1
.end method

.method public final g()V
    .locals 5

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/u;->t:LG/p;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, v1, LG/p;->u:LA/Z;

    .line 8
    .line 9
    iget-object v1, p0, LG/u;->h:Lj/B;

    .line 10
    .line 11
    iget-object v1, v1, Lj/B;->d:Lj/C;

    .line 12
    .line 13
    invoke-virtual {v1}, Lj/C;->g()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, LG/u;->h:Lj/B;

    .line 20
    .line 21
    new-instance v2, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v2, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v2, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v2, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v2, v1, Lj/B;->d:Lj/C;

    .line 42
    .line 43
    invoke-virtual {v2}, Lj/C;->g()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    const-string v2, "Compose:abandons"

    .line 50
    .line 51
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 52
    .line 53
    .line 54
    :try_start_1
    invoke-virtual {v1}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    :goto_0
    move-object v2, v1

    .line 59
    check-cast v2, LK1/e;

    .line 60
    .line 61
    iget-object v2, v2, LK1/e;->e:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, LK1/g;

    .line 64
    .line 65
    invoke-virtual {v2}, LK1/g;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_0

    .line 70
    .line 71
    move-object v2, v1

    .line 72
    check-cast v2, LK1/e;

    .line 73
    .line 74
    iget-object v2, v2, LK1/e;->e:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v2, LK1/g;

    .line 77
    .line 78
    invoke-virtual {v2}, LK1/g;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, LG/A0;

    .line 83
    .line 84
    move-object v3, v1

    .line 85
    check-cast v3, LK1/e;

    .line 86
    .line 87
    invoke-virtual {v3}, LK1/e;->remove()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v2}, LG/A0;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception v1

    .line 95
    goto :goto_1

    .line 96
    :cond_0
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 101
    .line 102
    .line 103
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 104
    :catchall_1
    move-exception v1

    .line 105
    goto :goto_3

    .line 106
    :cond_1
    :goto_2
    monitor-exit v0

    .line 107
    return-void

    .line 108
    :goto_3
    :try_start_3
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 109
    .line 110
    iget-object v2, v2, Lj/B;->d:Lj/C;

    .line 111
    .line 112
    invoke-virtual {v2}, Lj/C;->g()Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-nez v2, :cond_3

    .line 117
    .line 118
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 119
    .line 120
    new-instance v3, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v3, Ljava/util/ArrayList;

    .line 126
    .line 127
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 128
    .line 129
    .line 130
    new-instance v3, Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 133
    .line 134
    .line 135
    new-instance v3, Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 138
    .line 139
    .line 140
    iget-object v3, v2, Lj/B;->d:Lj/C;

    .line 141
    .line 142
    invoke-virtual {v3}, Lj/C;->g()Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-nez v3, :cond_3

    .line 147
    .line 148
    const-string v3, "Compose:abandons"

    .line 149
    .line 150
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 151
    .line 152
    .line 153
    :try_start_4
    invoke-virtual {v2}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    :goto_4
    move-object v3, v2

    .line 158
    check-cast v3, LK1/e;

    .line 159
    .line 160
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v3, LK1/g;

    .line 163
    .line 164
    invoke-virtual {v3}, LK1/g;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-eqz v3, :cond_2

    .line 169
    .line 170
    move-object v3, v2

    .line 171
    check-cast v3, LK1/e;

    .line 172
    .line 173
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v3, LK1/g;

    .line 176
    .line 177
    invoke-virtual {v3}, LK1/g;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    check-cast v3, LG/A0;

    .line 182
    .line 183
    move-object v4, v2

    .line 184
    check-cast v4, LK1/e;

    .line 185
    .line 186
    invoke-virtual {v4}, LK1/e;->remove()V

    .line 187
    .line 188
    .line 189
    invoke-interface {v3}, LG/A0;->c()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :catchall_2
    move-exception v1

    .line 194
    goto :goto_5

    .line 195
    :cond_2
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 196
    .line 197
    .line 198
    goto :goto_6

    .line 199
    :goto_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 200
    .line 201
    .line 202
    throw v1

    .line 203
    :catchall_3
    move-exception v1

    .line 204
    goto :goto_8

    .line 205
    :catch_0
    move-exception v1

    .line 206
    goto :goto_7

    .line 207
    :cond_3
    :goto_6
    throw v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 208
    :goto_7
    :try_start_6
    invoke-virtual {p0}, LG/u;->a()V

    .line 209
    .line 210
    .line 211
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 212
    :goto_8
    monitor-exit v0

    .line 213
    throw v1
.end method

.method public final h()V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LG/u;->m:LA/Z;

    .line 4
    .line 5
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lj/z;

    .line 8
    .line 9
    iget-object v2, v1, Lj/z;->a:[J

    .line 10
    .line 11
    array-length v3, v2

    .line 12
    add-int/lit8 v3, v3, -0x2

    .line 13
    .line 14
    const-wide/16 v8, 0xff

    .line 15
    .line 16
    const/4 v10, 0x7

    .line 17
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    const/16 v13, 0x8

    .line 23
    .line 24
    if-ltz v3, :cond_b

    .line 25
    .line 26
    const/4 v14, 0x0

    .line 27
    :goto_0
    aget-wide v4, v2, v14

    .line 28
    .line 29
    not-long v6, v4

    .line 30
    shl-long/2addr v6, v10

    .line 31
    and-long/2addr v6, v4

    .line 32
    and-long/2addr v6, v11

    .line 33
    cmp-long v6, v6, v11

    .line 34
    .line 35
    if-eqz v6, :cond_c

    .line 36
    .line 37
    sub-int v6, v14, v3

    .line 38
    .line 39
    not-int v6, v6

    .line 40
    ushr-int/lit8 v6, v6, 0x1f

    .line 41
    .line 42
    rsub-int/lit8 v6, v6, 0x8

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    :goto_1
    if-ge v7, v6, :cond_a

    .line 46
    .line 47
    and-long v18, v4, v8

    .line 48
    .line 49
    const-wide/16 v16, 0x80

    .line 50
    .line 51
    cmp-long v18, v18, v16

    .line 52
    .line 53
    if-gez v18, :cond_9

    .line 54
    .line 55
    shl-int/lit8 v18, v14, 0x3

    .line 56
    .line 57
    add-int v15, v18, v7

    .line 58
    .line 59
    iget-object v8, v1, Lj/z;->b:[Ljava/lang/Object;

    .line 60
    .line 61
    aget-object v8, v8, v15

    .line 62
    .line 63
    iget-object v8, v1, Lj/z;->c:[Ljava/lang/Object;

    .line 64
    .line 65
    aget-object v8, v8, v15

    .line 66
    .line 67
    instance-of v9, v8, Lj/C;

    .line 68
    .line 69
    iget-object v13, v0, LG/u;->j:LA/Z;

    .line 70
    .line 71
    if-eqz v9, :cond_6

    .line 72
    .line 73
    const-string v9, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"

    .line 74
    .line 75
    invoke-static {v8, v9}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast v8, Lj/C;

    .line 79
    .line 80
    iget-object v9, v8, Lj/C;->b:[Ljava/lang/Object;

    .line 81
    .line 82
    iget-object v11, v8, Lj/C;->a:[J

    .line 83
    .line 84
    array-length v12, v11

    .line 85
    add-int/lit8 v12, v12, -0x2

    .line 86
    .line 87
    move-object/from16 v25, v2

    .line 88
    .line 89
    move/from16 v26, v3

    .line 90
    .line 91
    if-ltz v12, :cond_4

    .line 92
    .line 93
    const/4 v10, 0x0

    .line 94
    :goto_2
    aget-wide v2, v11, v10

    .line 95
    .line 96
    move/from16 v27, v6

    .line 97
    .line 98
    move/from16 v28, v7

    .line 99
    .line 100
    not-long v6, v2

    .line 101
    const/16 v24, 0x7

    .line 102
    .line 103
    shl-long v6, v6, v24

    .line 104
    .line 105
    and-long/2addr v6, v2

    .line 106
    const-wide v22, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    and-long v6, v6, v22

    .line 112
    .line 113
    cmp-long v6, v6, v22

    .line 114
    .line 115
    if-eqz v6, :cond_3

    .line 116
    .line 117
    sub-int v6, v10, v12

    .line 118
    .line 119
    not-int v6, v6

    .line 120
    ushr-int/lit8 v6, v6, 0x1f

    .line 121
    .line 122
    const/16 v7, 0x8

    .line 123
    .line 124
    rsub-int/lit8 v6, v6, 0x8

    .line 125
    .line 126
    const/4 v7, 0x0

    .line 127
    :goto_3
    if-ge v7, v6, :cond_2

    .line 128
    .line 129
    const-wide/16 v20, 0xff

    .line 130
    .line 131
    and-long v29, v2, v20

    .line 132
    .line 133
    const-wide/16 v16, 0x80

    .line 134
    .line 135
    cmp-long v29, v29, v16

    .line 136
    .line 137
    if-gez v29, :cond_1

    .line 138
    .line 139
    shl-int/lit8 v29, v10, 0x3

    .line 140
    .line 141
    move-object/from16 v30, v11

    .line 142
    .line 143
    add-int v11, v29, v7

    .line 144
    .line 145
    aget-object v29, v9, v11

    .line 146
    .line 147
    move-object/from16 v31, v9

    .line 148
    .line 149
    move-object/from16 v9, v29

    .line 150
    .line 151
    check-cast v9, LG/F;

    .line 152
    .line 153
    iget-object v0, v13, LA/Z;->e:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Lj/z;

    .line 156
    .line 157
    invoke-virtual {v0, v9}, Lj/z;->b(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_0

    .line 162
    .line 163
    invoke-virtual {v8, v11}, Lj/C;->k(I)V

    .line 164
    .line 165
    .line 166
    :cond_0
    :goto_4
    const/16 v0, 0x8

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_1
    move-object/from16 v31, v9

    .line 170
    .line 171
    move-object/from16 v30, v11

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :goto_5
    shr-long/2addr v2, v0

    .line 175
    add-int/lit8 v7, v7, 0x1

    .line 176
    .line 177
    move-object/from16 v0, p0

    .line 178
    .line 179
    move-object/from16 v11, v30

    .line 180
    .line 181
    move-object/from16 v9, v31

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_2
    move-object/from16 v31, v9

    .line 185
    .line 186
    move-object/from16 v30, v11

    .line 187
    .line 188
    const/16 v0, 0x8

    .line 189
    .line 190
    if-ne v6, v0, :cond_5

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_3
    move-object/from16 v31, v9

    .line 194
    .line 195
    move-object/from16 v30, v11

    .line 196
    .line 197
    :goto_6
    if-eq v10, v12, :cond_5

    .line 198
    .line 199
    add-int/lit8 v10, v10, 0x1

    .line 200
    .line 201
    move-object/from16 v0, p0

    .line 202
    .line 203
    move/from16 v6, v27

    .line 204
    .line 205
    move/from16 v7, v28

    .line 206
    .line 207
    move-object/from16 v11, v30

    .line 208
    .line 209
    move-object/from16 v9, v31

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_4
    move/from16 v27, v6

    .line 213
    .line 214
    move/from16 v28, v7

    .line 215
    .line 216
    :cond_5
    invoke-virtual {v8}, Lj/C;->g()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    goto :goto_7

    .line 221
    :cond_6
    move-object/from16 v25, v2

    .line 222
    .line 223
    move/from16 v26, v3

    .line 224
    .line 225
    move/from16 v27, v6

    .line 226
    .line 227
    move/from16 v28, v7

    .line 228
    .line 229
    const-string v0, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"

    .line 230
    .line 231
    invoke-static {v8, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    check-cast v8, LG/F;

    .line 235
    .line 236
    iget-object v0, v13, LA/Z;->e:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v0, Lj/z;

    .line 239
    .line 240
    invoke-virtual {v0, v8}, Lj/z;->b(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-nez v0, :cond_7

    .line 245
    .line 246
    const/4 v0, 0x1

    .line 247
    goto :goto_7

    .line 248
    :cond_7
    const/4 v0, 0x0

    .line 249
    :goto_7
    if-eqz v0, :cond_8

    .line 250
    .line 251
    invoke-virtual {v1, v15}, Lj/z;->h(I)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    :cond_8
    const/16 v0, 0x8

    .line 255
    .line 256
    goto :goto_8

    .line 257
    :cond_9
    move-object/from16 v25, v2

    .line 258
    .line 259
    move/from16 v26, v3

    .line 260
    .line 261
    move/from16 v27, v6

    .line 262
    .line 263
    move/from16 v28, v7

    .line 264
    .line 265
    move v0, v13

    .line 266
    :goto_8
    shr-long/2addr v4, v0

    .line 267
    add-int/lit8 v7, v28, 0x1

    .line 268
    .line 269
    move v13, v0

    .line 270
    move-object/from16 v2, v25

    .line 271
    .line 272
    move/from16 v3, v26

    .line 273
    .line 274
    move/from16 v6, v27

    .line 275
    .line 276
    const-wide/16 v8, 0xff

    .line 277
    .line 278
    const/4 v10, 0x7

    .line 279
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    move-object/from16 v0, p0

    .line 285
    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :cond_a
    move-object/from16 v25, v2

    .line 289
    .line 290
    move/from16 v26, v3

    .line 291
    .line 292
    move v0, v13

    .line 293
    move v13, v6

    .line 294
    if-ne v13, v0, :cond_b

    .line 295
    .line 296
    move/from16 v3, v26

    .line 297
    .line 298
    goto :goto_9

    .line 299
    :cond_b
    move-object/from16 v0, p0

    .line 300
    .line 301
    goto :goto_a

    .line 302
    :cond_c
    move-object/from16 v25, v2

    .line 303
    .line 304
    :goto_9
    if-eq v14, v3, :cond_b

    .line 305
    .line 306
    add-int/lit8 v14, v14, 0x1

    .line 307
    .line 308
    move-object/from16 v0, p0

    .line 309
    .line 310
    move-object/from16 v2, v25

    .line 311
    .line 312
    const-wide/16 v8, 0xff

    .line 313
    .line 314
    const/4 v10, 0x7

    .line 315
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    const/16 v13, 0x8

    .line 321
    .line 322
    goto/16 :goto_0

    .line 323
    .line 324
    :goto_a
    iget-object v1, v0, LG/u;->l:Lj/C;

    .line 325
    .line 326
    invoke-virtual {v1}, Lj/C;->h()Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_12

    .line 331
    .line 332
    iget-object v2, v1, Lj/C;->b:[Ljava/lang/Object;

    .line 333
    .line 334
    iget-object v3, v1, Lj/C;->a:[J

    .line 335
    .line 336
    array-length v4, v3

    .line 337
    add-int/lit8 v4, v4, -0x2

    .line 338
    .line 339
    if-ltz v4, :cond_12

    .line 340
    .line 341
    const/4 v5, 0x0

    .line 342
    :goto_b
    aget-wide v6, v3, v5

    .line 343
    .line 344
    not-long v8, v6

    .line 345
    const/4 v10, 0x7

    .line 346
    shl-long/2addr v8, v10

    .line 347
    and-long/2addr v8, v6

    .line 348
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    and-long/2addr v8, v11

    .line 354
    cmp-long v8, v8, v11

    .line 355
    .line 356
    if-eqz v8, :cond_11

    .line 357
    .line 358
    sub-int v8, v5, v4

    .line 359
    .line 360
    not-int v8, v8

    .line 361
    ushr-int/lit8 v8, v8, 0x1f

    .line 362
    .line 363
    const/16 v9, 0x8

    .line 364
    .line 365
    rsub-int/lit8 v13, v8, 0x8

    .line 366
    .line 367
    const/4 v8, 0x0

    .line 368
    :goto_c
    if-ge v8, v13, :cond_10

    .line 369
    .line 370
    const-wide/16 v14, 0xff

    .line 371
    .line 372
    and-long v20, v6, v14

    .line 373
    .line 374
    const-wide/16 v16, 0x80

    .line 375
    .line 376
    cmp-long v9, v20, v16

    .line 377
    .line 378
    if-gez v9, :cond_d

    .line 379
    .line 380
    const/4 v9, 0x1

    .line 381
    goto :goto_d

    .line 382
    :cond_d
    const/4 v9, 0x0

    .line 383
    :goto_d
    if-eqz v9, :cond_f

    .line 384
    .line 385
    shl-int/lit8 v9, v5, 0x3

    .line 386
    .line 387
    add-int/2addr v9, v8

    .line 388
    aget-object v20, v2, v9

    .line 389
    .line 390
    move-object/from16 v10, v20

    .line 391
    .line 392
    check-cast v10, LG/s0;

    .line 393
    .line 394
    iget-object v10, v10, LG/s0;->g:Lj/z;

    .line 395
    .line 396
    if-eqz v10, :cond_e

    .line 397
    .line 398
    const/4 v10, 0x1

    .line 399
    goto :goto_e

    .line 400
    :cond_e
    const/4 v10, 0x0

    .line 401
    :goto_e
    if-nez v10, :cond_f

    .line 402
    .line 403
    invoke-virtual {v1, v9}, Lj/C;->k(I)V

    .line 404
    .line 405
    .line 406
    :cond_f
    const/16 v9, 0x8

    .line 407
    .line 408
    shr-long/2addr v6, v9

    .line 409
    add-int/lit8 v8, v8, 0x1

    .line 410
    .line 411
    const/4 v10, 0x7

    .line 412
    goto :goto_c

    .line 413
    :cond_10
    const/16 v9, 0x8

    .line 414
    .line 415
    const-wide/16 v14, 0xff

    .line 416
    .line 417
    const-wide/16 v16, 0x80

    .line 418
    .line 419
    if-ne v13, v9, :cond_12

    .line 420
    .line 421
    goto :goto_f

    .line 422
    :cond_11
    const/16 v9, 0x8

    .line 423
    .line 424
    const-wide/16 v14, 0xff

    .line 425
    .line 426
    const-wide/16 v16, 0x80

    .line 427
    .line 428
    :goto_f
    if-eq v5, v4, :cond_12

    .line 429
    .line 430
    add-int/lit8 v5, v5, 0x1

    .line 431
    .line 432
    goto :goto_b

    .line 433
    :cond_12
    return-void
.end method

.method public final i(LO/o;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :try_start_1
    invoke-virtual {p0}, LG/u;->m()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LG/u;->q:LA/Z;

    .line 8
    .line 9
    new-instance v2, LA/Z;

    .line 10
    .line 11
    const/16 v3, 0x9

    .line 12
    .line 13
    invoke-direct {v2, v3}, LA/Z;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, LG/u;->q:LA/Z;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 17
    .line 18
    :try_start_2
    invoke-virtual {p0}, LG/u;->s()V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LG/u;->t:LG/p;

    .line 22
    .line 23
    iget-object v3, v2, LG/p;->e:LH/a;

    .line 24
    .line 25
    iget-object v3, v3, LH/a;->i:LH/D;

    .line 26
    .line 27
    invoke-virtual {v3}, LH/D;->S()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2, v1, p1}, LG/p;->n(LA/Z;LO/o;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 34
    .line 35
    .line 36
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :try_start_4
    const-string p1, "Expected applyChanges() to have been called"

    .line 41
    .line 42
    invoke-static {p1}, LG/d;->u(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p1

    .line 50
    :try_start_5
    iput-object v1, p0, LG/u;->q:LA/Z;

    .line 51
    .line 52
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 53
    :goto_0
    :try_start_6
    monitor-exit v0

    .line 54
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 55
    :goto_1
    :try_start_7
    iget-object v0, p0, LG/u;->h:Lj/B;

    .line 56
    .line 57
    iget-object v0, v0, Lj/B;->d:Lj/C;

    .line 58
    .line 59
    invoke-virtual {v0}, Lj/C;->g()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    iget-object v0, p0, LG/u;->h:Lj/B;

    .line 66
    .line 67
    new-instance v1, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance v1, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance v1, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v1, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-object v1, v0, Lj/B;->d:Lj/C;

    .line 88
    .line 89
    invoke-virtual {v1}, Lj/C;->g()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_2

    .line 94
    .line 95
    const-string v1, "Compose:abandons"

    .line 96
    .line 97
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 98
    .line 99
    .line 100
    :try_start_8
    invoke-virtual {v0}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :goto_2
    move-object v1, v0

    .line 105
    check-cast v1, LK1/e;

    .line 106
    .line 107
    iget-object v1, v1, LK1/e;->e:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v1, LK1/g;

    .line 110
    .line 111
    invoke-virtual {v1}, LK1/g;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_1

    .line 116
    .line 117
    move-object v1, v0

    .line 118
    check-cast v1, LK1/e;

    .line 119
    .line 120
    iget-object v1, v1, LK1/e;->e:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v1, LK1/g;

    .line 123
    .line 124
    invoke-virtual {v1}, LK1/g;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, LG/A0;

    .line 129
    .line 130
    move-object v2, v0

    .line 131
    check-cast v2, LK1/e;

    .line 132
    .line 133
    invoke-virtual {v2}, LK1/e;->remove()V

    .line 134
    .line 135
    .line 136
    invoke-interface {v1}, LG/A0;->c()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :catchall_2
    move-exception p1

    .line 141
    goto :goto_3

    .line 142
    :cond_1
    :try_start_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 147
    .line 148
    .line 149
    throw p1

    .line 150
    :catch_1
    move-exception p1

    .line 151
    goto :goto_5

    .line 152
    :cond_2
    :goto_4
    throw p1
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 153
    :goto_5
    invoke-virtual {p0}, LG/u;->a()V

    .line 154
    .line 155
    .line 156
    throw p1
.end method

.method public final j(LO/o;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LG/u;->u:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LG/u;->d:LG/r;

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1}, LG/r;->a(LG/u;LO/o;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const-string p1, "The composition is disposed"

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->S(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    throw p1
.end method

.method public final k()V
    .locals 6

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/u;->i:LG/F0;

    .line 5
    .line 6
    iget v1, v1, LG/F0;->e:I

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    if-lez v1, :cond_0

    .line 11
    .line 12
    move v1, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v4, p0, LG/u;->h:Lj/B;

    .line 18
    .line 19
    iget-object v4, v4, Lj/B;->d:Lj/C;

    .line 20
    .line 21
    invoke-virtual {v4}, Lj/C;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_3

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_4

    .line 30
    :cond_1
    :goto_1
    const-string v4, "Compose:deactivate"

    .line 31
    .line 32
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    :try_start_1
    new-instance v4, LG/t;

    .line 36
    .line 37
    iget-object v5, p0, LG/u;->h:Lj/B;

    .line 38
    .line 39
    invoke-direct {v4, v5}, LG/t;-><init>(Lj/B;)V

    .line 40
    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    iget-object v1, p0, LG/u;->i:LG/F0;

    .line 45
    .line 46
    invoke-virtual {v1}, LG/F0;->d()LG/H0;

    .line 47
    .line 48
    .line 49
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    :try_start_2
    invoke-static {v1, v4}, LG/d;->z(LG/H0;LG/t;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 51
    .line 52
    .line 53
    :try_start_3
    invoke-virtual {v1, v3}, LG/H0;->e(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, LG/u;->e:LF0/n;

    .line 57
    .line 58
    invoke-virtual {v1}, LF0/n;->t()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, LG/t;->e()V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :catchall_1
    move-exception v1

    .line 66
    goto :goto_3

    .line 67
    :catchall_2
    move-exception v3

    .line 68
    invoke-virtual {v1, v2}, LG/H0;->e(Z)V

    .line 69
    .line 70
    .line 71
    throw v3

    .line 72
    :cond_2
    :goto_2
    invoke-virtual {v4}, LG/t;->d()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 73
    .line 74
    .line 75
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 76
    .line 77
    .line 78
    :cond_3
    iget-object v1, p0, LG/u;->j:LA/Z;

    .line 79
    .line 80
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lj/z;

    .line 83
    .line 84
    invoke-virtual {v1}, Lj/z;->a()V

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, LG/u;->m:LA/Z;

    .line 88
    .line 89
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v1, Lj/z;

    .line 92
    .line 93
    invoke-virtual {v1}, Lj/z;->a()V

    .line 94
    .line 95
    .line 96
    iget-object v1, p0, LG/u;->q:LA/Z;

    .line 97
    .line 98
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Lj/z;

    .line 101
    .line 102
    invoke-virtual {v1}, Lj/z;->a()V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, LG/u;->n:LH/a;

    .line 106
    .line 107
    iget-object v1, v1, LH/a;->i:LH/D;

    .line 108
    .line 109
    invoke-virtual {v1}, LH/D;->Q()V

    .line 110
    .line 111
    .line 112
    iget-object v1, p0, LG/u;->o:LH/a;

    .line 113
    .line 114
    iget-object v1, v1, LH/a;->i:LH/D;

    .line 115
    .line 116
    invoke-virtual {v1}, LH/D;->Q()V

    .line 117
    .line 118
    .line 119
    iget-object v1, p0, LG/u;->t:LG/p;

    .line 120
    .line 121
    iget-object v2, v1, LG/p;->D:LG/R0;

    .line 122
    .line 123
    iget-object v2, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 126
    .line 127
    .line 128
    iget-object v2, v1, LG/p;->r:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 131
    .line 132
    .line 133
    iget-object v2, v1, LG/p;->e:LH/a;

    .line 134
    .line 135
    iget-object v2, v2, LH/a;->i:LH/D;

    .line 136
    .line 137
    invoke-virtual {v2}, LH/D;->Q()V

    .line 138
    .line 139
    .line 140
    const/4 v2, 0x0

    .line 141
    iput-object v2, v1, LG/p;->u:LA/Z;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 142
    .line 143
    monitor-exit v0

    .line 144
    return-void

    .line 145
    :goto_3
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 146
    .line 147
    .line 148
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 149
    :goto_4
    monitor-exit v0

    .line 150
    throw v1
.end method

.method public final l()V
    .locals 7

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/u;->t:LG/p;

    .line 5
    .line 6
    iget-boolean v2, v1, LG/p;->E:Z

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-nez v2, :cond_6

    .line 10
    .line 11
    iget-boolean v2, p0, LG/u;->u:Z

    .line 12
    .line 13
    if-nez v2, :cond_5

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    iput-boolean v2, p0, LG/u;->u:Z

    .line 17
    .line 18
    sget-object v4, LG/i;->b:LO/o;

    .line 19
    .line 20
    iget-object v1, v1, LG/p;->K:LH/a;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, v1}, LG/u;->e(LH/a;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    :goto_0
    iget-object v1, p0, LG/u;->i:LG/F0;

    .line 32
    .line 33
    iget v1, v1, LG/F0;->e:I

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    if-lez v1, :cond_1

    .line 37
    .line 38
    move v1, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v1, v4

    .line 41
    :goto_1
    if-nez v1, :cond_2

    .line 42
    .line 43
    iget-object v5, p0, LG/u;->h:Lj/B;

    .line 44
    .line 45
    iget-object v5, v5, Lj/B;->d:Lj/C;

    .line 46
    .line 47
    invoke-virtual {v5}, Lj/C;->g()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-nez v5, :cond_4

    .line 52
    .line 53
    :cond_2
    new-instance v5, LG/t;

    .line 54
    .line 55
    iget-object v6, p0, LG/u;->h:Lj/B;

    .line 56
    .line 57
    invoke-direct {v5, v6}, LG/t;-><init>(Lj/B;)V

    .line 58
    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    iget-object v1, p0, LG/u;->i:LG/F0;

    .line 63
    .line 64
    invoke-virtual {v1}, LG/F0;->d()LG/H0;

    .line 65
    .line 66
    .line 67
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    :try_start_1
    invoke-static {v1, v5}, LG/d;->N(LG/H0;LG/t;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    .line 70
    .line 71
    :try_start_2
    invoke-virtual {v1, v2}, LG/H0;->e(Z)V

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, LG/u;->e:LF0/n;

    .line 75
    .line 76
    invoke-virtual {v1}, LF0/n;->b()V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, LG/u;->e:LF0/n;

    .line 80
    .line 81
    invoke-virtual {v1}, LF0/n;->t()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, LG/t;->e()V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_1
    move-exception v2

    .line 89
    invoke-virtual {v1, v4}, LG/H0;->e(Z)V

    .line 90
    .line 91
    .line 92
    throw v2

    .line 93
    :cond_3
    :goto_2
    invoke-virtual {v5}, LG/t;->d()V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget-object v1, p0, LG/u;->t:LG/p;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    const-string v2, "Compose:Composer.dispose"

    .line 102
    .line 103
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 104
    .line 105
    .line 106
    :try_start_3
    iget-object v2, v1, LG/p;->b:LG/r;

    .line 107
    .line 108
    invoke-virtual {v2, v1}, LG/r;->n(LG/p;)V

    .line 109
    .line 110
    .line 111
    iget-object v2, v1, LG/p;->D:LG/R0;

    .line 112
    .line 113
    iget-object v2, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 116
    .line 117
    .line 118
    iget-object v2, v1, LG/p;->r:Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 121
    .line 122
    .line 123
    iget-object v2, v1, LG/p;->e:LH/a;

    .line 124
    .line 125
    iget-object v2, v2, LH/a;->i:LH/D;

    .line 126
    .line 127
    invoke-virtual {v2}, LH/D;->Q()V

    .line 128
    .line 129
    .line 130
    iput-object v3, v1, LG/p;->u:LA/Z;

    .line 131
    .line 132
    iget-object v1, v1, LG/p;->a:LF0/n;

    .line 133
    .line 134
    invoke-virtual {v1}, LF0/n;->b()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 135
    .line 136
    .line 137
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :catchall_2
    move-exception v1

    .line 142
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 143
    .line 144
    .line 145
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 146
    :cond_5
    :goto_3
    monitor-exit v0

    .line 147
    iget-object v0, p0, LG/u;->d:LG/r;

    .line 148
    .line 149
    invoke-virtual {v0, p0}, LG/r;->o(LG/u;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_6
    :try_start_5
    const-string v1, "Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block."

    .line 154
    .line 155
    invoke-static {v1}, LG/d;->S(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 159
    :goto_4
    monitor-exit v0

    .line 160
    throw v1
.end method

.method public final m()V
    .locals 5

    .line 1
    iget-object v0, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    sget-object v1, LG/d;->g:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_3

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    instance-of v1, v2, Ljava/util/Set;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    check-cast v2, Ljava/util/Set;

    .line 24
    .line 25
    invoke-virtual {p0, v2, v4}, LG/u;->c(Ljava/util/Set;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    instance-of v1, v2, [Ljava/lang/Object;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    check-cast v2, [Ljava/util/Set;

    .line 34
    .line 35
    array-length v0, v2

    .line 36
    const/4 v1, 0x0

    .line 37
    :goto_0
    if-ge v1, v0, :cond_3

    .line 38
    .line 39
    aget-object v3, v2, v1

    .line 40
    .line 41
    invoke-virtual {p0, v3, v4}, LG/u;->c(Ljava/util/Set;Z)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v2, "corrupt pendingModifications drain: "

    .line 50
    .line 51
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, LG/d;->v(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v3

    .line 65
    :cond_2
    const-string v0, "pending composition has not been applied"

    .line 66
    .line 67
    invoke-static {v0}, LG/d;->v(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v3

    .line 71
    :cond_3
    :goto_1
    return-void
.end method

.method public final n()V
    .locals 5

    .line 1
    iget-object v0, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    sget-object v3, LG/d;->g:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_3

    .line 15
    .line 16
    instance-of v3, v2, Ljava/util/Set;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    check-cast v2, Ljava/util/Set;

    .line 22
    .line 23
    invoke-virtual {p0, v2, v4}, LG/u;->c(Ljava/util/Set;Z)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    instance-of v3, v2, [Ljava/lang/Object;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    check-cast v2, [Ljava/util/Set;

    .line 32
    .line 33
    array-length v0, v2

    .line 34
    move v1, v4

    .line 35
    :goto_0
    if-ge v1, v0, :cond_3

    .line 36
    .line 37
    aget-object v3, v2, v1

    .line 38
    .line 39
    invoke-virtual {p0, v3, v4}, LG/u;->c(Ljava/util/Set;Z)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    if-nez v2, :cond_2

    .line 46
    .line 47
    const-string v0, "calling recordModificationsOf and applyChanges concurrently is not supported"

    .line 48
    .line 49
    invoke-static {v0}, LG/d;->v(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v1

    .line 53
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v3, "corrupt pendingModifications drain: "

    .line 56
    .line 57
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, LG/d;->v(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v1

    .line 71
    :cond_3
    :goto_1
    return-void
.end method

.method public final o(Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-gtz v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-static {v0}, LG/d;->O(Z)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LG/u;->t:LG/p;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    .line 17
    :try_start_1
    invoke-virtual {v0, p1}, LG/p;->C(Ljava/util/ArrayList;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    .line 20
    :try_start_2
    invoke-virtual {v0}, LG/p;->i()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    invoke-virtual {v0}, LG/p;->a()V

    .line 26
    .line 27
    .line 28
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 29
    :catchall_1
    move-exception p1

    .line 30
    iget-object v0, p0, LG/u;->h:Lj/B;

    .line 31
    .line 32
    :try_start_3
    iget-object v1, v0, Lj/B;->d:Lj/C;

    .line 33
    .line 34
    invoke-virtual {v1}, Lj/C;->g()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    new-instance v1, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v1, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v1, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v1, v0, Lj/B;->d:Lj/C;

    .line 61
    .line 62
    invoke-virtual {v1}, Lj/C;->g()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_1

    .line 67
    .line 68
    const-string v1, "Compose:abandons"

    .line 69
    .line 70
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 71
    .line 72
    .line 73
    :try_start_4
    invoke-virtual {v0}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_0
    move-object v1, v0

    .line 78
    check-cast v1, LK1/e;

    .line 79
    .line 80
    iget-object v1, v1, LK1/e;->e:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, LK1/g;

    .line 83
    .line 84
    invoke-virtual {v1}, LK1/g;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_0

    .line 89
    .line 90
    move-object v1, v0

    .line 91
    check-cast v1, LK1/e;

    .line 92
    .line 93
    iget-object v1, v1, LK1/e;->e:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v1, LK1/g;

    .line 96
    .line 97
    invoke-virtual {v1}, LK1/g;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, LG/A0;

    .line 102
    .line 103
    move-object v2, v0

    .line 104
    check-cast v2, LK1/e;

    .line 105
    .line 106
    invoke-virtual {v2}, LK1/e;->remove()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v1}, LG/A0;->c()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :catchall_2
    move-exception p1

    .line 114
    goto :goto_1

    .line 115
    :cond_0
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 120
    .line 121
    .line 122
    throw p1

    .line 123
    :cond_1
    :goto_2
    throw p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 124
    :catch_0
    move-exception p1

    .line 125
    invoke-virtual {p0}, LG/u;->a()V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :cond_2
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Lr1/g;

    .line 134
    .line 135
    iget-object p1, p1, Lr1/g;->d:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast p1, LG/a0;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    const/4 p1, 0x0

    .line 143
    throw p1
.end method

.method public final p(LG/s0;Ljava/lang/Object;)I
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, LG/s0;->a:I

    .line 8
    .line 9
    and-int/lit8 v4, v3, 0x2

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    or-int/lit8 v3, v3, 0x4

    .line 14
    .line 15
    iput v3, v0, LG/s0;->a:I

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, LG/s0;->c:LG/c;

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    if-eqz v3, :cond_e

    .line 21
    .line 22
    invoke-virtual {v3}, LG/c;->a()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_1

    .line 27
    .line 28
    goto/16 :goto_8

    .line 29
    .line 30
    :cond_1
    iget-object v5, v1, LG/u;->i:LG/F0;

    .line 31
    .line 32
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, LG/c;->a()Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_2

    .line 40
    .line 41
    iget-object v6, v5, LG/F0;->k:Ljava/util/ArrayList;

    .line 42
    .line 43
    iget v7, v3, LG/c;->a:I

    .line 44
    .line 45
    iget v8, v5, LG/F0;->e:I

    .line 46
    .line 47
    invoke-static {v6, v7, v8}, LG/d;->P(Ljava/util/ArrayList;II)I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-ltz v6, :cond_2

    .line 52
    .line 53
    iget-object v5, v5, LG/F0;->k:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v5, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const/4 v3, 0x0

    .line 68
    :goto_0
    if-nez v3, :cond_3

    .line 69
    .line 70
    iget-object v0, v1, LG/u;->g:Ljava/lang/Object;

    .line 71
    .line 72
    monitor-enter v0

    .line 73
    monitor-exit v0

    .line 74
    return v4

    .line 75
    :cond_3
    iget-object v3, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 76
    .line 77
    if-eqz v3, :cond_e

    .line 78
    .line 79
    iget-object v3, v1, LG/u;->g:Ljava/lang/Object;

    .line 80
    .line 81
    monitor-enter v3

    .line 82
    const/4 v5, 0x2

    .line 83
    :try_start_0
    iget-object v6, v1, LG/u;->t:LG/p;

    .line 84
    .line 85
    iget-boolean v7, v6, LG/p;->E:Z

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    if-eqz v7, :cond_4

    .line 89
    .line 90
    invoke-virtual {v6, v0, v2}, LG/p;->a0(LG/s0;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    if-eqz v6, :cond_4

    .line 95
    .line 96
    const/4 v6, 0x1

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    move v6, v8

    .line 99
    :goto_1
    if-eqz v6, :cond_5

    .line 100
    .line 101
    monitor-exit v3

    .line 102
    const/4 v0, 0x4

    .line 103
    goto/16 :goto_6

    .line 104
    .line 105
    :cond_5
    :try_start_1
    invoke-virtual/range {p0 .. p0}, LG/u;->s()V

    .line 106
    .line 107
    .line 108
    if-nez v2, :cond_6

    .line 109
    .line 110
    iget-object v2, v1, LG/u;->q:LA/Z;

    .line 111
    .line 112
    sget-object v6, LG/W;->h:LG/W;

    .line 113
    .line 114
    iget-object v2, v2, LA/Z;->e:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v2, Lj/z;

    .line 117
    .line 118
    invoke-virtual {v2, v0, v6}, Lj/z;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_4

    .line 122
    .line 123
    :catchall_0
    move-exception v0

    .line 124
    goto/16 :goto_7

    .line 125
    .line 126
    :cond_6
    instance-of v6, v2, LG/F;

    .line 127
    .line 128
    if-nez v6, :cond_7

    .line 129
    .line 130
    iget-object v2, v1, LG/u;->q:LA/Z;

    .line 131
    .line 132
    sget-object v6, LG/W;->h:LG/W;

    .line 133
    .line 134
    iget-object v2, v2, LA/Z;->e:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v2, Lj/z;

    .line 137
    .line 138
    invoke-virtual {v2, v0, v6}, Lj/z;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_7
    iget-object v6, v1, LG/u;->q:LA/Z;

    .line 143
    .line 144
    iget-object v6, v6, LA/Z;->e:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v6, Lj/z;

    .line 147
    .line 148
    invoke-virtual {v6, v0}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    if-eqz v6, :cond_c

    .line 153
    .line 154
    instance-of v7, v6, Lj/C;

    .line 155
    .line 156
    if-eqz v7, :cond_b

    .line 157
    .line 158
    check-cast v6, Lj/C;

    .line 159
    .line 160
    iget-object v7, v6, Lj/C;->b:[Ljava/lang/Object;

    .line 161
    .line 162
    iget-object v6, v6, Lj/C;->a:[J

    .line 163
    .line 164
    array-length v9, v6

    .line 165
    sub-int/2addr v9, v5

    .line 166
    if-ltz v9, :cond_c

    .line 167
    .line 168
    move v10, v8

    .line 169
    :goto_2
    aget-wide v11, v6, v10

    .line 170
    .line 171
    not-long v13, v11

    .line 172
    const/4 v15, 0x7

    .line 173
    shl-long/2addr v13, v15

    .line 174
    and-long/2addr v13, v11

    .line 175
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    and-long/2addr v13, v15

    .line 181
    cmp-long v13, v13, v15

    .line 182
    .line 183
    if-eqz v13, :cond_a

    .line 184
    .line 185
    sub-int v13, v10, v9

    .line 186
    .line 187
    not-int v13, v13

    .line 188
    ushr-int/lit8 v13, v13, 0x1f

    .line 189
    .line 190
    const/16 v14, 0x8

    .line 191
    .line 192
    rsub-int/lit8 v13, v13, 0x8

    .line 193
    .line 194
    move v15, v8

    .line 195
    :goto_3
    if-ge v15, v13, :cond_9

    .line 196
    .line 197
    const-wide/16 v16, 0xff

    .line 198
    .line 199
    and-long v16, v11, v16

    .line 200
    .line 201
    const-wide/16 v18, 0x80

    .line 202
    .line 203
    cmp-long v16, v16, v18

    .line 204
    .line 205
    if-gez v16, :cond_8

    .line 206
    .line 207
    shl-int/lit8 v16, v10, 0x3

    .line 208
    .line 209
    add-int v16, v16, v15

    .line 210
    .line 211
    aget-object v4, v7, v16

    .line 212
    .line 213
    sget-object v5, LG/W;->h:LG/W;

    .line 214
    .line 215
    if-ne v4, v5, :cond_8

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_8
    shr-long/2addr v11, v14

    .line 219
    add-int/lit8 v15, v15, 0x1

    .line 220
    .line 221
    const/4 v5, 0x2

    .line 222
    goto :goto_3

    .line 223
    :cond_9
    if-ne v13, v14, :cond_c

    .line 224
    .line 225
    :cond_a
    if-eq v10, v9, :cond_c

    .line 226
    .line 227
    add-int/lit8 v10, v10, 0x1

    .line 228
    .line 229
    const/4 v5, 0x2

    .line 230
    goto :goto_2

    .line 231
    :cond_b
    sget-object v4, LG/W;->h:LG/W;

    .line 232
    .line 233
    if-ne v6, v4, :cond_c

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_c
    iget-object v4, v1, LG/u;->q:LA/Z;

    .line 237
    .line 238
    invoke-virtual {v4, v0, v2}, LA/Z;->n(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 239
    .line 240
    .line 241
    :goto_4
    monitor-exit v3

    .line 242
    iget-object v0, v1, LG/u;->d:LG/r;

    .line 243
    .line 244
    invoke-virtual {v0, v1}, LG/r;->i(LG/u;)V

    .line 245
    .line 246
    .line 247
    iget-object v0, v1, LG/u;->t:LG/p;

    .line 248
    .line 249
    iget-boolean v0, v0, LG/p;->E:Z

    .line 250
    .line 251
    if-eqz v0, :cond_d

    .line 252
    .line 253
    const/4 v4, 0x3

    .line 254
    goto :goto_5

    .line 255
    :cond_d
    const/4 v4, 0x2

    .line 256
    :goto_5
    move v0, v4

    .line 257
    :goto_6
    return v0

    .line 258
    :goto_7
    monitor-exit v3

    .line 259
    throw v0

    .line 260
    :cond_e
    :goto_8
    return v4
.end method

.method public final q()V
    .locals 7

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/u;->i:LG/F0;

    .line 5
    .line 6
    iget-object v1, v1, LG/F0;->f:[Ljava/lang/Object;

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_2

    .line 11
    .line 12
    aget-object v4, v1, v3

    .line 13
    .line 14
    instance-of v5, v4, LG/s0;

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    check-cast v4, LG/s0;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    move-object v4, v6

    .line 25
    :goto_1
    if-eqz v4, :cond_1

    .line 26
    .line 27
    iget-object v5, v4, LG/s0;->b:LG/u;

    .line 28
    .line 29
    if-eqz v5, :cond_1

    .line 30
    .line 31
    invoke-virtual {v5, v4, v6}, LG/u;->p(LG/s0;Ljava/lang/Object;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    monitor-exit v0

    .line 38
    return-void

    .line 39
    :goto_2
    monitor-exit v0

    .line 40
    throw v1
.end method

.method public final r(Ljava/lang/Object;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LG/u;->j:LA/Z;

    .line 6
    .line 7
    iget-object v2, v2, LA/Z;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lj/z;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_4

    .line 16
    .line 17
    instance-of v3, v2, Lj/C;

    .line 18
    .line 19
    iget-object v4, v0, LG/u;->p:LA/Z;

    .line 20
    .line 21
    const/4 v5, 0x4

    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    check-cast v2, Lj/C;

    .line 25
    .line 26
    iget-object v3, v2, Lj/C;->b:[Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v2, v2, Lj/C;->a:[J

    .line 29
    .line 30
    array-length v6, v2

    .line 31
    add-int/lit8 v6, v6, -0x2

    .line 32
    .line 33
    if-ltz v6, :cond_4

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    move v8, v7

    .line 37
    :goto_0
    aget-wide v9, v2, v8

    .line 38
    .line 39
    not-long v11, v9

    .line 40
    const/4 v13, 0x7

    .line 41
    shl-long/2addr v11, v13

    .line 42
    and-long/2addr v11, v9

    .line 43
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long/2addr v11, v13

    .line 49
    cmp-long v11, v11, v13

    .line 50
    .line 51
    if-eqz v11, :cond_2

    .line 52
    .line 53
    sub-int v11, v8, v6

    .line 54
    .line 55
    not-int v11, v11

    .line 56
    ushr-int/lit8 v11, v11, 0x1f

    .line 57
    .line 58
    const/16 v12, 0x8

    .line 59
    .line 60
    rsub-int/lit8 v11, v11, 0x8

    .line 61
    .line 62
    move v13, v7

    .line 63
    :goto_1
    if-ge v13, v11, :cond_1

    .line 64
    .line 65
    const-wide/16 v14, 0xff

    .line 66
    .line 67
    and-long/2addr v14, v9

    .line 68
    const-wide/16 v16, 0x80

    .line 69
    .line 70
    cmp-long v14, v14, v16

    .line 71
    .line 72
    if-gez v14, :cond_0

    .line 73
    .line 74
    shl-int/lit8 v14, v8, 0x3

    .line 75
    .line 76
    add-int/2addr v14, v13

    .line 77
    aget-object v14, v3, v14

    .line 78
    .line 79
    check-cast v14, LG/s0;

    .line 80
    .line 81
    invoke-virtual {v14, v1}, LG/s0;->c(Ljava/lang/Object;)I

    .line 82
    .line 83
    .line 84
    move-result v15

    .line 85
    if-ne v15, v5, :cond_0

    .line 86
    .line 87
    invoke-virtual {v4, v1, v14}, LA/Z;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    shr-long/2addr v9, v12

    .line 91
    add-int/lit8 v13, v13, 0x1

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    if-ne v11, v12, :cond_4

    .line 95
    .line 96
    :cond_2
    if-eq v8, v6, :cond_4

    .line 97
    .line 98
    add-int/lit8 v8, v8, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    check-cast v2, LG/s0;

    .line 102
    .line 103
    invoke-virtual {v2, v1}, LG/s0;->c(Ljava/lang/Object;)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-ne v3, v5, :cond_4

    .line 108
    .line 109
    invoke-virtual {v4, v1, v2}, LA/Z;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    iget-object v0, p0, LG/u;->s:LG/x;

    .line 2
    .line 3
    iget-boolean v0, v0, LG/x;->a:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LG/u;->d:LG/r;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {v0, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public final t(Ljava/util/Set;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, LI/f;

    .line 6
    .line 7
    iget-object v3, v0, LG/u;->m:LA/Z;

    .line 8
    .line 9
    iget-object v4, v0, LG/u;->j:LA/Z;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    if-eqz v2, :cond_4

    .line 14
    .line 15
    check-cast v1, LI/f;

    .line 16
    .line 17
    iget-object v1, v1, LI/f;->d:Lj/C;

    .line 18
    .line 19
    iget-object v2, v1, Lj/C;->b:[Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v1, v1, Lj/C;->a:[J

    .line 22
    .line 23
    array-length v7, v1

    .line 24
    add-int/lit8 v7, v7, -0x2

    .line 25
    .line 26
    if-ltz v7, :cond_7

    .line 27
    .line 28
    move v8, v5

    .line 29
    :goto_0
    aget-wide v9, v1, v8

    .line 30
    .line 31
    not-long v11, v9

    .line 32
    const/4 v13, 0x7

    .line 33
    shl-long/2addr v11, v13

    .line 34
    and-long/2addr v11, v9

    .line 35
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v11, v13

    .line 41
    cmp-long v11, v11, v13

    .line 42
    .line 43
    if-eqz v11, :cond_3

    .line 44
    .line 45
    sub-int v11, v8, v7

    .line 46
    .line 47
    not-int v11, v11

    .line 48
    ushr-int/lit8 v11, v11, 0x1f

    .line 49
    .line 50
    const/16 v12, 0x8

    .line 51
    .line 52
    rsub-int/lit8 v11, v11, 0x8

    .line 53
    .line 54
    move v13, v5

    .line 55
    :goto_1
    if-ge v13, v11, :cond_2

    .line 56
    .line 57
    const-wide/16 v14, 0xff

    .line 58
    .line 59
    and-long/2addr v14, v9

    .line 60
    const-wide/16 v16, 0x80

    .line 61
    .line 62
    cmp-long v14, v14, v16

    .line 63
    .line 64
    if-gez v14, :cond_1

    .line 65
    .line 66
    shl-int/lit8 v14, v8, 0x3

    .line 67
    .line 68
    add-int/2addr v14, v13

    .line 69
    aget-object v14, v2, v14

    .line 70
    .line 71
    iget-object v15, v4, LA/Z;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v15, Lj/z;

    .line 74
    .line 75
    invoke-virtual {v15, v14}, Lj/z;->b(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v15

    .line 79
    if-nez v15, :cond_0

    .line 80
    .line 81
    iget-object v15, v3, LA/Z;->e:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v15, Lj/z;

    .line 84
    .line 85
    invoke-virtual {v15, v14}, Lj/z;->b(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v14

    .line 89
    if-eqz v14, :cond_1

    .line 90
    .line 91
    :cond_0
    return v6

    .line 92
    :cond_1
    shr-long/2addr v9, v12

    .line 93
    add-int/lit8 v13, v13, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    if-ne v11, v12, :cond_7

    .line 97
    .line 98
    :cond_3
    if-eq v8, v7, :cond_7

    .line 99
    .line 100
    add-int/lit8 v8, v8, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    check-cast v1, Ljava/lang/Iterable;

    .line 104
    .line 105
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_7

    .line 114
    .line 115
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iget-object v7, v4, LA/Z;->e:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v7, Lj/z;

    .line 122
    .line 123
    invoke-virtual {v7, v2}, Lj/z;->b(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-nez v7, :cond_6

    .line 128
    .line 129
    iget-object v7, v3, LA/Z;->e:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v7, Lj/z;

    .line 132
    .line 133
    invoke-virtual {v7, v2}, Lj/z;->b(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_5

    .line 138
    .line 139
    :cond_6
    return v6

    .line 140
    :cond_7
    return v5
.end method

.method public final u()Z
    .locals 5

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, LG/u;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    .line 6
    .line 7
    :try_start_1
    iget-object v1, p0, LG/u;->q:LA/Z;

    .line 8
    .line 9
    new-instance v2, LA/Z;

    .line 10
    .line 11
    const/16 v3, 0x9

    .line 12
    .line 13
    invoke-direct {v2, v3}, LA/Z;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, LG/u;->q:LA/Z;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    :try_start_2
    invoke-virtual {p0}, LG/u;->s()V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LG/u;->t:LG/p;

    .line 22
    .line 23
    invoke-virtual {v2, v1}, LG/p;->F(LA/Z;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, LG/u;->n()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception v2

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    monitor-exit v0

    .line 38
    return v2

    .line 39
    :goto_1
    :try_start_3
    iput-object v1, p0, LG/u;->q:LA/Z;

    .line 40
    .line 41
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 42
    :goto_2
    :try_start_4
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 43
    .line 44
    iget-object v2, v2, Lj/B;->d:Lj/C;

    .line 45
    .line 46
    invoke-virtual {v2}, Lj/C;->g()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    iget-object v2, p0, LG/u;->h:Lj/B;

    .line 53
    .line 54
    new-instance v3, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance v3, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v3, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v3, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    iget-object v3, v2, Lj/B;->d:Lj/C;

    .line 75
    .line 76
    invoke-virtual {v3}, Lj/C;->g()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-nez v3, :cond_2

    .line 81
    .line 82
    const-string v3, "Compose:abandons"

    .line 83
    .line 84
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    .line 86
    .line 87
    :try_start_5
    invoke-virtual {v2}, Lj/B;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    :goto_3
    move-object v3, v2

    .line 92
    check-cast v3, LK1/e;

    .line 93
    .line 94
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v3, LK1/g;

    .line 97
    .line 98
    invoke-virtual {v3}, LK1/g;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_1

    .line 103
    .line 104
    move-object v3, v2

    .line 105
    check-cast v3, LK1/e;

    .line 106
    .line 107
    iget-object v3, v3, LK1/e;->e:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v3, LK1/g;

    .line 110
    .line 111
    invoke-virtual {v3}, LK1/g;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    check-cast v3, LG/A0;

    .line 116
    .line 117
    move-object v4, v2

    .line 118
    check-cast v4, LK1/e;

    .line 119
    .line 120
    invoke-virtual {v4}, LK1/e;->remove()V

    .line 121
    .line 122
    .line 123
    invoke-interface {v3}, LG/A0;->c()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :catchall_1
    move-exception v1

    .line 128
    goto :goto_4

    .line 129
    :cond_1
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 130
    .line 131
    .line 132
    goto :goto_5

    .line 133
    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 134
    .line 135
    .line 136
    throw v1

    .line 137
    :catchall_2
    move-exception v1

    .line 138
    goto :goto_7

    .line 139
    :catch_1
    move-exception v1

    .line 140
    goto :goto_6

    .line 141
    :cond_2
    :goto_5
    throw v1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 142
    :goto_6
    :try_start_7
    invoke-virtual {p0}, LG/u;->a()V

    .line 143
    .line 144
    .line 145
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 146
    :goto_7
    monitor-exit v0

    .line 147
    throw v1
.end method

.method public final v(LI/f;)V
    .locals 4

    .line 1
    :goto_0
    iget-object v0, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    move v2, v1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    sget-object v2, LG/d;->g:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    :goto_1
    if-eqz v2, :cond_1

    .line 19
    .line 20
    move-object v2, p1

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    instance-of v2, v0, Ljava/util/Set;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    new-array v2, v2, [Ljava/util/Set;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    aput-object v0, v2, v3

    .line 31
    .line 32
    aput-object p1, v2, v1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    instance-of v1, v0, [Ljava/lang/Object;

    .line 36
    .line 37
    if-eqz v1, :cond_6

    .line 38
    .line 39
    const-string v1, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>"

    .line 40
    .line 41
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    move-object v1, v0

    .line 45
    check-cast v1, [Ljava/util/Set;

    .line 46
    .line 47
    const-string v2, "<this>"

    .line 48
    .line 49
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    array-length v2, v1

    .line 53
    add-int/lit8 v3, v2, 0x1

    .line 54
    .line 55
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    aput-object p1, v1, v2

    .line 60
    .line 61
    move-object v2, v1

    .line 62
    :goto_2
    iget-object v1, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 63
    .line 64
    :cond_3
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_5

    .line 69
    .line 70
    if-nez v0, :cond_4

    .line 71
    .line 72
    iget-object p1, p0, LG/u;->g:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter p1

    .line 75
    :try_start_0
    invoke-virtual {p0}, LG/u;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    monitor-exit p1

    .line 79
    goto :goto_3

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    monitor-exit p1

    .line 82
    throw v0

    .line 83
    :cond_4
    :goto_3
    return-void

    .line 84
    :cond_5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eq v3, v0, :cond_3

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 92
    .line 93
    new-instance v0, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v1, "corrupt pendingModifications: "

    .line 96
    .line 97
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, LG/u;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1
.end method

.method public final w(Ljava/lang/Object;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LG/u;->t:LG/p;

    .line 6
    .line 7
    iget v3, v2, LG/p;->z:I

    .line 8
    .line 9
    if-lez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_7

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v2}, LG/p;->y()LG/s0;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_c

    .line 18
    .line 19
    iget v3, v2, LG/s0;->a:I

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    or-int/2addr v3, v4

    .line 23
    iput v3, v2, LG/s0;->a:I

    .line 24
    .line 25
    and-int/lit8 v3, v3, 0x20

    .line 26
    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object v3, v2, LG/s0;->f:Lj/w;

    .line 31
    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    new-instance v3, Lj/w;

    .line 35
    .line 36
    invoke-direct {v3}, Lj/w;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v3, v2, LG/s0;->f:Lj/w;

    .line 40
    .line 41
    :cond_2
    iget v5, v2, LG/s0;->e:I

    .line 42
    .line 43
    invoke-virtual {v3, v1}, Lj/w;->b(Ljava/lang/Object;)I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-gez v6, :cond_3

    .line 48
    .line 49
    not-int v6, v6

    .line 50
    const/4 v7, -0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object v7, v3, Lj/w;->c:[I

    .line 53
    .line 54
    aget v7, v7, v6

    .line 55
    .line 56
    :goto_0
    iget-object v8, v3, Lj/w;->b:[Ljava/lang/Object;

    .line 57
    .line 58
    aput-object v1, v8, v6

    .line 59
    .line 60
    iget-object v3, v3, Lj/w;->c:[I

    .line 61
    .line 62
    aput v5, v3, v6

    .line 63
    .line 64
    iget v3, v2, LG/s0;->e:I

    .line 65
    .line 66
    if-ne v7, v3, :cond_4

    .line 67
    .line 68
    goto/16 :goto_7

    .line 69
    .line 70
    :cond_4
    :goto_1
    instance-of v3, v1, LQ/y;

    .line 71
    .line 72
    if-eqz v3, :cond_5

    .line 73
    .line 74
    move-object v3, v1

    .line 75
    check-cast v3, LQ/y;

    .line 76
    .line 77
    invoke-virtual {v3, v4}, LQ/y;->f(I)V

    .line 78
    .line 79
    .line 80
    :cond_5
    iget-object v3, v0, LG/u;->j:LA/Z;

    .line 81
    .line 82
    invoke-virtual {v3, v1, v2}, LA/Z;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    instance-of v3, v1, LG/F;

    .line 86
    .line 87
    if-eqz v3, :cond_c

    .line 88
    .line 89
    move-object v3, v1

    .line 90
    check-cast v3, LG/F;

    .line 91
    .line 92
    invoke-virtual {v3}, LG/F;->h()LG/E;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    iget-object v6, v0, LG/u;->m:LA/Z;

    .line 97
    .line 98
    invoke-virtual {v6, v1}, LA/Z;->y(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v7, v5, LG/E;->e:Lj/w;

    .line 102
    .line 103
    iget-object v8, v7, Lj/w;->b:[Ljava/lang/Object;

    .line 104
    .line 105
    iget-object v7, v7, Lj/w;->a:[J

    .line 106
    .line 107
    array-length v9, v7

    .line 108
    add-int/lit8 v9, v9, -0x2

    .line 109
    .line 110
    if-ltz v9, :cond_a

    .line 111
    .line 112
    const/4 v11, 0x0

    .line 113
    :goto_2
    aget-wide v12, v7, v11

    .line 114
    .line 115
    not-long v14, v12

    .line 116
    const/16 v16, 0x7

    .line 117
    .line 118
    shl-long v14, v14, v16

    .line 119
    .line 120
    and-long/2addr v14, v12

    .line 121
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    and-long v14, v14, v16

    .line 127
    .line 128
    cmp-long v14, v14, v16

    .line 129
    .line 130
    if-eqz v14, :cond_9

    .line 131
    .line 132
    sub-int v14, v11, v9

    .line 133
    .line 134
    not-int v14, v14

    .line 135
    ushr-int/lit8 v14, v14, 0x1f

    .line 136
    .line 137
    const/16 v15, 0x8

    .line 138
    .line 139
    rsub-int/lit8 v14, v14, 0x8

    .line 140
    .line 141
    const/4 v10, 0x0

    .line 142
    :goto_3
    if-ge v10, v14, :cond_8

    .line 143
    .line 144
    const-wide/16 v17, 0xff

    .line 145
    .line 146
    and-long v17, v12, v17

    .line 147
    .line 148
    const-wide/16 v19, 0x80

    .line 149
    .line 150
    cmp-long v17, v17, v19

    .line 151
    .line 152
    if-gez v17, :cond_7

    .line 153
    .line 154
    shl-int/lit8 v17, v11, 0x3

    .line 155
    .line 156
    add-int v17, v17, v10

    .line 157
    .line 158
    aget-object v17, v8, v17

    .line 159
    .line 160
    move-object/from16 v15, v17

    .line 161
    .line 162
    check-cast v15, LQ/x;

    .line 163
    .line 164
    instance-of v4, v15, LQ/y;

    .line 165
    .line 166
    if-eqz v4, :cond_6

    .line 167
    .line 168
    move-object v4, v15

    .line 169
    check-cast v4, LQ/y;

    .line 170
    .line 171
    const/4 v0, 0x1

    .line 172
    invoke-virtual {v4, v0}, LQ/y;->f(I)V

    .line 173
    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_6
    const/4 v0, 0x1

    .line 177
    :goto_4
    invoke-virtual {v6, v15, v1}, LA/Z;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    const/16 v4, 0x8

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_7
    move v0, v4

    .line 184
    move v4, v15

    .line 185
    :goto_5
    shr-long/2addr v12, v4

    .line 186
    add-int/lit8 v10, v10, 0x1

    .line 187
    .line 188
    move v15, v4

    .line 189
    move v4, v0

    .line 190
    move-object/from16 v0, p0

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_8
    move v0, v4

    .line 194
    move v4, v15

    .line 195
    if-ne v14, v4, :cond_a

    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_9
    move v0, v4

    .line 199
    :goto_6
    if-eq v11, v9, :cond_a

    .line 200
    .line 201
    add-int/lit8 v11, v11, 0x1

    .line 202
    .line 203
    move v4, v0

    .line 204
    move-object/from16 v0, p0

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_a
    iget-object v0, v5, LG/E;->f:Ljava/lang/Object;

    .line 208
    .line 209
    iget-object v1, v2, LG/s0;->g:Lj/z;

    .line 210
    .line 211
    if-nez v1, :cond_b

    .line 212
    .line 213
    new-instance v1, Lj/z;

    .line 214
    .line 215
    invoke-direct {v1}, Lj/z;-><init>()V

    .line 216
    .line 217
    .line 218
    iput-object v1, v2, LG/s0;->g:Lj/z;

    .line 219
    .line 220
    :cond_b
    invoke-virtual {v1, v3, v0}, Lj/z;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_c
    :goto_7
    return-void
.end method

.method public final x(Ljava/lang/Object;)V
    .locals 14

    .line 1
    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, LG/u;->r(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LG/u;->m:LA/Z;

    .line 8
    .line 9
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Lj/z;

    .line 12
    .line 13
    invoke-virtual {v1, p1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_4

    .line 18
    .line 19
    instance-of v1, p1, Lj/C;

    .line 20
    .line 21
    if-eqz v1, :cond_3

    .line 22
    .line 23
    check-cast p1, Lj/C;

    .line 24
    .line 25
    iget-object v1, p1, Lj/C;->b:[Ljava/lang/Object;

    .line 26
    .line 27
    iget-object p1, p1, Lj/C;->a:[J

    .line 28
    .line 29
    array-length v2, p1

    .line 30
    add-int/lit8 v2, v2, -0x2

    .line 31
    .line 32
    if-ltz v2, :cond_4

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    move v4, v3

    .line 36
    :goto_0
    aget-wide v5, p1, v4

    .line 37
    .line 38
    not-long v7, v5

    .line 39
    const/4 v9, 0x7

    .line 40
    shl-long/2addr v7, v9

    .line 41
    and-long/2addr v7, v5

    .line 42
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    and-long/2addr v7, v9

    .line 48
    cmp-long v7, v7, v9

    .line 49
    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    sub-int v7, v4, v2

    .line 53
    .line 54
    not-int v7, v7

    .line 55
    ushr-int/lit8 v7, v7, 0x1f

    .line 56
    .line 57
    const/16 v8, 0x8

    .line 58
    .line 59
    rsub-int/lit8 v7, v7, 0x8

    .line 60
    .line 61
    move v9, v3

    .line 62
    :goto_1
    if-ge v9, v7, :cond_1

    .line 63
    .line 64
    const-wide/16 v10, 0xff

    .line 65
    .line 66
    and-long/2addr v10, v5

    .line 67
    const-wide/16 v12, 0x80

    .line 68
    .line 69
    cmp-long v10, v10, v12

    .line 70
    .line 71
    if-gez v10, :cond_0

    .line 72
    .line 73
    shl-int/lit8 v10, v4, 0x3

    .line 74
    .line 75
    add-int/2addr v10, v9

    .line 76
    aget-object v10, v1, v10

    .line 77
    .line 78
    check-cast v10, LG/F;

    .line 79
    .line 80
    invoke-virtual {p0, v10}, LG/u;->r(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_3

    .line 86
    :cond_0
    :goto_2
    shr-long/2addr v5, v8

    .line 87
    add-int/lit8 v9, v9, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    if-ne v7, v8, :cond_4

    .line 91
    .line 92
    :cond_2
    if-eq v4, v2, :cond_4

    .line 93
    .line 94
    add-int/lit8 v4, v4, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    check-cast p1, LG/F;

    .line 98
    .line 99
    invoke-virtual {p0, p1}, LG/u;->r(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    :cond_4
    monitor-exit v0

    .line 103
    return-void

    .line 104
    :goto_3
    monitor-exit v0

    .line 105
    throw p1
.end method
