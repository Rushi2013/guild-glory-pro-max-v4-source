.class public final Ll/C;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/w;


# instance fields
.field public q:Lm/h0;

.field public r:Ll/D;

.field public s:Ll/E;

.field public t:Lkotlin/jvm/functions/Function0;

.field public u:Ll/v;

.field public v:J

.field public w:LS/i;


# virtual methods
.method public final a(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->R(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final c(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->Q(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final d(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->c(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final f(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->N(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final h(Lo0/G;Lo0/D;J)Lo0/F;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Ll/C;->q:Lm/h0;

    .line 6
    .line 7
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, v0, Ll/C;->q:Lm/h0;

    .line 12
    .line 13
    iget-object v3, v3, Lm/h0;->d:LG/j0;

    .line 14
    .line 15
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x0

    .line 20
    if-ne v2, v3, :cond_0

    .line 21
    .line 22
    iput-object v4, v0, Ll/C;->w:LS/i;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v2, v0, Ll/C;->w:LS/i;

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    iget-object v2, v0, Ll/C;->q:Lm/h0;

    .line 30
    .line 31
    invoke-virtual {v2}, Lm/h0;->f()Lm/b0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v3, Ll/u;->d:Ll/u;

    .line 36
    .line 37
    sget-object v5, Ll/u;->e:Ll/u;

    .line 38
    .line 39
    invoke-interface {v2, v3, v5}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    iget-object v2, v0, Ll/C;->r:Ll/D;

    .line 46
    .line 47
    iget-object v2, v2, Ll/D;->a:Ll/L;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-object v2, v0, Ll/C;->s:Ll/E;

    .line 53
    .line 54
    iget-object v2, v2, Ll/E;->a:Ll/L;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object v2, v0, Ll/C;->s:Ll/E;

    .line 61
    .line 62
    iget-object v2, v2, Ll/E;->a:Ll/L;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget-object v2, v0, Ll/C;->r:Ll/D;

    .line 68
    .line 69
    iget-object v2, v2, Ll/D;->a:Ll/L;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    :goto_0
    sget-object v2, LS/b;->d:LS/i;

    .line 75
    .line 76
    iput-object v2, v0, Ll/C;->w:LS/i;

    .line 77
    .line 78
    :cond_2
    :goto_1
    invoke-interface/range {p1 .. p1}, Lo0/m;->A()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    sget-object v3, Ls1/u;->d:Ls1/u;

    .line 83
    .line 84
    const-wide v5, 0xffffffffL

    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    const/16 v7, 0x20

    .line 90
    .line 91
    if-eqz v2, :cond_3

    .line 92
    .line 93
    invoke-interface/range {p2 .. p4}, Lo0/D;->a(J)Lo0/M;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iget v4, v2, Lo0/M;->d:I

    .line 98
    .line 99
    iget v8, v2, Lo0/M;->e:I

    .line 100
    .line 101
    invoke-static {v4, v8}, Li0/c;->c(II)J

    .line 102
    .line 103
    .line 104
    move-result-wide v8

    .line 105
    iput-wide v8, v0, Ll/C;->v:J

    .line 106
    .line 107
    shr-long v10, v8, v7

    .line 108
    .line 109
    long-to-int v4, v10

    .line 110
    and-long/2addr v5, v8

    .line 111
    long-to-int v5, v5

    .line 112
    new-instance v6, LO0/n;

    .line 113
    .line 114
    const/4 v7, 0x2

    .line 115
    invoke-direct {v6, v2, v7}, LO0/n;-><init>(Lo0/M;I)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v1, v4, v5, v3, v6}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    return-object v1

    .line 123
    :cond_3
    iget-object v2, v0, Ll/C;->t:Lkotlin/jvm/functions/Function0;

    .line 124
    .line 125
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Ljava/lang/Boolean;

    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_a

    .line 136
    .line 137
    iget-object v2, v0, Ll/C;->u:Ll/v;

    .line 138
    .line 139
    iget-object v8, v2, Ll/v;->a:Lm/a0;

    .line 140
    .line 141
    iget-object v9, v2, Ll/v;->d:Ll/D;

    .line 142
    .line 143
    iget-object v10, v2, Ll/v;->e:Ll/E;

    .line 144
    .line 145
    if-eqz v8, :cond_4

    .line 146
    .line 147
    new-instance v11, Ll/w;

    .line 148
    .line 149
    const/4 v12, 0x0

    .line 150
    invoke-direct {v11, v9, v10, v12}, Ll/w;-><init>(Ll/D;Ll/E;I)V

    .line 151
    .line 152
    .line 153
    new-instance v12, Ll/w;

    .line 154
    .line 155
    const/4 v13, 0x1

    .line 156
    invoke-direct {v12, v9, v10, v13}, Ll/w;-><init>(Ll/D;Ll/E;I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v8, v11, v12}, Lm/a0;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm/Z;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    goto :goto_2

    .line 164
    :cond_4
    move-object v8, v4

    .line 165
    :goto_2
    iget-object v11, v2, Ll/v;->b:Lm/a0;

    .line 166
    .line 167
    if-eqz v11, :cond_5

    .line 168
    .line 169
    new-instance v12, Ll/w;

    .line 170
    .line 171
    const/4 v13, 0x2

    .line 172
    invoke-direct {v12, v9, v10, v13}, Ll/w;-><init>(Ll/D;Ll/E;I)V

    .line 173
    .line 174
    .line 175
    new-instance v13, Ll/w;

    .line 176
    .line 177
    const/4 v14, 0x3

    .line 178
    invoke-direct {v13, v9, v10, v14}, Ll/w;-><init>(Ll/D;Ll/E;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v11, v12, v13}, Lm/a0;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm/Z;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    goto :goto_3

    .line 186
    :cond_5
    move-object v11, v4

    .line 187
    :goto_3
    iget-object v12, v2, Ll/v;->c:Lm/h0;

    .line 188
    .line 189
    invoke-virtual {v12}, Lm/h0;->c()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    sget-object v13, Ll/u;->d:Ll/u;

    .line 194
    .line 195
    if-ne v12, v13, :cond_6

    .line 196
    .line 197
    iget-object v12, v10, Ll/E;->a:Ll/L;

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_6
    iget-object v12, v10, Ll/E;->a:Ll/L;

    .line 201
    .line 202
    :goto_4
    iget-object v2, v2, Ll/v;->f:Lm/a0;

    .line 203
    .line 204
    if-eqz v2, :cond_7

    .line 205
    .line 206
    sget-object v12, Ll/c;->i:Ll/c;

    .line 207
    .line 208
    new-instance v13, LP/h;

    .line 209
    .line 210
    const/4 v14, 0x7

    .line 211
    invoke-direct {v13, v4, v9, v10, v14}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v12, v13}, Lm/a0;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm/Z;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    :cond_7
    new-instance v2, LP/h;

    .line 219
    .line 220
    const/4 v9, 0x6

    .line 221
    invoke-direct {v2, v8, v11, v4, v9}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 222
    .line 223
    .line 224
    invoke-interface/range {p2 .. p4}, Lo0/D;->a(J)Lo0/M;

    .line 225
    .line 226
    .line 227
    move-result-object v13

    .line 228
    iget v4, v13, Lo0/M;->d:I

    .line 229
    .line 230
    iget v8, v13, Lo0/M;->e:I

    .line 231
    .line 232
    invoke-static {v4, v8}, Li0/c;->c(II)J

    .line 233
    .line 234
    .line 235
    move-result-wide v8

    .line 236
    iget-wide v10, v0, Ll/C;->v:J

    .line 237
    .line 238
    sget-wide v14, Ll/s;->a:J

    .line 239
    .line 240
    invoke-static {v10, v11, v14, v15}, LL0/j;->a(JJ)Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    if-nez v4, :cond_8

    .line 245
    .line 246
    iget-wide v10, v0, Ll/C;->v:J

    .line 247
    .line 248
    move-wide v15, v10

    .line 249
    move-wide/from16 v10, p3

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_8
    move-wide/from16 v10, p3

    .line 253
    .line 254
    move-wide v15, v8

    .line 255
    :goto_5
    invoke-static {v10, v11, v8, v9}, LF1/a;->v(JJ)J

    .line 256
    .line 257
    .line 258
    move-result-wide v8

    .line 259
    iget-object v14, v0, Ll/C;->w:LS/i;

    .line 260
    .line 261
    const-wide/16 v10, 0x0

    .line 262
    .line 263
    if-eqz v14, :cond_9

    .line 264
    .line 265
    sget-object v19, LL0/k;->d:LL0/k;

    .line 266
    .line 267
    move-wide/from16 v17, v8

    .line 268
    .line 269
    invoke-virtual/range {v14 .. v19}, LS/i;->a(JJLL0/k;)J

    .line 270
    .line 271
    .line 272
    move-result-wide v14

    .line 273
    goto :goto_6

    .line 274
    :cond_9
    move-wide v14, v10

    .line 275
    :goto_6
    invoke-static {v14, v15, v10, v11}, LL0/h;->c(JJ)J

    .line 276
    .line 277
    .line 278
    move-result-wide v14

    .line 279
    shr-long v10, v8, v7

    .line 280
    .line 281
    long-to-int v4, v10

    .line 282
    and-long/2addr v5, v8

    .line 283
    long-to-int v5, v5

    .line 284
    new-instance v6, Ll/A;

    .line 285
    .line 286
    move-object v12, v6

    .line 287
    const-wide/16 v7, 0x0

    .line 288
    .line 289
    move-wide/from16 v16, v7

    .line 290
    .line 291
    move-object/from16 v18, v2

    .line 292
    .line 293
    invoke-direct/range {v12 .. v18}, Ll/A;-><init>(Lo0/M;JJLP/h;)V

    .line 294
    .line 295
    .line 296
    invoke-interface {v1, v4, v5, v3, v6}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    return-object v1

    .line 301
    :cond_a
    move-wide/from16 v10, p3

    .line 302
    .line 303
    invoke-interface/range {p2 .. p4}, Lo0/D;->a(J)Lo0/M;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    iget v4, v2, Lo0/M;->d:I

    .line 308
    .line 309
    iget v5, v2, Lo0/M;->e:I

    .line 310
    .line 311
    new-instance v6, LO0/n;

    .line 312
    .line 313
    const/4 v7, 0x3

    .line 314
    invoke-direct {v6, v2, v7}, LO0/n;-><init>(Lo0/M;I)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v1, v4, v5, v3, v6}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    return-object v1
.end method

.method public final o0()V
    .locals 2

    .line 1
    sget-wide v0, Ll/s;->a:J

    .line 2
    .line 3
    iput-wide v0, p0, Ll/C;->v:J

    .line 4
    .line 5
    return-void
.end method
