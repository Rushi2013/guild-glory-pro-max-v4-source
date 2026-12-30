.class public final Lp/A;
.super Lx1/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:LD1/s;

.field public j:Lp/V0;

.field public k:Lk0/s;

.field public l:Z

.field public m:F

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:LD1/j;

.field public final synthetic q:LD1/s;

.field public final synthetic r:Lp/N;

.field public final synthetic s:LD1/j;

.field public final synthetic t:LD1/j;

.field public final synthetic u:LD1/j;

.field public final synthetic v:LD1/j;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;LD1/s;Lp/N;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lv1/d;)V
    .locals 0

    .line 1
    check-cast p1, LD1/j;

    .line 2
    .line 3
    iput-object p1, p0, Lp/A;->p:LD1/j;

    .line 4
    .line 5
    iput-object p2, p0, Lp/A;->q:LD1/s;

    .line 6
    .line 7
    iput-object p3, p0, Lp/A;->r:Lp/N;

    .line 8
    .line 9
    check-cast p4, LD1/j;

    .line 10
    .line 11
    iput-object p4, p0, Lp/A;->s:LD1/j;

    .line 12
    .line 13
    check-cast p5, LD1/j;

    .line 14
    .line 15
    iput-object p5, p0, Lp/A;->t:LD1/j;

    .line 16
    .line 17
    check-cast p6, LD1/j;

    .line 18
    .line 19
    iput-object p6, p0, Lp/A;->u:LD1/j;

    .line 20
    .line 21
    check-cast p7, LD1/j;

    .line 22
    .line 23
    iput-object p7, p0, Lp/A;->v:LD1/j;

    .line 24
    .line 25
    invoke-direct {p0, p8}, Lx1/h;-><init>(Lv1/d;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 10

    .line 1
    new-instance v9, Lp/A;

    .line 2
    .line 3
    iget-object v6, p0, Lp/A;->u:LD1/j;

    .line 4
    .line 5
    iget-object v7, p0, Lp/A;->v:LD1/j;

    .line 6
    .line 7
    iget-object v1, p0, Lp/A;->p:LD1/j;

    .line 8
    .line 9
    iget-object v2, p0, Lp/A;->q:LD1/s;

    .line 10
    .line 11
    iget-object v4, p0, Lp/A;->s:LD1/j;

    .line 12
    .line 13
    iget-object v5, p0, Lp/A;->t:LD1/j;

    .line 14
    .line 15
    iget-object v3, p0, Lp/A;->r:Lp/N;

    .line 16
    .line 17
    move-object v0, v9

    .line 18
    move-object v8, p2

    .line 19
    invoke-direct/range {v0 .. v8}, Lp/A;-><init>(Lkotlin/jvm/functions/Function0;LD1/s;Lp/N;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lv1/d;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, v9, Lp/A;->o:Ljava/lang/Object;

    .line 23
    .line 24
    return-object v9
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 4
    .line 5
    iget v2, v0, Lp/A;->n:I

    .line 6
    .line 7
    iget-object v3, v0, Lp/A;->q:LD1/s;

    .line 8
    .line 9
    sget-object v4, Lk0/j;->e:Lk0/j;

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    const/4 v6, 0x1

    .line 13
    iget-object v7, v0, Lp/A;->r:Lp/N;

    .line 14
    .line 15
    const/4 v10, 0x5

    .line 16
    const/4 v11, 0x4

    .line 17
    const/4 v12, 0x3

    .line 18
    const/4 v13, 0x0

    .line 19
    if-eqz v2, :cond_6

    .line 20
    .line 21
    if-eq v2, v6, :cond_4

    .line 22
    .line 23
    if-eq v2, v5, :cond_3

    .line 24
    .line 25
    if-eq v2, v12, :cond_2

    .line 26
    .line 27
    if-eq v2, v11, :cond_1

    .line 28
    .line 29
    if-ne v2, v10, :cond_0

    .line 30
    .line 31
    iget-object v2, v0, Lp/A;->i:LD1/s;

    .line 32
    .line 33
    iget-object v3, v0, Lp/A;->h:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, Lk0/A;

    .line 36
    .line 37
    iget-object v5, v0, Lp/A;->g:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v5, Lp/N;

    .line 40
    .line 41
    iget-object v7, v0, Lp/A;->f:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v7, Lkotlin/jvm/functions/Function2;

    .line 44
    .line 45
    iget-object v8, v0, Lp/A;->o:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v8, Lk0/A;

    .line 48
    .line 49
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    move-object/from16 v9, p1

    .line 53
    .line 54
    move-object v6, v4

    .line 55
    const/4 v15, 0x0

    .line 56
    move-object v4, v0

    .line 57
    move-object v0, v7

    .line 58
    move-object v7, v1

    .line 59
    move-object v1, v5

    .line 60
    move v5, v10

    .line 61
    goto/16 :goto_1a

    .line 62
    .line 63
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v1

    .line 71
    :cond_1
    iget v2, v0, Lp/A;->m:F

    .line 72
    .line 73
    iget-object v15, v0, Lp/A;->k:Lk0/s;

    .line 74
    .line 75
    iget-object v10, v0, Lp/A;->j:Lp/V0;

    .line 76
    .line 77
    iget-object v11, v0, Lp/A;->i:LD1/s;

    .line 78
    .line 79
    iget-object v12, v0, Lp/A;->h:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v12, LD1/s;

    .line 82
    .line 83
    iget-object v14, v0, Lp/A;->g:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v14, Lk0/A;

    .line 86
    .line 87
    iget-object v8, v0, Lp/A;->f:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v8, Lk0/s;

    .line 90
    .line 91
    iget-object v9, v0, Lp/A;->o:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v9, Lk0/A;

    .line 94
    .line 95
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object/from16 v18, v3

    .line 99
    .line 100
    move-object/from16 v19, v4

    .line 101
    .line 102
    move-object/from16 v17, v7

    .line 103
    .line 104
    const/4 v5, 0x4

    .line 105
    move-object v4, v0

    .line 106
    move-object v7, v1

    .line 107
    const-wide/16 v0, 0x0

    .line 108
    .line 109
    move-object/from16 v22, v11

    .line 110
    .line 111
    move-object v11, v8

    .line 112
    move-object/from16 v8, v22

    .line 113
    .line 114
    move-object/from16 v23, v10

    .line 115
    .line 116
    move-object v10, v9

    .line 117
    move-object v9, v14

    .line 118
    move-object v14, v12

    .line 119
    move-object/from16 v12, v23

    .line 120
    .line 121
    goto/16 :goto_15

    .line 122
    .line 123
    :cond_2
    iget v2, v0, Lp/A;->m:F

    .line 124
    .line 125
    iget-object v8, v0, Lp/A;->j:Lp/V0;

    .line 126
    .line 127
    iget-object v9, v0, Lp/A;->i:LD1/s;

    .line 128
    .line 129
    iget-object v10, v0, Lp/A;->h:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v10, LD1/s;

    .line 132
    .line 133
    iget-object v11, v0, Lp/A;->g:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v11, Lk0/A;

    .line 136
    .line 137
    iget-object v12, v0, Lp/A;->f:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v12, Lk0/s;

    .line 140
    .line 141
    iget-object v14, v0, Lp/A;->o:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v14, Lk0/A;

    .line 144
    .line 145
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    move-object/from16 v5, p1

    .line 149
    .line 150
    const/4 v15, 0x3

    .line 151
    move-object/from16 v22, v12

    .line 152
    .line 153
    move-object v12, v8

    .line 154
    move-object v8, v9

    .line 155
    move-object v9, v11

    .line 156
    move-object/from16 v11, v22

    .line 157
    .line 158
    move-object/from16 v23, v14

    .line 159
    .line 160
    move-object v14, v10

    .line 161
    move-object/from16 v10, v23

    .line 162
    .line 163
    goto/16 :goto_5

    .line 164
    .line 165
    :cond_3
    iget-boolean v2, v0, Lp/A;->l:Z

    .line 166
    .line 167
    iget-object v8, v0, Lp/A;->f:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v8, Lk0/s;

    .line 170
    .line 171
    iget-object v9, v0, Lp/A;->o:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v9, Lk0/A;

    .line 174
    .line 175
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    move-object/from16 v10, p1

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_4
    iget-object v2, v0, Lp/A;->o:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast v2, Lk0/A;

    .line 184
    .line 185
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    move-object/from16 v8, p1

    .line 189
    .line 190
    :cond_5
    move-object v9, v2

    .line 191
    goto :goto_0

    .line 192
    :cond_6
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    iget-object v2, v0, Lp/A;->o:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v2, Lk0/A;

    .line 198
    .line 199
    sget-object v8, Lk0/j;->d:Lk0/j;

    .line 200
    .line 201
    iput-object v2, v0, Lp/A;->o:Ljava/lang/Object;

    .line 202
    .line 203
    iput v6, v0, Lp/A;->n:I

    .line 204
    .line 205
    invoke-static {v2, v13, v8, v0}, Lp/U0;->b(Lk0/A;ZLk0/j;Lx1/a;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    if-ne v8, v1, :cond_5

    .line 210
    .line 211
    return-object v1

    .line 212
    :goto_0
    check-cast v8, Lk0/s;

    .line 213
    .line 214
    iget-object v2, v0, Lp/A;->p:LD1/j;

    .line 215
    .line 216
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Ljava/lang/Boolean;

    .line 221
    .line 222
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-nez v2, :cond_7

    .line 227
    .line 228
    invoke-virtual {v8}, Lk0/s;->a()V

    .line 229
    .line 230
    .line 231
    :cond_7
    iput-object v9, v0, Lp/A;->o:Ljava/lang/Object;

    .line 232
    .line 233
    iput-object v8, v0, Lp/A;->f:Ljava/lang/Object;

    .line 234
    .line 235
    iput-boolean v2, v0, Lp/A;->l:Z

    .line 236
    .line 237
    iput v5, v0, Lp/A;->n:I

    .line 238
    .line 239
    invoke-static {v9, v0, v5}, Lp/U0;->c(Lk0/A;Lx1/h;I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v10

    .line 243
    if-ne v10, v1, :cond_8

    .line 244
    .line 245
    return-object v1

    .line 246
    :cond_8
    :goto_1
    check-cast v10, Lk0/s;

    .line 247
    .line 248
    const-wide/16 v11, 0x0

    .line 249
    .line 250
    iput-wide v11, v3, LD1/s;->d:J

    .line 251
    .line 252
    if-eqz v2, :cond_21

    .line 253
    .line 254
    :goto_2
    iget-wide v11, v10, Lk0/s;->a:J

    .line 255
    .line 256
    iget-object v2, v9, Lk0/A;->h:Lk0/C;

    .line 257
    .line 258
    iget-object v2, v2, Lk0/C;->v:Lk0/i;

    .line 259
    .line 260
    invoke-static {v2, v11, v12}, Lp/C;->d(Lk0/i;J)Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_9

    .line 265
    .line 266
    move-object/from16 v18, v3

    .line 267
    .line 268
    move-object/from16 v19, v4

    .line 269
    .line 270
    move-object/from16 v17, v7

    .line 271
    .line 272
    const/4 v5, 0x4

    .line 273
    const/4 v8, 0x0

    .line 274
    move-object v4, v0

    .line 275
    move-object v7, v1

    .line 276
    const-wide/16 v0, 0x0

    .line 277
    .line 278
    goto/16 :goto_16

    .line 279
    .line 280
    :cond_9
    invoke-virtual {v9}, Lk0/A;->d()Lr0/W0;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    iget v8, v10, Lk0/s;->i:I

    .line 285
    .line 286
    invoke-static {v8, v5}, Lk0/q;->e(II)Z

    .line 287
    .line 288
    .line 289
    move-result v8

    .line 290
    if-eqz v8, :cond_a

    .line 291
    .line 292
    invoke-interface {v2}, Lr0/W0;->a()F

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    sget v8, Lp/C;->a:F

    .line 297
    .line 298
    mul-float/2addr v2, v8

    .line 299
    goto :goto_3

    .line 300
    :cond_a
    invoke-interface {v2}, Lr0/W0;->a()F

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    :goto_3
    new-instance v8, LD1/s;

    .line 305
    .line 306
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 307
    .line 308
    .line 309
    iput-wide v11, v8, LD1/s;->d:J

    .line 310
    .line 311
    new-instance v11, Lp/V0;

    .line 312
    .line 313
    invoke-direct {v11, v7}, Lp/V0;-><init>(Lp/N;)V

    .line 314
    .line 315
    .line 316
    move-object v14, v3

    .line 317
    move-object v12, v11

    .line 318
    move-object v11, v10

    .line 319
    move-object v10, v9

    .line 320
    :goto_4
    iput-object v10, v0, Lp/A;->o:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v11, v0, Lp/A;->f:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v9, v0, Lp/A;->g:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v14, v0, Lp/A;->h:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v8, v0, Lp/A;->i:LD1/s;

    .line 329
    .line 330
    iput-object v12, v0, Lp/A;->j:Lp/V0;

    .line 331
    .line 332
    const/4 v15, 0x0

    .line 333
    iput-object v15, v0, Lp/A;->k:Lk0/s;

    .line 334
    .line 335
    iput v2, v0, Lp/A;->m:F

    .line 336
    .line 337
    const/4 v15, 0x3

    .line 338
    iput v15, v0, Lp/A;->n:I

    .line 339
    .line 340
    invoke-virtual {v9, v4, v0}, Lk0/A;->a(Lk0/j;Lx1/a;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    if-ne v5, v1, :cond_b

    .line 345
    .line 346
    return-object v1

    .line 347
    :cond_b
    :goto_5
    check-cast v5, Lk0/i;

    .line 348
    .line 349
    iget-object v15, v5, Lk0/i;->a:Ljava/lang/Object;

    .line 350
    .line 351
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 352
    .line 353
    .line 354
    move-result v13

    .line 355
    const/4 v6, 0x0

    .line 356
    :goto_6
    if-ge v6, v13, :cond_d

    .line 357
    .line 358
    invoke-interface {v15, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v16

    .line 362
    move-object/from16 v17, v7

    .line 363
    .line 364
    move-object/from16 v7, v16

    .line 365
    .line 366
    check-cast v7, Lk0/s;

    .line 367
    .line 368
    move-object/from16 v18, v3

    .line 369
    .line 370
    move-object/from16 v19, v4

    .line 371
    .line 372
    iget-wide v3, v7, Lk0/s;->a:J

    .line 373
    .line 374
    move-object v7, v1

    .line 375
    iget-wide v0, v8, LD1/s;->d:J

    .line 376
    .line 377
    invoke-static {v3, v4, v0, v1}, Lk0/r;->a(JJ)Z

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    if-eqz v0, :cond_c

    .line 382
    .line 383
    move-object/from16 v15, v16

    .line 384
    .line 385
    goto :goto_7

    .line 386
    :cond_c
    add-int/lit8 v6, v6, 0x1

    .line 387
    .line 388
    move-object/from16 v0, p0

    .line 389
    .line 390
    move-object v1, v7

    .line 391
    move-object/from16 v7, v17

    .line 392
    .line 393
    move-object/from16 v3, v18

    .line 394
    .line 395
    move-object/from16 v4, v19

    .line 396
    .line 397
    goto :goto_6

    .line 398
    :cond_d
    move-object/from16 v18, v3

    .line 399
    .line 400
    move-object/from16 v19, v4

    .line 401
    .line 402
    move-object/from16 v17, v7

    .line 403
    .line 404
    move-object v7, v1

    .line 405
    const/4 v15, 0x0

    .line 406
    :goto_7
    check-cast v15, Lk0/s;

    .line 407
    .line 408
    if-nez v15, :cond_e

    .line 409
    .line 410
    :goto_8
    move-object v9, v10

    .line 411
    move-object v10, v11

    .line 412
    const-wide/16 v0, 0x0

    .line 413
    .line 414
    const/4 v5, 0x4

    .line 415
    const/4 v8, 0x0

    .line 416
    :goto_9
    move-object/from16 v4, p0

    .line 417
    .line 418
    goto/16 :goto_16

    .line 419
    .line 420
    :cond_e
    invoke-virtual {v15}, Lk0/s;->b()Z

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    if-eqz v0, :cond_f

    .line 425
    .line 426
    goto :goto_8

    .line 427
    :cond_f
    invoke-static {v15}, Lk0/q;->c(Lk0/s;)Z

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    if-eqz v0, :cond_13

    .line 432
    .line 433
    iget-object v0, v5, Lk0/i;->a:Ljava/lang/Object;

    .line 434
    .line 435
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    const/4 v3, 0x0

    .line 440
    :goto_a
    if-ge v3, v1, :cond_11

    .line 441
    .line 442
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v15

    .line 446
    move-object v4, v15

    .line 447
    check-cast v4, Lk0/s;

    .line 448
    .line 449
    iget-boolean v4, v4, Lk0/s;->d:Z

    .line 450
    .line 451
    if-eqz v4, :cond_10

    .line 452
    .line 453
    goto :goto_b

    .line 454
    :cond_10
    add-int/lit8 v3, v3, 0x1

    .line 455
    .line 456
    goto :goto_a

    .line 457
    :cond_11
    const/4 v15, 0x0

    .line 458
    :goto_b
    check-cast v15, Lk0/s;

    .line 459
    .line 460
    if-nez v15, :cond_12

    .line 461
    .line 462
    goto :goto_8

    .line 463
    :cond_12
    iget-wide v0, v15, Lk0/s;->a:J

    .line 464
    .line 465
    iput-wide v0, v8, LD1/s;->d:J

    .line 466
    .line 467
    const-wide/16 v0, 0x0

    .line 468
    .line 469
    goto/16 :goto_13

    .line 470
    .line 471
    :cond_13
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 472
    .line 473
    .line 474
    iget-wide v0, v15, Lk0/s;->g:J

    .line 475
    .line 476
    iget-wide v3, v15, Lk0/s;->c:J

    .line 477
    .line 478
    invoke-static {v3, v4, v0, v1}, LY/c;->g(JJ)J

    .line 479
    .line 480
    .line 481
    move-result-wide v0

    .line 482
    iget-wide v3, v12, Lp/V0;->b:J

    .line 483
    .line 484
    invoke-static {v3, v4, v0, v1}, LY/c;->h(JJ)J

    .line 485
    .line 486
    .line 487
    move-result-wide v0

    .line 488
    iput-wide v0, v12, Lp/V0;->b:J

    .line 489
    .line 490
    sget-object v3, Lp/N;->e:Lp/N;

    .line 491
    .line 492
    iget-object v4, v12, Lp/V0;->a:Lp/N;

    .line 493
    .line 494
    if-nez v4, :cond_14

    .line 495
    .line 496
    invoke-static {v0, v1}, LY/c;->c(J)F

    .line 497
    .line 498
    .line 499
    move-result v0

    .line 500
    goto :goto_d

    .line 501
    :cond_14
    if-ne v4, v3, :cond_15

    .line 502
    .line 503
    invoke-static {v0, v1}, LY/c;->d(J)F

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    goto :goto_c

    .line 508
    :cond_15
    invoke-static {v0, v1}, LY/c;->e(J)F

    .line 509
    .line 510
    .line 511
    move-result v0

    .line 512
    :goto_c
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    :goto_d
    cmpl-float v0, v0, v2

    .line 517
    .line 518
    if-ltz v0, :cond_1b

    .line 519
    .line 520
    if-nez v4, :cond_16

    .line 521
    .line 522
    iget-wide v0, v12, Lp/V0;->b:J

    .line 523
    .line 524
    invoke-static {v0, v1}, LY/c;->c(J)F

    .line 525
    .line 526
    .line 527
    move-result v3

    .line 528
    const/16 v4, 0x20

    .line 529
    .line 530
    shr-long v5, v0, v4

    .line 531
    .line 532
    long-to-int v5, v5

    .line 533
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 534
    .line 535
    .line 536
    move-result v5

    .line 537
    div-float/2addr v5, v3

    .line 538
    const-wide v20, 0xffffffffL

    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    and-long v0, v0, v20

    .line 544
    .line 545
    long-to-int v0, v0

    .line 546
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    div-float/2addr v0, v3

    .line 551
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    int-to-long v5, v1

    .line 556
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    int-to-long v0, v0

    .line 561
    shl-long v3, v5, v4

    .line 562
    .line 563
    and-long v0, v0, v20

    .line 564
    .line 565
    or-long/2addr v0, v3

    .line 566
    invoke-static {v2, v0, v1}, LY/c;->i(FJ)J

    .line 567
    .line 568
    .line 569
    move-result-wide v0

    .line 570
    iget-wide v3, v12, Lp/V0;->b:J

    .line 571
    .line 572
    invoke-static {v3, v4, v0, v1}, LY/c;->g(JJ)J

    .line 573
    .line 574
    .line 575
    move-result-wide v0

    .line 576
    goto :goto_11

    .line 577
    :cond_16
    iget-wide v0, v12, Lp/V0;->b:J

    .line 578
    .line 579
    if-ne v4, v3, :cond_17

    .line 580
    .line 581
    invoke-static {v0, v1}, LY/c;->d(J)F

    .line 582
    .line 583
    .line 584
    move-result v0

    .line 585
    goto :goto_e

    .line 586
    :cond_17
    invoke-static {v0, v1}, LY/c;->e(J)F

    .line 587
    .line 588
    .line 589
    move-result v0

    .line 590
    :goto_e
    iget-wide v5, v12, Lp/V0;->b:J

    .line 591
    .line 592
    if-ne v4, v3, :cond_18

    .line 593
    .line 594
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    goto :goto_f

    .line 599
    :cond_18
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    :goto_f
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 604
    .line 605
    .line 606
    move-result v1

    .line 607
    mul-float/2addr v1, v2

    .line 608
    sub-float/2addr v0, v1

    .line 609
    iget-wide v5, v12, Lp/V0;->b:J

    .line 610
    .line 611
    if-ne v4, v3, :cond_19

    .line 612
    .line 613
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 614
    .line 615
    .line 616
    move-result v1

    .line 617
    goto :goto_10

    .line 618
    :cond_19
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    :goto_10
    if-ne v4, v3, :cond_1a

    .line 623
    .line 624
    invoke-static {v0, v1}, LY/d;->z(FF)J

    .line 625
    .line 626
    .line 627
    move-result-wide v0

    .line 628
    goto :goto_11

    .line 629
    :cond_1a
    invoke-static {v1, v0}, LY/d;->z(FF)J

    .line 630
    .line 631
    .line 632
    move-result-wide v0

    .line 633
    :goto_11
    new-instance v3, LY/c;

    .line 634
    .line 635
    invoke-direct {v3, v0, v1}, LY/c;-><init>(J)V

    .line 636
    .line 637
    .line 638
    goto :goto_12

    .line 639
    :cond_1b
    const/4 v3, 0x0

    .line 640
    :goto_12
    if-eqz v3, :cond_1d

    .line 641
    .line 642
    invoke-virtual {v15}, Lk0/s;->a()V

    .line 643
    .line 644
    .line 645
    iget-wide v0, v3, LY/c;->a:J

    .line 646
    .line 647
    iput-wide v0, v14, LD1/s;->d:J

    .line 648
    .line 649
    invoke-virtual {v15}, Lk0/s;->b()Z

    .line 650
    .line 651
    .line 652
    move-result v0

    .line 653
    if-eqz v0, :cond_1c

    .line 654
    .line 655
    move-object v9, v10

    .line 656
    move-object v10, v11

    .line 657
    move-object v8, v15

    .line 658
    const-wide/16 v0, 0x0

    .line 659
    .line 660
    const/4 v5, 0x4

    .line 661
    goto/16 :goto_9

    .line 662
    .line 663
    :cond_1c
    const-wide/16 v0, 0x0

    .line 664
    .line 665
    iput-wide v0, v12, Lp/V0;->b:J

    .line 666
    .line 667
    :goto_13
    const/4 v5, 0x2

    .line 668
    const/4 v6, 0x1

    .line 669
    move-object/from16 v0, p0

    .line 670
    .line 671
    move-object v1, v7

    .line 672
    move-object/from16 v7, v17

    .line 673
    .line 674
    move-object/from16 v3, v18

    .line 675
    .line 676
    move-object/from16 v4, v19

    .line 677
    .line 678
    :goto_14
    const/4 v13, 0x0

    .line 679
    goto/16 :goto_4

    .line 680
    .line 681
    :cond_1d
    const-wide/16 v0, 0x0

    .line 682
    .line 683
    sget-object v3, Lk0/j;->f:Lk0/j;

    .line 684
    .line 685
    move-object/from16 v4, p0

    .line 686
    .line 687
    iput-object v10, v4, Lp/A;->o:Ljava/lang/Object;

    .line 688
    .line 689
    iput-object v11, v4, Lp/A;->f:Ljava/lang/Object;

    .line 690
    .line 691
    iput-object v9, v4, Lp/A;->g:Ljava/lang/Object;

    .line 692
    .line 693
    iput-object v14, v4, Lp/A;->h:Ljava/lang/Object;

    .line 694
    .line 695
    iput-object v8, v4, Lp/A;->i:LD1/s;

    .line 696
    .line 697
    iput-object v12, v4, Lp/A;->j:Lp/V0;

    .line 698
    .line 699
    iput-object v15, v4, Lp/A;->k:Lk0/s;

    .line 700
    .line 701
    iput v2, v4, Lp/A;->m:F

    .line 702
    .line 703
    const/4 v5, 0x4

    .line 704
    iput v5, v4, Lp/A;->n:I

    .line 705
    .line 706
    invoke-virtual {v9, v3, v4}, Lk0/A;->a(Lk0/j;Lx1/a;)Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v3

    .line 710
    if-ne v3, v7, :cond_1e

    .line 711
    .line 712
    return-object v7

    .line 713
    :cond_1e
    :goto_15
    invoke-virtual {v15}, Lk0/s;->b()Z

    .line 714
    .line 715
    .line 716
    move-result v3

    .line 717
    if-eqz v3, :cond_20

    .line 718
    .line 719
    move-object v9, v10

    .line 720
    move-object v10, v11

    .line 721
    const/4 v8, 0x0

    .line 722
    :goto_16
    if-eqz v8, :cond_22

    .line 723
    .line 724
    invoke-virtual {v8}, Lk0/s;->b()Z

    .line 725
    .line 726
    .line 727
    move-result v2

    .line 728
    if-eqz v2, :cond_1f

    .line 729
    .line 730
    goto :goto_17

    .line 731
    :cond_1f
    move-object v0, v4

    .line 732
    move-object v1, v7

    .line 733
    move-object/from16 v7, v17

    .line 734
    .line 735
    move-object/from16 v3, v18

    .line 736
    .line 737
    move-object/from16 v4, v19

    .line 738
    .line 739
    const/4 v5, 0x2

    .line 740
    const/4 v6, 0x1

    .line 741
    const/4 v13, 0x0

    .line 742
    goto/16 :goto_2

    .line 743
    .line 744
    :cond_20
    move-object v0, v4

    .line 745
    move-object v1, v7

    .line 746
    move-object/from16 v7, v17

    .line 747
    .line 748
    move-object/from16 v3, v18

    .line 749
    .line 750
    move-object/from16 v4, v19

    .line 751
    .line 752
    const/4 v5, 0x2

    .line 753
    const/4 v6, 0x1

    .line 754
    goto :goto_14

    .line 755
    :cond_21
    move-object/from16 v18, v3

    .line 756
    .line 757
    move-object/from16 v19, v4

    .line 758
    .line 759
    move-object/from16 v17, v7

    .line 760
    .line 761
    move-object v4, v0

    .line 762
    move-object v7, v1

    .line 763
    :cond_22
    :goto_17
    if-eqz v8, :cond_33

    .line 764
    .line 765
    move-object/from16 v0, v18

    .line 766
    .line 767
    iget-wide v1, v0, LD1/s;->d:J

    .line 768
    .line 769
    new-instance v3, LY/c;

    .line 770
    .line 771
    invoke-direct {v3, v1, v2}, LY/c;-><init>(J)V

    .line 772
    .line 773
    .line 774
    iget-object v1, v4, Lp/A;->s:LD1/j;

    .line 775
    .line 776
    invoke-interface {v1, v10, v8, v3}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    iget-wide v0, v0, LD1/s;->d:J

    .line 780
    .line 781
    new-instance v2, LY/c;

    .line 782
    .line 783
    invoke-direct {v2, v0, v1}, LY/c;-><init>(J)V

    .line 784
    .line 785
    .line 786
    iget-object v0, v4, Lp/A;->t:LD1/j;

    .line 787
    .line 788
    invoke-interface {v0, v8, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    iget-object v1, v9, Lk0/A;->h:Lk0/C;

    .line 792
    .line 793
    iget-object v1, v1, Lk0/C;->v:Lk0/i;

    .line 794
    .line 795
    iget-wide v2, v8, Lk0/s;->a:J

    .line 796
    .line 797
    invoke-static {v1, v2, v3}, Lp/C;->d(Lk0/i;J)Z

    .line 798
    .line 799
    .line 800
    move-result v1

    .line 801
    if-eqz v1, :cond_23

    .line 802
    .line 803
    const/4 v14, 0x0

    .line 804
    goto/16 :goto_24

    .line 805
    .line 806
    :cond_23
    :goto_18
    new-instance v1, LD1/s;

    .line 807
    .line 808
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 809
    .line 810
    .line 811
    iput-wide v2, v1, LD1/s;->d:J

    .line 812
    .line 813
    move-object v2, v1

    .line 814
    move-object v3, v9

    .line 815
    move-object v8, v3

    .line 816
    move-object/from16 v1, v17

    .line 817
    .line 818
    :goto_19
    iput-object v8, v4, Lp/A;->o:Ljava/lang/Object;

    .line 819
    .line 820
    iput-object v0, v4, Lp/A;->f:Ljava/lang/Object;

    .line 821
    .line 822
    iput-object v1, v4, Lp/A;->g:Ljava/lang/Object;

    .line 823
    .line 824
    iput-object v3, v4, Lp/A;->h:Ljava/lang/Object;

    .line 825
    .line 826
    iput-object v2, v4, Lp/A;->i:LD1/s;

    .line 827
    .line 828
    const/4 v15, 0x0

    .line 829
    iput-object v15, v4, Lp/A;->j:Lp/V0;

    .line 830
    .line 831
    iput-object v15, v4, Lp/A;->k:Lk0/s;

    .line 832
    .line 833
    const/4 v5, 0x5

    .line 834
    iput v5, v4, Lp/A;->n:I

    .line 835
    .line 836
    move-object/from16 v6, v19

    .line 837
    .line 838
    invoke-virtual {v3, v6, v4}, Lk0/A;->a(Lk0/j;Lx1/a;)Ljava/lang/Object;

    .line 839
    .line 840
    .line 841
    move-result-object v9

    .line 842
    if-ne v9, v7, :cond_24

    .line 843
    .line 844
    return-object v7

    .line 845
    :cond_24
    :goto_1a
    check-cast v9, Lk0/i;

    .line 846
    .line 847
    iget-object v10, v9, Lk0/i;->a:Ljava/lang/Object;

    .line 848
    .line 849
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 850
    .line 851
    .line 852
    move-result v11

    .line 853
    const/4 v12, 0x0

    .line 854
    :goto_1b
    if-ge v12, v11, :cond_26

    .line 855
    .line 856
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v13

    .line 860
    move-object v14, v13

    .line 861
    check-cast v14, Lk0/s;

    .line 862
    .line 863
    move-object/from16 v19, v6

    .line 864
    .line 865
    iget-wide v5, v14, Lk0/s;->a:J

    .line 866
    .line 867
    move-object v14, v7

    .line 868
    move-object/from16 p1, v8

    .line 869
    .line 870
    iget-wide v7, v2, LD1/s;->d:J

    .line 871
    .line 872
    invoke-static {v5, v6, v7, v8}, Lk0/r;->a(JJ)Z

    .line 873
    .line 874
    .line 875
    move-result v5

    .line 876
    if-eqz v5, :cond_25

    .line 877
    .line 878
    goto :goto_1c

    .line 879
    :cond_25
    add-int/lit8 v12, v12, 0x1

    .line 880
    .line 881
    move-object/from16 v8, p1

    .line 882
    .line 883
    move-object v7, v14

    .line 884
    move-object/from16 v6, v19

    .line 885
    .line 886
    const/4 v5, 0x5

    .line 887
    goto :goto_1b

    .line 888
    :cond_26
    move-object/from16 v19, v6

    .line 889
    .line 890
    move-object v14, v7

    .line 891
    move-object/from16 p1, v8

    .line 892
    .line 893
    move-object v13, v15

    .line 894
    :goto_1c
    move-object v5, v13

    .line 895
    check-cast v5, Lk0/s;

    .line 896
    .line 897
    if-nez v5, :cond_27

    .line 898
    .line 899
    move-object v5, v15

    .line 900
    :goto_1d
    const/4 v6, 0x1

    .line 901
    goto :goto_22

    .line 902
    :cond_27
    invoke-static {v5}, Lk0/q;->c(Lk0/s;)Z

    .line 903
    .line 904
    .line 905
    move-result v6

    .line 906
    if-eqz v6, :cond_2b

    .line 907
    .line 908
    iget-object v6, v9, Lk0/i;->a:Ljava/lang/Object;

    .line 909
    .line 910
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 911
    .line 912
    .line 913
    move-result v7

    .line 914
    const/4 v8, 0x0

    .line 915
    :goto_1e
    if-ge v8, v7, :cond_29

    .line 916
    .line 917
    invoke-interface {v6, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 918
    .line 919
    .line 920
    move-result-object v9

    .line 921
    move-object v10, v9

    .line 922
    check-cast v10, Lk0/s;

    .line 923
    .line 924
    iget-boolean v10, v10, Lk0/s;->d:Z

    .line 925
    .line 926
    if-eqz v10, :cond_28

    .line 927
    .line 928
    goto :goto_1f

    .line 929
    :cond_28
    add-int/lit8 v8, v8, 0x1

    .line 930
    .line 931
    goto :goto_1e

    .line 932
    :cond_29
    move-object v9, v15

    .line 933
    :goto_1f
    check-cast v9, Lk0/s;

    .line 934
    .line 935
    if-nez v9, :cond_2a

    .line 936
    .line 937
    goto :goto_1d

    .line 938
    :cond_2a
    iget-wide v5, v9, Lk0/s;->a:J

    .line 939
    .line 940
    iput-wide v5, v2, LD1/s;->d:J

    .line 941
    .line 942
    const/4 v6, 0x1

    .line 943
    goto :goto_21

    .line 944
    :cond_2b
    const/4 v6, 0x1

    .line 945
    invoke-static {v5, v6}, Lk0/q;->h(Lk0/s;Z)J

    .line 946
    .line 947
    .line 948
    move-result-wide v7

    .line 949
    if-nez v1, :cond_2c

    .line 950
    .line 951
    invoke-static {v7, v8}, LY/c;->c(J)F

    .line 952
    .line 953
    .line 954
    move-result v7

    .line 955
    goto :goto_20

    .line 956
    :cond_2c
    sget-object v9, Lp/N;->d:Lp/N;

    .line 957
    .line 958
    if-ne v1, v9, :cond_2d

    .line 959
    .line 960
    invoke-static {v7, v8}, LY/c;->e(J)F

    .line 961
    .line 962
    .line 963
    move-result v7

    .line 964
    goto :goto_20

    .line 965
    :cond_2d
    invoke-static {v7, v8}, LY/c;->d(J)F

    .line 966
    .line 967
    .line 968
    move-result v7

    .line 969
    :goto_20
    const/4 v8, 0x0

    .line 970
    cmpg-float v7, v7, v8

    .line 971
    .line 972
    if-nez v7, :cond_2e

    .line 973
    .line 974
    :goto_21
    move-object/from16 v8, p1

    .line 975
    .line 976
    move-object v7, v14

    .line 977
    goto/16 :goto_19

    .line 978
    .line 979
    :cond_2e
    :goto_22
    if-nez v5, :cond_2f

    .line 980
    .line 981
    :goto_23
    move-object v14, v15

    .line 982
    goto :goto_24

    .line 983
    :cond_2f
    invoke-virtual {v5}, Lk0/s;->b()Z

    .line 984
    .line 985
    .line 986
    move-result v2

    .line 987
    if-eqz v2, :cond_30

    .line 988
    .line 989
    goto :goto_23

    .line 990
    :cond_30
    invoke-static {v5}, Lk0/q;->c(Lk0/s;)Z

    .line 991
    .line 992
    .line 993
    move-result v2

    .line 994
    if-eqz v2, :cond_32

    .line 995
    .line 996
    move-object v14, v5

    .line 997
    :goto_24
    if-nez v14, :cond_31

    .line 998
    .line 999
    iget-object v0, v4, Lp/A;->u:LD1/j;

    .line 1000
    .line 1001
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    goto :goto_25

    .line 1005
    :cond_31
    iget-object v0, v4, Lp/A;->v:LD1/j;

    .line 1006
    .line 1007
    invoke-interface {v0, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1008
    .line 1009
    .line 1010
    goto :goto_25

    .line 1011
    :cond_32
    const/4 v2, 0x0

    .line 1012
    invoke-static {v5, v2}, Lk0/q;->h(Lk0/s;Z)J

    .line 1013
    .line 1014
    .line 1015
    move-result-wide v7

    .line 1016
    new-instance v3, LY/c;

    .line 1017
    .line 1018
    invoke-direct {v3, v7, v8}, LY/c;-><init>(J)V

    .line 1019
    .line 1020
    .line 1021
    invoke-interface {v0, v5, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1022
    .line 1023
    .line 1024
    invoke-virtual {v5}, Lk0/s;->a()V

    .line 1025
    .line 1026
    .line 1027
    iget-wide v7, v5, Lk0/s;->a:J

    .line 1028
    .line 1029
    move-object/from16 v9, p1

    .line 1030
    .line 1031
    move-object/from16 v17, v1

    .line 1032
    .line 1033
    move-wide v2, v7

    .line 1034
    move-object v7, v14

    .line 1035
    goto/16 :goto_18

    .line 1036
    .line 1037
    :cond_33
    :goto_25
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1038
    .line 1039
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk0/A;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/A;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/A;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/A;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
