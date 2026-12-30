.class public final LA/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lw/q0;

.field public b:LD/N;

.field public c:LD1/j;

.field public d:Lw/Q;

.field public final e:LG/j0;

.field public f:Lr0/j0;

.field public g:Lr0/T0;

.field public h:Lg0/a;

.field public i:LX/p;

.field public final j:LG/j0;

.field public final k:LG/j0;

.field public l:J

.field public m:Ljava/lang/Integer;

.field public n:J

.field public final o:LG/j0;

.field public final p:LG/j0;

.field public q:I

.field public r:LF0/y;

.field public s:LA/V;

.field public final t:LA/X;

.field public final u:LA/Z;


# direct methods
.method public constructor <init>(Lw/q0;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA/b0;->a:Lw/q0;

    .line 5
    .line 6
    sget-object p1, Lw/N;->c:LD/N;

    .line 7
    .line 8
    iput-object p1, p0, LA/b0;->b:LD/N;

    .line 9
    .line 10
    sget-object p1, LA/H;->h:LA/H;

    .line 11
    .line 12
    iput-object p1, p0, LA/b0;->c:LD1/j;

    .line 13
    .line 14
    new-instance p1, LF0/y;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    const-wide/16 v1, 0x0

    .line 18
    .line 19
    const/4 v3, 0x7

    .line 20
    invoke-direct {p1, v0, v1, v2, v3}, LF0/y;-><init>(Ljava/lang/String;JI)V

    .line 21
    .line 22
    .line 23
    sget-object v4, LG/W;->i:LG/W;

    .line 24
    .line 25
    invoke-static {p1, v4}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LA/b0;->e:LG/j0;

    .line 30
    .line 31
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-static {p1, v4}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iput-object v5, p0, LA/b0;->j:LG/j0;

    .line 38
    .line 39
    invoke-static {p1, v4}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LA/b0;->k:LG/j0;

    .line 44
    .line 45
    iput-wide v1, p0, LA/b0;->l:J

    .line 46
    .line 47
    iput-wide v1, p0, LA/b0;->n:J

    .line 48
    .line 49
    invoke-static {v0, v4}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, LA/b0;->o:LG/j0;

    .line 54
    .line 55
    invoke-static {v0, v4}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, LA/b0;->p:LG/j0;

    .line 60
    .line 61
    const/4 p1, -0x1

    .line 62
    iput p1, p0, LA/b0;->q:I

    .line 63
    .line 64
    new-instance p1, LF0/y;

    .line 65
    .line 66
    invoke-direct {p1, v0, v1, v2, v3}, LF0/y;-><init>(Ljava/lang/String;JI)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, LA/b0;->r:LF0/y;

    .line 70
    .line 71
    new-instance p1, LA/X;

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    invoke-direct {p1, p0, v0}, LA/X;-><init>(LA/b0;I)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, LA/b0;->t:LA/X;

    .line 78
    .line 79
    new-instance p1, LA/Z;

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    invoke-direct {p1, v0, p0}, LA/Z;-><init>(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, LA/b0;->u:LA/Z;

    .line 86
    .line 87
    return-void
.end method

.method public static final a(LA/b0;LF0/y;JZZLA/s;Z)J
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    iget-object v6, v0, LA/b0;->d:Lw/Q;

    .line 9
    .line 10
    if-eqz v6, :cond_2b

    .line 11
    .line 12
    invoke-virtual {v6}, Lw/Q;->d()Lw/p0;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    if-nez v6, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1c

    .line 19
    .line 20
    :cond_0
    iget-object v7, v0, LA/b0;->b:LD/N;

    .line 21
    .line 22
    iget-wide v8, v1, LF0/y;->b:J

    .line 23
    .line 24
    sget v10, Lz0/F;->c:I

    .line 25
    .line 26
    const/16 v10, 0x20

    .line 27
    .line 28
    shr-long/2addr v8, v10

    .line 29
    long-to-int v8, v8

    .line 30
    invoke-virtual {v7, v8}, LD/N;->a(I)I

    .line 31
    .line 32
    .line 33
    iget-object v7, v0, LA/b0;->b:LD/N;

    .line 34
    .line 35
    iget-wide v11, v1, LF0/y;->b:J

    .line 36
    .line 37
    const-wide v13, 0xffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    and-long v3, v11, v13

    .line 43
    .line 44
    long-to-int v3, v3

    .line 45
    invoke-virtual {v7, v3}, LD/N;->a(I)I

    .line 46
    .line 47
    .line 48
    invoke-static {v8, v3}, LY/f;->e(II)J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    move-wide/from16 v7, p2

    .line 53
    .line 54
    invoke-virtual {v6, v7, v8, v5}, Lw/p0;->b(JZ)I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    if-eqz p4, :cond_2

    .line 61
    .line 62
    :cond_1
    move-object/from16 v16, v6

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move-object/from16 v16, v6

    .line 66
    .line 67
    shr-long v5, v3, v10

    .line 68
    .line 69
    long-to-int v5, v5

    .line 70
    goto :goto_1

    .line 71
    :goto_0
    move v5, v7

    .line 72
    :goto_1
    if-eqz v2, :cond_4

    .line 73
    .line 74
    if-eqz p4, :cond_3

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    and-long v8, v3, v13

    .line 78
    .line 79
    long-to-int v8, v8

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    :goto_2
    move v8, v7

    .line 82
    :goto_3
    iget-object v9, v0, LA/b0;->s:LA/V;

    .line 83
    .line 84
    const/4 v6, -0x1

    .line 85
    if-nez p4, :cond_6

    .line 86
    .line 87
    if-eqz v9, :cond_6

    .line 88
    .line 89
    iget v15, v0, LA/b0;->q:I

    .line 90
    .line 91
    if-ne v15, v6, :cond_5

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_5
    move v6, v15

    .line 95
    :cond_6
    :goto_4
    new-instance v15, LA/V;

    .line 96
    .line 97
    move-object/from16 v13, v16

    .line 98
    .line 99
    iget-object v13, v13, Lw/p0;->a:Lz0/D;

    .line 100
    .line 101
    if-eqz p4, :cond_7

    .line 102
    .line 103
    move/from16 v22, v6

    .line 104
    .line 105
    move-object/from16 v21, v9

    .line 106
    .line 107
    move-wide/from16 v19, v11

    .line 108
    .line 109
    const/4 v9, 0x0

    .line 110
    move v12, v5

    .line 111
    goto :goto_5

    .line 112
    :cond_7
    new-instance v14, LA/r;

    .line 113
    .line 114
    new-instance v1, LA/q;

    .line 115
    .line 116
    move-wide/from16 v19, v11

    .line 117
    .line 118
    shr-long v11, v3, v10

    .line 119
    .line 120
    long-to-int v11, v11

    .line 121
    invoke-static {v13, v11}, La/a;->F(Lz0/D;I)LK0/f;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    move-object/from16 v21, v9

    .line 126
    .line 127
    const-wide/16 v9, 0x1

    .line 128
    .line 129
    invoke-direct {v1, v12, v11, v9, v10}, LA/q;-><init>(LK0/f;IJ)V

    .line 130
    .line 131
    .line 132
    new-instance v11, LA/q;

    .line 133
    .line 134
    const-wide v17, 0xffffffffL

    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    and-long v9, v3, v17

    .line 140
    .line 141
    long-to-int v9, v9

    .line 142
    invoke-static {v13, v9}, La/a;->F(Lz0/D;I)LK0/f;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    move v12, v5

    .line 147
    move/from16 v22, v6

    .line 148
    .line 149
    const-wide/16 v5, 0x1

    .line 150
    .line 151
    invoke-direct {v11, v10, v9, v5, v6}, LA/q;-><init>(LK0/f;IJ)V

    .line 152
    .line 153
    .line 154
    invoke-static {v3, v4}, Lz0/F;->f(J)Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    invoke-direct {v14, v1, v11, v3}, LA/r;-><init>(LA/q;LA/q;Z)V

    .line 159
    .line 160
    .line 161
    move-object v9, v14

    .line 162
    :goto_5
    new-instance v1, LA/p;

    .line 163
    .line 164
    move v5, v12

    .line 165
    move/from16 v6, v22

    .line 166
    .line 167
    invoke-direct {v1, v5, v8, v6, v13}, LA/p;-><init>(IIILz0/D;)V

    .line 168
    .line 169
    .line 170
    invoke-direct {v15, v2, v9, v1}, LA/V;-><init>(ZLA/r;LA/p;)V

    .line 171
    .line 172
    .line 173
    iget-object v1, v15, LA/V;->c:Ljava/lang/Object;

    .line 174
    .line 175
    iget-object v3, v15, LA/V;->d:Ljava/lang/Object;

    .line 176
    .line 177
    if-eqz v9, :cond_9

    .line 178
    .line 179
    if-eqz v21, :cond_9

    .line 180
    .line 181
    move-object/from16 v4, v21

    .line 182
    .line 183
    iget-boolean v6, v4, LA/V;->b:Z

    .line 184
    .line 185
    if-ne v2, v6, :cond_9

    .line 186
    .line 187
    iget-object v2, v4, LA/V;->d:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v2, LA/p;

    .line 190
    .line 191
    iget v4, v2, LA/p;->b:I

    .line 192
    .line 193
    if-ne v5, v4, :cond_9

    .line 194
    .line 195
    iget v2, v2, LA/p;->c:I

    .line 196
    .line 197
    if-eq v8, v2, :cond_8

    .line 198
    .line 199
    goto :goto_6

    .line 200
    :cond_8
    move-wide/from16 v11, v19

    .line 201
    .line 202
    goto/16 :goto_1d

    .line 203
    .line 204
    :cond_9
    :goto_6
    iput-object v15, v0, LA/b0;->s:LA/V;

    .line 205
    .line 206
    iput v7, v0, LA/b0;->q:I

    .line 207
    .line 208
    move-object/from16 v2, p6

    .line 209
    .line 210
    iget v2, v2, LA/s;->a:I

    .line 211
    .line 212
    packed-switch v2, :pswitch_data_0

    .line 213
    .line 214
    .line 215
    move-object v2, v1

    .line 216
    check-cast v2, LA/r;

    .line 217
    .line 218
    if-nez v2, :cond_a

    .line 219
    .line 220
    sget-object v1, LA/t;->c:LA/t;

    .line 221
    .line 222
    invoke-static {v15, v1}, Li0/c;->d(LA/V;LA/k;)LA/r;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    goto/16 :goto_13

    .line 227
    .line 228
    :cond_a
    move-object v4, v3

    .line 229
    check-cast v4, LA/p;

    .line 230
    .line 231
    iget-boolean v5, v15, LA/V;->b:Z

    .line 232
    .line 233
    iget-object v6, v2, LA/r;->b:LA/q;

    .line 234
    .line 235
    iget-object v7, v2, LA/r;->a:LA/q;

    .line 236
    .line 237
    if-eqz v5, :cond_b

    .line 238
    .line 239
    invoke-static {v15, v4, v7}, Li0/c;->g(LA/V;LA/p;LA/q;)LA/q;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    move-object v5, v6

    .line 244
    move-object v6, v7

    .line 245
    move-object v7, v4

    .line 246
    goto :goto_7

    .line 247
    :cond_b
    invoke-static {v15, v4, v6}, Li0/c;->g(LA/V;LA/p;LA/q;)LA/q;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    move-object v5, v4

    .line 252
    :goto_7
    invoke-static {v4, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-eqz v4, :cond_c

    .line 257
    .line 258
    goto/16 :goto_11

    .line 259
    .line 260
    :cond_c
    invoke-virtual {v15}, LA/V;->c()I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    const/4 v4, 0x1

    .line 265
    if-eq v2, v4, :cond_e

    .line 266
    .line 267
    move-object v2, v15

    .line 268
    invoke-virtual {v2}, LA/V;->c()I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    const/4 v6, 0x3

    .line 273
    if-ne v4, v6, :cond_d

    .line 274
    .line 275
    iget v4, v7, LA/q;->b:I

    .line 276
    .line 277
    iget v6, v5, LA/q;->b:I

    .line 278
    .line 279
    if-le v4, v6, :cond_d

    .line 280
    .line 281
    goto :goto_8

    .line 282
    :cond_d
    const/4 v4, 0x0

    .line 283
    goto :goto_9

    .line 284
    :cond_e
    move-object v2, v15

    .line 285
    :goto_8
    const/4 v4, 0x1

    .line 286
    :goto_9
    new-instance v6, LA/r;

    .line 287
    .line 288
    invoke-direct {v6, v7, v5, v4}, LA/r;-><init>(LA/q;LA/q;Z)V

    .line 289
    .line 290
    .line 291
    iget-object v4, v6, LA/r;->b:LA/q;

    .line 292
    .line 293
    iget-object v5, v6, LA/r;->a:LA/q;

    .line 294
    .line 295
    check-cast v3, LA/p;

    .line 296
    .line 297
    iget-wide v7, v5, LA/q;->c:J

    .line 298
    .line 299
    iget-wide v9, v4, LA/q;->c:J

    .line 300
    .line 301
    cmp-long v7, v7, v9

    .line 302
    .line 303
    if-nez v7, :cond_f

    .line 304
    .line 305
    iget v7, v5, LA/q;->b:I

    .line 306
    .line 307
    iget v8, v4, LA/q;->b:I

    .line 308
    .line 309
    if-ne v7, v8, :cond_13

    .line 310
    .line 311
    goto :goto_d

    .line 312
    :cond_f
    iget-boolean v7, v6, LA/r;->c:Z

    .line 313
    .line 314
    if-eqz v7, :cond_10

    .line 315
    .line 316
    move-object v8, v5

    .line 317
    goto :goto_a

    .line 318
    :cond_10
    move-object v8, v4

    .line 319
    :goto_a
    iget v8, v8, LA/q;->b:I

    .line 320
    .line 321
    if-eqz v8, :cond_11

    .line 322
    .line 323
    goto :goto_c

    .line 324
    :cond_11
    if-eqz v7, :cond_12

    .line 325
    .line 326
    move-object v7, v4

    .line 327
    goto :goto_b

    .line 328
    :cond_12
    move-object v7, v5

    .line 329
    :goto_b
    iget-object v8, v3, LA/p;->e:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v8, Lz0/D;

    .line 332
    .line 333
    iget-object v8, v8, Lz0/D;->a:Lz0/C;

    .line 334
    .line 335
    iget-object v8, v8, Lz0/C;->a:Lz0/f;

    .line 336
    .line 337
    iget-object v8, v8, Lz0/f;->a:Ljava/lang/String;

    .line 338
    .line 339
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    iget v7, v7, LA/q;->b:I

    .line 344
    .line 345
    if-eq v8, v7, :cond_14

    .line 346
    .line 347
    :cond_13
    :goto_c
    move-object v2, v6

    .line 348
    goto/16 :goto_11

    .line 349
    .line 350
    :cond_14
    :goto_d
    iget-object v7, v3, LA/p;->e:Ljava/lang/Object;

    .line 351
    .line 352
    check-cast v7, Lz0/D;

    .line 353
    .line 354
    iget-object v7, v7, Lz0/D;->a:Lz0/C;

    .line 355
    .line 356
    iget-object v7, v7, Lz0/C;->a:Lz0/f;

    .line 357
    .line 358
    iget-object v7, v7, Lz0/f;->a:Ljava/lang/String;

    .line 359
    .line 360
    check-cast v1, LA/r;

    .line 361
    .line 362
    if-eqz v1, :cond_13

    .line 363
    .line 364
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 365
    .line 366
    .line 367
    move-result v7

    .line 368
    if-nez v7, :cond_15

    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_15
    iget-object v7, v3, LA/p;->e:Ljava/lang/Object;

    .line 372
    .line 373
    check-cast v7, Lz0/D;

    .line 374
    .line 375
    iget-object v7, v7, Lz0/D;->a:Lz0/C;

    .line 376
    .line 377
    iget-object v7, v7, Lz0/C;->a:Lz0/f;

    .line 378
    .line 379
    iget-object v7, v7, Lz0/f;->a:Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 382
    .line 383
    .line 384
    move-result v8

    .line 385
    const/4 v10, 0x2

    .line 386
    iget-boolean v2, v2, LA/V;->b:Z

    .line 387
    .line 388
    iget v11, v3, LA/p;->b:I

    .line 389
    .line 390
    if-nez v11, :cond_17

    .line 391
    .line 392
    const/4 v9, 0x0

    .line 393
    invoke-static {v7, v9}, Lw/N;->m(Ljava/lang/String;I)I

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    if-eqz v2, :cond_16

    .line 398
    .line 399
    invoke-static {v5, v3, v1}, Li0/c;->i(LA/q;LA/p;I)LA/q;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    const/4 v12, 0x1

    .line 404
    const/4 v13, 0x0

    .line 405
    invoke-static {v6, v1, v13, v12, v10}, LA/r;->a(LA/r;LA/q;LA/q;ZI)LA/r;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    goto :goto_10

    .line 410
    :cond_16
    const/4 v12, 0x1

    .line 411
    const/4 v13, 0x0

    .line 412
    invoke-static {v4, v3, v1}, Li0/c;->i(LA/q;LA/p;I)LA/q;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    invoke-static {v6, v13, v1, v9, v12}, LA/r;->a(LA/r;LA/q;LA/q;ZI)LA/r;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    goto :goto_10

    .line 421
    :cond_17
    const/4 v9, 0x0

    .line 422
    const/4 v12, 0x1

    .line 423
    const/4 v13, 0x0

    .line 424
    if-ne v11, v8, :cond_19

    .line 425
    .line 426
    invoke-static {v7, v8}, Lw/N;->p(Ljava/lang/String;I)I

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    if-eqz v2, :cond_18

    .line 431
    .line 432
    invoke-static {v5, v3, v1}, Li0/c;->i(LA/q;LA/p;I)LA/q;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-static {v6, v1, v13, v9, v10}, LA/r;->a(LA/r;LA/q;LA/q;ZI)LA/r;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    goto :goto_10

    .line 441
    :cond_18
    invoke-static {v4, v3, v1}, Li0/c;->i(LA/q;LA/p;I)LA/q;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    invoke-static {v6, v13, v1, v12, v12}, LA/r;->a(LA/r;LA/q;LA/q;ZI)LA/r;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    goto :goto_10

    .line 450
    :cond_19
    iget-boolean v1, v1, LA/r;->c:Z

    .line 451
    .line 452
    if-ne v1, v12, :cond_1a

    .line 453
    .line 454
    const/4 v1, 0x1

    .line 455
    goto :goto_e

    .line 456
    :cond_1a
    const/4 v1, 0x0

    .line 457
    :goto_e
    xor-int v12, v2, v1

    .line 458
    .line 459
    if-eqz v12, :cond_1b

    .line 460
    .line 461
    invoke-static {v7, v11}, Lw/N;->p(Ljava/lang/String;I)I

    .line 462
    .line 463
    .line 464
    move-result v7

    .line 465
    goto :goto_f

    .line 466
    :cond_1b
    invoke-static {v7, v11}, Lw/N;->m(Ljava/lang/String;I)I

    .line 467
    .line 468
    .line 469
    move-result v7

    .line 470
    :goto_f
    if-eqz v2, :cond_1c

    .line 471
    .line 472
    invoke-static {v5, v3, v7}, Li0/c;->i(LA/q;LA/p;I)LA/q;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    const/4 v5, 0x0

    .line 477
    invoke-static {v6, v2, v5, v1, v10}, LA/r;->a(LA/r;LA/q;LA/q;ZI)LA/r;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    goto :goto_10

    .line 482
    :cond_1c
    const/4 v5, 0x0

    .line 483
    invoke-static {v4, v3, v7}, Li0/c;->i(LA/q;LA/p;I)LA/q;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    const/4 v3, 0x1

    .line 488
    invoke-static {v6, v5, v2, v1, v3}, LA/r;->a(LA/r;LA/q;LA/q;ZI)LA/r;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    :goto_10
    move-object v2, v1

    .line 493
    :goto_11
    move-object v1, v2

    .line 494
    goto :goto_13

    .line 495
    :pswitch_0
    move-object v2, v15

    .line 496
    sget-object v1, LA/t;->b:LA/t;

    .line 497
    .line 498
    invoke-static {v2, v1}, Li0/c;->d(LA/V;LA/k;)LA/r;

    .line 499
    .line 500
    .line 501
    move-result-object v1

    .line 502
    goto :goto_13

    .line 503
    :pswitch_1
    move-object v2, v15

    .line 504
    sget-object v1, LA/t;->c:LA/t;

    .line 505
    .line 506
    invoke-static {v2, v1}, Li0/c;->d(LA/V;LA/k;)LA/r;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    goto :goto_13

    .line 511
    :pswitch_2
    move-object v2, v15

    .line 512
    new-instance v1, LA/r;

    .line 513
    .line 514
    check-cast v3, LA/p;

    .line 515
    .line 516
    iget v4, v3, LA/p;->b:I

    .line 517
    .line 518
    invoke-virtual {v3, v4}, LA/p;->a(I)LA/q;

    .line 519
    .line 520
    .line 521
    move-result-object v4

    .line 522
    iget v5, v3, LA/p;->c:I

    .line 523
    .line 524
    invoke-virtual {v3, v5}, LA/p;->a(I)LA/q;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    invoke-virtual {v2}, LA/V;->c()I

    .line 529
    .line 530
    .line 531
    move-result v2

    .line 532
    const/4 v5, 0x1

    .line 533
    if-ne v2, v5, :cond_1d

    .line 534
    .line 535
    const/4 v2, 0x1

    .line 536
    goto :goto_12

    .line 537
    :cond_1d
    const/4 v2, 0x0

    .line 538
    :goto_12
    invoke-direct {v1, v4, v3, v2}, LA/r;-><init>(LA/q;LA/q;Z)V

    .line 539
    .line 540
    .line 541
    :goto_13
    iget-object v2, v0, LA/b0;->b:LD/N;

    .line 542
    .line 543
    iget-object v3, v1, LA/r;->a:LA/q;

    .line 544
    .line 545
    iget v3, v3, LA/q;->b:I

    .line 546
    .line 547
    invoke-virtual {v2, v3}, LD/N;->b(I)I

    .line 548
    .line 549
    .line 550
    iget-object v2, v0, LA/b0;->b:LD/N;

    .line 551
    .line 552
    iget-object v1, v1, LA/r;->b:LA/q;

    .line 553
    .line 554
    iget v1, v1, LA/q;->b:I

    .line 555
    .line 556
    invoke-virtual {v2, v1}, LD/N;->b(I)I

    .line 557
    .line 558
    .line 559
    invoke-static {v3, v1}, LY/f;->e(II)J

    .line 560
    .line 561
    .line 562
    move-result-wide v1

    .line 563
    move-wide/from16 v3, v19

    .line 564
    .line 565
    invoke-static {v1, v2, v3, v4}, Lz0/F;->a(JJ)Z

    .line 566
    .line 567
    .line 568
    move-result v5

    .line 569
    if-eqz v5, :cond_1e

    .line 570
    .line 571
    move-wide v11, v3

    .line 572
    goto/16 :goto_1d

    .line 573
    .line 574
    :cond_1e
    invoke-static {v1, v2}, Lz0/F;->f(J)Z

    .line 575
    .line 576
    .line 577
    move-result v5

    .line 578
    invoke-static {v3, v4}, Lz0/F;->f(J)Z

    .line 579
    .line 580
    .line 581
    move-result v6

    .line 582
    if-eq v5, v6, :cond_1f

    .line 583
    .line 584
    const-wide v5, 0xffffffffL

    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    and-long/2addr v5, v1

    .line 590
    long-to-int v5, v5

    .line 591
    const/16 v6, 0x20

    .line 592
    .line 593
    shr-long v6, v1, v6

    .line 594
    .line 595
    long-to-int v6, v6

    .line 596
    invoke-static {v5, v6}, LY/f;->e(II)J

    .line 597
    .line 598
    .line 599
    move-result-wide v5

    .line 600
    invoke-static {v5, v6, v3, v4}, Lz0/F;->a(JJ)Z

    .line 601
    .line 602
    .line 603
    move-result v5

    .line 604
    if-eqz v5, :cond_1f

    .line 605
    .line 606
    const/4 v5, 0x1

    .line 607
    goto :goto_14

    .line 608
    :cond_1f
    const/4 v5, 0x0

    .line 609
    :goto_14
    invoke-static {v1, v2}, Lz0/F;->b(J)Z

    .line 610
    .line 611
    .line 612
    move-result v6

    .line 613
    if-eqz v6, :cond_20

    .line 614
    .line 615
    invoke-static {v3, v4}, Lz0/F;->b(J)Z

    .line 616
    .line 617
    .line 618
    move-result v3

    .line 619
    if-eqz v3, :cond_20

    .line 620
    .line 621
    move-object/from16 v4, p1

    .line 622
    .line 623
    const/4 v3, 0x1

    .line 624
    goto :goto_15

    .line 625
    :cond_20
    move-object/from16 v4, p1

    .line 626
    .line 627
    const/4 v3, 0x0

    .line 628
    :goto_15
    iget-object v4, v4, LF0/y;->a:Lz0/f;

    .line 629
    .line 630
    if-eqz p7, :cond_21

    .line 631
    .line 632
    iget-object v6, v4, Lz0/f;->a:Ljava/lang/String;

    .line 633
    .line 634
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 635
    .line 636
    .line 637
    move-result v6

    .line 638
    if-lez v6, :cond_21

    .line 639
    .line 640
    if-nez v5, :cond_21

    .line 641
    .line 642
    if-nez v3, :cond_21

    .line 643
    .line 644
    iget-object v3, v0, LA/b0;->h:Lg0/a;

    .line 645
    .line 646
    if-eqz v3, :cond_21

    .line 647
    .line 648
    check-cast v3, Lg0/b;

    .line 649
    .line 650
    invoke-virtual {v3}, Lg0/b;->a()V

    .line 651
    .line 652
    .line 653
    :cond_21
    invoke-static {v4, v1, v2}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 654
    .line 655
    .line 656
    move-result-object v3

    .line 657
    iget-object v4, v0, LA/b0;->c:LD1/j;

    .line 658
    .line 659
    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    if-nez p7, :cond_22

    .line 663
    .line 664
    invoke-static {v1, v2}, Lz0/F;->b(J)Z

    .line 665
    .line 666
    .line 667
    move-result v3

    .line 668
    const/4 v4, 0x1

    .line 669
    xor-int/2addr v3, v4

    .line 670
    invoke-virtual {v0, v3}, LA/b0;->p(Z)V

    .line 671
    .line 672
    .line 673
    :cond_22
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 674
    .line 675
    if-nez v3, :cond_23

    .line 676
    .line 677
    goto :goto_16

    .line 678
    :cond_23
    invoke-static/range {p7 .. p7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 679
    .line 680
    .line 681
    move-result-object v4

    .line 682
    iget-object v3, v3, Lw/Q;->q:LG/j0;

    .line 683
    .line 684
    invoke-virtual {v3, v4}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 685
    .line 686
    .line 687
    :goto_16
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 688
    .line 689
    if-nez v3, :cond_24

    .line 690
    .line 691
    goto :goto_18

    .line 692
    :cond_24
    invoke-static {v1, v2}, Lz0/F;->b(J)Z

    .line 693
    .line 694
    .line 695
    move-result v4

    .line 696
    if-nez v4, :cond_25

    .line 697
    .line 698
    const/4 v4, 0x1

    .line 699
    invoke-static {v0, v4}, La/a;->I(LA/b0;Z)Z

    .line 700
    .line 701
    .line 702
    move-result v5

    .line 703
    if-eqz v5, :cond_25

    .line 704
    .line 705
    const/4 v4, 0x1

    .line 706
    goto :goto_17

    .line 707
    :cond_25
    const/4 v4, 0x0

    .line 708
    :goto_17
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 709
    .line 710
    .line 711
    move-result-object v4

    .line 712
    iget-object v3, v3, Lw/Q;->m:LG/j0;

    .line 713
    .line 714
    invoke-virtual {v3, v4}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 715
    .line 716
    .line 717
    :goto_18
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 718
    .line 719
    if-nez v3, :cond_26

    .line 720
    .line 721
    const/4 v4, 0x0

    .line 722
    goto :goto_1a

    .line 723
    :cond_26
    invoke-static {v1, v2}, Lz0/F;->b(J)Z

    .line 724
    .line 725
    .line 726
    move-result v4

    .line 727
    if-nez v4, :cond_27

    .line 728
    .line 729
    const/4 v4, 0x0

    .line 730
    invoke-static {v0, v4}, La/a;->I(LA/b0;Z)Z

    .line 731
    .line 732
    .line 733
    move-result v5

    .line 734
    if-eqz v5, :cond_28

    .line 735
    .line 736
    const/4 v5, 0x1

    .line 737
    goto :goto_19

    .line 738
    :cond_27
    const/4 v4, 0x0

    .line 739
    :cond_28
    move v5, v4

    .line 740
    :goto_19
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 741
    .line 742
    .line 743
    move-result-object v5

    .line 744
    iget-object v3, v3, Lw/Q;->n:LG/j0;

    .line 745
    .line 746
    invoke-virtual {v3, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 747
    .line 748
    .line 749
    :goto_1a
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 750
    .line 751
    if-nez v3, :cond_29

    .line 752
    .line 753
    goto :goto_1b

    .line 754
    :cond_29
    invoke-static {v1, v2}, Lz0/F;->b(J)Z

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    if-eqz v5, :cond_2a

    .line 759
    .line 760
    const/4 v5, 0x1

    .line 761
    invoke-static {v0, v5}, La/a;->I(LA/b0;Z)Z

    .line 762
    .line 763
    .line 764
    move-result v0

    .line 765
    if-eqz v0, :cond_2a

    .line 766
    .line 767
    move v4, v5

    .line 768
    :cond_2a
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 769
    .line 770
    .line 771
    move-result-object v0

    .line 772
    iget-object v3, v3, Lw/Q;->o:LG/j0;

    .line 773
    .line 774
    invoke-virtual {v3, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 775
    .line 776
    .line 777
    :goto_1b
    move-wide v11, v1

    .line 778
    goto :goto_1d

    .line 779
    :cond_2b
    :goto_1c
    sget-wide v11, Lz0/F;->b:J

    .line 780
    .line 781
    :goto_1d
    return-wide v11

    .line 782
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(Lz0/f;J)LF0/y;
    .locals 2

    .line 1
    new-instance v0, LF0/y;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, LF0/y;-><init>(Lz0/f;JLz0/F;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public final b(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, LF0/y;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LA/b0;->f:Lr0/j0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Li0/c;->x(LF0/y;)Lz0/f;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v0, Lr0/h;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lr0/h;->a(Lz0/f;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    if-nez p1, :cond_2

    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-wide v0, p1, LF0/y;->b:J

    .line 39
    .line 40
    invoke-static {v0, v1}, Lz0/F;->d(J)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v0, v0, LF0/y;->a:Lz0/f;

    .line 49
    .line 50
    invoke-static {p1, p1}, LY/f;->e(II)J

    .line 51
    .line 52
    .line 53
    move-result-wide v1

    .line 54
    invoke-static {v0, v1, v2}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object v0, p0, LA/b0;->c:LD1/j;

    .line 59
    .line 60
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    sget-object p1, Lw/G;->d:Lw/G;

    .line 64
    .line 65
    invoke-virtual {p0, p1}, LA/b0;->n(Lw/G;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, LF0/y;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LA/b0;->f:Lr0/j0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Li0/c;->x(LF0/y;)Lz0/f;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v0, Lr0/h;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lr0/h;->a(Lz0/f;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v1, v1, LF0/y;->a:Lz0/f;

    .line 40
    .line 41
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {v0, v1}, Li0/c;->z(LF0/y;I)Lz0/f;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget-object v2, v2, LF0/y;->a:Lz0/f;

    .line 60
    .line 61
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v1, v2}, Li0/c;->y(LF0/y;I)Lz0/f;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance v2, Lz0/c;

    .line 72
    .line 73
    invoke-direct {v2, v0}, Lz0/c;-><init>(Lz0/f;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v1}, Lz0/c;->b(Lz0/f;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Lz0/c;->c()Lz0/f;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iget-wide v1, v1, LF0/y;->b:J

    .line 88
    .line 89
    invoke-static {v1, v2}, Lz0/F;->e(J)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-static {v1, v1}, LY/f;->e(II)J

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    invoke-static {v0, v1, v2}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v1, p0, LA/b0;->c:LD1/j;

    .line 102
    .line 103
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    sget-object v0, Lw/G;->d:Lw/G;

    .line 107
    .line 108
    invoke-virtual {p0, v0}, LA/b0;->n(Lw/G;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, LA/b0;->a:Lw/q0;

    .line 112
    .line 113
    const/4 v1, 0x1

    .line 114
    iput-boolean v1, v0, Lw/q0;->f:Z

    .line 115
    .line 116
    return-void
.end method

.method public final e(LY/c;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, LF0/y;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, LA/b0;->d:Lw/Q;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lw/Q;->d()Lw/p0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, LA/b0;->b:LD/N;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    iget-wide v4, p1, LY/c;->a:J

    .line 32
    .line 33
    invoke-virtual {v0, v4, v5, v3}, Lw/p0;->b(JZ)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {v2, v0}, LD/N;->b(I)I

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-wide v2, v0, LF0/y;->b:J

    .line 46
    .line 47
    invoke-static {v2, v3}, Lz0/F;->d(J)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    :goto_1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v0, v0}, LY/f;->e(II)J

    .line 56
    .line 57
    .line 58
    move-result-wide v3

    .line 59
    const/4 v0, 0x5

    .line 60
    invoke-static {v2, v1, v3, v4, v0}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v1, p0, LA/b0;->c:LD1/j;

    .line 65
    .line 66
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_2
    if-eqz p1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p1, p1, LF0/y;->a:Lz0/f;

    .line 76
    .line 77
    iget-object p1, p1, Lz0/f;->a:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-lez p1, :cond_3

    .line 84
    .line 85
    sget-object p1, Lw/G;->f:Lw/G;

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    sget-object p1, Lw/G;->d:Lw/G;

    .line 89
    .line 90
    :goto_2
    invoke-virtual {p0, p1}, LA/b0;->n(Lw/G;)V

    .line 91
    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    invoke-virtual {p0, p1}, LA/b0;->p(Z)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final f(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LA/b0;->d:Lw/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lw/Q;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LA/b0;->i:LX/p;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v1, LX/i;->i:LX/i;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LX/p;->a(Lkotlin/jvm/functions/Function1;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, LA/b0;->r:LF0/y;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, LA/b0;->p(Z)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lw/G;->e:Lw/G;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LA/b0;->n(Lw/G;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final g()LY/c;
    .locals 1

    .line 1
    iget-object v0, p0, LA/b0;->p:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LY/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-object v0, p0, LA/b0;->k:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final i(Z)J
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LA/b0;->d:Lw/Q;

    .line 3
    .line 4
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    if-eqz v1, :cond_b

    .line 10
    .line 11
    invoke-virtual {v1}, Lw/Q;->d()Lw/p0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_b

    .line 16
    .line 17
    iget-object v1, v1, Lw/p0;->a:Lz0/D;

    .line 18
    .line 19
    iget-object v4, p0, LA/b0;->d:Lw/Q;

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    iget-object v4, v4, Lw/Q;->a:Lw/Y;

    .line 24
    .line 25
    iget-object v4, v4, Lw/Y;->a:Lz0/f;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v4, 0x0

    .line 29
    :goto_0
    if-nez v4, :cond_1

    .line 30
    .line 31
    return-wide v2

    .line 32
    :cond_1
    iget-object v5, v1, Lz0/D;->a:Lz0/C;

    .line 33
    .line 34
    iget-object v5, v5, Lz0/C;->a:Lz0/f;

    .line 35
    .line 36
    iget-object v5, v5, Lz0/f;->a:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v4, v4, Lz0/f;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v4, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_2

    .line 45
    .line 46
    return-wide v2

    .line 47
    :cond_2
    const-wide v4, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    const/16 v6, 0x20

    .line 53
    .line 54
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    iget-wide v7, v7, LF0/y;->b:J

    .line 61
    .line 62
    sget v9, Lz0/F;->c:I

    .line 63
    .line 64
    shr-long/2addr v7, v6

    .line 65
    :goto_1
    long-to-int v7, v7

    .line 66
    goto :goto_2

    .line 67
    :cond_3
    iget-wide v7, v7, LF0/y;->b:J

    .line 68
    .line 69
    sget v9, Lz0/F;->c:I

    .line 70
    .line 71
    and-long/2addr v7, v4

    .line 72
    goto :goto_1

    .line 73
    :goto_2
    iget-object v8, p0, LA/b0;->b:LD/N;

    .line 74
    .line 75
    invoke-virtual {v8, v7}, LD/N;->a(I)I

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    iget-wide v8, v8, LF0/y;->b:J

    .line 83
    .line 84
    invoke-static {v8, v9}, Lz0/F;->f(J)Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    invoke-virtual {v1, v7}, Lz0/D;->e(I)I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    iget-object v10, v1, Lz0/D;->b:Lz0/m;

    .line 93
    .line 94
    iget v11, v10, Lz0/m;->f:I

    .line 95
    .line 96
    if-lt v9, v11, :cond_4

    .line 97
    .line 98
    goto/16 :goto_7

    .line 99
    .line 100
    :cond_4
    const/4 v2, 0x0

    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    if-eqz v8, :cond_6

    .line 104
    .line 105
    :cond_5
    if-nez p1, :cond_7

    .line 106
    .line 107
    if-eqz v8, :cond_7

    .line 108
    .line 109
    :cond_6
    move p1, v7

    .line 110
    goto :goto_3

    .line 111
    :cond_7
    add-int/lit8 p1, v7, -0x1

    .line 112
    .line 113
    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    :goto_3
    invoke-virtual {v1, p1}, Lz0/D;->a(I)LK0/f;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v1, v7}, Lz0/D;->i(I)LK0/f;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-ne p1, v3, :cond_8

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_8
    move v0, v2

    .line 129
    :goto_4
    invoke-virtual {v10, v7}, Lz0/m;->j(I)V

    .line 130
    .line 131
    .line 132
    iget-object p1, v10, Lz0/m;->a:LA0/t;

    .line 133
    .line 134
    iget-object p1, p1, LA0/t;->b:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast p1, Lz0/f;

    .line 137
    .line 138
    iget-object p1, p1, Lz0/f;->a:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iget-object v3, v10, Lz0/m;->h:Ljava/util/ArrayList;

    .line 145
    .line 146
    if-ne v7, p1, :cond_9

    .line 147
    .line 148
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    goto :goto_5

    .line 153
    :cond_9
    invoke-static {v7, v3}, LY/h;->p(ILjava/util/List;)I

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    :goto_5
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lz0/o;

    .line 162
    .line 163
    iget-object v3, p1, Lz0/o;->a:Lz0/a;

    .line 164
    .line 165
    invoke-virtual {p1, v7}, Lz0/o;->b(I)I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    iget-object v3, v3, Lz0/a;->d:LA0/H;

    .line 170
    .line 171
    if-eqz v0, :cond_a

    .line 172
    .line 173
    invoke-virtual {v3, p1, v2}, LA0/H;->h(IZ)F

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    goto :goto_6

    .line 178
    :cond_a
    invoke-virtual {v3, p1, v2}, LA0/H;->i(IZ)F

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    :goto_6
    iget-wide v0, v1, Lz0/D;->c:J

    .line 183
    .line 184
    shr-long v2, v0, v6

    .line 185
    .line 186
    long-to-int v2, v2

    .line 187
    int-to-float v2, v2

    .line 188
    const/4 v3, 0x0

    .line 189
    invoke-static {p1, v3, v2}, La/a;->t(FFF)F

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    invoke-virtual {v10, v9}, Lz0/m;->b(I)F

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    and-long/2addr v0, v4

    .line 198
    long-to-int v0, v0

    .line 199
    int-to-float v0, v0

    .line 200
    invoke-static {v2, v3, v0}, La/a;->t(FFF)F

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-static {p1, v0}, LY/d;->z(FF)J

    .line 205
    .line 206
    .line 207
    move-result-wide v2

    .line 208
    :cond_b
    :goto_7
    return-wide v2
.end method

.method public final j()LF0/y;
    .locals 1

    .line 1
    iget-object v0, p0, LA/b0;->e:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF0/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, LA/b0;->g:Lr0/T0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, v0

    .line 6
    check-cast v1, Lr0/Y;

    .line 7
    .line 8
    iget v1, v1, Lr0/Y;->d:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_2

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    check-cast v0, Lr0/Y;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    iput v1, v0, Lr0/Y;->d:I

    .line 21
    .line 22
    iget-object v1, v0, Lr0/Y;->b:Landroid/view/ActionMode;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/view/ActionMode;->finish()V

    .line 27
    .line 28
    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    iput-object v1, v0, Lr0/Y;->b:Landroid/view/ActionMode;

    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public final l()V
    .locals 47

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, v0, LA/b0;->f:Lr0/j0;

    .line 6
    .line 7
    if-eqz v3, :cond_28

    .line 8
    .line 9
    check-cast v3, Lr0/h;

    .line 10
    .line 11
    iget-object v3, v3, Lr0/h;->a:Landroid/content/ClipboardManager;

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/content/ClipboardManager;->getPrimaryClip()Landroid/content/ClipData;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v3, :cond_26

    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/content/ClipData;->getItemCount()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-lez v5, :cond_26

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-virtual {v3, v5}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v3}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v3, v4

    .line 39
    :goto_0
    if-nez v3, :cond_1

    .line 40
    .line 41
    goto/16 :goto_12

    .line 42
    .line 43
    :cond_1
    instance-of v6, v3, Landroid/text/Spanned;

    .line 44
    .line 45
    const/4 v7, 0x6

    .line 46
    if-nez v6, :cond_2

    .line 47
    .line 48
    new-instance v1, Lz0/f;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-direct {v1, v3, v4, v7}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    .line 55
    .line 56
    .line 57
    move-object v4, v1

    .line 58
    goto/16 :goto_12

    .line 59
    .line 60
    :cond_2
    move-object v6, v3

    .line 61
    check-cast v6, Landroid/text/Spanned;

    .line 62
    .line 63
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    const-class v9, Landroid/text/Annotation;

    .line 68
    .line 69
    invoke-interface {v6, v5, v8, v9}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    check-cast v8, [Landroid/text/Annotation;

    .line 74
    .line 75
    new-instance v9, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v10, "<this>"

    .line 81
    .line 82
    invoke-static {v8, v10}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    array-length v10, v8

    .line 86
    sub-int/2addr v10, v2

    .line 87
    const/4 v11, 0x4

    .line 88
    if-ltz v10, :cond_25

    .line 89
    .line 90
    move v12, v5

    .line 91
    :goto_1
    aget-object v13, v8, v12

    .line 92
    .line 93
    invoke-virtual {v13}, Landroid/text/Annotation;->getKey()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    const-string v15, "androidx.compose.text.SpanStyle"

    .line 98
    .line 99
    invoke-static {v14, v15}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    if-nez v14, :cond_3

    .line 104
    .line 105
    move v13, v5

    .line 106
    move-object/from16 v40, v6

    .line 107
    .line 108
    goto/16 :goto_11

    .line 109
    .line 110
    :cond_3
    invoke-interface {v6, v13}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    invoke-interface {v6, v13}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 115
    .line 116
    .line 117
    move-result v15

    .line 118
    invoke-virtual {v13}, Landroid/text/Annotation;->getValue()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-static {v13, v5}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 127
    .line 128
    .line 129
    move-result-object v13

    .line 130
    array-length v7, v13

    .line 131
    invoke-virtual {v4, v13, v5, v7}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 135
    .line 136
    .line 137
    sget-wide v16, LZ/t;->g:J

    .line 138
    .line 139
    sget-wide v18, LL0/m;->c:J

    .line 140
    .line 141
    move-wide/from16 v21, v16

    .line 142
    .line 143
    move-wide/from16 v35, v21

    .line 144
    .line 145
    move-wide/from16 v23, v18

    .line 146
    .line 147
    move-wide/from16 v30, v23

    .line 148
    .line 149
    const/16 v25, 0x0

    .line 150
    .line 151
    const/16 v26, 0x0

    .line 152
    .line 153
    const/16 v27, 0x0

    .line 154
    .line 155
    const/16 v29, 0x0

    .line 156
    .line 157
    const/16 v32, 0x0

    .line 158
    .line 159
    const/16 v33, 0x0

    .line 160
    .line 161
    const/16 v37, 0x0

    .line 162
    .line 163
    const/16 v38, 0x0

    .line 164
    .line 165
    :goto_2
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-le v7, v2, :cond_4

    .line 170
    .line 171
    invoke-virtual {v4}, Landroid/os/Parcel;->readByte()B

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    const/16 v13, 0x8

    .line 176
    .line 177
    if-ne v7, v2, :cond_5

    .line 178
    .line 179
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-lt v7, v13, :cond_4

    .line 184
    .line 185
    invoke-virtual {v4}, Landroid/os/Parcel;->readLong()J

    .line 186
    .line 187
    .line 188
    move-result-wide v21

    .line 189
    sget v7, LZ/t;->h:I

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_4
    move v13, v5

    .line 193
    move-object/from16 v40, v6

    .line 194
    .line 195
    goto/16 :goto_10

    .line 196
    .line 197
    :cond_5
    const-wide v16, 0x200000000L

    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    const-wide v18, 0x100000000L

    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    move-object/from16 v40, v6

    .line 208
    .line 209
    const-wide/16 v5, 0x0

    .line 210
    .line 211
    const/4 v13, 0x5

    .line 212
    if-ne v7, v1, :cond_a

    .line 213
    .line 214
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    if-lt v7, v13, :cond_9

    .line 219
    .line 220
    invoke-virtual {v4}, Landroid/os/Parcel;->readByte()B

    .line 221
    .line 222
    .line 223
    move-result v7

    .line 224
    if-ne v7, v2, :cond_6

    .line 225
    .line 226
    move-wide/from16 v1, v18

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_6
    if-ne v7, v1, :cond_7

    .line 230
    .line 231
    move-wide/from16 v1, v16

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_7
    move-wide v1, v5

    .line 235
    :goto_3
    invoke-static {v1, v2, v5, v6}, LL0/n;->a(JJ)Z

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    if-eqz v5, :cond_8

    .line 240
    .line 241
    sget-wide v1, LL0/m;->c:J

    .line 242
    .line 243
    :goto_4
    move-wide/from16 v23, v1

    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_8
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 247
    .line 248
    .line 249
    move-result v5

    .line 250
    invoke-static {v5, v1, v2}, LF1/a;->V(FJ)J

    .line 251
    .line 252
    .line 253
    move-result-wide v1

    .line 254
    goto :goto_4

    .line 255
    :goto_5
    move-object/from16 v6, v40

    .line 256
    .line 257
    const/4 v1, 0x2

    .line 258
    const/4 v2, 0x1

    .line 259
    :goto_6
    const/4 v5, 0x0

    .line 260
    goto :goto_2

    .line 261
    :cond_9
    const/4 v13, 0x0

    .line 262
    goto/16 :goto_10

    .line 263
    .line 264
    :cond_a
    const/4 v1, 0x3

    .line 265
    if-ne v7, v1, :cond_b

    .line 266
    .line 267
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-lt v1, v11, :cond_9

    .line 272
    .line 273
    new-instance v1, LE0/l;

    .line 274
    .line 275
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    invoke-direct {v1, v2}, LE0/l;-><init>(I)V

    .line 280
    .line 281
    .line 282
    move-object/from16 v25, v1

    .line 283
    .line 284
    goto :goto_5

    .line 285
    :cond_b
    if-ne v7, v11, :cond_e

    .line 286
    .line 287
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    const/4 v2, 0x1

    .line 292
    if-lt v1, v2, :cond_9

    .line 293
    .line 294
    invoke-virtual {v4}, Landroid/os/Parcel;->readByte()B

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-nez v1, :cond_d

    .line 299
    .line 300
    :cond_c
    const/4 v1, 0x0

    .line 301
    goto :goto_7

    .line 302
    :cond_d
    if-ne v1, v2, :cond_c

    .line 303
    .line 304
    move v1, v2

    .line 305
    :goto_7
    new-instance v5, LE0/j;

    .line 306
    .line 307
    invoke-direct {v5, v1}, LE0/j;-><init>(I)V

    .line 308
    .line 309
    .line 310
    move-object/from16 v26, v5

    .line 311
    .line 312
    move-object/from16 v6, v40

    .line 313
    .line 314
    const/4 v1, 0x2

    .line 315
    goto :goto_6

    .line 316
    :cond_e
    const/4 v2, 0x1

    .line 317
    if-ne v7, v13, :cond_13

    .line 318
    .line 319
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    if-lt v5, v2, :cond_9

    .line 324
    .line 325
    invoke-virtual {v4}, Landroid/os/Parcel;->readByte()B

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    if-nez v5, :cond_10

    .line 330
    .line 331
    :cond_f
    const/4 v1, 0x0

    .line 332
    goto :goto_8

    .line 333
    :cond_10
    if-ne v5, v2, :cond_11

    .line 334
    .line 335
    const/4 v1, 0x1

    .line 336
    goto :goto_8

    .line 337
    :cond_11
    if-ne v5, v1, :cond_12

    .line 338
    .line 339
    goto :goto_8

    .line 340
    :cond_12
    const/4 v1, 0x2

    .line 341
    if-ne v5, v1, :cond_f

    .line 342
    .line 343
    const/4 v1, 0x2

    .line 344
    :goto_8
    new-instance v2, LE0/k;

    .line 345
    .line 346
    invoke-direct {v2, v1}, LE0/k;-><init>(I)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v27, v2

    .line 350
    .line 351
    goto :goto_5

    .line 352
    :cond_13
    const/4 v1, 0x6

    .line 353
    if-ne v7, v1, :cond_14

    .line 354
    .line 355
    invoke-virtual {v4}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v29

    .line 359
    goto :goto_5

    .line 360
    :cond_14
    const/4 v2, 0x7

    .line 361
    if-ne v7, v2, :cond_18

    .line 362
    .line 363
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-lt v2, v13, :cond_9

    .line 368
    .line 369
    invoke-virtual {v4}, Landroid/os/Parcel;->readByte()B

    .line 370
    .line 371
    .line 372
    move-result v2

    .line 373
    const/4 v7, 0x1

    .line 374
    if-ne v2, v7, :cond_15

    .line 375
    .line 376
    move-wide/from16 v1, v18

    .line 377
    .line 378
    goto :goto_9

    .line 379
    :cond_15
    const/4 v7, 0x2

    .line 380
    if-ne v2, v7, :cond_16

    .line 381
    .line 382
    move-wide/from16 v1, v16

    .line 383
    .line 384
    goto :goto_9

    .line 385
    :cond_16
    move-wide v1, v5

    .line 386
    :goto_9
    invoke-static {v1, v2, v5, v6}, LL0/n;->a(JJ)Z

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    if-eqz v5, :cond_17

    .line 391
    .line 392
    sget-wide v1, LL0/m;->c:J

    .line 393
    .line 394
    :goto_a
    move-wide/from16 v30, v1

    .line 395
    .line 396
    goto/16 :goto_5

    .line 397
    .line 398
    :cond_17
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    invoke-static {v5, v1, v2}, LF1/a;->V(FJ)J

    .line 403
    .line 404
    .line 405
    move-result-wide v1

    .line 406
    goto :goto_a

    .line 407
    :cond_18
    const/16 v1, 0x8

    .line 408
    .line 409
    if-ne v7, v1, :cond_19

    .line 410
    .line 411
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-lt v1, v11, :cond_9

    .line 416
    .line 417
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 418
    .line 419
    .line 420
    move-result v1

    .line 421
    new-instance v2, LK0/a;

    .line 422
    .line 423
    invoke-direct {v2, v1}, LK0/a;-><init>(F)V

    .line 424
    .line 425
    .line 426
    move-object/from16 v32, v2

    .line 427
    .line 428
    goto/16 :goto_5

    .line 429
    .line 430
    :cond_19
    const/16 v1, 0x9

    .line 431
    .line 432
    if-ne v7, v1, :cond_1a

    .line 433
    .line 434
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    const/16 v2, 0x8

    .line 439
    .line 440
    if-lt v1, v2, :cond_9

    .line 441
    .line 442
    new-instance v1, LK0/l;

    .line 443
    .line 444
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 449
    .line 450
    .line 451
    move-result v5

    .line 452
    invoke-direct {v1, v2, v5}, LK0/l;-><init>(FF)V

    .line 453
    .line 454
    .line 455
    move-object/from16 v33, v1

    .line 456
    .line 457
    goto/16 :goto_5

    .line 458
    .line 459
    :cond_1a
    const/16 v1, 0xa

    .line 460
    .line 461
    if-ne v7, v1, :cond_1b

    .line 462
    .line 463
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 464
    .line 465
    .line 466
    move-result v1

    .line 467
    const/16 v2, 0x8

    .line 468
    .line 469
    if-lt v1, v2, :cond_9

    .line 470
    .line 471
    invoke-virtual {v4}, Landroid/os/Parcel;->readLong()J

    .line 472
    .line 473
    .line 474
    move-result-wide v35

    .line 475
    sget v1, LZ/t;->h:I

    .line 476
    .line 477
    goto/16 :goto_5

    .line 478
    .line 479
    :cond_1b
    const/16 v1, 0xb

    .line 480
    .line 481
    if-ne v7, v1, :cond_23

    .line 482
    .line 483
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 484
    .line 485
    .line 486
    move-result v1

    .line 487
    if-lt v1, v11, :cond_9

    .line 488
    .line 489
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    const/4 v2, 0x2

    .line 494
    and-int/lit8 v5, v1, 0x2

    .line 495
    .line 496
    if-eqz v5, :cond_1c

    .line 497
    .line 498
    const/4 v5, 0x1

    .line 499
    :goto_b
    const/4 v6, 0x1

    .line 500
    goto :goto_c

    .line 501
    :cond_1c
    const/4 v5, 0x0

    .line 502
    goto :goto_b

    .line 503
    :goto_c
    and-int/2addr v1, v6

    .line 504
    if-eqz v1, :cond_1d

    .line 505
    .line 506
    const/4 v1, 0x1

    .line 507
    goto :goto_d

    .line 508
    :cond_1d
    const/4 v1, 0x0

    .line 509
    :goto_d
    sget-object v6, LK0/h;->d:LK0/h;

    .line 510
    .line 511
    sget-object v7, LK0/h;->c:LK0/h;

    .line 512
    .line 513
    if-eqz v5, :cond_1f

    .line 514
    .line 515
    if-eqz v1, :cond_1f

    .line 516
    .line 517
    filled-new-array {v6, v7}, [LK0/h;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    invoke-static {v1}, Ls1/m;->H([Ljava/lang/Object;)Ljava/util/List;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    const/4 v13, 0x0

    .line 526
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 527
    .line 528
    .line 529
    move-result-object v5

    .line 530
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 531
    .line 532
    .line 533
    move-result v6

    .line 534
    move v7, v13

    .line 535
    :goto_e
    if-ge v7, v6, :cond_1e

    .line 536
    .line 537
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object v16

    .line 541
    move-object/from16 v2, v16

    .line 542
    .line 543
    check-cast v2, LK0/h;

    .line 544
    .line 545
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 546
    .line 547
    .line 548
    move-result v5

    .line 549
    iget v2, v2, LK0/h;->a:I

    .line 550
    .line 551
    or-int/2addr v2, v5

    .line 552
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    const/4 v2, 0x1

    .line 557
    add-int/2addr v7, v2

    .line 558
    const/4 v2, 0x2

    .line 559
    goto :goto_e

    .line 560
    :cond_1e
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 561
    .line 562
    .line 563
    move-result v1

    .line 564
    new-instance v2, LK0/h;

    .line 565
    .line 566
    invoke-direct {v2, v1}, LK0/h;-><init>(I)V

    .line 567
    .line 568
    .line 569
    move-object/from16 v37, v2

    .line 570
    .line 571
    goto :goto_f

    .line 572
    :cond_1f
    const/4 v13, 0x0

    .line 573
    if-eqz v5, :cond_20

    .line 574
    .line 575
    move-object/from16 v37, v6

    .line 576
    .line 577
    goto :goto_f

    .line 578
    :cond_20
    if-eqz v1, :cond_21

    .line 579
    .line 580
    move-object/from16 v37, v7

    .line 581
    .line 582
    goto :goto_f

    .line 583
    :cond_21
    sget-object v1, LK0/h;->b:LK0/h;

    .line 584
    .line 585
    move-object/from16 v37, v1

    .line 586
    .line 587
    :cond_22
    :goto_f
    move v5, v13

    .line 588
    move-object/from16 v6, v40

    .line 589
    .line 590
    const/4 v1, 0x2

    .line 591
    const/4 v2, 0x1

    .line 592
    goto/16 :goto_2

    .line 593
    .line 594
    :cond_23
    const/4 v13, 0x0

    .line 595
    const/16 v1, 0xc

    .line 596
    .line 597
    if-ne v7, v1, :cond_22

    .line 598
    .line 599
    invoke-virtual {v4}, Landroid/os/Parcel;->dataAvail()I

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    const/16 v2, 0x14

    .line 604
    .line 605
    if-lt v1, v2, :cond_24

    .line 606
    .line 607
    new-instance v38, LZ/N;

    .line 608
    .line 609
    invoke-virtual {v4}, Landroid/os/Parcel;->readLong()J

    .line 610
    .line 611
    .line 612
    move-result-wide v42

    .line 613
    sget v1, LZ/t;->h:I

    .line 614
    .line 615
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 620
    .line 621
    .line 622
    move-result v2

    .line 623
    invoke-static {v1, v2}, LY/d;->z(FF)J

    .line 624
    .line 625
    .line 626
    move-result-wide v44

    .line 627
    invoke-virtual {v4}, Landroid/os/Parcel;->readFloat()F

    .line 628
    .line 629
    .line 630
    move-result v46

    .line 631
    move-object/from16 v41, v38

    .line 632
    .line 633
    invoke-direct/range {v41 .. v46}, LZ/N;-><init>(JJF)V

    .line 634
    .line 635
    .line 636
    goto :goto_f

    .line 637
    :cond_24
    :goto_10
    new-instance v1, Lz0/z;

    .line 638
    .line 639
    move-object/from16 v20, v1

    .line 640
    .line 641
    const/16 v28, 0x0

    .line 642
    .line 643
    const/16 v34, 0x0

    .line 644
    .line 645
    const v39, 0xc000

    .line 646
    .line 647
    .line 648
    invoke-direct/range {v20 .. v39}, Lz0/z;-><init>(JJLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;I)V

    .line 649
    .line 650
    .line 651
    new-instance v2, Lz0/d;

    .line 652
    .line 653
    invoke-direct {v2, v14, v15, v1}, Lz0/d;-><init>(IILjava/lang/Object;)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 657
    .line 658
    .line 659
    :goto_11
    if-eq v12, v10, :cond_25

    .line 660
    .line 661
    const/4 v1, 0x1

    .line 662
    add-int/2addr v12, v1

    .line 663
    move v2, v1

    .line 664
    move v5, v13

    .line 665
    move-object/from16 v6, v40

    .line 666
    .line 667
    const/4 v1, 0x2

    .line 668
    const/4 v4, 0x0

    .line 669
    const/4 v7, 0x6

    .line 670
    goto/16 :goto_1

    .line 671
    .line 672
    :cond_25
    new-instance v4, Lz0/f;

    .line 673
    .line 674
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v1

    .line 678
    invoke-direct {v4, v1, v9, v11}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    .line 679
    .line 680
    .line 681
    goto :goto_12

    .line 682
    :cond_26
    const/4 v4, 0x0

    .line 683
    :goto_12
    if-nez v4, :cond_27

    .line 684
    .line 685
    goto :goto_13

    .line 686
    :cond_27
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 691
    .line 692
    .line 693
    move-result-object v2

    .line 694
    iget-object v2, v2, LF0/y;->a:Lz0/f;

    .line 695
    .line 696
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 697
    .line 698
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 699
    .line 700
    .line 701
    move-result v2

    .line 702
    invoke-static {v1, v2}, Li0/c;->z(LF0/y;I)Lz0/f;

    .line 703
    .line 704
    .line 705
    move-result-object v1

    .line 706
    new-instance v2, Lz0/c;

    .line 707
    .line 708
    invoke-direct {v2, v1}, Lz0/c;-><init>(Lz0/f;)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v2, v4}, Lz0/c;->b(Lz0/f;)V

    .line 712
    .line 713
    .line 714
    invoke-virtual {v2}, Lz0/c;->c()Lz0/f;

    .line 715
    .line 716
    .line 717
    move-result-object v1

    .line 718
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 719
    .line 720
    .line 721
    move-result-object v2

    .line 722
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 723
    .line 724
    .line 725
    move-result-object v3

    .line 726
    iget-object v3, v3, LF0/y;->a:Lz0/f;

    .line 727
    .line 728
    iget-object v3, v3, Lz0/f;->a:Ljava/lang/String;

    .line 729
    .line 730
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 731
    .line 732
    .line 733
    move-result v3

    .line 734
    invoke-static {v2, v3}, Li0/c;->y(LF0/y;I)Lz0/f;

    .line 735
    .line 736
    .line 737
    move-result-object v2

    .line 738
    new-instance v3, Lz0/c;

    .line 739
    .line 740
    invoke-direct {v3, v1}, Lz0/c;-><init>(Lz0/f;)V

    .line 741
    .line 742
    .line 743
    invoke-virtual {v3, v2}, Lz0/c;->b(Lz0/f;)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v3}, Lz0/c;->c()Lz0/f;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 751
    .line 752
    .line 753
    move-result-object v2

    .line 754
    iget-wide v2, v2, LF0/y;->b:J

    .line 755
    .line 756
    invoke-static {v2, v3}, Lz0/F;->e(J)I

    .line 757
    .line 758
    .line 759
    move-result v2

    .line 760
    iget-object v3, v4, Lz0/f;->a:Ljava/lang/String;

    .line 761
    .line 762
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 763
    .line 764
    .line 765
    move-result v3

    .line 766
    add-int/2addr v3, v2

    .line 767
    invoke-static {v3, v3}, LY/f;->e(II)J

    .line 768
    .line 769
    .line 770
    move-result-wide v2

    .line 771
    invoke-static {v1, v2, v3}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 772
    .line 773
    .line 774
    move-result-object v1

    .line 775
    iget-object v2, v0, LA/b0;->c:LD1/j;

    .line 776
    .line 777
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 778
    .line 779
    .line 780
    sget-object v1, Lw/G;->d:Lw/G;

    .line 781
    .line 782
    invoke-virtual {v0, v1}, LA/b0;->n(Lw/G;)V

    .line 783
    .line 784
    .line 785
    iget-object v1, v0, LA/b0;->a:Lw/q0;

    .line 786
    .line 787
    const/4 v2, 0x1

    .line 788
    iput-boolean v2, v1, Lw/q0;->f:Z

    .line 789
    .line 790
    :cond_28
    :goto_13
    return-void
.end method

.method public final m()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LF0/y;->a:Lz0/f;

    .line 6
    .line 7
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v1, v1, LF0/y;->a:Lz0/f;

    .line 12
    .line 13
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v2, v1}, LY/f;->e(II)J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-static {v0, v1, v2}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, LA/b0;->c:LD1/j;

    .line 29
    .line 30
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, LA/b0;->r:LF0/y;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    iget-wide v3, v0, LF0/y;->b:J

    .line 37
    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-static {v1, v2, v3, v4, v0}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, LA/b0;->r:LF0/y;

    .line 44
    .line 45
    const/4 v0, 0x1

    .line 46
    invoke-virtual {p0, v0}, LA/b0;->f(Z)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final n(Lw/G;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA/b0;->d:Lw/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lw/Q;->a()Lw/G;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v1, p1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, v0, Lw/Q;->k:LG/j0;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final o()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, LA/b0;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_f

    .line 8
    .line 9
    iget-object v1, v0, LA/b0;->d:Lw/Q;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v1, Lw/Q;->q:LG/j0;

    .line 14
    .line 15
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    goto/16 :goto_c

    .line 28
    .line 29
    :cond_0
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-wide v1, v1, LF0/y;->b:J

    .line 34
    .line 35
    invoke-static {v1, v2}, Lz0/F;->b(J)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x0

    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    new-instance v1, LA/a0;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct {v1, v0, v3}, LA/a0;-><init>(LA/b0;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move-object v1, v2

    .line 50
    :goto_0
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-wide v3, v3, LF0/y;->b:J

    .line 55
    .line 56
    invoke-static {v3, v4}, Lz0/F;->b(J)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    iget-object v4, v0, LA/b0;->j:LG/j0;

    .line 61
    .line 62
    if-nez v3, :cond_2

    .line 63
    .line 64
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_2

    .line 75
    .line 76
    new-instance v3, LA/a0;

    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    invoke-direct {v3, v0, v5}, LA/a0;-><init>(LA/b0;I)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    move-object v3, v2

    .line 84
    :goto_1
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    const/4 v5, 0x0

    .line 95
    const/4 v6, 0x1

    .line 96
    if-eqz v4, :cond_4

    .line 97
    .line 98
    iget-object v4, v0, LA/b0;->f:Lr0/j0;

    .line 99
    .line 100
    if-eqz v4, :cond_4

    .line 101
    .line 102
    check-cast v4, Lr0/h;

    .line 103
    .line 104
    iget-object v4, v4, Lr0/h;->a:Landroid/content/ClipboardManager;

    .line 105
    .line 106
    invoke-virtual {v4}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    if-eqz v4, :cond_3

    .line 111
    .line 112
    const-string v7, "text/*"

    .line 113
    .line 114
    invoke-virtual {v4, v7}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    goto :goto_2

    .line 119
    :cond_3
    move v4, v5

    .line 120
    :goto_2
    if-ne v4, v6, :cond_4

    .line 121
    .line 122
    new-instance v4, LA/a0;

    .line 123
    .line 124
    const/4 v7, 0x2

    .line 125
    invoke-direct {v4, v0, v7}, LA/a0;-><init>(LA/b0;I)V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    move-object v4, v2

    .line 130
    :goto_3
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    iget-wide v7, v7, LF0/y;->b:J

    .line 135
    .line 136
    invoke-static {v7, v8}, Lz0/F;->c(J)I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    iget-object v8, v8, LF0/y;->a:Lz0/f;

    .line 145
    .line 146
    iget-object v8, v8, Lz0/f;->a:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-eq v7, v8, :cond_5

    .line 153
    .line 154
    new-instance v7, LA/a0;

    .line 155
    .line 156
    const/4 v8, 0x3

    .line 157
    invoke-direct {v7, v0, v8}, LA/a0;-><init>(LA/b0;I)V

    .line 158
    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_5
    move-object v7, v2

    .line 162
    :goto_4
    iget-object v8, v0, LA/b0;->g:Lr0/T0;

    .line 163
    .line 164
    if-eqz v8, :cond_f

    .line 165
    .line 166
    iget-object v9, v0, LA/b0;->d:Lw/Q;

    .line 167
    .line 168
    if-eqz v9, :cond_d

    .line 169
    .line 170
    iget-boolean v10, v9, Lw/Q;->p:Z

    .line 171
    .line 172
    if-nez v10, :cond_6

    .line 173
    .line 174
    move-object v2, v9

    .line 175
    :cond_6
    if-eqz v2, :cond_d

    .line 176
    .line 177
    iget-object v9, v0, LA/b0;->b:LD/N;

    .line 178
    .line 179
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    iget-wide v10, v10, LF0/y;->b:J

    .line 184
    .line 185
    const/16 v12, 0x20

    .line 186
    .line 187
    shr-long/2addr v10, v12

    .line 188
    long-to-int v10, v10

    .line 189
    invoke-virtual {v9, v10}, LD/N;->a(I)I

    .line 190
    .line 191
    .line 192
    iget-object v9, v0, LA/b0;->b:LD/N;

    .line 193
    .line 194
    invoke-virtual/range {p0 .. p0}, LA/b0;->j()LF0/y;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    iget-wide v11, v11, LF0/y;->b:J

    .line 199
    .line 200
    const-wide v13, 0xffffffffL

    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    and-long/2addr v11, v13

    .line 206
    long-to-int v11, v11

    .line 207
    invoke-virtual {v9, v11}, LD/N;->a(I)I

    .line 208
    .line 209
    .line 210
    iget-object v9, v0, LA/b0;->d:Lw/Q;

    .line 211
    .line 212
    const-wide/16 v12, 0x0

    .line 213
    .line 214
    if-eqz v9, :cond_7

    .line 215
    .line 216
    invoke-virtual {v9}, Lw/Q;->c()Lo0/p;

    .line 217
    .line 218
    .line 219
    move-result-object v9

    .line 220
    if-eqz v9, :cond_7

    .line 221
    .line 222
    invoke-virtual {v0, v6}, LA/b0;->i(Z)J

    .line 223
    .line 224
    .line 225
    move-result-wide v14

    .line 226
    invoke-interface {v9, v14, v15}, Lo0/p;->M(J)J

    .line 227
    .line 228
    .line 229
    move-result-wide v14

    .line 230
    goto :goto_5

    .line 231
    :cond_7
    move-wide v14, v12

    .line 232
    :goto_5
    iget-object v9, v0, LA/b0;->d:Lw/Q;

    .line 233
    .line 234
    if-eqz v9, :cond_8

    .line 235
    .line 236
    invoke-virtual {v9}, Lw/Q;->c()Lo0/p;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    if-eqz v9, :cond_8

    .line 241
    .line 242
    invoke-virtual {v0, v5}, LA/b0;->i(Z)J

    .line 243
    .line 244
    .line 245
    move-result-wide v12

    .line 246
    invoke-interface {v9, v12, v13}, Lo0/p;->M(J)J

    .line 247
    .line 248
    .line 249
    move-result-wide v12

    .line 250
    :cond_8
    iget-object v5, v0, LA/b0;->d:Lw/Q;

    .line 251
    .line 252
    const/4 v9, 0x0

    .line 253
    if-eqz v5, :cond_a

    .line 254
    .line 255
    invoke-virtual {v5}, Lw/Q;->c()Lo0/p;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    if-eqz v5, :cond_a

    .line 260
    .line 261
    invoke-virtual {v2}, Lw/Q;->d()Lw/p0;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    if-eqz v6, :cond_9

    .line 266
    .line 267
    iget-object v6, v6, Lw/p0;->a:Lz0/D;

    .line 268
    .line 269
    invoke-virtual {v6, v10}, Lz0/D;->c(I)LY/e;

    .line 270
    .line 271
    .line 272
    move-result-object v6

    .line 273
    iget v6, v6, LY/e;->b:F

    .line 274
    .line 275
    move-object v10, v7

    .line 276
    goto :goto_6

    .line 277
    :cond_9
    move-object v10, v7

    .line 278
    move v6, v9

    .line 279
    :goto_6
    invoke-static {v9, v6}, LY/d;->z(FF)J

    .line 280
    .line 281
    .line 282
    move-result-wide v6

    .line 283
    invoke-interface {v5, v6, v7}, Lo0/p;->M(J)J

    .line 284
    .line 285
    .line 286
    move-result-wide v5

    .line 287
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    goto :goto_7

    .line 292
    :cond_a
    move-object v10, v7

    .line 293
    move v5, v9

    .line 294
    :goto_7
    iget-object v6, v0, LA/b0;->d:Lw/Q;

    .line 295
    .line 296
    if-eqz v6, :cond_c

    .line 297
    .line 298
    invoke-virtual {v6}, Lw/Q;->c()Lo0/p;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    if-eqz v6, :cond_c

    .line 303
    .line 304
    invoke-virtual {v2}, Lw/Q;->d()Lw/p0;

    .line 305
    .line 306
    .line 307
    move-result-object v7

    .line 308
    if-eqz v7, :cond_b

    .line 309
    .line 310
    iget-object v7, v7, Lw/p0;->a:Lz0/D;

    .line 311
    .line 312
    invoke-virtual {v7, v11}, Lz0/D;->c(I)LY/e;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    iget v7, v7, LY/e;->b:F

    .line 317
    .line 318
    :goto_8
    move-object v11, v10

    .line 319
    goto :goto_9

    .line 320
    :cond_b
    move v7, v9

    .line 321
    goto :goto_8

    .line 322
    :goto_9
    invoke-static {v9, v7}, LY/d;->z(FF)J

    .line 323
    .line 324
    .line 325
    move-result-wide v9

    .line 326
    invoke-interface {v6, v9, v10}, Lo0/p;->M(J)J

    .line 327
    .line 328
    .line 329
    move-result-wide v6

    .line 330
    invoke-static {v6, v7}, LY/c;->e(J)F

    .line 331
    .line 332
    .line 333
    move-result v9

    .line 334
    goto :goto_a

    .line 335
    :cond_c
    move-object v11, v10

    .line 336
    :goto_a
    invoke-static {v14, v15}, LY/c;->d(J)F

    .line 337
    .line 338
    .line 339
    move-result v6

    .line 340
    invoke-static {v12, v13}, LY/c;->d(J)F

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 345
    .line 346
    .line 347
    move-result v6

    .line 348
    invoke-static {v14, v15}, LY/c;->d(J)F

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    invoke-static {v12, v13}, LY/c;->d(J)F

    .line 353
    .line 354
    .line 355
    move-result v10

    .line 356
    invoke-static {v7, v10}, Ljava/lang/Math;->max(FF)F

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    invoke-static {v5, v9}, Ljava/lang/Math;->min(FF)F

    .line 361
    .line 362
    .line 363
    move-result v5

    .line 364
    invoke-static {v14, v15}, LY/c;->e(J)F

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    invoke-static {v12, v13}, LY/c;->e(J)F

    .line 369
    .line 370
    .line 371
    move-result v10

    .line 372
    invoke-static {v9, v10}, Ljava/lang/Math;->max(FF)F

    .line 373
    .line 374
    .line 375
    move-result v9

    .line 376
    const/16 v10, 0x19

    .line 377
    .line 378
    int-to-float v10, v10

    .line 379
    iget-object v2, v2, Lw/Q;->a:Lw/Y;

    .line 380
    .line 381
    iget-object v2, v2, Lw/Y;->g:LL0/b;

    .line 382
    .line 383
    invoke-interface {v2}, LL0/b;->b()F

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    mul-float/2addr v2, v10

    .line 388
    add-float/2addr v2, v9

    .line 389
    new-instance v9, LY/e;

    .line 390
    .line 391
    invoke-direct {v9, v6, v5, v7, v2}, LY/e;-><init>(FFFF)V

    .line 392
    .line 393
    .line 394
    goto :goto_b

    .line 395
    :cond_d
    move-object v11, v7

    .line 396
    sget-object v9, LY/e;->e:LY/e;

    .line 397
    .line 398
    :goto_b
    check-cast v8, Lr0/Y;

    .line 399
    .line 400
    iget-object v2, v8, Lr0/Y;->c:Lt0/b;

    .line 401
    .line 402
    iput-object v9, v2, Lt0/b;->b:LY/e;

    .line 403
    .line 404
    iput-object v1, v2, Lt0/b;->c:Lkotlin/jvm/functions/Function0;

    .line 405
    .line 406
    iput-object v3, v2, Lt0/b;->e:Lkotlin/jvm/functions/Function0;

    .line 407
    .line 408
    iput-object v4, v2, Lt0/b;->d:Lkotlin/jvm/functions/Function0;

    .line 409
    .line 410
    iput-object v11, v2, Lt0/b;->f:Lkotlin/jvm/functions/Function0;

    .line 411
    .line 412
    iget-object v1, v8, Lr0/Y;->b:Landroid/view/ActionMode;

    .line 413
    .line 414
    if-nez v1, :cond_e

    .line 415
    .line 416
    const/4 v3, 0x1

    .line 417
    iput v3, v8, Lr0/Y;->d:I

    .line 418
    .line 419
    sget-object v1, Lr0/U0;->a:Lr0/U0;

    .line 420
    .line 421
    new-instance v4, Lt0/a;

    .line 422
    .line 423
    invoke-direct {v4, v2}, Lt0/a;-><init>(Lt0/b;)V

    .line 424
    .line 425
    .line 426
    iget-object v2, v8, Lr0/Y;->a:Lr0/w;

    .line 427
    .line 428
    invoke-virtual {v1, v2, v4, v3}, Lr0/U0;->b(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    .line 429
    .line 430
    .line 431
    move-result-object v1

    .line 432
    iput-object v1, v8, Lr0/Y;->b:Landroid/view/ActionMode;

    .line 433
    .line 434
    goto :goto_c

    .line 435
    :cond_e
    invoke-virtual {v1}, Landroid/view/ActionMode;->invalidate()V

    .line 436
    .line 437
    .line 438
    :cond_f
    :goto_c
    return-void
.end method

.method public final p(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LA/b0;->d:Lw/Q;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v0, v0, Lw/Q;->l:LG/j0;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LA/b0;->o()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p0}, LA/b0;->k()V

    .line 22
    .line 23
    .line 24
    :goto_1
    return-void
.end method
