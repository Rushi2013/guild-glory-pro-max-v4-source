.class public final Lz/k;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/w;
.implements Lq0/o;
.implements Lq0/m0;


# instance fields
.field public A:Lz/j;

.field public B:Lz/i;

.field public q:Ljava/lang/String;

.field public r:Lz0/G;

.field public s:LE0/e;

.field public t:I

.field public u:Z

.field public v:I

.field public w:I

.field public x:LA/Z;

.field public y:Ljava/util/Map;

.field public z:Lz/e;


# virtual methods
.method public final C(Lx0/i;)V
    .locals 8

    .line 1
    const/4 v0, 0x6

    .line 2
    iget-object v1, p0, Lz/k;->A:Lz/j;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    new-instance v1, Lz/j;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p0, v2}, Lz/j;-><init>(Lz/k;I)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lz/k;->A:Lz/j;

    .line 13
    .line 14
    :cond_0
    new-instance v2, Lz0/f;

    .line 15
    .line 16
    iget-object v3, p0, Lz/k;->q:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v2, v3, v4, v0}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    .line 20
    .line 21
    .line 22
    sget-object v3, Lx0/r;->a:[LJ1/d;

    .line 23
    .line 24
    sget-object v3, Lx0/p;->u:Lx0/s;

    .line 25
    .line 26
    invoke-static {v2}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {p1, v3, v2}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lz/k;->B:Lz/i;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget-boolean v3, v2, Lz/i;->c:Z

    .line 38
    .line 39
    sget-object v5, Lx0/p;->w:Lx0/s;

    .line 40
    .line 41
    sget-object v6, Lx0/r;->a:[LJ1/d;

    .line 42
    .line 43
    const/16 v7, 0xf

    .line 44
    .line 45
    aget-object v7, v6, v7

    .line 46
    .line 47
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v5, p1, v3}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance v3, Lz0/f;

    .line 55
    .line 56
    iget-object v2, v2, Lz/i;->b:Ljava/lang/String;

    .line 57
    .line 58
    invoke-direct {v3, v2, v4, v0}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    .line 59
    .line 60
    .line 61
    sget-object v2, Lx0/p;->v:Lx0/s;

    .line 62
    .line 63
    const/16 v5, 0xe

    .line 64
    .line 65
    aget-object v5, v6, v5

    .line 66
    .line 67
    invoke-virtual {v2, p1, v3}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    new-instance v2, Lz/j;

    .line 71
    .line 72
    const/4 v3, 0x1

    .line 73
    invoke-direct {v2, p0, v3}, Lz/j;-><init>(Lz/k;I)V

    .line 74
    .line 75
    .line 76
    sget-object v3, Lx0/h;->j:Lx0/s;

    .line 77
    .line 78
    new-instance v5, Lx0/a;

    .line 79
    .line 80
    invoke-direct {v5, v4, v2}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v3, v5}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    new-instance v2, Lz/j;

    .line 87
    .line 88
    const/4 v3, 0x2

    .line 89
    invoke-direct {v2, p0, v3}, Lz/j;-><init>(Lz/k;I)V

    .line 90
    .line 91
    .line 92
    sget-object v3, Lx0/h;->k:Lx0/s;

    .line 93
    .line 94
    new-instance v5, Lx0/a;

    .line 95
    .line 96
    invoke-direct {v5, v4, v2}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v3, v5}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    new-instance v2, Lw/i;

    .line 103
    .line 104
    invoke-direct {v2, v0, p0}, Lw/i;-><init>(ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    sget-object v0, Lx0/h;->l:Lx0/s;

    .line 108
    .line 109
    new-instance v3, Lx0/a;

    .line 110
    .line 111
    invoke-direct {v3, v4, v2}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0, v3}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p1, v1}, Lx0/r;->c(Lx0/i;Lkotlin/jvm/functions/Function1;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final a(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz/k;->x0(LL0/b;)Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p3, p1}, Lz/e;->a(ILL0/k;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final c(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz/k;->x0(LL0/b;)Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Lz/e;->d(LL0/k;)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lz0/q;->c()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Lw/N;->k(F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final d(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz/k;->x0(LL0/b;)Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p3, p1}, Lz/e;->a(ILL0/k;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final e(Lq0/F;)V
    .locals 12

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lz/k;->x0(LL0/b;)Lz/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, v0, Lz/e;->j:Lz0/a;

    .line 11
    .line 12
    if-eqz v1, :cond_b

    .line 13
    .line 14
    iget-object p1, p1, Lq0/F;->d:Lb0/b;

    .line 15
    .line 16
    iget-object p1, p1, Lb0/b;->e:LF0/n;

    .line 17
    .line 18
    invoke-virtual {p1}, LF0/n;->h()LZ/p;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-boolean v9, v0, Lz/e;->k:Z

    .line 23
    .line 24
    if-eqz v9, :cond_1

    .line 25
    .line 26
    iget-wide v2, v0, Lz/e;->l:J

    .line 27
    .line 28
    const/16 v0, 0x20

    .line 29
    .line 30
    shr-long v4, v2, v0

    .line 31
    .line 32
    long-to-int v0, v4

    .line 33
    int-to-float v5, v0

    .line 34
    const-wide v6, 0xffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v2, v6

    .line 40
    long-to-int v0, v2

    .line 41
    int-to-float v6, v0

    .line 42
    invoke-interface {p1}, LZ/p;->h()V

    .line 43
    .line 44
    .line 45
    const/4 v7, 0x1

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    move-object v2, p1

    .line 49
    invoke-interface/range {v2 .. v7}, LZ/p;->p(FFFFI)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :try_start_0
    iget-object v0, p0, Lz/k;->r:Lz0/G;

    .line 53
    .line 54
    iget-object v0, v0, Lz0/G;->a:Lz0/z;

    .line 55
    .line 56
    iget-object v2, v0, Lz0/z;->m:LK0/h;

    .line 57
    .line 58
    if-nez v2, :cond_2

    .line 59
    .line 60
    sget-object v2, LK0/h;->b:LK0/h;

    .line 61
    .line 62
    :cond_2
    move-object v6, v2

    .line 63
    iget-object v2, v0, Lz0/z;->n:LZ/N;

    .line 64
    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    sget-object v2, LZ/N;->d:LZ/N;

    .line 68
    .line 69
    :cond_3
    move-object v5, v2

    .line 70
    iget-object v2, v0, Lz0/z;->o:Lb0/c;

    .line 71
    .line 72
    if-nez v2, :cond_4

    .line 73
    .line 74
    sget-object v2, Lb0/f;->b:Lb0/f;

    .line 75
    .line 76
    :cond_4
    move-object v7, v2

    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    goto :goto_5

    .line 80
    :goto_0
    iget-object v0, v0, Lz0/z;->a:LK0/k;

    .line 81
    .line 82
    invoke-interface {v0}, LK0/k;->c()LZ/J;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_5

    .line 87
    .line 88
    iget-object v0, p0, Lz/k;->r:Lz0/G;

    .line 89
    .line 90
    iget-object v0, v0, Lz0/G;->a:Lz0/z;

    .line 91
    .line 92
    iget-object v0, v0, Lz0/z;->a:LK0/k;

    .line 93
    .line 94
    invoke-interface {v0}, LK0/k;->a()F

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    const/4 v8, 0x3

    .line 99
    move-object v2, p1

    .line 100
    invoke-virtual/range {v1 .. v8}, Lz0/a;->g(LZ/p;LZ/J;FLZ/N;LK0/h;Lb0/c;I)V

    .line 101
    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_5
    iget-object v0, p0, Lz/k;->x:LA/Z;

    .line 105
    .line 106
    if-eqz v0, :cond_6

    .line 107
    .line 108
    invoke-virtual {v0}, LA/Z;->u()J

    .line 109
    .line 110
    .line 111
    move-result-wide v2

    .line 112
    goto :goto_1

    .line 113
    :cond_6
    sget-wide v2, LZ/t;->g:J

    .line 114
    .line 115
    :goto_1
    const-wide/16 v10, 0x10

    .line 116
    .line 117
    cmp-long v0, v2, v10

    .line 118
    .line 119
    if-eqz v0, :cond_7

    .line 120
    .line 121
    :goto_2
    move-wide v3, v2

    .line 122
    goto :goto_3

    .line 123
    :cond_7
    iget-object v0, p0, Lz/k;->r:Lz0/G;

    .line 124
    .line 125
    invoke-virtual {v0}, Lz0/G;->b()J

    .line 126
    .line 127
    .line 128
    move-result-wide v2

    .line 129
    cmp-long v0, v2, v10

    .line 130
    .line 131
    if-eqz v0, :cond_8

    .line 132
    .line 133
    iget-object v0, p0, Lz/k;->r:Lz0/G;

    .line 134
    .line 135
    invoke-virtual {v0}, Lz0/G;->b()J

    .line 136
    .line 137
    .line 138
    move-result-wide v2

    .line 139
    goto :goto_2

    .line 140
    :cond_8
    sget-wide v2, LZ/t;->b:J

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :goto_3
    const/4 v8, 0x3

    .line 144
    move-object v2, p1

    .line 145
    invoke-virtual/range {v1 .. v8}, Lz0/a;->f(LZ/p;JLZ/N;LK0/h;Lb0/c;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    .line 147
    .line 148
    :goto_4
    if-eqz v9, :cond_9

    .line 149
    .line 150
    invoke-interface {p1}, LZ/p;->b()V

    .line 151
    .line 152
    .line 153
    :cond_9
    return-void

    .line 154
    :goto_5
    if-eqz v9, :cond_a

    .line 155
    .line 156
    invoke-interface {p1}, LZ/p;->b()V

    .line 157
    .line 158
    .line 159
    :cond_a
    throw v0

    .line 160
    :cond_b
    new-instance p1, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    const-string v0, "no paragraph (layoutCache="

    .line 163
    .line 164
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lz/k;->z:Lz/e;

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string v0, ", textSubstitution="

    .line 173
    .line 174
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    iget-object v0, p0, Lz/k;->B:Lz/i;

    .line 178
    .line 179
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    const/16 v0, 0x29

    .line 183
    .line 184
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw v0
.end method

.method public final f(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz/k;->x0(LL0/b;)Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Lz/e;->d(LL0/k;)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lz0/q;->a()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Lw/N;->k(F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final h(Lo0/G;Lo0/D;J)Lo0/F;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p1}, Lz/k;->x0(LL0/b;)Lz/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface/range {p1 .. p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget v3, v1, Lz/e;->g:I

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    if-le v3, v4, :cond_0

    .line 15
    .line 16
    iget-object v3, v1, Lz/e;->m:Lz/b;

    .line 17
    .line 18
    iget-object v5, v1, Lz/e;->b:Lz0/G;

    .line 19
    .line 20
    iget-object v6, v1, Lz/e;->i:LL0/b;

    .line 21
    .line 22
    invoke-static {v6}, LD1/i;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v7, v1, Lz/e;->c:LE0/e;

    .line 26
    .line 27
    invoke-static {v3, v2, v5, v6, v7}, LY/f;->s(Lz/b;LL0/k;Lz0/G;LL0/b;LE0/e;)Lz/b;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iput-object v3, v1, Lz/e;->m:Lz/b;

    .line 32
    .line 33
    iget v5, v1, Lz/e;->g:I

    .line 34
    .line 35
    move-wide/from16 v6, p3

    .line 36
    .line 37
    invoke-virtual {v3, v6, v7, v5}, Lz/b;->a(JI)J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-wide/from16 v6, p3

    .line 43
    .line 44
    move-wide v5, v6

    .line 45
    :goto_0
    iget-object v3, v1, Lz/e;->j:Lz0/a;

    .line 46
    .line 47
    const/4 v7, 0x0

    .line 48
    const/16 v8, 0x20

    .line 49
    .line 50
    const-wide v9, 0xffffffffL

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    const/4 v11, 0x3

    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :cond_1
    iget-object v12, v1, Lz/e;->n:Lz0/q;

    .line 61
    .line 62
    if-nez v12, :cond_2

    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_2
    invoke-interface {v12}, Lz0/q;->b()Z

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    if-eqz v12, :cond_3

    .line 71
    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :cond_3
    iget-object v12, v1, Lz/e;->o:LL0/k;

    .line 75
    .line 76
    if-eq v2, v12, :cond_4

    .line 77
    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :cond_4
    iget-wide v12, v1, Lz/e;->p:J

    .line 81
    .line 82
    invoke-static {v5, v6, v12, v13}, LL0/a;->b(JJ)Z

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    if-eqz v12, :cond_5

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    invoke-static {v5, v6}, LL0/a;->h(J)I

    .line 90
    .line 91
    .line 92
    move-result v12

    .line 93
    iget-wide v13, v1, Lz/e;->p:J

    .line 94
    .line 95
    invoke-static {v13, v14}, LL0/a;->h(J)I

    .line 96
    .line 97
    .line 98
    move-result v13

    .line 99
    if-eq v12, v13, :cond_6

    .line 100
    .line 101
    goto/16 :goto_3

    .line 102
    .line 103
    :cond_6
    invoke-static {v5, v6}, LL0/a;->g(J)I

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    int-to-float v12, v12

    .line 108
    invoke-virtual {v3}, Lz0/a;->b()F

    .line 109
    .line 110
    .line 111
    move-result v13

    .line 112
    cmpg-float v12, v12, v13

    .line 113
    .line 114
    if-ltz v12, :cond_b

    .line 115
    .line 116
    iget-object v3, v3, Lz0/a;->d:LA0/H;

    .line 117
    .line 118
    iget-boolean v3, v3, LA0/H;->d:Z

    .line 119
    .line 120
    if-eqz v3, :cond_7

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_7
    :goto_1
    iget-wide v2, v1, Lz/e;->p:J

    .line 124
    .line 125
    invoke-static {v5, v6, v2, v3}, LL0/a;->b(JJ)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-nez v2, :cond_a

    .line 130
    .line 131
    iget-object v2, v1, Lz/e;->j:Lz0/a;

    .line 132
    .line 133
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object v3, v2, Lz0/a;->a:LH0/d;

    .line 137
    .line 138
    iget-object v3, v3, LH0/d;->i:LA0/u;

    .line 139
    .line 140
    invoke-virtual {v3}, LA0/u;->b()F

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-virtual {v2}, Lz0/a;->d()F

    .line 145
    .line 146
    .line 147
    move-result v12

    .line 148
    invoke-static {v3, v12}, Ljava/lang/Math;->min(FF)F

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    invoke-static {v3}, Lw/N;->k(F)I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    invoke-virtual {v2}, Lz0/a;->b()F

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    invoke-static {v12}, Lw/N;->k(F)I

    .line 161
    .line 162
    .line 163
    move-result v12

    .line 164
    invoke-static {v3, v12}, Li0/c;->c(II)J

    .line 165
    .line 166
    .line 167
    move-result-wide v12

    .line 168
    invoke-static {v5, v6, v12, v13}, LF1/a;->v(JJ)J

    .line 169
    .line 170
    .line 171
    move-result-wide v12

    .line 172
    iput-wide v12, v1, Lz/e;->l:J

    .line 173
    .line 174
    iget v3, v1, Lz/e;->d:I

    .line 175
    .line 176
    invoke-static {v3, v11}, Li0/c;->p(II)Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-nez v3, :cond_9

    .line 181
    .line 182
    shr-long v14, v12, v8

    .line 183
    .line 184
    long-to-int v3, v14

    .line 185
    int-to-float v3, v3

    .line 186
    invoke-virtual {v2}, Lz0/a;->d()F

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    cmpg-float v3, v3, v11

    .line 191
    .line 192
    if-ltz v3, :cond_8

    .line 193
    .line 194
    and-long v11, v12, v9

    .line 195
    .line 196
    long-to-int v3, v11

    .line 197
    int-to-float v3, v3

    .line 198
    invoke-virtual {v2}, Lz0/a;->b()F

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    cmpg-float v2, v3, v2

    .line 203
    .line 204
    if-gez v2, :cond_9

    .line 205
    .line 206
    :cond_8
    move v2, v4

    .line 207
    goto :goto_2

    .line 208
    :cond_9
    move v2, v7

    .line 209
    :goto_2
    iput-boolean v2, v1, Lz/e;->k:Z

    .line 210
    .line 211
    iput-wide v5, v1, Lz/e;->p:J

    .line 212
    .line 213
    :cond_a
    move v2, v7

    .line 214
    goto :goto_5

    .line 215
    :cond_b
    :goto_3
    invoke-virtual {v1, v5, v6, v2}, Lz/e;->b(JLL0/k;)Lz0/a;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    iput-wide v5, v1, Lz/e;->p:J

    .line 220
    .line 221
    invoke-virtual {v2}, Lz0/a;->d()F

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    invoke-static {v3}, Lw/N;->k(F)I

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    invoke-virtual {v2}, Lz0/a;->b()F

    .line 230
    .line 231
    .line 232
    move-result v12

    .line 233
    invoke-static {v12}, Lw/N;->k(F)I

    .line 234
    .line 235
    .line 236
    move-result v12

    .line 237
    invoke-static {v3, v12}, Li0/c;->c(II)J

    .line 238
    .line 239
    .line 240
    move-result-wide v12

    .line 241
    invoke-static {v5, v6, v12, v13}, LF1/a;->v(JJ)J

    .line 242
    .line 243
    .line 244
    move-result-wide v5

    .line 245
    iput-wide v5, v1, Lz/e;->l:J

    .line 246
    .line 247
    iget v3, v1, Lz/e;->d:I

    .line 248
    .line 249
    invoke-static {v3, v11}, Li0/c;->p(II)Z

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    if-nez v3, :cond_d

    .line 254
    .line 255
    shr-long v11, v5, v8

    .line 256
    .line 257
    long-to-int v3, v11

    .line 258
    int-to-float v3, v3

    .line 259
    invoke-virtual {v2}, Lz0/a;->d()F

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    cmpg-float v3, v3, v11

    .line 264
    .line 265
    if-ltz v3, :cond_c

    .line 266
    .line 267
    and-long/2addr v5, v9

    .line 268
    long-to-int v3, v5

    .line 269
    int-to-float v3, v3

    .line 270
    invoke-virtual {v2}, Lz0/a;->b()F

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    cmpg-float v3, v3, v5

    .line 275
    .line 276
    if-gez v3, :cond_d

    .line 277
    .line 278
    :cond_c
    move v3, v4

    .line 279
    goto :goto_4

    .line 280
    :cond_d
    move v3, v7

    .line 281
    :goto_4
    iput-boolean v3, v1, Lz/e;->k:Z

    .line 282
    .line 283
    iput-object v2, v1, Lz/e;->j:Lz0/a;

    .line 284
    .line 285
    move v2, v4

    .line 286
    :goto_5
    iget-object v3, v1, Lz/e;->n:Lz0/q;

    .line 287
    .line 288
    if-eqz v3, :cond_e

    .line 289
    .line 290
    invoke-interface {v3}, Lz0/q;->b()Z

    .line 291
    .line 292
    .line 293
    :cond_e
    iget-object v3, v1, Lz/e;->j:Lz0/a;

    .line 294
    .line 295
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    iget-wide v5, v1, Lz/e;->l:J

    .line 299
    .line 300
    if-eqz v2, :cond_10

    .line 301
    .line 302
    const/4 v1, 0x2

    .line 303
    invoke-static {v0, v1}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-virtual {v2}, Lq0/Z;->O0()V

    .line 308
    .line 309
    .line 310
    iget-object v2, v0, Lz/k;->y:Ljava/util/Map;

    .line 311
    .line 312
    if-nez v2, :cond_f

    .line 313
    .line 314
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 315
    .line 316
    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 317
    .line 318
    .line 319
    :cond_f
    sget-object v1, Lo0/c;->a:Lo0/l;

    .line 320
    .line 321
    iget-object v3, v3, Lz0/a;->d:LA0/H;

    .line 322
    .line 323
    invoke-virtual {v3, v7}, LA0/H;->d(I)F

    .line 324
    .line 325
    .line 326
    move-result v7

    .line 327
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 328
    .line 329
    .line 330
    move-result v7

    .line 331
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v7

    .line 335
    invoke-interface {v2, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    sget-object v1, Lo0/c;->b:Lo0/l;

    .line 339
    .line 340
    iget v7, v3, LA0/H;->g:I

    .line 341
    .line 342
    sub-int/2addr v7, v4

    .line 343
    invoke-virtual {v3, v7}, LA0/H;->d(I)F

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-interface {v2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    iput-object v2, v0, Lz/k;->y:Ljava/util/Map;

    .line 359
    .line 360
    :cond_10
    shr-long v1, v5, v8

    .line 361
    .line 362
    long-to-int v1, v1

    .line 363
    and-long v2, v5, v9

    .line 364
    .line 365
    long-to-int v2, v2

    .line 366
    const v3, 0x3fffe

    .line 367
    .line 368
    .line 369
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    const v5, 0x7fffffff

    .line 374
    .line 375
    .line 376
    if-ne v1, v5, :cond_11

    .line 377
    .line 378
    move v3, v5

    .line 379
    goto :goto_6

    .line 380
    :cond_11
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 381
    .line 382
    .line 383
    move-result v3

    .line 384
    :goto_6
    if-ne v3, v5, :cond_12

    .line 385
    .line 386
    move v6, v4

    .line 387
    goto :goto_7

    .line 388
    :cond_12
    move v6, v3

    .line 389
    :goto_7
    invoke-static {v6}, LF1/a;->i(I)I

    .line 390
    .line 391
    .line 392
    move-result v6

    .line 393
    if-ne v2, v5, :cond_13

    .line 394
    .line 395
    goto :goto_8

    .line 396
    :cond_13
    invoke-static {v6, v2}, Ljava/lang/Math;->min(II)I

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    :goto_8
    invoke-static {v6, v2}, Ljava/lang/Math;->min(II)I

    .line 401
    .line 402
    .line 403
    move-result v6

    .line 404
    invoke-static {v4, v3, v6, v5}, LF1/a;->a(IIII)J

    .line 405
    .line 406
    .line 407
    move-result-wide v3

    .line 408
    move-object/from16 v5, p2

    .line 409
    .line 410
    invoke-interface {v5, v3, v4}, Lo0/D;->a(J)Lo0/M;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    iget-object v4, v0, Lz/k;->y:Ljava/util/Map;

    .line 415
    .line 416
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    new-instance v5, LO0/n;

    .line 420
    .line 421
    const/16 v6, 0xb

    .line 422
    .line 423
    invoke-direct {v5, v3, v6}, LO0/n;-><init>(Lo0/M;I)V

    .line 424
    .line 425
    .line 426
    move-object/from16 v3, p1

    .line 427
    .line 428
    invoke-interface {v3, v1, v2, v4, v5}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 429
    .line 430
    .line 431
    move-result-object v1

    .line 432
    return-object v1
.end method

.method public final w0()Lz/e;
    .locals 9

    .line 1
    iget-object v0, p0, Lz/k;->z:Lz/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lz/e;

    .line 6
    .line 7
    iget-object v2, p0, Lz/k;->q:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lz/k;->r:Lz0/G;

    .line 10
    .line 11
    iget-object v4, p0, Lz/k;->s:LE0/e;

    .line 12
    .line 13
    iget v5, p0, Lz/k;->t:I

    .line 14
    .line 15
    iget-boolean v6, p0, Lz/k;->u:Z

    .line 16
    .line 17
    iget v7, p0, Lz/k;->v:I

    .line 18
    .line 19
    iget v8, p0, Lz/k;->w:I

    .line 20
    .line 21
    move-object v1, v0

    .line 22
    invoke-direct/range {v1 .. v8}, Lz/e;-><init>(Ljava/lang/String;Lz0/G;LE0/e;IZII)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lz/k;->z:Lz/e;

    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lz/k;->z:Lz/e;

    .line 28
    .line 29
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public final x0(LL0/b;)Lz/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lz/k;->B:Lz/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lz/i;->c:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lz/i;->d:Lz/e;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lz/e;->c(LL0/b;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz/k;->w0()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lz/e;->c(LL0/b;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
