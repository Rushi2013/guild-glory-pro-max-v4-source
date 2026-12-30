.class public final Lz/h;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/w;
.implements Lq0/o;
.implements Lq0/m0;


# instance fields
.field public A:LA/Z;

.field public B:Lkotlin/jvm/functions/Function1;

.field public C:Ljava/util/Map;

.field public D:Lz/d;

.field public E:Lz/g;

.field public F:Lz/f;

.field public q:Lz0/f;

.field public r:Lz0/G;

.field public s:LE0/e;

.field public t:Lkotlin/jvm/functions/Function1;

.field public u:I

.field public v:Z

.field public w:I

.field public x:I

.field public y:Ljava/util/List;

.field public z:Lkotlin/jvm/functions/Function1;


# virtual methods
.method public final C(Lx0/i;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lz/h;->E:Lz/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lz/g;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lz/g;-><init>(Lz/h;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lz/h;->E:Lz/g;

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lz/h;->q:Lz0/f;

    .line 14
    .line 15
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 16
    .line 17
    sget-object v2, Lx0/p;->u:Lx0/s;

    .line 18
    .line 19
    invoke-static {v1}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p1, v2, v1}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lz/h;->F:Lz/f;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v2, v1, Lz/f;->b:Lz0/f;

    .line 31
    .line 32
    sget-object v3, Lx0/p;->v:Lx0/s;

    .line 33
    .line 34
    sget-object v4, Lx0/r;->a:[LJ1/d;

    .line 35
    .line 36
    const/16 v5, 0xe

    .line 37
    .line 38
    aget-object v5, v4, v5

    .line 39
    .line 40
    invoke-virtual {v3, p1, v2}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v1, v1, Lz/f;->c:Z

    .line 44
    .line 45
    sget-object v2, Lx0/p;->w:Lx0/s;

    .line 46
    .line 47
    const/16 v3, 0xf

    .line 48
    .line 49
    aget-object v3, v4, v3

    .line 50
    .line 51
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v2, p1, v1}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    new-instance v1, Lz/g;

    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    invoke-direct {v1, p0, v2}, Lz/g;-><init>(Lz/h;I)V

    .line 62
    .line 63
    .line 64
    sget-object v2, Lx0/h;->j:Lx0/s;

    .line 65
    .line 66
    new-instance v3, Lx0/a;

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    invoke-direct {v3, v4, v1}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v2, v3}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance v1, Lz/g;

    .line 76
    .line 77
    const/4 v2, 0x2

    .line 78
    invoke-direct {v1, p0, v2}, Lz/g;-><init>(Lz/h;I)V

    .line 79
    .line 80
    .line 81
    sget-object v2, Lx0/h;->k:Lx0/s;

    .line 82
    .line 83
    new-instance v3, Lx0/a;

    .line 84
    .line 85
    invoke-direct {v3, v4, v1}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v2, v3}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Lw/i;

    .line 92
    .line 93
    const/4 v2, 0x5

    .line 94
    invoke-direct {v1, v2, p0}, Lw/i;-><init>(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    sget-object v2, Lx0/h;->l:Lx0/s;

    .line 98
    .line 99
    new-instance v3, Lx0/a;

    .line 100
    .line 101
    invoke-direct {v3, v4, v1}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v2, v3}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p1, v0}, Lx0/r;->c(Lx0/i;Lkotlin/jvm/functions/Function1;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final a(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz/h;->x0(LL0/b;)Lz/d;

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
    invoke-virtual {p2, p3, p1}, Lz/d;->a(ILL0/k;)I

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
    invoke-virtual {p0, p1}, Lz/h;->x0(LL0/b;)Lz/d;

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
    invoke-virtual {p2, p1}, Lz/d;->d(LL0/k;)LA0/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LA0/t;->c()F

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
    invoke-virtual {p0, p1}, Lz/h;->x0(LL0/b;)Lz/d;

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
    invoke-virtual {p2, p3, p1}, Lz/d;->a(ILL0/k;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final e(Lq0/F;)V
    .locals 13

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
    iget-object v0, p1, Lq0/F;->d:Lb0/b;

    .line 7
    .line 8
    iget-object v0, v0, Lb0/b;->e:LF0/n;

    .line 9
    .line 10
    invoke-virtual {v0}, LF0/n;->h()LZ/p;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, p1}, Lz/h;->x0(LL0/b;)Lz/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v1, v1, Lz/d;->n:Lz0/D;

    .line 19
    .line 20
    if-eqz v1, :cond_14

    .line 21
    .line 22
    iget-wide v2, v1, Lz0/D;->c:J

    .line 23
    .line 24
    const/16 v4, 0x20

    .line 25
    .line 26
    shr-long v5, v2, v4

    .line 27
    .line 28
    long-to-int v5, v5

    .line 29
    int-to-float v5, v5

    .line 30
    iget-object v1, v1, Lz0/D;->b:Lz0/m;

    .line 31
    .line 32
    iget v6, v1, Lz0/m;->d:F

    .line 33
    .line 34
    cmpg-float v5, v5, v6

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    const-wide v6, 0xffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    const/4 v9, 0x1

    .line 43
    if-gez v5, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-boolean v5, v1, Lz0/m;->c:Z

    .line 47
    .line 48
    if-nez v5, :cond_3

    .line 49
    .line 50
    and-long v10, v2, v6

    .line 51
    .line 52
    long-to-int v5, v10

    .line 53
    int-to-float v5, v5

    .line 54
    iget v10, v1, Lz0/m;->e:F

    .line 55
    .line 56
    cmpg-float v5, v5, v10

    .line 57
    .line 58
    if-gez v5, :cond_2

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    move v5, v8

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    :goto_0
    move v5, v9

    .line 64
    :goto_1
    if-eqz v5, :cond_4

    .line 65
    .line 66
    iget v5, p0, Lz/h;->u:I

    .line 67
    .line 68
    const/4 v10, 0x3

    .line 69
    invoke-static {v5, v10}, Li0/c;->p(II)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-nez v5, :cond_4

    .line 74
    .line 75
    move v10, v9

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    move v10, v8

    .line 78
    :goto_2
    if-eqz v10, :cond_5

    .line 79
    .line 80
    shr-long v4, v2, v4

    .line 81
    .line 82
    long-to-int v4, v4

    .line 83
    int-to-float v4, v4

    .line 84
    and-long/2addr v2, v6

    .line 85
    long-to-int v2, v2

    .line 86
    int-to-float v2, v2

    .line 87
    const-wide/16 v5, 0x0

    .line 88
    .line 89
    invoke-static {v4, v2}, LY/d;->E(FF)J

    .line 90
    .line 91
    .line 92
    move-result-wide v2

    .line 93
    invoke-static {v5, v6, v2, v3}, LY/f;->d(JJ)LY/e;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-interface {v0}, LZ/p;->h()V

    .line 98
    .line 99
    .line 100
    invoke-static {v0, v2}, LZ/p;->l(LZ/p;LY/e;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    :try_start_0
    iget-object v2, p0, Lz/h;->r:Lz0/G;

    .line 104
    .line 105
    iget-object v2, v2, Lz0/G;->a:Lz0/z;

    .line 106
    .line 107
    iget-object v3, v2, Lz0/z;->m:LK0/h;

    .line 108
    .line 109
    if-nez v3, :cond_6

    .line 110
    .line 111
    sget-object v3, LK0/h;->b:LK0/h;

    .line 112
    .line 113
    :cond_6
    move-object v6, v3

    .line 114
    iget-object v3, v2, Lz0/z;->n:LZ/N;

    .line 115
    .line 116
    if-nez v3, :cond_7

    .line 117
    .line 118
    sget-object v3, LZ/N;->d:LZ/N;

    .line 119
    .line 120
    :cond_7
    move-object v5, v3

    .line 121
    iget-object v3, v2, Lz0/z;->o:Lb0/c;

    .line 122
    .line 123
    if-nez v3, :cond_8

    .line 124
    .line 125
    sget-object v3, Lb0/f;->b:Lb0/f;

    .line 126
    .line 127
    :cond_8
    move-object v7, v3

    .line 128
    goto :goto_3

    .line 129
    :catchall_0
    move-exception p1

    .line 130
    goto/16 :goto_c

    .line 131
    .line 132
    :goto_3
    iget-object v2, v2, Lz0/z;->a:LK0/k;

    .line 133
    .line 134
    invoke-interface {v2}, LK0/k;->c()LZ/J;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    if-eqz v3, :cond_9

    .line 139
    .line 140
    iget-object v2, p0, Lz/h;->r:Lz0/G;

    .line 141
    .line 142
    iget-object v2, v2, Lz0/G;->a:Lz0/z;

    .line 143
    .line 144
    iget-object v2, v2, Lz0/z;->a:LK0/k;

    .line 145
    .line 146
    invoke-interface {v2}, LK0/k;->a()F

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    move-object v2, v0

    .line 151
    invoke-static/range {v1 .. v7}, Lz0/m;->h(Lz0/m;LZ/p;LZ/J;FLZ/N;LK0/h;Lb0/c;)V

    .line 152
    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_9
    iget-object v2, p0, Lz/h;->A:LA/Z;

    .line 156
    .line 157
    if-eqz v2, :cond_a

    .line 158
    .line 159
    invoke-virtual {v2}, LA/Z;->u()J

    .line 160
    .line 161
    .line 162
    move-result-wide v2

    .line 163
    goto :goto_4

    .line 164
    :cond_a
    sget-wide v2, LZ/t;->g:J

    .line 165
    .line 166
    :goto_4
    const-wide/16 v11, 0x10

    .line 167
    .line 168
    cmp-long v4, v2, v11

    .line 169
    .line 170
    if-eqz v4, :cond_b

    .line 171
    .line 172
    :goto_5
    move-wide v3, v2

    .line 173
    goto :goto_6

    .line 174
    :cond_b
    iget-object v2, p0, Lz/h;->r:Lz0/G;

    .line 175
    .line 176
    invoke-virtual {v2}, Lz0/G;->b()J

    .line 177
    .line 178
    .line 179
    move-result-wide v2

    .line 180
    cmp-long v2, v2, v11

    .line 181
    .line 182
    if-eqz v2, :cond_c

    .line 183
    .line 184
    iget-object v2, p0, Lz/h;->r:Lz0/G;

    .line 185
    .line 186
    invoke-virtual {v2}, Lz0/G;->b()J

    .line 187
    .line 188
    .line 189
    move-result-wide v2

    .line 190
    goto :goto_5

    .line 191
    :cond_c
    sget-wide v2, LZ/t;->b:J

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :goto_6
    move-object v2, v0

    .line 195
    invoke-static/range {v1 .. v7}, Lz0/m;->g(Lz0/m;LZ/p;JLZ/N;LK0/h;Lb0/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 196
    .line 197
    .line 198
    :goto_7
    if-eqz v10, :cond_d

    .line 199
    .line 200
    invoke-interface {v0}, LZ/p;->b()V

    .line 201
    .line 202
    .line 203
    :cond_d
    iget-object v0, p0, Lz/h;->F:Lz/f;

    .line 204
    .line 205
    if-eqz v0, :cond_e

    .line 206
    .line 207
    iget-boolean v0, v0, Lz/f;->c:Z

    .line 208
    .line 209
    if-ne v0, v9, :cond_e

    .line 210
    .line 211
    goto :goto_9

    .line 212
    :cond_e
    iget-object v0, p0, Lz/h;->q:Lz0/f;

    .line 213
    .line 214
    iget-object v1, v0, Lz0/f;->a:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    iget-object v0, v0, Lz0/f;->d:Ljava/util/List;

    .line 221
    .line 222
    if-eqz v0, :cond_10

    .line 223
    .line 224
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    move v3, v8

    .line 229
    :goto_8
    if-ge v3, v2, :cond_10

    .line 230
    .line 231
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    check-cast v4, Lz0/d;

    .line 236
    .line 237
    iget-object v5, v4, Lz0/d;->a:Ljava/lang/Object;

    .line 238
    .line 239
    instance-of v5, v5, Lz0/k;

    .line 240
    .line 241
    if-eqz v5, :cond_f

    .line 242
    .line 243
    iget v5, v4, Lz0/d;->b:I

    .line 244
    .line 245
    iget v4, v4, Lz0/d;->c:I

    .line 246
    .line 247
    invoke-static {v8, v1, v5, v4}, Lz0/g;->c(IIII)Z

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    if-eqz v4, :cond_f

    .line 252
    .line 253
    goto :goto_a

    .line 254
    :cond_f
    add-int/lit8 v3, v3, 0x1

    .line 255
    .line 256
    goto :goto_8

    .line 257
    :cond_10
    :goto_9
    iget-object v0, p0, Lz/h;->y:Ljava/util/List;

    .line 258
    .line 259
    if-eqz v0, :cond_12

    .line 260
    .line 261
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_11

    .line 266
    .line 267
    goto :goto_b

    .line 268
    :cond_11
    :goto_a
    invoke-virtual {p1}, Lq0/F;->a()V

    .line 269
    .line 270
    .line 271
    :cond_12
    :goto_b
    return-void

    .line 272
    :goto_c
    if-eqz v10, :cond_13

    .line 273
    .line 274
    invoke-interface {v0}, LZ/p;->b()V

    .line 275
    .line 276
    .line 277
    :cond_13
    throw p1

    .line 278
    :cond_14
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 279
    .line 280
    const-string v0, "You must call layoutWithConstraints first"

    .line 281
    .line 282
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw p1
.end method

.method public final f(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz/h;->x0(LL0/b;)Lz/d;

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
    invoke-virtual {p2, p1}, Lz/d;->d(LL0/k;)LA0/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LA0/t;->a()F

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
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, Lz/h;->x0(LL0/b;)Lz/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, v0, Lz/d;->g:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-le v2, v3, :cond_0

    .line 13
    .line 14
    iget-object v2, v0, Lz/d;->i:Lz/b;

    .line 15
    .line 16
    iget-object v4, v0, Lz/d;->b:Lz0/G;

    .line 17
    .line 18
    iget-object v5, v0, Lz/d;->k:LL0/b;

    .line 19
    .line 20
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v6, v0, Lz/d;->c:LE0/e;

    .line 24
    .line 25
    invoke-static {v2, v1, v4, v5, v6}, LY/f;->s(Lz/b;LL0/k;Lz0/G;LL0/b;LE0/e;)Lz/b;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iput-object v2, v0, Lz/d;->i:Lz/b;

    .line 30
    .line 31
    iget v4, v0, Lz/d;->g:I

    .line 32
    .line 33
    invoke-virtual {v2, p3, p4, v4}, Lz/b;->a(JI)J

    .line 34
    .line 35
    .line 36
    move-result-wide p3

    .line 37
    :cond_0
    iget-object v2, v0, Lz/d;->n:Lz0/D;

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object v4, v2, Lz0/D;->b:Lz0/m;

    .line 43
    .line 44
    iget-object v5, v4, Lz0/m;->a:LA0/t;

    .line 45
    .line 46
    invoke-virtual {v5}, LA0/t;->b()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iget-object v2, v2, Lz0/D;->a:Lz0/C;

    .line 54
    .line 55
    iget-object v5, v2, Lz0/C;->h:LL0/k;

    .line 56
    .line 57
    if-eq v1, v5, :cond_3

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    iget-wide v5, v2, Lz0/C;->j:J

    .line 61
    .line 62
    invoke-static {p3, p4, v5, v6}, LL0/a;->b(JJ)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    invoke-static {p3, p4}, LL0/a;->h(J)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-static {v5, v6}, LL0/a;->h(J)I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eq v2, v5, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    invoke-static {p3, p4}, LL0/a;->g(J)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    int-to-float v2, v2

    .line 85
    iget v5, v4, Lz0/m;->e:F

    .line 86
    .line 87
    cmpg-float v2, v2, v5

    .line 88
    .line 89
    if-ltz v2, :cond_8

    .line 90
    .line 91
    iget-boolean v2, v4, Lz0/m;->c:Z

    .line 92
    .line 93
    if-eqz v2, :cond_6

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_6
    :goto_0
    iget-object v2, v0, Lz/d;->n:Lz0/D;

    .line 97
    .line 98
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v2, v2, Lz0/D;->a:Lz0/C;

    .line 102
    .line 103
    iget-wide v4, v2, Lz0/C;->j:J

    .line 104
    .line 105
    invoke-static {p3, p4, v4, v5}, LL0/a;->b(JJ)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_7

    .line 110
    .line 111
    const/4 v3, 0x0

    .line 112
    goto :goto_2

    .line 113
    :cond_7
    iget-object v2, v0, Lz/d;->n:Lz0/D;

    .line 114
    .line 115
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v2, v2, Lz0/D;->b:Lz0/m;

    .line 119
    .line 120
    invoke-virtual {v0, v1, p3, p4, v2}, Lz/d;->e(LL0/k;JLz0/m;)Lz0/D;

    .line 121
    .line 122
    .line 123
    move-result-object p3

    .line 124
    iput-object p3, v0, Lz/d;->n:Lz0/D;

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_8
    :goto_1
    invoke-virtual {v0, p3, p4, v1}, Lz/d;->b(JLL0/k;)Lz0/m;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v0, v1, p3, p4, v2}, Lz/d;->e(LL0/k;JLz0/m;)Lz0/D;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    iput-object p3, v0, Lz/d;->n:Lz0/D;

    .line 136
    .line 137
    :goto_2
    iget-object p3, v0, Lz/d;->n:Lz0/D;

    .line 138
    .line 139
    if-eqz p3, :cond_10

    .line 140
    .line 141
    iget-object p4, p3, Lz0/D;->b:Lz0/m;

    .line 142
    .line 143
    iget-object p4, p4, Lz0/m;->a:LA0/t;

    .line 144
    .line 145
    invoke-virtual {p4}, LA0/t;->b()Z

    .line 146
    .line 147
    .line 148
    if-eqz v3, :cond_b

    .line 149
    .line 150
    const/4 p4, 0x2

    .line 151
    invoke-static {p0, p4}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Lq0/Z;->O0()V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lz/h;->t:Lkotlin/jvm/functions/Function1;

    .line 159
    .line 160
    if-eqz v0, :cond_9

    .line 161
    .line 162
    invoke-interface {v0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    :cond_9
    iget-object v0, p0, Lz/h;->C:Ljava/util/Map;

    .line 166
    .line 167
    if-nez v0, :cond_a

    .line 168
    .line 169
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 170
    .line 171
    invoke-direct {v0, p4}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 172
    .line 173
    .line 174
    :cond_a
    sget-object p4, Lo0/c;->a:Lo0/l;

    .line 175
    .line 176
    iget v1, p3, Lz0/D;->d:F

    .line 177
    .line 178
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-interface {v0, p4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    sget-object p4, Lo0/c;->b:Lo0/l;

    .line 190
    .line 191
    iget v1, p3, Lz0/D;->e:F

    .line 192
    .line 193
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-interface {v0, p4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    iput-object v0, p0, Lz/h;->C:Ljava/util/Map;

    .line 205
    .line 206
    :cond_b
    iget-object p4, p0, Lz/h;->z:Lkotlin/jvm/functions/Function1;

    .line 207
    .line 208
    if-eqz p4, :cond_c

    .line 209
    .line 210
    iget-object v0, p3, Lz0/D;->f:Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    :cond_c
    const/16 p4, 0x20

    .line 216
    .line 217
    iget-wide v0, p3, Lz0/D;->c:J

    .line 218
    .line 219
    shr-long p3, v0, p4

    .line 220
    .line 221
    long-to-int p3, p3

    .line 222
    const-wide v2, 0xffffffffL

    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    and-long/2addr v0, v2

    .line 228
    long-to-int p4, v0

    .line 229
    const v0, 0x3fffe

    .line 230
    .line 231
    .line 232
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    const v2, 0x7fffffff

    .line 237
    .line 238
    .line 239
    if-ne p3, v2, :cond_d

    .line 240
    .line 241
    move v0, v2

    .line 242
    goto :goto_3

    .line 243
    :cond_d
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    :goto_3
    if-ne v0, v2, :cond_e

    .line 248
    .line 249
    move v3, v1

    .line 250
    goto :goto_4

    .line 251
    :cond_e
    move v3, v0

    .line 252
    :goto_4
    invoke-static {v3}, LF1/a;->i(I)I

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    if-ne p4, v2, :cond_f

    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_f
    invoke-static {v3, p4}, Ljava/lang/Math;->min(II)I

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    :goto_5
    invoke-static {v3, p4}, Ljava/lang/Math;->min(II)I

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    invoke-static {v1, v0, v3, v2}, LF1/a;->a(IIII)J

    .line 268
    .line 269
    .line 270
    move-result-wide v0

    .line 271
    invoke-interface {p2, v0, v1}, Lo0/D;->a(J)Lo0/M;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    iget-object v0, p0, Lz/h;->C:Ljava/util/Map;

    .line 276
    .line 277
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    new-instance v1, LO0/n;

    .line 281
    .line 282
    const/16 v2, 0xa

    .line 283
    .line 284
    invoke-direct {v1, p2, v2}, LO0/n;-><init>(Lo0/M;I)V

    .line 285
    .line 286
    .line 287
    invoke-interface {p1, p3, p4, v0, v1}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    return-object p1

    .line 292
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 293
    .line 294
    const-string p2, "You must call layoutWithConstraints first"

    .line 295
    .line 296
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    throw p1
.end method

.method public final w0()Lz/d;
    .locals 10

    .line 1
    iget-object v0, p0, Lz/h;->D:Lz/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lz/d;

    .line 6
    .line 7
    iget-object v2, p0, Lz/h;->q:Lz0/f;

    .line 8
    .line 9
    iget-object v3, p0, Lz/h;->r:Lz0/G;

    .line 10
    .line 11
    iget-object v4, p0, Lz/h;->s:LE0/e;

    .line 12
    .line 13
    iget v5, p0, Lz/h;->u:I

    .line 14
    .line 15
    iget-boolean v6, p0, Lz/h;->v:Z

    .line 16
    .line 17
    iget v7, p0, Lz/h;->w:I

    .line 18
    .line 19
    iget v8, p0, Lz/h;->x:I

    .line 20
    .line 21
    iget-object v9, p0, Lz/h;->y:Ljava/util/List;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    invoke-direct/range {v1 .. v9}, Lz/d;-><init>(Lz0/f;Lz0/G;LE0/e;IZIILjava/util/List;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lz/h;->D:Lz/d;

    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lz/h;->D:Lz/d;

    .line 30
    .line 31
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final x0(LL0/b;)Lz/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lz/h;->F:Lz/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lz/f;->c:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lz/f;->d:Lz/d;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lz/d;->c(LL0/b;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz/h;->w0()Lz/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lz/d;->c(LL0/b;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
