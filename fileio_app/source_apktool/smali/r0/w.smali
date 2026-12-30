.class public final Lr0/w;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements Lq0/f0;
.implements Lq0/l0;
.implements Landroidx/lifecycle/e;


# static fields
.field public static B0:Ljava/lang/Class;

.field public static C0:Ljava/lang/reflect/Method;


# instance fields
.field public final A:LT/a;

.field public final A0:Lr0/t;

.field public B:Z

.field public final C:Lr0/h;

.field public final D:Lq0/h0;

.field public E:Z

.field public F:Lr0/g0;

.field public G:Lr0/s0;

.field public H:LL0/a;

.field public I:Z

.field public final J:Lq0/Q;

.field public final K:Lr0/e0;

.field public L:J

.field public final M:[I

.field public final N:[F

.field public final O:[F

.field public final P:[F

.field public Q:J

.field public R:Z

.field public S:J

.field public T:Z

.field public final U:LG/j0;

.field public final V:LG/F;

.field public W:Lkotlin/jvm/functions/Function1;

.field public final a0:Lr0/i;

.field public final b0:Lr0/j;

.field public final c0:Lr0/k;

.field public d:J

.field public final d0:LF0/B;

.field public final e:Z

.field public final e0:LF0/z;

.field public final f:Lq0/F;

.field public final f0:Ljava/util/concurrent/atomic/AtomicReference;

.field public final g:LG/j0;

.field public final g0:Lr0/n0;

.field public final h:Landroidx/compose/ui/focus/b;

.field public final h0:Lr0/w0;

.field public i:Lv1/i;

.field public final i0:LG/j0;

.field public final j:Lr0/r0;

.field public j0:I

.field public final k:Lr0/d1;

.field public final k0:LG/j0;

.field public final l:LZ/q;

.field public final l0:Lg0/b;

.field public final m:Lq0/D;

.field public final m0:Lh0/c;

.field public final n:Lr0/w;

.field public final n0:Lp0/d;

.field public final o:Lx0/n;

.field public final o0:Lr0/Y;

.field public final p:Lr0/I;

.field public p0:Landroid/view/MotionEvent;

.field public q:LU/d;

.field public q0:J

.field public final r:Lr0/g;

.field public final r0:Ly/s;

.field public final s:LZ/f;

.field public final s0:LI/d;

.field public final t:LT/f;

.field public final t0:Lp1/i;

.field public final u:Ljava/util/ArrayList;

.field public final u0:LC/t;

.field public v:Ljava/util/ArrayList;

.field public v0:Z

.field public w:Z

.field public final w0:Lr0/u;

.field public final x:Lk0/e;

.field public final x0:Lr0/h0;

.field public final y:LC/F;

.field public y0:Z

.field public z:Lkotlin/jvm/functions/Function1;

.field public final z0:Lw0/k;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lv1/i;)V
    .locals 23

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    const/4 v11, 0x0

    .line 6
    invoke-direct/range {p0 .. p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iput-wide v0, v8, Lr0/w;->d:J

    .line 15
    .line 16
    const/4 v12, 0x1

    .line 17
    iput-boolean v12, v8, Lr0/w;->e:Z

    .line 18
    .line 19
    new-instance v0, Lq0/F;

    .line 20
    .line 21
    invoke-direct {v0}, Lq0/F;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, v8, Lr0/w;->f:Lq0/F;

    .line 25
    .line 26
    invoke-static/range {p1 .. p1}, Li0/c;->a(Landroid/content/Context;)LL0/d;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v13, LG/W;->g:LG/W;

    .line 31
    .line 32
    invoke-static {v0, v13}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, v8, Lr0/w;->g:LG/j0;

    .line 37
    .line 38
    new-instance v14, Lx0/d;

    .line 39
    .line 40
    invoke-direct {v14}, LS/p;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v15, Landroidx/compose/ui/semantics/EmptySemanticsElement;

    .line 44
    .line 45
    invoke-direct {v15, v14}, Landroidx/compose/ui/semantics/EmptySemanticsElement;-><init>(Lx0/d;)V

    .line 46
    .line 47
    .line 48
    new-instance v7, Landroidx/compose/ui/focus/b;

    .line 49
    .line 50
    new-instance v16, Lr0/p;

    .line 51
    .line 52
    const-class v3, Lr0/w;

    .line 53
    .line 54
    const-string v4, "registerOnEndApplyChangesListener"

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    const-string v5, "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V"

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    const/16 v17, 0x0

    .line 61
    .line 62
    move-object/from16 v0, v16

    .line 63
    .line 64
    move-object/from16 v2, p0

    .line 65
    .line 66
    move-object/from16 v18, v7

    .line 67
    .line 68
    move/from16 v7, v17

    .line 69
    .line 70
    invoke-direct/range {v0 .. v7}, Lr0/p;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 71
    .line 72
    .line 73
    new-instance v17, Lr0/q;

    .line 74
    .line 75
    const-class v3, Lr0/w;

    .line 76
    .line 77
    const-string v5, "onRequestFocusForOwner"

    .line 78
    .line 79
    const/4 v1, 0x2

    .line 80
    const-string v6, "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    move-object/from16 v0, v17

    .line 84
    .line 85
    move-object/from16 v4, p0

    .line 86
    .line 87
    invoke-direct/range {v0 .. v6}, LD1/g;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance v19, Lr0/p;

    .line 91
    .line 92
    const-class v3, Lr0/w;

    .line 93
    .line 94
    const-string v4, "onMoveFocusInChildren"

    .line 95
    .line 96
    const/4 v1, 0x1

    .line 97
    const-string v5, "onMoveFocusInChildren-3ESFkO8(I)Z"

    .line 98
    .line 99
    const/4 v6, 0x0

    .line 100
    const/4 v7, 0x1

    .line 101
    move-object/from16 v0, v19

    .line 102
    .line 103
    move-object/from16 v2, p0

    .line 104
    .line 105
    invoke-direct/range {v0 .. v7}, Lr0/p;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    new-instance v20, LX/e;

    .line 109
    .line 110
    const-class v3, Lr0/w;

    .line 111
    .line 112
    const-string v4, "onClearFocusForOwner"

    .line 113
    .line 114
    const/4 v1, 0x0

    .line 115
    const-string v5, "onClearFocusForOwner()V"

    .line 116
    .line 117
    const/4 v6, 0x0

    .line 118
    const/4 v7, 0x5

    .line 119
    move-object/from16 v0, v20

    .line 120
    .line 121
    move-object/from16 v2, p0

    .line 122
    .line 123
    invoke-direct/range {v0 .. v7}, LX/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 124
    .line 125
    .line 126
    new-instance v21, LX/e;

    .line 127
    .line 128
    const-class v3, Lr0/w;

    .line 129
    .line 130
    const-string v4, "onFetchFocusRect"

    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    const-string v5, "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;"

    .line 134
    .line 135
    const/4 v6, 0x0

    .line 136
    const/4 v7, 0x6

    .line 137
    move-object/from16 v0, v21

    .line 138
    .line 139
    move-object/from16 v2, p0

    .line 140
    .line 141
    invoke-direct/range {v0 .. v7}, LX/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 142
    .line 143
    .line 144
    new-instance v6, Lr0/r;

    .line 145
    .line 146
    const-class v2, Lr0/w;

    .line 147
    .line 148
    const-string v3, "layoutDirection"

    .line 149
    .line 150
    const-string v4, "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"

    .line 151
    .line 152
    const/4 v5, 0x0

    .line 153
    move-object v0, v6

    .line 154
    move-object/from16 v1, p0

    .line 155
    .line 156
    invoke-direct/range {v0 .. v5}, LD1/o;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 157
    .line 158
    .line 159
    move-object/from16 v0, v18

    .line 160
    .line 161
    move-object/from16 v1, v16

    .line 162
    .line 163
    move-object/from16 v2, v17

    .line 164
    .line 165
    move-object/from16 v3, v19

    .line 166
    .line 167
    move-object/from16 v4, v20

    .line 168
    .line 169
    move-object/from16 v5, v21

    .line 170
    .line 171
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/focus/b;-><init>(Lr0/p;Lr0/q;Lr0/p;LX/e;LX/e;Lr0/r;)V

    .line 172
    .line 173
    .line 174
    iput-object v0, v8, Lr0/w;->h:Landroidx/compose/ui/focus/b;

    .line 175
    .line 176
    new-instance v7, Lr0/r0;

    .line 177
    .line 178
    new-instance v6, Lr0/o;

    .line 179
    .line 180
    const-class v3, Lr0/w;

    .line 181
    .line 182
    const-string v5, "startDrag"

    .line 183
    .line 184
    const/4 v1, 0x3

    .line 185
    const-string v16, "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z"

    .line 186
    .line 187
    const/4 v2, 0x0

    .line 188
    move-object v0, v6

    .line 189
    move-object/from16 v4, p0

    .line 190
    .line 191
    move-object v10, v6

    .line 192
    move-object/from16 v6, v16

    .line 193
    .line 194
    invoke-direct/range {v0 .. v6}, LD1/g;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-direct {v7, v10}, Lr0/r0;-><init>(Lr0/o;)V

    .line 198
    .line 199
    .line 200
    move-object/from16 v0, p2

    .line 201
    .line 202
    iput-object v0, v8, Lr0/w;->i:Lv1/i;

    .line 203
    .line 204
    iput-object v7, v8, Lr0/w;->j:Lr0/r0;

    .line 205
    .line 206
    new-instance v0, Lr0/d1;

    .line 207
    .line 208
    invoke-direct {v0}, Lr0/d1;-><init>()V

    .line 209
    .line 210
    .line 211
    iput-object v0, v8, Lr0/w;->k:Lr0/d1;

    .line 212
    .line 213
    new-instance v0, Lr0/m;

    .line 214
    .line 215
    invoke-direct {v0, v8, v12}, Lr0/m;-><init>(Lr0/w;I)V

    .line 216
    .line 217
    .line 218
    invoke-static {v0}, Landroidx/compose/ui/input/key/a;->a(Lkotlin/jvm/functions/Function1;)LS/q;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-static {}, Landroidx/compose/ui/input/rotary/a;->a()LS/q;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    new-instance v2, LZ/q;

    .line 227
    .line 228
    invoke-direct {v2}, LZ/q;-><init>()V

    .line 229
    .line 230
    .line 231
    iput-object v2, v8, Lr0/w;->l:LZ/q;

    .line 232
    .line 233
    new-instance v2, Lq0/D;

    .line 234
    .line 235
    const/4 v3, 0x3

    .line 236
    invoke-direct {v2, v3, v11, v11}, Lq0/D;-><init>(IIZ)V

    .line 237
    .line 238
    .line 239
    sget-object v3, Lo0/P;->b:Lo0/P;

    .line 240
    .line 241
    invoke-virtual {v2, v3}, Lq0/D;->W(Lo0/E;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getDensity()LL0/b;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v2, v3}, Lq0/D;->U(LL0/b;)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v15, v1}, LS/q;->i(LS/q;)LS/q;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-interface {v1, v0}, LS/q;->i(LS/q;)LS/q;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    check-cast v1, Landroidx/compose/ui/focus/b;

    .line 264
    .line 265
    iget-object v1, v1, Landroidx/compose/ui/focus/b;->i:LS/q;

    .line 266
    .line 267
    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    iget-object v1, v7, Lr0/r0;->c:Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener$modifier$1;

    .line 272
    .line 273
    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v2, v0}, Lq0/D;->X(LS/q;)V

    .line 278
    .line 279
    .line 280
    iput-object v2, v8, Lr0/w;->m:Lq0/D;

    .line 281
    .line 282
    iput-object v8, v8, Lr0/w;->n:Lr0/w;

    .line 283
    .line 284
    new-instance v0, Lx0/n;

    .line 285
    .line 286
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getRoot()Lq0/D;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-direct {v0, v1, v14}, Lx0/n;-><init>(Lq0/D;Lx0/d;)V

    .line 291
    .line 292
    .line 293
    iput-object v0, v8, Lr0/w;->o:Lx0/n;

    .line 294
    .line 295
    new-instance v10, Lr0/I;

    .line 296
    .line 297
    invoke-direct {v10, v8}, Lr0/I;-><init>(Lr0/w;)V

    .line 298
    .line 299
    .line 300
    iput-object v10, v8, Lr0/w;->p:Lr0/I;

    .line 301
    .line 302
    new-instance v14, LU/d;

    .line 303
    .line 304
    new-instance v15, LX/e;

    .line 305
    .line 306
    const-class v3, Lr0/Q;

    .line 307
    .line 308
    const-string v4, "getContentCaptureSessionCompat"

    .line 309
    .line 310
    const/4 v1, 0x0

    .line 311
    const-string v5, "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;"

    .line 312
    .line 313
    const/4 v6, 0x1

    .line 314
    const/16 v16, 0x4

    .line 315
    .line 316
    move-object v0, v15

    .line 317
    move-object/from16 v2, p0

    .line 318
    .line 319
    move-object/from16 v22, v7

    .line 320
    .line 321
    move/from16 v7, v16

    .line 322
    .line 323
    invoke-direct/range {v0 .. v7}, LX/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 324
    .line 325
    .line 326
    invoke-direct {v14, v8, v15}, LU/d;-><init>(Lr0/w;LX/e;)V

    .line 327
    .line 328
    .line 329
    iput-object v14, v8, Lr0/w;->q:LU/d;

    .line 330
    .line 331
    new-instance v0, Lr0/g;

    .line 332
    .line 333
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 334
    .line 335
    .line 336
    const-string v1, "accessibility"

    .line 337
    .line 338
    invoke-virtual {v9, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 343
    .line 344
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    .line 348
    .line 349
    iput-object v0, v8, Lr0/w;->r:Lr0/g;

    .line 350
    .line 351
    new-instance v0, LZ/f;

    .line 352
    .line 353
    invoke-direct {v0, v8}, LZ/f;-><init>(Lr0/w;)V

    .line 354
    .line 355
    .line 356
    iput-object v0, v8, Lr0/w;->s:LZ/f;

    .line 357
    .line 358
    new-instance v0, LT/f;

    .line 359
    .line 360
    invoke-direct {v0}, LT/f;-><init>()V

    .line 361
    .line 362
    .line 363
    iput-object v0, v8, Lr0/w;->t:LT/f;

    .line 364
    .line 365
    new-instance v0, Ljava/util/ArrayList;

    .line 366
    .line 367
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 368
    .line 369
    .line 370
    iput-object v0, v8, Lr0/w;->u:Ljava/util/ArrayList;

    .line 371
    .line 372
    new-instance v0, Lk0/e;

    .line 373
    .line 374
    invoke-direct {v0}, Lk0/e;-><init>()V

    .line 375
    .line 376
    .line 377
    iput-object v0, v8, Lr0/w;->x:Lk0/e;

    .line 378
    .line 379
    new-instance v0, LC/F;

    .line 380
    .line 381
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getRoot()Lq0/D;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 386
    .line 387
    .line 388
    iput-object v1, v0, LC/F;->b:Ljava/lang/Object;

    .line 389
    .line 390
    new-instance v2, LF0/n;

    .line 391
    .line 392
    iget-object v1, v1, Lq0/D;->y:LG/t;

    .line 393
    .line 394
    iget-object v1, v1, LG/t;->c:Ljava/lang/Object;

    .line 395
    .line 396
    check-cast v1, Lq0/t;

    .line 397
    .line 398
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 399
    .line 400
    .line 401
    iput-object v1, v2, LF0/n;->b:Ljava/lang/Object;

    .line 402
    .line 403
    new-instance v1, Lk0/h;

    .line 404
    .line 405
    invoke-direct {v1, v11}, Lk0/h;-><init>(I)V

    .line 406
    .line 407
    .line 408
    iput-object v1, v2, LF0/n;->a:Ljava/lang/Object;

    .line 409
    .line 410
    new-instance v1, Lj/t;

    .line 411
    .line 412
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 413
    .line 414
    .line 415
    sget-object v3, Lj/F;->a:[J

    .line 416
    .line 417
    iput-object v3, v1, Lj/t;->a:[J

    .line 418
    .line 419
    sget-object v3, Lj/l;->a:[J

    .line 420
    .line 421
    iput-object v3, v1, Lj/t;->b:[J

    .line 422
    .line 423
    sget-object v3, Lk/a;->c:[Ljava/lang/Object;

    .line 424
    .line 425
    iput-object v3, v1, Lj/t;->c:[Ljava/lang/Object;

    .line 426
    .line 427
    const/16 v3, 0xa

    .line 428
    .line 429
    invoke-static {v3}, Lj/F;->f(I)I

    .line 430
    .line 431
    .line 432
    move-result v3

    .line 433
    invoke-virtual {v1, v3}, Lj/t;->c(I)V

    .line 434
    .line 435
    .line 436
    iput-object v1, v2, LF0/n;->c:Ljava/lang/Object;

    .line 437
    .line 438
    iput-object v2, v0, LC/F;->c:Ljava/lang/Object;

    .line 439
    .line 440
    new-instance v1, LA/Z;

    .line 441
    .line 442
    const/16 v2, 0x17

    .line 443
    .line 444
    invoke-direct {v1, v2}, LA/Z;-><init>(I)V

    .line 445
    .line 446
    .line 447
    iput-object v1, v0, LC/F;->d:Ljava/lang/Object;

    .line 448
    .line 449
    new-instance v1, Lq0/r;

    .line 450
    .line 451
    invoke-direct {v1}, Lq0/r;-><init>()V

    .line 452
    .line 453
    .line 454
    iput-object v1, v0, LC/F;->e:Ljava/lang/Object;

    .line 455
    .line 456
    iput-object v0, v8, Lr0/w;->y:LC/F;

    .line 457
    .line 458
    sget-object v0, Lr0/n;->f:Lr0/n;

    .line 459
    .line 460
    iput-object v0, v8, Lr0/w;->z:Lkotlin/jvm/functions/Function1;

    .line 461
    .line 462
    invoke-static {}, Lr0/w;->h()Z

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    const/4 v1, 0x0

    .line 467
    if-eqz v0, :cond_0

    .line 468
    .line 469
    new-instance v0, LT/a;

    .line 470
    .line 471
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getAutofillTree()LT/f;

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    invoke-direct {v0, v8, v2}, LT/a;-><init>(Lr0/w;LT/f;)V

    .line 476
    .line 477
    .line 478
    goto :goto_0

    .line 479
    :cond_0
    move-object v0, v1

    .line 480
    :goto_0
    iput-object v0, v8, Lr0/w;->A:LT/a;

    .line 481
    .line 482
    new-instance v0, Lr0/h;

    .line 483
    .line 484
    invoke-direct {v0, v9}, Lr0/h;-><init>(Landroid/content/Context;)V

    .line 485
    .line 486
    .line 487
    iput-object v0, v8, Lr0/w;->C:Lr0/h;

    .line 488
    .line 489
    new-instance v0, Lq0/h0;

    .line 490
    .line 491
    new-instance v2, Lr0/m;

    .line 492
    .line 493
    const/4 v3, 0x2

    .line 494
    invoke-direct {v2, v8, v3}, Lr0/m;-><init>(Lr0/w;I)V

    .line 495
    .line 496
    .line 497
    invoke-direct {v0, v2}, Lq0/h0;-><init>(Lr0/m;)V

    .line 498
    .line 499
    .line 500
    iput-object v0, v8, Lr0/w;->D:Lq0/h0;

    .line 501
    .line 502
    new-instance v0, Lq0/Q;

    .line 503
    .line 504
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getRoot()Lq0/D;

    .line 505
    .line 506
    .line 507
    move-result-object v2

    .line 508
    invoke-direct {v0, v2}, Lq0/Q;-><init>(Lq0/D;)V

    .line 509
    .line 510
    .line 511
    iput-object v0, v8, Lr0/w;->J:Lq0/Q;

    .line 512
    .line 513
    new-instance v0, Lr0/e0;

    .line 514
    .line 515
    invoke-static/range {p1 .. p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    invoke-direct {v0, v2}, Lr0/e0;-><init>(Landroid/view/ViewConfiguration;)V

    .line 520
    .line 521
    .line 522
    iput-object v0, v8, Lr0/w;->K:Lr0/e0;

    .line 523
    .line 524
    const v0, 0x7fffffff

    .line 525
    .line 526
    .line 527
    invoke-static {v0, v0}, La/a;->d(II)J

    .line 528
    .line 529
    .line 530
    move-result-wide v4

    .line 531
    iput-wide v4, v8, Lr0/w;->L:J

    .line 532
    .line 533
    filled-new-array {v11, v11}, [I

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    iput-object v0, v8, Lr0/w;->M:[I

    .line 538
    .line 539
    invoke-static {}, LZ/D;->a()[F

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    iput-object v0, v8, Lr0/w;->N:[F

    .line 544
    .line 545
    invoke-static {}, LZ/D;->a()[F

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    iput-object v2, v8, Lr0/w;->O:[F

    .line 550
    .line 551
    invoke-static {}, LZ/D;->a()[F

    .line 552
    .line 553
    .line 554
    move-result-object v2

    .line 555
    iput-object v2, v8, Lr0/w;->P:[F

    .line 556
    .line 557
    const-wide/16 v4, -0x1

    .line 558
    .line 559
    iput-wide v4, v8, Lr0/w;->Q:J

    .line 560
    .line 561
    const-wide v4, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    iput-wide v4, v8, Lr0/w;->S:J

    .line 567
    .line 568
    iput-boolean v12, v8, Lr0/w;->T:Z

    .line 569
    .line 570
    sget-object v2, LG/W;->i:LG/W;

    .line 571
    .line 572
    invoke-static {v1, v2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 573
    .line 574
    .line 575
    move-result-object v4

    .line 576
    iput-object v4, v8, Lr0/w;->U:LG/j0;

    .line 577
    .line 578
    new-instance v4, Lr0/u;

    .line 579
    .line 580
    invoke-direct {v4, v8, v12}, Lr0/u;-><init>(Lr0/w;I)V

    .line 581
    .line 582
    .line 583
    invoke-static {v4}, LG/d;->B(Lkotlin/jvm/functions/Function0;)LG/F;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    iput-object v4, v8, Lr0/w;->V:LG/F;

    .line 588
    .line 589
    new-instance v4, Lr0/i;

    .line 590
    .line 591
    invoke-direct {v4, v8}, Lr0/i;-><init>(Lr0/w;)V

    .line 592
    .line 593
    .line 594
    iput-object v4, v8, Lr0/w;->a0:Lr0/i;

    .line 595
    .line 596
    new-instance v4, Lr0/j;

    .line 597
    .line 598
    invoke-direct {v4, v8}, Lr0/j;-><init>(Lr0/w;)V

    .line 599
    .line 600
    .line 601
    iput-object v4, v8, Lr0/w;->b0:Lr0/j;

    .line 602
    .line 603
    new-instance v4, Lr0/k;

    .line 604
    .line 605
    invoke-direct {v4, v8}, Lr0/k;-><init>(Lr0/w;)V

    .line 606
    .line 607
    .line 608
    iput-object v4, v8, Lr0/w;->c0:Lr0/k;

    .line 609
    .line 610
    new-instance v4, LF0/B;

    .line 611
    .line 612
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getView()Landroid/view/View;

    .line 613
    .line 614
    .line 615
    move-result-object v5

    .line 616
    invoke-direct {v4, v5, v8}, LF0/B;-><init>(Landroid/view/View;Lr0/w;)V

    .line 617
    .line 618
    .line 619
    iput-object v4, v8, Lr0/w;->d0:LF0/B;

    .line 620
    .line 621
    new-instance v5, LF0/z;

    .line 622
    .line 623
    invoke-direct {v5, v4}, LF0/z;-><init>(LF0/t;)V

    .line 624
    .line 625
    .line 626
    iput-object v5, v8, Lr0/w;->e0:LF0/z;

    .line 627
    .line 628
    new-instance v4, Ljava/util/concurrent/atomic/AtomicReference;

    .line 629
    .line 630
    invoke-direct {v4, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 631
    .line 632
    .line 633
    iput-object v4, v8, Lr0/w;->f0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 634
    .line 635
    new-instance v4, Lr0/n0;

    .line 636
    .line 637
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getTextInputService()LF0/z;

    .line 638
    .line 639
    .line 640
    move-result-object v5

    .line 641
    invoke-direct {v4, v5}, Lr0/n0;-><init>(LF0/z;)V

    .line 642
    .line 643
    .line 644
    iput-object v4, v8, Lr0/w;->g0:Lr0/n0;

    .line 645
    .line 646
    new-instance v4, Lr0/w0;

    .line 647
    .line 648
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 649
    .line 650
    .line 651
    iput-object v4, v8, Lr0/w;->h0:Lr0/w0;

    .line 652
    .line 653
    invoke-static/range {p1 .. p1}, LF1/a;->C(Landroid/content/Context;)LE0/f;

    .line 654
    .line 655
    .line 656
    move-result-object v4

    .line 657
    invoke-static {v4, v13}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 658
    .line 659
    .line 660
    move-result-object v4

    .line 661
    iput-object v4, v8, Lr0/w;->i0:LG/j0;

    .line 662
    .line 663
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 664
    .line 665
    .line 666
    move-result-object v4

    .line 667
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 668
    .line 669
    .line 670
    move-result-object v4

    .line 671
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 672
    .line 673
    const/16 v6, 0x1f

    .line 674
    .line 675
    if-lt v5, v6, :cond_1

    .line 676
    .line 677
    invoke-static {v4}, LA0/n;->a(Landroid/content/res/Configuration;)I

    .line 678
    .line 679
    .line 680
    move-result v4

    .line 681
    goto :goto_1

    .line 682
    :cond_1
    move v4, v11

    .line 683
    :goto_1
    iput v4, v8, Lr0/w;->j0:I

    .line 684
    .line 685
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 686
    .line 687
    .line 688
    move-result-object v4

    .line 689
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 690
    .line 691
    .line 692
    move-result-object v4

    .line 693
    invoke-virtual {v4}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 694
    .line 695
    .line 696
    move-result v4

    .line 697
    sget-object v7, LL0/k;->d:LL0/k;

    .line 698
    .line 699
    if-eqz v4, :cond_3

    .line 700
    .line 701
    if-eq v4, v12, :cond_2

    .line 702
    .line 703
    move-object v4, v1

    .line 704
    goto :goto_2

    .line 705
    :cond_2
    sget-object v4, LL0/k;->e:LL0/k;

    .line 706
    .line 707
    goto :goto_2

    .line 708
    :cond_3
    move-object v4, v7

    .line 709
    :goto_2
    if-nez v4, :cond_4

    .line 710
    .line 711
    goto :goto_3

    .line 712
    :cond_4
    move-object v7, v4

    .line 713
    :goto_3
    invoke-static {v7, v2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 714
    .line 715
    .line 716
    move-result-object v2

    .line 717
    iput-object v2, v8, Lr0/w;->k0:LG/j0;

    .line 718
    .line 719
    new-instance v2, Lg0/b;

    .line 720
    .line 721
    invoke-direct {v2, v8}, Lg0/b;-><init>(Lr0/w;)V

    .line 722
    .line 723
    .line 724
    iput-object v2, v8, Lr0/w;->l0:Lg0/b;

    .line 725
    .line 726
    new-instance v2, Lh0/c;

    .line 727
    .line 728
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->isInTouchMode()Z

    .line 729
    .line 730
    .line 731
    move-result v4

    .line 732
    if-eqz v4, :cond_5

    .line 733
    .line 734
    move v3, v12

    .line 735
    :cond_5
    new-instance v4, Lr0/m;

    .line 736
    .line 737
    invoke-direct {v4, v8, v11}, Lr0/m;-><init>(Lr0/w;I)V

    .line 738
    .line 739
    .line 740
    invoke-direct {v2, v3, v4}, Lh0/c;-><init>(ILr0/m;)V

    .line 741
    .line 742
    .line 743
    iput-object v2, v8, Lr0/w;->m0:Lh0/c;

    .line 744
    .line 745
    new-instance v2, Lp0/d;

    .line 746
    .line 747
    invoke-direct {v2, v8}, Lp0/d;-><init>(Lr0/w;)V

    .line 748
    .line 749
    .line 750
    iput-object v2, v8, Lr0/w;->n0:Lp0/d;

    .line 751
    .line 752
    new-instance v2, Lr0/Y;

    .line 753
    .line 754
    invoke-direct {v2, v8}, Lr0/Y;-><init>(Lr0/w;)V

    .line 755
    .line 756
    .line 757
    iput-object v2, v8, Lr0/w;->o0:Lr0/Y;

    .line 758
    .line 759
    new-instance v2, Ly/s;

    .line 760
    .line 761
    const/16 v3, 0x14

    .line 762
    .line 763
    invoke-direct {v2, v3}, Ly/s;-><init>(I)V

    .line 764
    .line 765
    .line 766
    iput-object v2, v8, Lr0/w;->r0:Ly/s;

    .line 767
    .line 768
    new-instance v2, LI/d;

    .line 769
    .line 770
    const/16 v3, 0x10

    .line 771
    .line 772
    new-array v3, v3, [Lkotlin/jvm/functions/Function0;

    .line 773
    .line 774
    invoke-direct {v2, v3}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 775
    .line 776
    .line 777
    iput-object v2, v8, Lr0/w;->s0:LI/d;

    .line 778
    .line 779
    new-instance v2, Lp1/i;

    .line 780
    .line 781
    const/4 v3, 0x4

    .line 782
    invoke-direct {v2, v3, v8}, Lp1/i;-><init>(ILjava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    iput-object v2, v8, Lr0/w;->t0:Lp1/i;

    .line 786
    .line 787
    new-instance v2, LC/t;

    .line 788
    .line 789
    const/16 v3, 0x9

    .line 790
    .line 791
    invoke-direct {v2, v3, v8}, LC/t;-><init>(ILjava/lang/Object;)V

    .line 792
    .line 793
    .line 794
    iput-object v2, v8, Lr0/w;->u0:LC/t;

    .line 795
    .line 796
    new-instance v2, Lr0/u;

    .line 797
    .line 798
    invoke-direct {v2, v8, v11}, Lr0/u;-><init>(Lr0/w;I)V

    .line 799
    .line 800
    .line 801
    iput-object v2, v8, Lr0/w;->w0:Lr0/u;

    .line 802
    .line 803
    const/16 v2, 0x1d

    .line 804
    .line 805
    if-ge v5, v2, :cond_6

    .line 806
    .line 807
    new-instance v3, Ly/s;

    .line 808
    .line 809
    invoke-direct {v3, v0}, Ly/s;-><init>([F)V

    .line 810
    .line 811
    .line 812
    goto :goto_4

    .line 813
    :cond_6
    new-instance v3, Lr0/i0;

    .line 814
    .line 815
    invoke-direct {v3}, Lr0/i0;-><init>()V

    .line 816
    .line 817
    .line 818
    :goto_4
    iput-object v3, v8, Lr0/w;->x0:Lr0/h0;

    .line 819
    .line 820
    iget-object v0, v8, Lr0/w;->q:LU/d;

    .line 821
    .line 822
    invoke-virtual {v8, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 823
    .line 824
    .line 825
    invoke-virtual {v8, v11}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v8, v12}, Landroid/view/View;->setFocusable(Z)V

    .line 829
    .line 830
    .line 831
    const/16 v0, 0x1a

    .line 832
    .line 833
    if-lt v5, v0, :cond_7

    .line 834
    .line 835
    sget-object v0, Lr0/P;->a:Lr0/P;

    .line 836
    .line 837
    invoke-virtual {v0, v8, v12, v11}, Lr0/P;->a(Landroid/view/View;IZ)V

    .line 838
    .line 839
    .line 840
    :cond_7
    invoke-virtual {v8, v12}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v8, v11}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 844
    .line 845
    .line 846
    sget v0, LY0/u;->a:I

    .line 847
    .line 848
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getImportantForAccessibility()I

    .line 849
    .line 850
    .line 851
    move-result v0

    .line 852
    if-nez v0, :cond_8

    .line 853
    .line 854
    invoke-virtual {v8, v12}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 855
    .line 856
    .line 857
    :cond_8
    iget-object v0, v10, LY0/b;->b:LY0/a;

    .line 858
    .line 859
    invoke-virtual {v8, v0}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 860
    .line 861
    .line 862
    move-object/from16 v0, v22

    .line 863
    .line 864
    invoke-virtual {v8, v0}, Landroid/view/View;->setOnDragListener(Landroid/view/View$OnDragListener;)V

    .line 865
    .line 866
    .line 867
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getRoot()Lq0/D;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    invoke-virtual {v0, v8}, Lq0/D;->e(Lr0/w;)V

    .line 872
    .line 873
    .line 874
    if-lt v5, v2, :cond_9

    .line 875
    .line 876
    sget-object v0, Lr0/K;->a:Lr0/K;

    .line 877
    .line 878
    invoke-virtual {v0, v8}, Lr0/K;->a(Landroid/view/View;)V

    .line 879
    .line 880
    .line 881
    :cond_9
    if-lt v5, v6, :cond_a

    .line 882
    .line 883
    new-instance v1, Lw0/k;

    .line 884
    .line 885
    invoke-direct {v1}, Lw0/k;-><init>()V

    .line 886
    .line 887
    .line 888
    :cond_a
    iput-object v1, v8, Lr0/w;->z0:Lw0/k;

    .line 889
    .line 890
    new-instance v0, Lr0/t;

    .line 891
    .line 892
    invoke-direct {v0, v8}, Lr0/t;-><init>(Lr0/w;)V

    .line 893
    .line 894
    .line 895
    iput-object v0, v8, Lr0/w;->A0:Lr0/t;

    .line 896
    .line 897
    return-void
.end method

.method public static final synthetic e(Lr0/w;Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Lr0/w;)Lr0/l;
    .locals 0

    .line 1
    invoke-direct {p0}, Lr0/w;->get_viewTreeOwners()Lr0/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Lr0/w;LX/b;LY/e;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget p1, p1, LX/b;->a:I

    .line 17
    .line 18
    invoke-static {p1}, LX/d;->J(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/16 p1, 0x82

    .line 30
    .line 31
    :goto_0
    if-eqz p2, :cond_2

    .line 32
    .line 33
    invoke-static {p2}, LZ/J;->z(LY/e;)Landroid/graphics/Rect;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 p2, 0x0

    .line 39
    :goto_1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    :goto_2
    const/4 p0, 0x1

    .line 45
    :goto_3
    return p0
.end method

.method public static synthetic getFontLoader$annotations()V
    .locals 0
    .annotation runtime Lr1/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getLastMatrixRecalculationAnimationTime$ui_release$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getShowLayoutBounds$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final get_viewTreeOwners()Lr0/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->U:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lr0/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public static h()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public static i(Landroid/view/ViewGroup;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    instance-of v3, v2, Lr0/w;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    check-cast v2, Lr0/w;

    .line 17
    .line 18
    invoke-virtual {v2}, Lr0/w;->w()V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, Landroid/view/ViewGroup;

    .line 27
    .line 28
    invoke-static {v2}, Lr0/w;->i(Landroid/view/ViewGroup;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method

.method public static j(I)J
    .locals 4

    .line 1
    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/16 v1, 0x20

    .line 10
    .line 11
    const/high16 v2, -0x80000000

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v0, v2, :cond_2

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/high16 v2, 0x40000000    # 2.0f

    .line 19
    .line 20
    if-ne v0, v2, :cond_0

    .line 21
    .line 22
    int-to-long v2, p0

    .line 23
    shl-long v0, v2, v1

    .line 24
    .line 25
    :goto_0
    or-long/2addr v0, v2

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    int-to-long v2, v3

    .line 34
    shl-long v0, v2, v1

    .line 35
    .line 36
    const p0, 0x7fffffff

    .line 37
    .line 38
    .line 39
    :goto_1
    int-to-long v2, p0

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    int-to-long v2, v3

    .line 42
    shl-long v0, v2, v1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :goto_2
    return-wide v0
.end method

.method public static k(Landroid/view/View;I)Landroid/view/View;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_2

    .line 7
    .line 8
    const-class v0, Landroid/view/View;

    .line 9
    .line 10
    const-string v1, "getAccessibilityViewId"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    check-cast p0, Landroid/view/ViewGroup;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/4 v1, 0x0

    .line 46
    :goto_0
    if-ge v1, v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {v3, p1}, Lr0/w;->k(Landroid/view/View;I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    return-object v3

    .line 59
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    return-object v2
.end method

.method public static n(Lq0/D;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lq0/D;->z()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget v0, p0, LI/d;->f:I

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, LI/d;->d:[Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :cond_0
    aget-object v2, p0, v1

    .line 16
    .line 17
    check-cast v2, Lq0/D;

    .line 18
    .line 19
    invoke-static {v2}, Lr0/w;->n(Lq0/D;)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    if-lt v1, v0, :cond_0

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public static p(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getY()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getRawX()F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getRawY()F

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_0

    .line 66
    .line 67
    move v0, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move v0, v3

    .line 70
    :goto_0
    if-nez v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    move v4, v3

    .line 77
    :goto_1
    if-ge v4, v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {p0, v4}, Landroid/view/MotionEvent;->getX(I)F

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-nez v5, :cond_2

    .line 88
    .line 89
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_2

    .line 94
    .line 95
    invoke-virtual {p0, v4}, Landroid/view/MotionEvent;->getY(I)F

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-nez v5, :cond_2

    .line 104
    .line 105
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_2

    .line 110
    .line 111
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 112
    .line 113
    const/16 v5, 0x1d

    .line 114
    .line 115
    if-lt v0, v5, :cond_1

    .line 116
    .line 117
    sget-object v0, Lr0/D0;->a:Lr0/D0;

    .line 118
    .line 119
    invoke-virtual {v0, p0, v4}, Lr0/D0;->a(Landroid/view/MotionEvent;I)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_1

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_1
    move v0, v2

    .line 127
    goto :goto_3

    .line 128
    :cond_2
    :goto_2
    move v0, v3

    .line 129
    :goto_3
    if-nez v0, :cond_3

    .line 130
    .line 131
    add-int/lit8 v4, v4, 0x1

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    return v0
.end method

.method private setDensity(LL0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->g:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setFontFamilyResolver(LE0/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->i0:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setLayoutDirection(LL0/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->k0:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final set_viewTreeOwners(Lr0/l;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->U:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Lq0/D;ZZ)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x2

    .line 5
    const/4 v4, 0x0

    .line 6
    iget-object v5, p0, Lr0/w;->J:Lq0/Q;

    .line 7
    .line 8
    const/4 v6, 0x1

    .line 9
    if-eqz p2, :cond_b

    .line 10
    .line 11
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object p2, p1, Lq0/D;->z:Lq0/K;

    .line 15
    .line 16
    iget p2, p2, Lq0/K;->c:I

    .line 17
    .line 18
    invoke-static {p2}, Lm/g;->c(I)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    if-eq p2, v6, :cond_11

    .line 25
    .line 26
    if-eq p2, v3, :cond_1

    .line 27
    .line 28
    if-eq p2, v2, :cond_11

    .line 29
    .line 30
    if-ne p2, v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, LM1/o;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    :goto_0
    iget-object p2, p1, Lq0/D;->z:Lq0/K;

    .line 40
    .line 41
    iget-boolean v1, p2, Lq0/K;->g:Z

    .line 42
    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    iget-boolean v1, p2, Lq0/K;->h:Z

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    :cond_2
    if-nez p3, :cond_3

    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_3
    iput-boolean v6, p2, Lq0/K;->h:Z

    .line 54
    .line 55
    iput-boolean v6, p2, Lq0/K;->i:Z

    .line 56
    .line 57
    iput-boolean v6, p2, Lq0/K;->e:Z

    .line 58
    .line 59
    iput-boolean v6, p2, Lq0/K;->f:Z

    .line 60
    .line 61
    iget-boolean p2, p1, Lq0/D;->G:Z

    .line 62
    .line 63
    if-eqz p2, :cond_4

    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :cond_4
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p1}, Lq0/D;->F()Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 76
    .line 77
    invoke-static {p3, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    iget-object v1, v5, Lq0/Q;->b:Ly/s;

    .line 82
    .line 83
    if-eqz p3, :cond_7

    .line 84
    .line 85
    if-eqz p2, :cond_5

    .line 86
    .line 87
    iget-object p3, p2, Lq0/D;->z:Lq0/K;

    .line 88
    .line 89
    iget-boolean p3, p3, Lq0/K;->g:Z

    .line 90
    .line 91
    if-ne p3, v6, :cond_5

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_5
    if-eqz p2, :cond_6

    .line 95
    .line 96
    iget-object p3, p2, Lq0/D;->z:Lq0/K;

    .line 97
    .line 98
    iget-boolean p3, p3, Lq0/K;->h:Z

    .line 99
    .line 100
    if-ne p3, v6, :cond_6

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_6
    invoke-virtual {v1, p1, v6}, Ly/s;->o(Lq0/D;Z)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_7
    :goto_1
    invoke-virtual {p1}, Lq0/D;->E()Z

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    if-eqz p3, :cond_a

    .line 112
    .line 113
    if-eqz p2, :cond_8

    .line 114
    .line 115
    iget-object p3, p2, Lq0/D;->z:Lq0/K;

    .line 116
    .line 117
    iget-boolean p3, p3, Lq0/K;->e:Z

    .line 118
    .line 119
    if-ne p3, v6, :cond_8

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_8
    if-eqz p2, :cond_9

    .line 123
    .line 124
    iget-object p2, p2, Lq0/D;->z:Lq0/K;

    .line 125
    .line 126
    iget-boolean p2, p2, Lq0/K;->d:Z

    .line 127
    .line 128
    if-ne p2, v6, :cond_9

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_9
    invoke-virtual {v1, p1, v4}, Ly/s;->o(Lq0/D;Z)V

    .line 132
    .line 133
    .line 134
    :cond_a
    :goto_2
    iget-boolean p1, v5, Lq0/Q;->d:Z

    .line 135
    .line 136
    if-nez p1, :cond_11

    .line 137
    .line 138
    invoke-virtual {p0, v0}, Lr0/w;->E(Lq0/D;)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_4

    .line 142
    .line 143
    :cond_b
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    iget-object p2, p1, Lq0/D;->z:Lq0/K;

    .line 147
    .line 148
    iget p2, p2, Lq0/K;->c:I

    .line 149
    .line 150
    invoke-static {p2}, Lm/g;->c(I)I

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    if-eqz p2, :cond_11

    .line 155
    .line 156
    if-eq p2, v6, :cond_11

    .line 157
    .line 158
    if-eq p2, v3, :cond_11

    .line 159
    .line 160
    if-eq p2, v2, :cond_11

    .line 161
    .line 162
    if-ne p2, v1, :cond_10

    .line 163
    .line 164
    iget-object p2, p1, Lq0/D;->z:Lq0/K;

    .line 165
    .line 166
    if-nez p3, :cond_c

    .line 167
    .line 168
    invoke-virtual {p1}, Lq0/D;->E()Z

    .line 169
    .line 170
    .line 171
    move-result p3

    .line 172
    iget-object v1, p2, Lq0/K;->r:Lq0/J;

    .line 173
    .line 174
    iget-boolean v1, v1, Lq0/J;->u:Z

    .line 175
    .line 176
    if-ne p3, v1, :cond_c

    .line 177
    .line 178
    iget-boolean p3, p2, Lq0/K;->d:Z

    .line 179
    .line 180
    if-nez p3, :cond_11

    .line 181
    .line 182
    iget-boolean p3, p2, Lq0/K;->e:Z

    .line 183
    .line 184
    if-eqz p3, :cond_c

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_c
    iput-boolean v6, p2, Lq0/K;->e:Z

    .line 188
    .line 189
    iput-boolean v6, p2, Lq0/K;->f:Z

    .line 190
    .line 191
    iget-boolean p3, p1, Lq0/D;->G:Z

    .line 192
    .line 193
    if-eqz p3, :cond_d

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_d
    iget-object p2, p2, Lq0/K;->r:Lq0/J;

    .line 197
    .line 198
    iget-boolean p2, p2, Lq0/J;->u:Z

    .line 199
    .line 200
    if-eqz p2, :cond_11

    .line 201
    .line 202
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    if-eqz p2, :cond_e

    .line 207
    .line 208
    iget-object p3, p2, Lq0/D;->z:Lq0/K;

    .line 209
    .line 210
    iget-boolean p3, p3, Lq0/K;->e:Z

    .line 211
    .line 212
    if-ne p3, v6, :cond_e

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_e
    if-eqz p2, :cond_f

    .line 216
    .line 217
    iget-object p2, p2, Lq0/D;->z:Lq0/K;

    .line 218
    .line 219
    iget-boolean p2, p2, Lq0/K;->d:Z

    .line 220
    .line 221
    if-ne p2, v6, :cond_f

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_f
    iget-object p2, v5, Lq0/Q;->b:Ly/s;

    .line 225
    .line 226
    invoke-virtual {p2, p1, v4}, Ly/s;->o(Lq0/D;Z)V

    .line 227
    .line 228
    .line 229
    :goto_3
    iget-boolean p1, v5, Lq0/Q;->d:Z

    .line 230
    .line 231
    if-nez p1, :cond_11

    .line 232
    .line 233
    invoke-virtual {p0, v0}, Lr0/w;->E(Lq0/D;)V

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_10
    new-instance p1, LM1/o;

    .line 238
    .line 239
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 240
    .line 241
    .line 242
    throw p1

    .line 243
    :cond_11
    :goto_4
    return-void
.end method

.method public final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/w;->p:Lr0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lr0/I;->y:Z

    .line 5
    .line 6
    invoke-virtual {v0}, Lr0/I;->q()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-boolean v2, v0, Lr0/I;->J:Z

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    iput-boolean v1, v0, Lr0/I;->J:Z

    .line 17
    .line 18
    iget-object v2, v0, Lr0/I;->l:Landroid/os/Handler;

    .line 19
    .line 20
    iget-object v0, v0, Lr0/I;->K:LC/t;

    .line 21
    .line 22
    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lr0/w;->q:LU/d;

    .line 26
    .line 27
    iput-boolean v1, v0, LU/d;->k:Z

    .line 28
    .line 29
    invoke-virtual {v0}, LU/d;->g()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iget-boolean v2, v0, LU/d;->s:Z

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    iput-boolean v1, v0, LU/d;->s:Z

    .line 40
    .line 41
    iget-object v1, v0, LU/d;->n:Landroid/os/Handler;

    .line 42
    .line 43
    iget-object v0, v0, LU/d;->t:LC/t;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final C()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lr0/w;->R:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Lr0/w;->Q:J

    .line 10
    .line 11
    cmp-long v2, v0, v2

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iput-wide v0, p0, Lr0/w;->Q:J

    .line 16
    .line 17
    iget-object v0, p0, Lr0/w;->x0:Lr0/h0;

    .line 18
    .line 19
    iget-object v1, p0, Lr0/w;->O:[F

    .line 20
    .line 21
    invoke-interface {v0, p0, v1}, Lr0/h0;->c(Landroid/view/View;[F)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lr0/w;->P:[F

    .line 25
    .line 26
    invoke-static {v1, v0}, Lr0/Q;->h([F[F)Z

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v1, p0

    .line 34
    :goto_0
    instance-of v2, v0, Landroid/view/ViewGroup;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    move-object v1, v0

    .line 39
    check-cast v1, Landroid/view/View;

    .line 40
    .line 41
    move-object v0, v1

    .line 42
    check-cast v0, Landroid/view/ViewGroup;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Lr0/w;->M:[I

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    aget v3, v0, v2

    .line 56
    .line 57
    int-to-float v3, v3

    .line 58
    const/4 v4, 0x1

    .line 59
    aget v5, v0, v4

    .line 60
    .line 61
    int-to-float v5, v5

    .line 62
    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 63
    .line 64
    .line 65
    aget v1, v0, v2

    .line 66
    .line 67
    int-to-float v1, v1

    .line 68
    aget v0, v0, v4

    .line 69
    .line 70
    int-to-float v0, v0

    .line 71
    sub-float/2addr v3, v1

    .line 72
    sub-float/2addr v5, v0

    .line 73
    invoke-static {v3, v5}, LY/d;->z(FF)J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    iput-wide v0, p0, Lr0/w;->S:J

    .line 78
    .line 79
    :cond_1
    return-void
.end method

.method public final D(Lq0/e0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/w;->G:Lr0/s0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lr0/Y0;->s:LO0/x;

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lr0/w;->r0:Ly/s;

    .line 8
    .line 9
    iget-object v1, v0, Ly/s;->f:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ljava/lang/ref/ReferenceQueue;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, v0, Ly/s;->e:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, LI/d;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2, v1}, LI/d;->m(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_1
    if-nez v1, :cond_0

    .line 27
    .line 28
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    iget-object v0, v0, Ly/s;->f:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Ljava/lang/ref/ReferenceQueue;

    .line 33
    .line 34
    invoke-direct {v1, p1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final E(Lq0/D;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    :goto_0
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object v0, p1, Lq0/D;->z:Lq0/K;

    .line 18
    .line 19
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 20
    .line 21
    iget v0, v0, Lq0/J;->n:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p0, Lr0/w;->I:Z

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, Lq0/D;->y:LG/t;

    .line 37
    .line 38
    iget-object v0, v0, LG/t;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lq0/t;

    .line 41
    .line 42
    iget-wide v0, v0, Lo0/M;->g:J

    .line 43
    .line 44
    invoke-static {v0, v1}, LL0/a;->f(J)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    invoke-static {v0, v1}, LL0/a;->e(J)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    :goto_1
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-ne p1, v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_3

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_4
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 90
    .line 91
    .line 92
    :cond_5
    :goto_3
    return-void
.end method

.method public final F(J)J
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr0/w;->C()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-wide v1, p0, Lr0/w;->S:J

    .line 9
    .line 10
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-float/2addr v0, v1

    .line 15
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget-wide v1, p0, Lr0/w;->S:J

    .line 20
    .line 21
    invoke-static {v1, v2}, LY/c;->e(J)F

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    sub-float/2addr p1, p2

    .line 26
    iget-object p2, p0, Lr0/w;->P:[F

    .line 27
    .line 28
    invoke-static {v0, p1}, LY/d;->z(FF)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-static {v0, v1, p2}, LZ/D;->b(J[F)J

    .line 33
    .line 34
    .line 35
    move-result-wide p1

    .line 36
    return-wide p1
.end method

.method public final G(Landroid/view/MotionEvent;)I
    .locals 7

    .line 1
    iget-boolean v0, p0, Lr0/w;->y0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lr0/w;->y0:Z

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getMetaState()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v2, p0, Lr0/w;->k:Lr0/d1;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v2, Lk0/v;

    .line 18
    .line 19
    invoke-direct {v2, v0}, Lk0/v;-><init>(I)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lr0/d1;->b:LG/j0;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lr0/w;->x:Lk0/e;

    .line 28
    .line 29
    invoke-virtual {v0, p1, p0}, Lk0/e;->a(Landroid/view/MotionEvent;Lr0/w;)Ly/s;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget-object v3, p0, Lr0/w;->y:LC/F;

    .line 34
    .line 35
    if-eqz v2, :cond_7

    .line 36
    .line 37
    iget-object v1, v2, Ly/s;->e:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    add-int/lit8 v4, v4, -0x1

    .line 46
    .line 47
    if-ltz v4, :cond_3

    .line 48
    .line 49
    :goto_0
    add-int/lit8 v5, v4, -0x1

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    move-object v6, v4

    .line 56
    check-cast v6, Lk0/u;

    .line 57
    .line 58
    iget-boolean v6, v6, Lk0/u;->e:Z

    .line 59
    .line 60
    if-eqz v6, :cond_1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    if-gez v5, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move v4, v5

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    :goto_1
    const/4 v4, 0x0

    .line 69
    :goto_2
    check-cast v4, Lk0/u;

    .line 70
    .line 71
    if-eqz v4, :cond_4

    .line 72
    .line 73
    iget-wide v4, v4, Lk0/u;->d:J

    .line 74
    .line 75
    iput-wide v4, p0, Lr0/w;->d:J

    .line 76
    .line 77
    :cond_4
    invoke-virtual {p0, p1}, Lr0/w;->q(Landroid/view/MotionEvent;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-virtual {v3, v2, p0, v1}, LC/F;->c(Ly/s;Lr0/w;Z)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_5

    .line 90
    .line 91
    const/4 v3, 0x5

    .line 92
    if-ne v2, v3, :cond_8

    .line 93
    .line 94
    :cond_5
    and-int/lit8 v2, v1, 0x1

    .line 95
    .line 96
    if-eqz v2, :cond_6

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iget-object v2, v0, Lk0/e;->c:Landroid/util/SparseBooleanArray;

    .line 108
    .line 109
    invoke-virtual {v2, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 110
    .line 111
    .line 112
    iget-object v0, v0, Lk0/e;->b:Landroid/util/SparseLongArray;

    .line 113
    .line 114
    invoke-virtual {v0, p1}, Landroid/util/SparseLongArray;->delete(I)V

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_7
    invoke-virtual {v3}, LC/F;->d()V

    .line 119
    .line 120
    .line 121
    :cond_8
    :goto_3
    return v1
.end method

.method public final H(Landroid/view/MotionEvent;IJZ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v5, p2

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v15, 0x1

    .line 12
    const/4 v3, -0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eq v2, v15, :cond_1

    .line 15
    .line 16
    const/4 v6, 0x6

    .line 17
    if-eq v2, v6, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/16 v2, 0x9

    .line 26
    .line 27
    if-eq v5, v2, :cond_2

    .line 28
    .line 29
    const/16 v2, 0xa

    .line 30
    .line 31
    if-eq v5, v2, :cond_2

    .line 32
    .line 33
    move v3, v4

    .line 34
    :cond_2
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-ltz v3, :cond_3

    .line 39
    .line 40
    move v6, v15

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move v6, v4

    .line 43
    :goto_1
    sub-int v6, v2, v6

    .line 44
    .line 45
    if-nez v6, :cond_4

    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    new-array v7, v6, [Landroid/view/MotionEvent$PointerProperties;

    .line 49
    .line 50
    move v2, v4

    .line 51
    :goto_2
    if-ge v2, v6, :cond_5

    .line 52
    .line 53
    new-instance v8, Landroid/view/MotionEvent$PointerProperties;

    .line 54
    .line 55
    invoke-direct {v8}, Landroid/view/MotionEvent$PointerProperties;-><init>()V

    .line 56
    .line 57
    .line 58
    aput-object v8, v7, v2

    .line 59
    .line 60
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    new-array v8, v6, [Landroid/view/MotionEvent$PointerCoords;

    .line 64
    .line 65
    move v2, v4

    .line 66
    :goto_3
    if-ge v2, v6, :cond_6

    .line 67
    .line 68
    new-instance v9, Landroid/view/MotionEvent$PointerCoords;

    .line 69
    .line 70
    invoke-direct {v9}, Landroid/view/MotionEvent$PointerCoords;-><init>()V

    .line 71
    .line 72
    .line 73
    aput-object v9, v8, v2

    .line 74
    .line 75
    add-int/lit8 v2, v2, 0x1

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_6
    move v2, v4

    .line 79
    :goto_4
    if-ge v2, v6, :cond_9

    .line 80
    .line 81
    if-ltz v3, :cond_8

    .line 82
    .line 83
    if-ge v2, v3, :cond_7

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_7
    move v9, v15

    .line 87
    goto :goto_6

    .line 88
    :cond_8
    :goto_5
    move v9, v4

    .line 89
    :goto_6
    add-int/2addr v9, v2

    .line 90
    aget-object v10, v7, v2

    .line 91
    .line 92
    invoke-virtual {v1, v9, v10}, Landroid/view/MotionEvent;->getPointerProperties(ILandroid/view/MotionEvent$PointerProperties;)V

    .line 93
    .line 94
    .line 95
    aget-object v10, v8, v2

    .line 96
    .line 97
    invoke-virtual {v1, v9, v10}, Landroid/view/MotionEvent;->getPointerCoords(ILandroid/view/MotionEvent$PointerCoords;)V

    .line 98
    .line 99
    .line 100
    iget v9, v10, Landroid/view/MotionEvent$PointerCoords;->x:F

    .line 101
    .line 102
    iget v11, v10, Landroid/view/MotionEvent$PointerCoords;->y:F

    .line 103
    .line 104
    invoke-static {v9, v11}, LY/d;->z(FF)J

    .line 105
    .line 106
    .line 107
    move-result-wide v11

    .line 108
    invoke-virtual {v0, v11, v12}, Lr0/w;->s(J)J

    .line 109
    .line 110
    .line 111
    move-result-wide v11

    .line 112
    invoke-static {v11, v12}, LY/c;->d(J)F

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    iput v9, v10, Landroid/view/MotionEvent$PointerCoords;->x:F

    .line 117
    .line 118
    invoke-static {v11, v12}, LY/c;->e(J)F

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    iput v9, v10, Landroid/view/MotionEvent$PointerCoords;->y:F

    .line 123
    .line 124
    add-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_9
    if-eqz p5, :cond_a

    .line 128
    .line 129
    move v10, v4

    .line 130
    goto :goto_7

    .line 131
    :cond_a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getButtonState()I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    move v10, v2

    .line 136
    :goto_7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getDownTime()J

    .line 137
    .line 138
    .line 139
    move-result-wide v2

    .line 140
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 141
    .line 142
    .line 143
    move-result-wide v11

    .line 144
    cmp-long v2, v2, v11

    .line 145
    .line 146
    if-nez v2, :cond_b

    .line 147
    .line 148
    move-wide/from16 v2, p3

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_b
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getDownTime()J

    .line 152
    .line 153
    .line 154
    move-result-wide v2

    .line 155
    :goto_8
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getMetaState()I

    .line 156
    .line 157
    .line 158
    move-result v9

    .line 159
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getXPrecision()F

    .line 160
    .line 161
    .line 162
    move-result v11

    .line 163
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getYPrecision()F

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getDeviceId()I

    .line 168
    .line 169
    .line 170
    move-result v13

    .line 171
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEdgeFlags()I

    .line 172
    .line 173
    .line 174
    move-result v14

    .line 175
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getSource()I

    .line 176
    .line 177
    .line 178
    move-result v16

    .line 179
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getFlags()I

    .line 180
    .line 181
    .line 182
    move-result v17

    .line 183
    move-wide v1, v2

    .line 184
    move-wide/from16 v3, p3

    .line 185
    .line 186
    move/from16 v5, p2

    .line 187
    .line 188
    move/from16 v15, v16

    .line 189
    .line 190
    move/from16 v16, v17

    .line 191
    .line 192
    invoke-static/range {v1 .. v16}, Landroid/view/MotionEvent;->obtain(JJII[Landroid/view/MotionEvent$PointerProperties;[Landroid/view/MotionEvent$PointerCoords;IIFFIIII)Landroid/view/MotionEvent;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    iget-object v2, v0, Lr0/w;->x:Lk0/e;

    .line 197
    .line 198
    invoke-virtual {v2, v1, v0}, Lk0/e;->a(Landroid/view/MotionEvent;Lr0/w;)Ly/s;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iget-object v3, v0, Lr0/w;->y:LC/F;

    .line 206
    .line 207
    const/4 v4, 0x1

    .line 208
    invoke-virtual {v3, v2, v0, v4}, LC/F;->c(Ly/s;Lr0/w;Z)I

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    .line 212
    .line 213
    .line 214
    return-void
.end method

.method public final I(Ly/e;Lx1/c;)V
    .locals 5

    .line 1
    instance-of v0, p2, Lr0/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lr0/v;

    .line 7
    .line 8
    iget v1, v0, Lr0/v;->i:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lr0/v;->i:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lr0/v;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lr0/v;-><init>(Lr0/w;Lx1/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lr0/v;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, Lr0/v;->i:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lr0/w;->f0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    new-instance v2, Lr0/m;

    .line 54
    .line 55
    const/4 v4, 0x3

    .line 56
    invoke-direct {v2, p0, v4}, Lr0/m;-><init>(Lr0/w;I)V

    .line 57
    .line 58
    .line 59
    iput v3, v0, Lr0/v;->i:I

    .line 60
    .line 61
    new-instance v3, LS/t;

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-direct {v3, v2, p2, p1, v4}, LS/t;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function2;Lv1/d;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v3, v0}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    :goto_1
    new-instance p1, LM1/o;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public final J()V
    .locals 8

    .line 1
    iget-object v0, p0, Lr0/w;->M:[I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Lr0/w;->L:J

    .line 7
    .line 8
    const/16 v3, 0x20

    .line 9
    .line 10
    shr-long v3, v1, v3

    .line 11
    .line 12
    long-to-int v3, v3

    .line 13
    const-wide v4, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr v1, v4

    .line 19
    long-to-int v1, v1

    .line 20
    const/4 v2, 0x0

    .line 21
    aget v4, v0, v2

    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    if-ne v3, v4, :cond_0

    .line 25
    .line 26
    aget v6, v0, v5

    .line 27
    .line 28
    if-eq v1, v6, :cond_1

    .line 29
    .line 30
    :cond_0
    aget v0, v0, v5

    .line 31
    .line 32
    invoke-static {v4, v0}, La/a;->d(II)J

    .line 33
    .line 34
    .line 35
    move-result-wide v6

    .line 36
    iput-wide v6, p0, Lr0/w;->L:J

    .line 37
    .line 38
    const v0, 0x7fffffff

    .line 39
    .line 40
    .line 41
    if-eq v3, v0, :cond_1

    .line 42
    .line 43
    if-eq v1, v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v0, v0, Lq0/D;->z:Lq0/K;

    .line 50
    .line 51
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 52
    .line 53
    invoke-virtual {v0}, Lq0/J;->n0()V

    .line 54
    .line 55
    .line 56
    move v2, v5

    .line 57
    :cond_1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Lq0/Q;->a(Z)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final a(Landroidx/lifecycle/u;)V
    .locals 0

    .line 1
    invoke-static {}, Lr0/w0;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lr0/w;->setShowLayoutBounds(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final addView(Landroid/view/View;)V
    .locals 1

    const/4 v0, -0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lr0/w;->addView(Landroid/view/View;I)V

    return-void
.end method

.method public final addView(Landroid/view/View;I)V
    .locals 2

    .line 2
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/view/ViewGroup;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    :cond_0
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, p1, p2, v0, v1}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final addView(Landroid/view/View;II)V
    .locals 1

    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p3, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    const/4 p2, 0x1

    const/4 p3, -0x1

    .line 5
    invoke-virtual {p0, p1, p3, v0, p2}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, -0x1

    .line 7
    invoke-virtual {p0, p1, v1, p2, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final autofill(Landroid/util/SparseArray;)V
    .locals 7

    .line 1
    invoke-static {}, Lr0/w;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    iget-object v0, p0, Lr0/w;->A:LT/a;

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_5

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v4}, LA0/h;->h(Ljava/lang/Object;)Landroid/view/autofill/AutofillValue;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget-object v5, LT/d;->a:LT/d;

    .line 31
    .line 32
    invoke-virtual {v5, v4}, LT/d;->d(Landroid/view/autofill/AutofillValue;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    invoke-virtual {v5, v4}, LT/d;->i(Landroid/view/autofill/AutofillValue;)Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    iget-object v4, v0, LT/a;->b:LT/f;

    .line 46
    .line 47
    iget-object v4, v4, LT/f;->a:Ljava/util/LinkedHashMap;

    .line 48
    .line 49
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v4, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-nez v3, :cond_0

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :cond_1
    invoke-virtual {v5, v4}, LT/d;->b(Landroid/view/autofill/AutofillValue;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_4

    .line 71
    .line 72
    invoke-virtual {v5, v4}, LT/d;->c(Landroid/view/autofill/AutofillValue;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-nez v3, :cond_3

    .line 77
    .line 78
    invoke-virtual {v5, v4}, LT/d;->e(Landroid/view/autofill/AutofillValue;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_2

    .line 83
    .line 84
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    new-instance p1, Lr1/f;

    .line 88
    .line 89
    const-string v0, "An operation is not implemented: b/138604541:  Add onFill() callback for toggle"

    .line 90
    .line 91
    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p1

    .line 95
    :cond_3
    new-instance p1, Lr1/f;

    .line 96
    .line 97
    const-string v0, "An operation is not implemented: b/138604541: Add onFill() callback for list"

    .line 98
    .line 99
    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p1

    .line 103
    :cond_4
    new-instance p1, Lr1/f;

    .line 104
    .line 105
    const-string v0, "An operation is not implemented: b/138604541: Add onFill() callback for date"

    .line 106
    .line 107
    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_5
    return-void
.end method

.method public final canScrollHorizontally(I)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-wide v1, p0, Lr0/w;->d:J

    .line 3
    .line 4
    iget-object v3, p0, Lr0/w;->p:Lr0/I;

    .line 5
    .line 6
    invoke-virtual {v3, v0, p1, v1, v2}, Lr0/I;->e(ZIJ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public final canScrollVertically(I)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-wide v1, p0, Lr0/w;->d:J

    .line 3
    .line 4
    iget-object v3, p0, Lr0/w;->p:Lr0/I;

    .line 5
    .line 6
    invoke-virtual {v3, v0, p1, v1, v2}, Lr0/I;->e(ZIJ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lr0/w;->n(Lq0/D;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0}, Lr0/w;->t(Z)V

    .line 16
    .line 17
    .line 18
    sget-object v1, LQ/p;->b:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter v1

    .line 21
    :try_start_0
    sget-object v2, LQ/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, LQ/c;

    .line 28
    .line 29
    iget-object v2, v2, LQ/d;->h:Lj/C;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2}, Lj/C;->h()Z

    .line 35
    .line 36
    .line 37
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    if-ne v2, v0, :cond_1

    .line 39
    .line 40
    move v2, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move v2, v3

    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :goto_0
    monitor-exit v1

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-static {}, LQ/p;->a()V

    .line 50
    .line 51
    .line 52
    :cond_2
    iput-boolean v0, p0, Lr0/w;->w:Z

    .line 53
    .line 54
    iget-object v0, p0, Lr0/w;->l:LZ/q;

    .line 55
    .line 56
    iget-object v1, v0, LZ/q;->a:LZ/c;

    .line 57
    .line 58
    iget-object v2, v1, LZ/c;->a:Landroid/graphics/Canvas;

    .line 59
    .line 60
    iput-object p1, v1, LZ/c;->a:Landroid/graphics/Canvas;

    .line 61
    .line 62
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    const/4 v5, 0x0

    .line 67
    invoke-virtual {v4, v1, v5}, Lq0/D;->j(LZ/p;Lc0/b;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, v0, LZ/q;->a:LZ/c;

    .line 71
    .line 72
    iput-object v2, v0, LZ/c;->a:Landroid/graphics/Canvas;

    .line 73
    .line 74
    iget-object v0, p0, Lr0/w;->u:Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_3

    .line 81
    .line 82
    iget-object v0, p0, Lr0/w;->u:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    move v1, v3

    .line 89
    :goto_1
    if-ge v1, v0, :cond_3

    .line 90
    .line 91
    iget-object v2, p0, Lr0/w;->u:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lq0/e0;

    .line 98
    .line 99
    invoke-interface {v2}, Lq0/e0;->g()V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v1, v1, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    sget-boolean v0, Lr0/Y0;->w:Z

    .line 106
    .line 107
    if-eqz v0, :cond_4

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    const/4 v1, 0x0

    .line 114
    invoke-virtual {p1, v1, v1, v1, v1}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 115
    .line 116
    .line 117
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 121
    .line 122
    .line 123
    :cond_4
    iget-object p1, p0, Lr0/w;->u:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 126
    .line 127
    .line 128
    iput-boolean v3, p0, Lr0/w;->w:Z

    .line 129
    .line 130
    iget-object p1, p0, Lr0/w;->v:Ljava/util/ArrayList;

    .line 131
    .line 132
    if-eqz p1, :cond_5

    .line 133
    .line 134
    iget-object v0, p0, Lr0/w;->u:Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 140
    .line 141
    .line 142
    :cond_5
    return-void

    .line 143
    :goto_2
    monitor-exit v1

    .line 144
    throw p1
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-boolean v1, p0, Lr0/w;->v0:Z

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/16 v3, 0x8

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lr0/w;->u0:LC/t;

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-ne v4, v3, :cond_0

    .line 19
    .line 20
    iput-boolean v2, p0, Lr0/w;->v0:Z

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v1}, LC/t;->run()V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v1, v3, :cond_35

    .line 31
    .line 32
    invoke-static {p1}, Lr0/w;->p(Landroid/view/MotionEvent;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_34

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    goto/16 :goto_1c

    .line 45
    .line 46
    :cond_2
    const/high16 v1, 0x400000

    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_32

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const/16 v3, 0x1a

    .line 63
    .line 64
    invoke-virtual {p1, v3}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 72
    .line 73
    if-lt v5, v3, :cond_3

    .line 74
    .line 75
    sget-object v4, LY0/v;->a:Ljava/lang/reflect/Method;

    .line 76
    .line 77
    invoke-static {v1}, LQ0/e;->d(Landroid/view/ViewConfiguration;)F

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-static {v1, v4}, LY0/v;->a(Landroid/view/ViewConfiguration;Landroid/content/Context;)F

    .line 82
    .line 83
    .line 84
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-lt v5, v3, :cond_4

    .line 89
    .line 90
    invoke-static {v1}, LQ0/e;->c(Landroid/view/ViewConfiguration;)F

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    invoke-static {v1, v4}, LY0/v;->a(Landroid/view/ViewConfiguration;Landroid/content/Context;)F

    .line 95
    .line 96
    .line 97
    :goto_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDeviceId()I

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Landroidx/compose/ui/focus/b;

    .line 108
    .line 109
    iget-object v1, p1, Landroidx/compose/ui/focus/b;->g:LX/f;

    .line 110
    .line 111
    invoke-virtual {v1}, LX/f;->a()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_31

    .line 116
    .line 117
    iget-object p1, p1, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 118
    .line 119
    invoke-static {p1}, LX/d;->g(LX/t;)LX/t;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const-string v1, "visitAncestors called on an unattached node"

    .line 124
    .line 125
    const/16 v3, 0x10

    .line 126
    .line 127
    const/4 v4, 0x0

    .line 128
    if-eqz p1, :cond_11

    .line 129
    .line 130
    iget-object v5, p1, LS/p;->d:LS/p;

    .line 131
    .line 132
    iget-boolean v6, v5, LS/p;->p:Z

    .line 133
    .line 134
    if-eqz v6, :cond_10

    .line 135
    .line 136
    invoke-static {p1}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    :goto_3
    if-eqz p1, :cond_f

    .line 141
    .line 142
    iget-object v6, p1, Lq0/D;->y:LG/t;

    .line 143
    .line 144
    iget-object v6, v6, LG/t;->f:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v6, LS/p;

    .line 147
    .line 148
    iget v6, v6, LS/p;->g:I

    .line 149
    .line 150
    and-int/lit16 v6, v6, 0x4000

    .line 151
    .line 152
    if-eqz v6, :cond_d

    .line 153
    .line 154
    :goto_4
    if-eqz v5, :cond_d

    .line 155
    .line 156
    iget v6, v5, LS/p;->f:I

    .line 157
    .line 158
    and-int/lit16 v6, v6, 0x4000

    .line 159
    .line 160
    if-eqz v6, :cond_c

    .line 161
    .line 162
    move-object v7, v4

    .line 163
    move-object v6, v5

    .line 164
    :goto_5
    if-eqz v6, :cond_c

    .line 165
    .line 166
    instance-of v8, v6, Lm0/a;

    .line 167
    .line 168
    if-eqz v8, :cond_5

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_5
    iget v8, v6, LS/p;->f:I

    .line 172
    .line 173
    and-int/lit16 v8, v8, 0x4000

    .line 174
    .line 175
    if-eqz v8, :cond_b

    .line 176
    .line 177
    instance-of v8, v6, Lq0/m;

    .line 178
    .line 179
    if-eqz v8, :cond_b

    .line 180
    .line 181
    move-object v8, v6

    .line 182
    check-cast v8, Lq0/m;

    .line 183
    .line 184
    iget-object v8, v8, Lq0/m;->r:LS/p;

    .line 185
    .line 186
    move v9, v2

    .line 187
    :goto_6
    if-eqz v8, :cond_a

    .line 188
    .line 189
    iget v10, v8, LS/p;->f:I

    .line 190
    .line 191
    and-int/lit16 v10, v10, 0x4000

    .line 192
    .line 193
    if-eqz v10, :cond_9

    .line 194
    .line 195
    add-int/2addr v9, v0

    .line 196
    if-ne v9, v0, :cond_6

    .line 197
    .line 198
    move-object v6, v8

    .line 199
    goto :goto_7

    .line 200
    :cond_6
    if-nez v7, :cond_7

    .line 201
    .line 202
    new-instance v7, LI/d;

    .line 203
    .line 204
    new-array v10, v3, [LS/p;

    .line 205
    .line 206
    invoke-direct {v7, v10}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_7
    if-eqz v6, :cond_8

    .line 210
    .line 211
    invoke-virtual {v7, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    move-object v6, v4

    .line 215
    :cond_8
    invoke-virtual {v7, v8}, LI/d;->b(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    :cond_9
    :goto_7
    iget-object v8, v8, LS/p;->i:LS/p;

    .line 219
    .line 220
    goto :goto_6

    .line 221
    :cond_a
    if-ne v9, v0, :cond_b

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_b
    invoke-static {v7}, Lq0/f;->f(LI/d;)LS/p;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    goto :goto_5

    .line 229
    :cond_c
    iget-object v5, v5, LS/p;->h:LS/p;

    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_d
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    if-eqz p1, :cond_e

    .line 237
    .line 238
    iget-object v5, p1, Lq0/D;->y:LG/t;

    .line 239
    .line 240
    if-eqz v5, :cond_e

    .line 241
    .line 242
    iget-object v5, v5, LG/t;->e:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v5, Lq0/n0;

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_e
    move-object v5, v4

    .line 248
    goto :goto_3

    .line 249
    :cond_f
    move-object v6, v4

    .line 250
    :goto_8
    check-cast v6, Lm0/a;

    .line 251
    .line 252
    goto :goto_9

    .line 253
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 254
    .line 255
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw p1

    .line 259
    :cond_11
    move-object v6, v4

    .line 260
    :goto_9
    if-eqz v6, :cond_36

    .line 261
    .line 262
    move-object p1, v6

    .line 263
    check-cast p1, LS/p;

    .line 264
    .line 265
    iget-object v5, p1, LS/p;->d:LS/p;

    .line 266
    .line 267
    iget-boolean v7, v5, LS/p;->p:Z

    .line 268
    .line 269
    if-eqz v7, :cond_30

    .line 270
    .line 271
    iget-object v1, v5, LS/p;->h:LS/p;

    .line 272
    .line 273
    invoke-static {v6}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    move-object v6, v4

    .line 278
    :goto_a
    if-eqz v5, :cond_1d

    .line 279
    .line 280
    iget-object v7, v5, Lq0/D;->y:LG/t;

    .line 281
    .line 282
    iget-object v7, v7, LG/t;->f:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v7, LS/p;

    .line 285
    .line 286
    iget v7, v7, LS/p;->g:I

    .line 287
    .line 288
    and-int/lit16 v7, v7, 0x4000

    .line 289
    .line 290
    if-eqz v7, :cond_1b

    .line 291
    .line 292
    :goto_b
    if-eqz v1, :cond_1b

    .line 293
    .line 294
    iget v7, v1, LS/p;->f:I

    .line 295
    .line 296
    and-int/lit16 v7, v7, 0x4000

    .line 297
    .line 298
    if-eqz v7, :cond_1a

    .line 299
    .line 300
    move-object v7, v1

    .line 301
    move-object v8, v4

    .line 302
    :goto_c
    if-eqz v7, :cond_1a

    .line 303
    .line 304
    instance-of v9, v7, Lm0/a;

    .line 305
    .line 306
    if-eqz v9, :cond_13

    .line 307
    .line 308
    if-nez v6, :cond_12

    .line 309
    .line 310
    new-instance v6, Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 313
    .line 314
    .line 315
    :cond_12
    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    goto :goto_f

    .line 319
    :cond_13
    iget v9, v7, LS/p;->f:I

    .line 320
    .line 321
    and-int/lit16 v9, v9, 0x4000

    .line 322
    .line 323
    if-eqz v9, :cond_19

    .line 324
    .line 325
    instance-of v9, v7, Lq0/m;

    .line 326
    .line 327
    if-eqz v9, :cond_19

    .line 328
    .line 329
    move-object v9, v7

    .line 330
    check-cast v9, Lq0/m;

    .line 331
    .line 332
    iget-object v9, v9, Lq0/m;->r:LS/p;

    .line 333
    .line 334
    move v10, v2

    .line 335
    :goto_d
    if-eqz v9, :cond_18

    .line 336
    .line 337
    iget v11, v9, LS/p;->f:I

    .line 338
    .line 339
    and-int/lit16 v11, v11, 0x4000

    .line 340
    .line 341
    if-eqz v11, :cond_17

    .line 342
    .line 343
    add-int/2addr v10, v0

    .line 344
    if-ne v10, v0, :cond_14

    .line 345
    .line 346
    move-object v7, v9

    .line 347
    goto :goto_e

    .line 348
    :cond_14
    if-nez v8, :cond_15

    .line 349
    .line 350
    new-instance v8, LI/d;

    .line 351
    .line 352
    new-array v11, v3, [LS/p;

    .line 353
    .line 354
    invoke-direct {v8, v11}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    :cond_15
    if-eqz v7, :cond_16

    .line 358
    .line 359
    invoke-virtual {v8, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    move-object v7, v4

    .line 363
    :cond_16
    invoke-virtual {v8, v9}, LI/d;->b(Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    :cond_17
    :goto_e
    iget-object v9, v9, LS/p;->i:LS/p;

    .line 367
    .line 368
    goto :goto_d

    .line 369
    :cond_18
    if-ne v10, v0, :cond_19

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_19
    :goto_f
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    goto :goto_c

    .line 377
    :cond_1a
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 378
    .line 379
    goto :goto_b

    .line 380
    :cond_1b
    invoke-virtual {v5}, Lq0/D;->s()Lq0/D;

    .line 381
    .line 382
    .line 383
    move-result-object v5

    .line 384
    if-eqz v5, :cond_1c

    .line 385
    .line 386
    iget-object v1, v5, Lq0/D;->y:LG/t;

    .line 387
    .line 388
    if-eqz v1, :cond_1c

    .line 389
    .line 390
    iget-object v1, v1, LG/t;->e:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v1, Lq0/n0;

    .line 393
    .line 394
    goto :goto_a

    .line 395
    :cond_1c
    move-object v1, v4

    .line 396
    goto :goto_a

    .line 397
    :cond_1d
    if-eqz v6, :cond_1f

    .line 398
    .line 399
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    add-int/lit8 v1, v1, -0x1

    .line 404
    .line 405
    if-ltz v1, :cond_1f

    .line 406
    .line 407
    :goto_10
    add-int/lit8 v5, v1, -0x1

    .line 408
    .line 409
    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    check-cast v1, Lm0/a;

    .line 414
    .line 415
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 416
    .line 417
    .line 418
    if-gez v5, :cond_1e

    .line 419
    .line 420
    goto :goto_11

    .line 421
    :cond_1e
    move v1, v5

    .line 422
    goto :goto_10

    .line 423
    :cond_1f
    :goto_11
    iget-object v1, p1, LS/p;->d:LS/p;

    .line 424
    .line 425
    move-object v5, v4

    .line 426
    :goto_12
    if-eqz v1, :cond_27

    .line 427
    .line 428
    instance-of v7, v1, Lm0/a;

    .line 429
    .line 430
    if-eqz v7, :cond_20

    .line 431
    .line 432
    check-cast v1, Lm0/a;

    .line 433
    .line 434
    goto :goto_15

    .line 435
    :cond_20
    iget v7, v1, LS/p;->f:I

    .line 436
    .line 437
    and-int/lit16 v7, v7, 0x4000

    .line 438
    .line 439
    if-eqz v7, :cond_26

    .line 440
    .line 441
    instance-of v7, v1, Lq0/m;

    .line 442
    .line 443
    if-eqz v7, :cond_26

    .line 444
    .line 445
    move-object v7, v1

    .line 446
    check-cast v7, Lq0/m;

    .line 447
    .line 448
    iget-object v7, v7, Lq0/m;->r:LS/p;

    .line 449
    .line 450
    move v8, v2

    .line 451
    :goto_13
    if-eqz v7, :cond_25

    .line 452
    .line 453
    iget v9, v7, LS/p;->f:I

    .line 454
    .line 455
    and-int/lit16 v9, v9, 0x4000

    .line 456
    .line 457
    if-eqz v9, :cond_24

    .line 458
    .line 459
    add-int/2addr v8, v0

    .line 460
    if-ne v8, v0, :cond_21

    .line 461
    .line 462
    move-object v1, v7

    .line 463
    goto :goto_14

    .line 464
    :cond_21
    if-nez v5, :cond_22

    .line 465
    .line 466
    new-instance v5, LI/d;

    .line 467
    .line 468
    new-array v9, v3, [LS/p;

    .line 469
    .line 470
    invoke-direct {v5, v9}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    :cond_22
    if-eqz v1, :cond_23

    .line 474
    .line 475
    invoke-virtual {v5, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 476
    .line 477
    .line 478
    move-object v1, v4

    .line 479
    :cond_23
    invoke-virtual {v5, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    :cond_24
    :goto_14
    iget-object v7, v7, LS/p;->i:LS/p;

    .line 483
    .line 484
    goto :goto_13

    .line 485
    :cond_25
    if-ne v8, v0, :cond_26

    .line 486
    .line 487
    goto :goto_12

    .line 488
    :cond_26
    :goto_15
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    goto :goto_12

    .line 493
    :cond_27
    iget-object p1, p1, LS/p;->d:LS/p;

    .line 494
    .line 495
    move-object v1, v4

    .line 496
    :goto_16
    if-eqz p1, :cond_2f

    .line 497
    .line 498
    instance-of v5, p1, Lm0/a;

    .line 499
    .line 500
    if-eqz v5, :cond_28

    .line 501
    .line 502
    check-cast p1, Lm0/a;

    .line 503
    .line 504
    goto :goto_19

    .line 505
    :cond_28
    iget v5, p1, LS/p;->f:I

    .line 506
    .line 507
    and-int/lit16 v5, v5, 0x4000

    .line 508
    .line 509
    if-eqz v5, :cond_2e

    .line 510
    .line 511
    instance-of v5, p1, Lq0/m;

    .line 512
    .line 513
    if-eqz v5, :cond_2e

    .line 514
    .line 515
    move-object v5, p1

    .line 516
    check-cast v5, Lq0/m;

    .line 517
    .line 518
    iget-object v5, v5, Lq0/m;->r:LS/p;

    .line 519
    .line 520
    move v7, v2

    .line 521
    :goto_17
    if-eqz v5, :cond_2d

    .line 522
    .line 523
    iget v8, v5, LS/p;->f:I

    .line 524
    .line 525
    and-int/lit16 v8, v8, 0x4000

    .line 526
    .line 527
    if-eqz v8, :cond_2c

    .line 528
    .line 529
    add-int/2addr v7, v0

    .line 530
    if-ne v7, v0, :cond_29

    .line 531
    .line 532
    move-object p1, v5

    .line 533
    goto :goto_18

    .line 534
    :cond_29
    if-nez v1, :cond_2a

    .line 535
    .line 536
    new-instance v1, LI/d;

    .line 537
    .line 538
    new-array v8, v3, [LS/p;

    .line 539
    .line 540
    invoke-direct {v1, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    :cond_2a
    if-eqz p1, :cond_2b

    .line 544
    .line 545
    invoke-virtual {v1, p1}, LI/d;->b(Ljava/lang/Object;)V

    .line 546
    .line 547
    .line 548
    move-object p1, v4

    .line 549
    :cond_2b
    invoke-virtual {v1, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    :cond_2c
    :goto_18
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 553
    .line 554
    goto :goto_17

    .line 555
    :cond_2d
    if-ne v7, v0, :cond_2e

    .line 556
    .line 557
    goto :goto_16

    .line 558
    :cond_2e
    :goto_19
    invoke-static {v1}, Lq0/f;->f(LI/d;)LS/p;

    .line 559
    .line 560
    .line 561
    move-result-object p1

    .line 562
    goto :goto_16

    .line 563
    :cond_2f
    if-eqz v6, :cond_36

    .line 564
    .line 565
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 566
    .line 567
    .line 568
    move-result p1

    .line 569
    move v1, v2

    .line 570
    :goto_1a
    if-ge v1, p1, :cond_36

    .line 571
    .line 572
    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v3

    .line 576
    check-cast v3, Lm0/a;

    .line 577
    .line 578
    iget-object v3, v3, Lm0/a;->q:Lr0/n;

    .line 579
    .line 580
    add-int/2addr v1, v0

    .line 581
    goto :goto_1a

    .line 582
    :cond_30
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 583
    .line 584
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    throw p1

    .line 588
    :cond_31
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 589
    .line 590
    const-string v0, "Dispatching rotary event while focus system is invalidated."

    .line 591
    .line 592
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    throw p1

    .line 596
    :cond_32
    invoke-virtual {p0, p1}, Lr0/w;->m(Landroid/view/MotionEvent;)I

    .line 597
    .line 598
    .line 599
    move-result p1

    .line 600
    and-int/2addr p1, v0

    .line 601
    if-eqz p1, :cond_33

    .line 602
    .line 603
    goto :goto_1b

    .line 604
    :cond_33
    move v0, v2

    .line 605
    :goto_1b
    move v2, v0

    .line 606
    goto :goto_1d

    .line 607
    :cond_34
    :goto_1c
    invoke-super {p0, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    goto :goto_1d

    .line 612
    :cond_35
    invoke-super {p0, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 613
    .line 614
    .line 615
    move-result v2

    .line 616
    :cond_36
    :goto_1d
    return v2
.end method

.method public final dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    iget-boolean v3, v0, Lr0/w;->v0:Z

    .line 7
    .line 8
    iget-object v4, v0, Lr0/w;->u0:LC/t;

    .line 9
    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v4}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {v4}, LC/t;->run()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-static/range {p1 .. p1}, Lr0/w;->p(Landroid/view/MotionEvent;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v5, 0x0

    .line 23
    if-nez v3, :cond_12

    .line 24
    .line 25
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto/16 :goto_6

    .line 32
    .line 33
    :cond_1
    iget-object v3, v0, Lr0/w;->p:Lr0/I;

    .line 34
    .line 35
    iget-object v6, v3, Lr0/I;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 36
    .line 37
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    const/4 v8, 0x1

    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_2

    .line 49
    .line 50
    move v6, v8

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    move v6, v5

    .line 53
    :goto_0
    const/16 v7, 0xa

    .line 54
    .line 55
    const/4 v9, 0x7

    .line 56
    if-nez v6, :cond_3

    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    const/16 v10, 0x100

    .line 65
    .line 66
    const/16 v11, 0xc

    .line 67
    .line 68
    const/4 v12, 0x0

    .line 69
    const/16 v13, 0x80

    .line 70
    .line 71
    iget-object v14, v3, Lr0/I;->d:Lr0/w;

    .line 72
    .line 73
    const/high16 v15, -0x80000000

    .line 74
    .line 75
    if-eq v6, v9, :cond_7

    .line 76
    .line 77
    const/16 v9, 0x9

    .line 78
    .line 79
    if-eq v6, v9, :cond_7

    .line 80
    .line 81
    if-eq v6, v7, :cond_4

    .line 82
    .line 83
    goto/16 :goto_4

    .line 84
    .line 85
    :cond_4
    iget v2, v3, Lr0/I;->e:I

    .line 86
    .line 87
    if-eq v2, v15, :cond_6

    .line 88
    .line 89
    if-ne v2, v15, :cond_5

    .line 90
    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_5
    iput v15, v3, Lr0/I;->e:I

    .line 94
    .line 95
    invoke-static {v3, v15, v13, v12, v11}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 96
    .line 97
    .line 98
    invoke-static {v3, v2, v10, v12, v11}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_4

    .line 102
    .line 103
    :cond_6
    invoke-virtual {v14}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v2, v1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 108
    .line 109
    .line 110
    goto/16 :goto_4

    .line 111
    .line 112
    :cond_7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 117
    .line 118
    .line 119
    move-result v9

    .line 120
    invoke-virtual {v14, v8}, Lr0/w;->t(Z)V

    .line 121
    .line 122
    .line 123
    new-instance v15, Lq0/r;

    .line 124
    .line 125
    invoke-direct {v15}, Lq0/r;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v14}, Lr0/w;->getRoot()Lq0/D;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-static {v6, v9}, LY/d;->z(FF)J

    .line 133
    .line 134
    .line 135
    move-result-wide v10

    .line 136
    iget-object v6, v7, Lq0/D;->y:LG/t;

    .line 137
    .line 138
    iget-object v7, v6, LG/t;->d:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v7, Lq0/Z;

    .line 141
    .line 142
    sget-object v9, Lq0/Z;->H:LZ/L;

    .line 143
    .line 144
    invoke-virtual {v7, v10, v11, v8}, Lq0/Z;->F0(JZ)J

    .line 145
    .line 146
    .line 147
    move-result-wide v18

    .line 148
    iget-object v6, v6, LG/t;->d:Ljava/lang/Object;

    .line 149
    .line 150
    move-object/from16 v16, v6

    .line 151
    .line 152
    check-cast v16, Lq0/Z;

    .line 153
    .line 154
    sget-object v17, Lq0/Z;->L:Lq0/d;

    .line 155
    .line 156
    const/16 v21, 0x1

    .line 157
    .line 158
    const/16 v22, 0x1

    .line 159
    .line 160
    move-object/from16 v20, v15

    .line 161
    .line 162
    invoke-virtual/range {v16 .. v22}, Lq0/Z;->M0(Lq0/d;JLq0/r;ZZ)V

    .line 163
    .line 164
    .line 165
    invoke-static {v15}, Ls1/m;->G(Ljava/util/List;)I

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    :goto_1
    if-ge v2, v6, :cond_b

    .line 170
    .line 171
    iget-object v7, v15, Lq0/r;->d:[Ljava/lang/Object;

    .line 172
    .line 173
    aget-object v7, v7, v6

    .line 174
    .line 175
    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"

    .line 176
    .line 177
    invoke-static {v7, v9}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    check-cast v7, LS/p;

    .line 181
    .line 182
    invoke-static {v7}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    invoke-virtual {v14}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    invoke-virtual {v9}, Lr0/g0;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    invoke-virtual {v9, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    if-nez v9, :cond_a

    .line 199
    .line 200
    iget-object v9, v7, Lq0/D;->y:LG/t;

    .line 201
    .line 202
    const/16 v10, 0x8

    .line 203
    .line 204
    invoke-virtual {v9, v10}, LG/t;->f(I)Z

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    if-nez v9, :cond_8

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_8
    iget v9, v7, Lq0/D;->e:I

    .line 212
    .line 213
    invoke-virtual {v3, v9}, Lr0/I;->w(I)I

    .line 214
    .line 215
    .line 216
    move-result v9

    .line 217
    invoke-static {v7, v5}, LY/h;->c(Lq0/D;Z)Lx0/m;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    invoke-static {v7}, Lr0/Q;->i(Lx0/m;)Z

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-nez v7, :cond_9

    .line 226
    .line 227
    :goto_2
    add-int/2addr v6, v2

    .line 228
    goto :goto_1

    .line 229
    :cond_9
    move v15, v9

    .line 230
    goto :goto_3

    .line 231
    :cond_a
    new-instance v1, Ljava/lang/ClassCastException;

    .line 232
    .line 233
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 234
    .line 235
    .line 236
    throw v1

    .line 237
    :cond_b
    const/high16 v15, -0x80000000

    .line 238
    .line 239
    :goto_3
    invoke-virtual {v14}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v2, v1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 244
    .line 245
    .line 246
    iget v2, v3, Lr0/I;->e:I

    .line 247
    .line 248
    if-ne v2, v15, :cond_c

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_c
    iput v15, v3, Lr0/I;->e:I

    .line 252
    .line 253
    const/16 v6, 0xc

    .line 254
    .line 255
    invoke-static {v3, v15, v13, v12, v6}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 256
    .line 257
    .line 258
    const/16 v7, 0x100

    .line 259
    .line 260
    invoke-static {v3, v2, v7, v12, v6}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 261
    .line 262
    .line 263
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    const/4 v3, 0x7

    .line 268
    if-eq v2, v3, :cond_10

    .line 269
    .line 270
    const/16 v3, 0xa

    .line 271
    .line 272
    if-eq v2, v3, :cond_d

    .line 273
    .line 274
    goto :goto_5

    .line 275
    :cond_d
    invoke-virtual/range {p0 .. p1}, Lr0/w;->q(Landroid/view/MotionEvent;)Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-eqz v2, :cond_11

    .line 280
    .line 281
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    const/4 v3, 0x3

    .line 286
    if-ne v2, v3, :cond_e

    .line 287
    .line 288
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getButtonState()I

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_e

    .line 293
    .line 294
    return v5

    .line 295
    :cond_e
    iget-object v2, v0, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 296
    .line 297
    if-eqz v2, :cond_f

    .line 298
    .line 299
    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    .line 300
    .line 301
    .line 302
    :cond_f
    invoke-static/range {p1 .. p1}, Landroid/view/MotionEvent;->obtainNoHistory(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    iput-object v1, v0, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 307
    .line 308
    iput-boolean v8, v0, Lr0/w;->v0:Z

    .line 309
    .line 310
    const-wide/16 v1, 0x8

    .line 311
    .line 312
    invoke-virtual {v0, v4, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 313
    .line 314
    .line 315
    return v5

    .line 316
    :cond_10
    invoke-virtual/range {p0 .. p1}, Lr0/w;->r(Landroid/view/MotionEvent;)Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-nez v2, :cond_11

    .line 321
    .line 322
    return v5

    .line 323
    :cond_11
    :goto_5
    invoke-virtual/range {p0 .. p1}, Lr0/w;->m(Landroid/view/MotionEvent;)I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    and-int/2addr v1, v8

    .line 328
    if-eqz v1, :cond_12

    .line 329
    .line 330
    move v5, v8

    .line 331
    :cond_12
    :goto_6
    return v5
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getMetaState()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lr0/w;->k:Lr0/d1;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v1, Lk0/v;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Lk0/v;-><init>(I)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lr0/d1;->b:LG/j0;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, LX/g;->f:LX/g;

    .line 31
    .line 32
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 33
    .line 34
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/focus/b;->b(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p1, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, LA/g0;

    .line 56
    .line 57
    const/16 v2, 0x8

    .line 58
    .line 59
    invoke-direct {v1, p0, v2, p1}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 63
    .line 64
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/focus/b;->b(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    :goto_1
    return p1
.end method

.method public final dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_b

    .line 6
    .line 7
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 12
    .line 13
    iget-object v1, v0, Landroidx/compose/ui/focus/b;->g:LX/f;

    .line 14
    .line 15
    invoke-virtual {v1}, LX/f;->a()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const-string v0, "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated."

    .line 22
    .line 23
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :cond_0
    iget-object v0, v0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 31
    .line 32
    invoke-static {v0}, LX/d;->g(LX/t;)LX/t;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_b

    .line 37
    .line 38
    iget-object v1, v0, LS/p;->d:LS/p;

    .line 39
    .line 40
    iget-boolean v2, v1, LS/p;->p:Z

    .line 41
    .line 42
    if-eqz v2, :cond_a

    .line 43
    .line 44
    invoke-static {v0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :goto_0
    if-eqz v0, :cond_b

    .line 49
    .line 50
    iget-object v2, v0, Lq0/D;->y:LG/t;

    .line 51
    .line 52
    iget-object v2, v2, LG/t;->f:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, LS/p;

    .line 55
    .line 56
    iget v2, v2, LS/p;->g:I

    .line 57
    .line 58
    const/high16 v3, 0x20000

    .line 59
    .line 60
    and-int/2addr v2, v3

    .line 61
    const/4 v4, 0x0

    .line 62
    if-eqz v2, :cond_8

    .line 63
    .line 64
    :goto_1
    if-eqz v1, :cond_8

    .line 65
    .line 66
    iget v2, v1, LS/p;->f:I

    .line 67
    .line 68
    and-int/2addr v2, v3

    .line 69
    if-eqz v2, :cond_7

    .line 70
    .line 71
    move-object v2, v1

    .line 72
    move-object v5, v4

    .line 73
    :goto_2
    if-eqz v2, :cond_7

    .line 74
    .line 75
    iget v6, v2, LS/p;->f:I

    .line 76
    .line 77
    and-int/2addr v6, v3

    .line 78
    if-eqz v6, :cond_6

    .line 79
    .line 80
    instance-of v6, v2, Lq0/m;

    .line 81
    .line 82
    if-eqz v6, :cond_6

    .line 83
    .line 84
    move-object v6, v2

    .line 85
    check-cast v6, Lq0/m;

    .line 86
    .line 87
    iget-object v6, v6, Lq0/m;->r:LS/p;

    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    :goto_3
    const/4 v8, 0x1

    .line 91
    if-eqz v6, :cond_5

    .line 92
    .line 93
    iget v9, v6, LS/p;->f:I

    .line 94
    .line 95
    and-int/2addr v9, v3

    .line 96
    if-eqz v9, :cond_4

    .line 97
    .line 98
    add-int/lit8 v7, v7, 0x1

    .line 99
    .line 100
    if-ne v7, v8, :cond_1

    .line 101
    .line 102
    move-object v2, v6

    .line 103
    goto :goto_4

    .line 104
    :cond_1
    if-nez v5, :cond_2

    .line 105
    .line 106
    new-instance v5, LI/d;

    .line 107
    .line 108
    const/16 v8, 0x10

    .line 109
    .line 110
    new-array v8, v8, [LS/p;

    .line 111
    .line 112
    invoke-direct {v5, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    if-eqz v2, :cond_3

    .line 116
    .line 117
    invoke-virtual {v5, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    move-object v2, v4

    .line 121
    :cond_3
    invoke-virtual {v5, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    :goto_4
    iget-object v6, v6, LS/p;->i:LS/p;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_5
    if-ne v7, v8, :cond_6

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    goto :goto_2

    .line 135
    :cond_7
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_8
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-eqz v0, :cond_9

    .line 143
    .line 144
    iget-object v1, v0, Lq0/D;->y:LG/t;

    .line 145
    .line 146
    if-eqz v1, :cond_9

    .line 147
    .line 148
    iget-object v1, v1, LG/t;->e:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v1, Lq0/n0;

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_9
    move-object v1, v4

    .line 154
    goto :goto_0

    .line 155
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 156
    .line 157
    const-string v0, "visitAncestors called on an unattached node"

    .line 158
    .line 159
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1

    .line 163
    :cond_b
    :goto_5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    return p1
.end method

.method public final dispatchProvideStructure(Landroid/view/ViewStructure;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lr0/J;->a:Lr0/J;

    .line 8
    .line 9
    invoke-virtual {p0}, Lr0/w;->getView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, p1, v1}, Lr0/J;->a(Landroid/view/ViewStructure;Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchProvideStructure(Landroid/view/ViewStructure;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lr0/w;->v0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lr0/w;->u0:LC/t;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 12
    .line 13
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getSource()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-ne v3, v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eq v2, v3, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iput-boolean v1, p0, Lr0/w;->v0:Z

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    invoke-virtual {v0}, LC/t;->run()V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_1
    invoke-static {p1}, Lr0/w;->p(Landroid/view/MotionEvent;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_6

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    const/4 v2, 0x2

    .line 67
    if-ne v0, v2, :cond_4

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lr0/w;->r(Landroid/view/MotionEvent;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_4

    .line 74
    .line 75
    return v1

    .line 76
    :cond_4
    invoke-virtual {p0, p1}, Lr0/w;->m(Landroid/view/MotionEvent;)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    and-int/lit8 v0, p1, 0x2

    .line 81
    .line 82
    const/4 v2, 0x1

    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 90
    .line 91
    .line 92
    :cond_5
    and-int/2addr p1, v2

    .line 93
    if-eqz p1, :cond_6

    .line 94
    .line 95
    move v1, v2

    .line 96
    :cond_6
    :goto_2
    return v1
.end method

.method public final findViewByAccessibilityIdTraversal(I)Landroid/view/View;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    .line 4
    const/16 v2, 0x1d

    .line 5
    .line 6
    if-lt v1, v2, :cond_0

    .line 7
    .line 8
    const-class v1, Landroid/view/View;

    .line 9
    .line 10
    const-string v2, "findViewByAccessibilityIdTraversal"

    .line 11
    .line 12
    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 13
    .line 14
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v1, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    instance-of v1, p1, Landroid/view/View;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    check-cast p1, Landroid/view/View;

    .line 43
    .line 44
    move-object v0, p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-static {p0, p1}, Lr0/w;->k(Landroid/view/View;I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    :catch_0
    :cond_1
    :goto_0
    return-object v0
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {p1}, LX/d;->d(Landroid/view/View;)LY/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p2}, LX/d;->K(I)LX/b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v1, v1, LX/b;->a:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x6

    .line 17
    :goto_0
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lr0/n;->g:Lr0/n;

    .line 22
    .line 23
    check-cast v2, Landroidx/compose/ui/focus/b;

    .line 24
    .line 25
    invoke-virtual {v2, v1, v0, v3}, Landroidx/compose/ui/focus/b;->c(ILY/e;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-static {v0, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public bridge synthetic getAccessibilityManager()Lr0/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr0/w;->getAccessibilityManager()Lr0/g;

    move-result-object v0

    return-object v0
.end method

.method public getAccessibilityManager()Lr0/g;
    .locals 1

    .line 2
    iget-object v0, p0, Lr0/w;->r:Lr0/g;

    return-object v0
.end method

.method public final getAndroidViewsHandler$ui_release()Lr0/g0;
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/w;->F:Lr0/g0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lr0/g0;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lr0/g0;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lr0/w;->F:Lr0/g0;

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-virtual {p0, v0, v1}, Lr0/w;->addView(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lr0/w;->F:Lr0/g0;

    .line 24
    .line 25
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public getAutofill()LT/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->A:LT/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAutofillTree()LT/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->t:LT/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClipboardManager()Lr0/h;
    .locals 1

    .line 2
    iget-object v0, p0, Lr0/w;->C:Lr0/h;

    return-object v0
.end method

.method public bridge synthetic getClipboardManager()Lr0/j0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr0/w;->getClipboardManager()Lr0/h;

    move-result-object v0

    return-object v0
.end method

.method public final getConfigurationChangeObserver()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/content/res/Configuration;",
            "Lr1/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr0/w;->z:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getContentCaptureManager$ui_release()LU/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->q:LU/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCoroutineContext()Lv1/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->i:Lv1/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDensity()LL0/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->g:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL0/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public getDragAndDropManager()LV/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->j:Lr0/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFocusOwner()LX/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->h:Landroidx/compose/ui/focus/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getFocusedRect(Landroid/graphics/Rect;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr0/w;->x()LY/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, v0, LY/e;->a:F

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput v1, p1, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    iget v1, v0, LY/e;->b:F

    .line 16
    .line 17
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iput v1, p1, Landroid/graphics/Rect;->top:I

    .line 22
    .line 23
    iget v1, v0, LY/e;->c:F

    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iput v1, p1, Landroid/graphics/Rect;->right:I

    .line 30
    .line 31
    iget v0, v0, LY/e;->d:F

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 38
    .line 39
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    :goto_0
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-super {p0, p1}, Landroid/view/View;->getFocusedRect(Landroid/graphics/Rect;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public getFontFamilyResolver()LE0/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->i0:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE0/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public getFontLoader()LE0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->h0:Lr0/w0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGraphicsContext()LZ/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->s:LZ/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHapticFeedBack()Lg0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->l0:Lg0/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasPendingMeasureOrLayout()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/Q;->b:Ly/s;

    .line 4
    .line 5
    invoke-virtual {v0}, Ly/s;->v()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getInputModeManager()Lh0/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->m0:Lh0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getLastMatrixRecalculationAnimationTime$ui_release()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lr0/w;->Q:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLayoutDirection()LL0/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->k0:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL0/k;

    .line 8
    .line 9
    return-object v0
.end method

.method public getMeasureIteration()J
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    iget-boolean v1, v0, Lq0/Q;->c:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-wide v0, v0, Lq0/Q;->g:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-string v0, "measureIteration should be only used during the measure/layout pass"

    .line 11
    .line 12
    invoke-static {v0}, LY/h;->H(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    throw v0
.end method

.method public getModifierLocalManager()Lp0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->n0:Lp0/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlacementScope()Lo0/L;
    .locals 2

    .line 1
    sget v0, Lo0/O;->b:I

    .line 2
    .line 3
    new-instance v0, Lo0/B;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {v0, v1, p0}, Lo0/B;-><init>(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public getPointerIconService()Lk0/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->A0:Lr0/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRoot()Lq0/D;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->m:Lq0/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootForTest()Lq0/l0;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->n:Lr0/w;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getScrollCaptureInProgress$ui_release()Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lr0/w;->z0:Lw0/k;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lw0/k;->a:LG/j0;

    .line 13
    .line 14
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :cond_0
    return v2
.end method

.method public getSemanticsOwner()Lx0/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->o:Lx0/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSharedDrawScope()Lq0/F;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->f:Lq0/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShowLayoutBounds()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr0/w;->E:Z

    .line 2
    .line 3
    return v0
.end method

.method public getSnapshotObserver()Lq0/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->D:Lq0/h0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSoftwareKeyboardController()Lr0/S0;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->g0:Lr0/n0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTextInputService()LF0/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->e0:LF0/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTextToolbar()Lr0/T0;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->o0:Lr0/Y;

    .line 2
    .line 3
    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getViewConfiguration()Lr0/W0;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->K:Lr0/e0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getViewTreeOwners()Lr0/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->V:LG/F;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/F;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lr0/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public getWindowInfo()Lr0/c1;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->k:Lr0/d1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l(Lq0/D;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lq0/Q;->f(Lq0/D;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m(Landroid/view/MotionEvent;)I
    .locals 16

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v1, v7, Lr0/w;->O:[F

    .line 6
    .line 7
    iget-object v2, v7, Lr0/w;->t0:Lp1/i;

    .line 8
    .line 9
    invoke-virtual {v7, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    :try_start_0
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    iput-wide v2, v7, Lr0/w;->Q:J

    .line 18
    .line 19
    iget-object v2, v7, Lr0/w;->x0:Lr0/h0;

    .line 20
    .line 21
    invoke-interface {v2, v7, v1}, Lr0/h0;->c(Landroid/view/View;[F)V

    .line 22
    .line 23
    .line 24
    iget-object v2, v7, Lr0/w;->P:[F

    .line 25
    .line 26
    invoke-static {v1, v2}, Lr0/Q;->h([F[F)Z

    .line 27
    .line 28
    .line 29
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-static {v2, v3}, LY/d;->z(FF)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    invoke-static {v2, v3, v1}, LZ/D;->b(J[F)J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    sub-float/2addr v3, v4

    .line 54
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    invoke-static {v1, v2}, LY/c;->e(J)F

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    sub-float/2addr v4, v1

    .line 63
    invoke-static {v3, v4}, LY/d;->z(FF)J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    iput-wide v1, v7, Lr0/w;->S:J

    .line 68
    .line 69
    const/4 v9, 0x1

    .line 70
    iput-boolean v9, v7, Lr0/w;->R:Z

    .line 71
    .line 72
    invoke-virtual {v7, v8}, Lr0/w;->t(Z)V

    .line 73
    .line 74
    .line 75
    const-string v1, "AndroidOwner:onTouch"

    .line 76
    .line 77
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 78
    .line 79
    .line 80
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    iget-object v11, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 85
    .line 86
    const/4 v12, 0x3

    .line 87
    if-eqz v11, :cond_0

    .line 88
    .line 89
    invoke-virtual {v11, v8}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 90
    .line 91
    .line 92
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    if-ne v1, v12, :cond_0

    .line 94
    .line 95
    move v13, v9

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    move v13, v8

    .line 98
    goto :goto_0

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto/16 :goto_d

    .line 101
    .line 102
    :goto_0
    const/16 v14, 0xa

    .line 103
    .line 104
    iget-object v15, v7, Lr0/w;->y:LC/F;

    .line 105
    .line 106
    if-eqz v11, :cond_5

    .line 107
    .line 108
    :try_start_2
    invoke-virtual {v11}, Landroid/view/MotionEvent;->getSource()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getSource()I

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-ne v1, v2, :cond_2

    .line 117
    .line 118
    invoke-virtual {v11, v8}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-virtual {v0, v8}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-eq v1, v2, :cond_1

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_1
    move v1, v8

    .line 130
    goto :goto_2

    .line 131
    :cond_2
    :goto_1
    move v1, v9

    .line 132
    :goto_2
    if-eqz v1, :cond_5

    .line 133
    .line 134
    invoke-virtual {v11}, Landroid/view/MotionEvent;->getButtonState()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_3

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_3
    invoke-virtual {v11}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_4

    .line 146
    .line 147
    const/4 v2, 0x2

    .line 148
    if-eq v1, v2, :cond_4

    .line 149
    .line 150
    const/4 v2, 0x6

    .line 151
    if-eq v1, v2, :cond_4

    .line 152
    .line 153
    invoke-virtual {v11}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eq v1, v14, :cond_5

    .line 158
    .line 159
    if-eqz v13, :cond_5

    .line 160
    .line 161
    invoke-virtual {v11}, Landroid/view/MotionEvent;->getEventTime()J

    .line 162
    .line 163
    .line 164
    move-result-wide v4

    .line 165
    const/4 v6, 0x1

    .line 166
    const/16 v3, 0xa

    .line 167
    .line 168
    move-object/from16 v1, p0

    .line 169
    .line 170
    move-object v2, v11

    .line 171
    invoke-virtual/range {v1 .. v6}, Lr0/w;->H(Landroid/view/MotionEvent;IJZ)V

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_4
    :goto_3
    invoke-virtual {v15}, LC/F;->d()V

    .line 176
    .line 177
    .line 178
    :cond_5
    :goto_4
    invoke-virtual {v0, v8}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-ne v1, v12, :cond_6

    .line 183
    .line 184
    move v1, v9

    .line 185
    goto :goto_5

    .line 186
    :cond_6
    move v1, v8

    .line 187
    :goto_5
    const/16 v6, 0x9

    .line 188
    .line 189
    if-nez v13, :cond_7

    .line 190
    .line 191
    if-eqz v1, :cond_7

    .line 192
    .line 193
    if-eq v10, v12, :cond_7

    .line 194
    .line 195
    if-eq v10, v6, :cond_7

    .line 196
    .line 197
    invoke-virtual/range {p0 .. p1}, Lr0/w;->q(Landroid/view/MotionEvent;)Z

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-eqz v1, :cond_7

    .line 202
    .line 203
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 204
    .line 205
    .line 206
    move-result-wide v4

    .line 207
    const/4 v10, 0x1

    .line 208
    const/16 v3, 0x9

    .line 209
    .line 210
    move-object/from16 v1, p0

    .line 211
    .line 212
    move-object/from16 v2, p1

    .line 213
    .line 214
    move v12, v6

    .line 215
    move v6, v10

    .line 216
    invoke-virtual/range {v1 .. v6}, Lr0/w;->H(Landroid/view/MotionEvent;IJZ)V

    .line 217
    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_7
    move v12, v6

    .line 221
    :goto_6
    if-eqz v11, :cond_8

    .line 222
    .line 223
    invoke-virtual {v11}, Landroid/view/MotionEvent;->recycle()V

    .line 224
    .line 225
    .line 226
    :cond_8
    iget-object v1, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 227
    .line 228
    if-eqz v1, :cond_12

    .line 229
    .line 230
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-ne v1, v14, :cond_12

    .line 235
    .line 236
    iget-object v1, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 237
    .line 238
    if-eqz v1, :cond_9

    .line 239
    .line 240
    invoke-virtual {v1, v8}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    goto :goto_7

    .line 245
    :cond_9
    const/4 v1, -0x1

    .line 246
    :goto_7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 247
    .line 248
    .line 249
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 250
    iget-object v3, v7, Lr0/w;->x:Lk0/e;

    .line 251
    .line 252
    if-ne v2, v12, :cond_a

    .line 253
    .line 254
    :try_start_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-nez v2, :cond_a

    .line 259
    .line 260
    if-ltz v1, :cond_12

    .line 261
    .line 262
    iget-object v2, v3, Lk0/e;->c:Landroid/util/SparseBooleanArray;

    .line 263
    .line 264
    invoke-virtual {v2, v1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 265
    .line 266
    .line 267
    iget-object v2, v3, Lk0/e;->b:Landroid/util/SparseLongArray;

    .line 268
    .line 269
    invoke-virtual {v2, v1}, Landroid/util/SparseLongArray;->delete(I)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_c

    .line 273
    .line 274
    :cond_a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-nez v2, :cond_12

    .line 279
    .line 280
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    if-nez v2, :cond_12

    .line 285
    .line 286
    iget-object v2, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 287
    .line 288
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 289
    .line 290
    if-eqz v2, :cond_b

    .line 291
    .line 292
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getX()F

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    goto :goto_8

    .line 297
    :cond_b
    move v2, v4

    .line 298
    :goto_8
    iget-object v5, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 299
    .line 300
    if-eqz v5, :cond_c

    .line 301
    .line 302
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getY()F

    .line 303
    .line 304
    .line 305
    move-result v4

    .line 306
    :cond_c
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 311
    .line 312
    .line 313
    move-result v6

    .line 314
    cmpg-float v2, v2, v5

    .line 315
    .line 316
    if-nez v2, :cond_d

    .line 317
    .line 318
    cmpg-float v2, v4, v6

    .line 319
    .line 320
    if-nez v2, :cond_d

    .line 321
    .line 322
    move v2, v8

    .line 323
    goto :goto_9

    .line 324
    :cond_d
    move v2, v9

    .line 325
    :goto_9
    iget-object v4, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 326
    .line 327
    if-eqz v4, :cond_e

    .line 328
    .line 329
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getEventTime()J

    .line 330
    .line 331
    .line 332
    move-result-wide v4

    .line 333
    goto :goto_a

    .line 334
    :cond_e
    const-wide/16 v4, -0x1

    .line 335
    .line 336
    :goto_a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 337
    .line 338
    .line 339
    move-result-wide v10

    .line 340
    cmp-long v4, v4, v10

    .line 341
    .line 342
    if-eqz v4, :cond_f

    .line 343
    .line 344
    goto :goto_b

    .line 345
    :cond_f
    move v9, v8

    .line 346
    :goto_b
    if-nez v2, :cond_10

    .line 347
    .line 348
    if-eqz v9, :cond_12

    .line 349
    .line 350
    :cond_10
    if-ltz v1, :cond_11

    .line 351
    .line 352
    iget-object v2, v3, Lk0/e;->c:Landroid/util/SparseBooleanArray;

    .line 353
    .line 354
    invoke-virtual {v2, v1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 355
    .line 356
    .line 357
    iget-object v2, v3, Lk0/e;->b:Landroid/util/SparseLongArray;

    .line 358
    .line 359
    invoke-virtual {v2, v1}, Landroid/util/SparseLongArray;->delete(I)V

    .line 360
    .line 361
    .line 362
    :cond_11
    iget-object v1, v15, LC/F;->c:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v1, LF0/n;

    .line 365
    .line 366
    iget-object v1, v1, LF0/n;->a:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast v1, Lk0/h;

    .line 369
    .line 370
    iget-object v1, v1, Lk0/h;->a:LI/d;

    .line 371
    .line 372
    invoke-virtual {v1}, LI/d;->g()V

    .line 373
    .line 374
    .line 375
    :cond_12
    :goto_c
    invoke-static/range {p1 .. p1}, Landroid/view/MotionEvent;->obtainNoHistory(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    iput-object v1, v7, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 380
    .line 381
    invoke-virtual/range {p0 .. p1}, Lr0/w;->G(Landroid/view/MotionEvent;)I

    .line 382
    .line 383
    .line 384
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 385
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 386
    .line 387
    .line 388
    iput-boolean v8, v7, Lr0/w;->R:Z

    .line 389
    .line 390
    return v0

    .line 391
    :catchall_1
    move-exception v0

    .line 392
    goto :goto_e

    .line 393
    :goto_d
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 394
    .line 395
    .line 396
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 397
    :goto_e
    iput-boolean v8, v7, Lr0/w;->R:Z

    .line 398
    .line 399
    throw v0
.end method

.method public final o(Lq0/D;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1}, Lq0/Q;->p(Lq0/D;Z)Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lq0/D;->v()LI/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget v0, p1, LI/d;->f:I

    .line 12
    .line 13
    if-lez v0, :cond_1

    .line 14
    .line 15
    iget-object p1, p1, LI/d;->d:[Ljava/lang/Object;

    .line 16
    .line 17
    :cond_0
    aget-object v2, p1, v1

    .line 18
    .line 19
    check-cast v2, Lq0/D;

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lr0/w;->o(Lq0/D;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    if-lt v1, v0, :cond_0

    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lr0/w;->k:Lr0/d1;

    .line 13
    .line 14
    iget-object v1, v1, Lr0/d1;->a:LG/j0;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lr0/w;->o(Lq0/D;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lr0/w;->n(Lq0/D;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v0, v0, Lq0/h0;->a:LQ/v;

    .line 38
    .line 39
    invoke-virtual {v0}, LQ/v;->d()V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lr0/w;->h()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    iget-object v0, p0, Lr0/w;->A:LT/a;

    .line 49
    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    sget-object v1, LT/e;->a:LT/e;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, LT/e;->a(LT/a;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/J;->d(Landroid/view/View;)Landroidx/lifecycle/u;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p0}, LY/h;->t(Landroid/view/View;)Lk1/g;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p0}, Lr0/w;->getViewTreeOwners()Lr0/l;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const/4 v3, 0x0

    .line 70
    if-eqz v2, :cond_1

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    iget-object v4, v2, Lr0/l;->a:Landroidx/lifecycle/u;

    .line 77
    .line 78
    if-ne v0, v4, :cond_1

    .line 79
    .line 80
    if-eq v1, v4, :cond_4

    .line 81
    .line 82
    :cond_1
    if-eqz v0, :cond_a

    .line 83
    .line 84
    if-eqz v1, :cond_9

    .line 85
    .line 86
    if-eqz v2, :cond_2

    .line 87
    .line 88
    iget-object v2, v2, Lr0/l;->a:Landroidx/lifecycle/u;

    .line 89
    .line 90
    invoke-interface {v2}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    if-eqz v2, :cond_2

    .line 95
    .line 96
    invoke-virtual {v2, p0}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-interface {v0}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2, p0}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/t;)V

    .line 104
    .line 105
    .line 106
    new-instance v2, Lr0/l;

    .line 107
    .line 108
    invoke-direct {v2, v0, v1}, Lr0/l;-><init>(Landroidx/lifecycle/u;Lk1/g;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {p0, v2}, Lr0/w;->set_viewTreeOwners(Lr0/l;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lr0/w;->W:Lkotlin/jvm/functions/Function1;

    .line 115
    .line 116
    if-eqz v0, :cond_3

    .line 117
    .line 118
    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    :cond_3
    iput-object v3, p0, Lr0/w;->W:Lkotlin/jvm/functions/Function1;

    .line 122
    .line 123
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->isInTouchMode()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_5

    .line 128
    .line 129
    const/4 v0, 0x1

    .line 130
    goto :goto_0

    .line 131
    :cond_5
    const/4 v0, 0x2

    .line 132
    :goto_0
    iget-object v1, p0, Lr0/w;->m0:Lh0/c;

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    new-instance v2, Lh0/a;

    .line 138
    .line 139
    invoke-direct {v2, v0}, Lh0/a;-><init>(I)V

    .line 140
    .line 141
    .line 142
    iget-object v0, v1, Lh0/c;->a:LG/j0;

    .line 143
    .line 144
    invoke-virtual {v0, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Lr0/w;->getViewTreeOwners()Lr0/l;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-eqz v0, :cond_6

    .line 152
    .line 153
    iget-object v0, v0, Lr0/l;->a:Landroidx/lifecycle/u;

    .line 154
    .line 155
    invoke-interface {v0}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    goto :goto_1

    .line 160
    :cond_6
    move-object v0, v3

    .line 161
    :goto_1
    if-eqz v0, :cond_8

    .line 162
    .line 163
    invoke-virtual {v0, p0}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/t;)V

    .line 164
    .line 165
    .line 166
    iget-object v1, p0, Lr0/w;->q:LU/d;

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/t;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v1, p0, Lr0/w;->a0:Lr0/i;

    .line 176
    .line 177
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    iget-object v1, p0, Lr0/w;->b0:Lr0/j;

    .line 185
    .line 186
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    iget-object v1, p0, Lr0/w;->c0:Lr0/k;

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnTouchModeChangeListener(Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;)V

    .line 196
    .line 197
    .line 198
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 199
    .line 200
    const/16 v1, 0x1f

    .line 201
    .line 202
    if-lt v0, v1, :cond_7

    .line 203
    .line 204
    sget-object v0, Lr0/N;->a:Lr0/N;

    .line 205
    .line 206
    invoke-virtual {v0, p0}, Lr0/N;->b(Landroid/view/View;)V

    .line 207
    .line 208
    .line 209
    :cond_7
    return-void

    .line 210
    :cond_8
    const-string v0, "No lifecycle owner exists"

    .line 211
    .line 212
    invoke-static {v0}, LY/h;->J(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v3

    .line 216
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 217
    .line 218
    const-string v1, "Composed into the View which doesn\'t propagateViewTreeSavedStateRegistryOwner!"

    .line 219
    .line 220
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v0

    .line 224
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 225
    .line 226
    const-string v1, "Composed into the View which doesn\'t propagate ViewTreeLifecycleOwner!"

    .line 227
    .line 228
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw v0
.end method

.method public final onCheckIsTextEditor()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/w;->f0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS/s;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, LS/s;->b:Ljava/lang/Object;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v1

    .line 16
    :goto_0
    check-cast v0, Lr0/X;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lr0/w;->d0:LF0/B;

    .line 21
    .line 22
    iget-boolean v0, v0, LF0/B;->d:Z

    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    iget-object v0, v0, Lr0/X;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LS/s;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-object v1, v0, LS/s;->b:Ljava/lang/Object;

    .line 36
    .line 37
    :cond_2
    check-cast v1, Lr0/y0;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    iget-boolean v1, v1, Lr0/y0;->e:Z

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    xor-int/2addr v1, v2

    .line 46
    if-ne v1, v2, :cond_3

    .line 47
    .line 48
    move v0, v2

    .line 49
    :cond_3
    return v0
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Li0/c;->a(Landroid/content/Context;)LL0/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p0, v0}, Lr0/w;->setDensity(LL0/b;)V

    .line 13
    .line 14
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const/16 v2, 0x1f

    .line 19
    .line 20
    if-lt v0, v2, :cond_0

    .line 21
    .line 22
    invoke-static {p1}, LA0/n;->a(Landroid/content/res/Configuration;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v3, v1

    .line 28
    :goto_0
    iget v4, p0, Lr0/w;->j0:I

    .line 29
    .line 30
    if-eq v3, v4, :cond_2

    .line 31
    .line 32
    if-lt v0, v2, :cond_1

    .line 33
    .line 34
    invoke-static {p1}, LA0/n;->a(Landroid/content/res/Configuration;)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    :cond_1
    iput v1, p0, Lr0/w;->j0:I

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, LF1/a;->C(Landroid/content/Context;)LE0/f;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {p0, v0}, Lr0/w;->setFontFamilyResolver(LE0/e;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Lr0/w;->z:Lkotlin/jvm/functions/Function1;

    .line 52
    .line 53
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 14

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v3, p0, Lr0/w;->f0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    check-cast v3, LS/s;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    iget-object v3, v3, LS/s;->b:Ljava/lang/Object;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v3, v4

    .line 19
    :goto_0
    check-cast v3, Lr0/X;

    .line 20
    .line 21
    if-nez v3, :cond_1a

    .line 22
    .line 23
    iget-object v3, p0, Lr0/w;->d0:LF0/B;

    .line 24
    .line 25
    iget-boolean v5, v3, LF0/B;->d:Z

    .line 26
    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    goto/16 :goto_6

    .line 30
    .line 31
    :cond_1
    iget-object v4, v3, LF0/B;->h:LF0/m;

    .line 32
    .line 33
    iget-object v5, v3, LF0/B;->g:LF0/y;

    .line 34
    .line 35
    iget v6, v4, LF0/m;->e:I

    .line 36
    .line 37
    invoke-static {v6, v2}, LF0/l;->a(II)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    iget-boolean v8, v4, LF0/m;->a:Z

    .line 42
    .line 43
    const/4 v9, 0x7

    .line 44
    const/4 v10, 0x5

    .line 45
    const/4 v11, 0x6

    .line 46
    const/4 v12, 0x3

    .line 47
    const/4 v13, 0x2

    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    if-eqz v8, :cond_9

    .line 51
    .line 52
    :goto_1
    move v1, v11

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-static {v6, v1}, LF0/l;->a(II)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    move v1, v2

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-static {v6, v13}, LF0/l;->a(II)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    move v1, v13

    .line 69
    goto :goto_2

    .line 70
    :cond_4
    invoke-static {v6, v11}, LF0/l;->a(II)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    move v1, v10

    .line 77
    goto :goto_2

    .line 78
    :cond_5
    invoke-static {v6, v10}, LF0/l;->a(II)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    move v1, v9

    .line 85
    goto :goto_2

    .line 86
    :cond_6
    invoke-static {v6, v12}, LF0/l;->a(II)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_7

    .line 91
    .line 92
    move v1, v12

    .line 93
    goto :goto_2

    .line 94
    :cond_7
    invoke-static {v6, v0}, LF0/l;->a(II)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_8

    .line 99
    .line 100
    move v1, v0

    .line 101
    goto :goto_2

    .line 102
    :cond_8
    invoke-static {v6, v9}, LF0/l;->a(II)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_19

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_9
    :goto_2
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 110
    .line 111
    iget v1, v4, LF0/m;->d:I

    .line 112
    .line 113
    invoke-static {v1, v2}, LF0/p;->a(II)Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_a

    .line 118
    .line 119
    iput v2, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_a
    invoke-static {v1, v13}, LF0/p;->a(II)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_b

    .line 127
    .line 128
    iput v2, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 129
    .line 130
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 131
    .line 132
    const/high16 v6, -0x80000000

    .line 133
    .line 134
    or-int/2addr v1, v6

    .line 135
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_b
    invoke-static {v1, v12}, LF0/p;->a(II)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_c

    .line 143
    .line 144
    iput v13, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_c
    invoke-static {v1, v0}, LF0/p;->a(II)Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-eqz v6, :cond_d

    .line 152
    .line 153
    iput v12, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_d
    invoke-static {v1, v10}, LF0/p;->a(II)Z

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    if-eqz v6, :cond_e

    .line 161
    .line 162
    const/16 v1, 0x11

    .line 163
    .line 164
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_e
    invoke-static {v1, v11}, LF0/p;->a(II)Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_f

    .line 172
    .line 173
    const/16 v1, 0x21

    .line 174
    .line 175
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_f
    invoke-static {v1, v9}, LF0/p;->a(II)Z

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    if-eqz v6, :cond_10

    .line 183
    .line 184
    const/16 v1, 0x81

    .line 185
    .line 186
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_10
    const/16 v6, 0x8

    .line 190
    .line 191
    invoke-static {v1, v6}, LF0/p;->a(II)Z

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    if-eqz v6, :cond_11

    .line 196
    .line 197
    const/16 v1, 0x12

    .line 198
    .line 199
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_11
    const/16 v6, 0x9

    .line 203
    .line 204
    invoke-static {v1, v6}, LF0/p;->a(II)Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_18

    .line 209
    .line 210
    const/16 v1, 0x2002

    .line 211
    .line 212
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 213
    .line 214
    :goto_3
    if-nez v8, :cond_12

    .line 215
    .line 216
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 217
    .line 218
    and-int/lit8 v6, v1, 0x1

    .line 219
    .line 220
    if-ne v6, v2, :cond_12

    .line 221
    .line 222
    const/high16 v6, 0x20000

    .line 223
    .line 224
    or-int/2addr v1, v6

    .line 225
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 226
    .line 227
    iget v1, v4, LF0/m;->e:I

    .line 228
    .line 229
    invoke-static {v1, v2}, LF0/l;->a(II)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_12

    .line 234
    .line 235
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 236
    .line 237
    const/high16 v6, 0x40000000    # 2.0f

    .line 238
    .line 239
    or-int/2addr v1, v6

    .line 240
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 241
    .line 242
    :cond_12
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 243
    .line 244
    and-int/2addr v1, v2

    .line 245
    if-ne v1, v2, :cond_16

    .line 246
    .line 247
    iget v1, v4, LF0/m;->b:I

    .line 248
    .line 249
    invoke-static {v1, v2}, LF0/o;->a(II)Z

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    if-eqz v2, :cond_13

    .line 254
    .line 255
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 256
    .line 257
    or-int/lit16 v1, v1, 0x1000

    .line 258
    .line 259
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_13
    invoke-static {v1, v13}, LF0/o;->a(II)Z

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    if-eqz v2, :cond_14

    .line 267
    .line 268
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 269
    .line 270
    or-int/lit16 v1, v1, 0x2000

    .line 271
    .line 272
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 273
    .line 274
    goto :goto_4

    .line 275
    :cond_14
    invoke-static {v1, v12}, LF0/o;->a(II)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_15

    .line 280
    .line 281
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 282
    .line 283
    or-int/lit16 v1, v1, 0x4000

    .line 284
    .line 285
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 286
    .line 287
    :cond_15
    :goto_4
    iget-boolean v1, v4, LF0/m;->c:Z

    .line 288
    .line 289
    if-eqz v1, :cond_16

    .line 290
    .line 291
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 292
    .line 293
    const v2, 0x8000

    .line 294
    .line 295
    .line 296
    or-int/2addr v1, v2

    .line 297
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 298
    .line 299
    :cond_16
    iget-wide v1, v5, LF0/y;->b:J

    .line 300
    .line 301
    sget v4, Lz0/F;->c:I

    .line 302
    .line 303
    const/16 v4, 0x20

    .line 304
    .line 305
    shr-long v6, v1, v4

    .line 306
    .line 307
    long-to-int v4, v6

    .line 308
    iput v4, p1, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    .line 309
    .line 310
    const-wide v6, 0xffffffffL

    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    and-long/2addr v1, v6

    .line 316
    long-to-int v1, v1

    .line 317
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    .line 318
    .line 319
    iget-object v1, v5, LF0/y;->a:Lz0/f;

    .line 320
    .line 321
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 322
    .line 323
    invoke-static {p1, v1}, LY/d;->k0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 327
    .line 328
    const/high16 v2, 0x2000000

    .line 329
    .line 330
    or-int/2addr v1, v2

    .line 331
    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 332
    .line 333
    invoke-static {}, Lc1/i;->c()Z

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-nez v1, :cond_17

    .line 338
    .line 339
    goto :goto_5

    .line 340
    :cond_17
    invoke-static {}, Lc1/i;->a()Lc1/i;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v1, p1}, Lc1/i;->f(Landroid/view/inputmethod/EditorInfo;)V

    .line 345
    .line 346
    .line 347
    :goto_5
    iget-object p1, v3, LF0/B;->g:LF0/y;

    .line 348
    .line 349
    iget-object v1, v3, LF0/B;->h:LF0/m;

    .line 350
    .line 351
    iget-boolean v1, v1, LF0/m;->c:Z

    .line 352
    .line 353
    new-instance v2, LA/Z;

    .line 354
    .line 355
    invoke-direct {v2, v0, v3}, LA/Z;-><init>(ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    new-instance v4, LF0/u;

    .line 359
    .line 360
    invoke-direct {v4, p1, v2, v1}, LF0/u;-><init>(LF0/y;LA/Z;Z)V

    .line 361
    .line 362
    .line 363
    iget-object p1, v3, LF0/B;->i:Ljava/util/ArrayList;

    .line 364
    .line 365
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 366
    .line 367
    invoke-direct {v0, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    :goto_6
    return-object v4

    .line 374
    :cond_18
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 375
    .line 376
    const-string v0, "Invalid Keyboard Type"

    .line 377
    .line 378
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    throw p1

    .line 382
    :cond_19
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 383
    .line 384
    const-string v0, "invalid ImeAction"

    .line 385
    .line 386
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw p1

    .line 390
    :cond_1a
    iget-object v0, v3, Lr0/X;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 391
    .line 392
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    check-cast v0, LS/s;

    .line 397
    .line 398
    if-eqz v0, :cond_1b

    .line 399
    .line 400
    iget-object v0, v0, LS/s;->b:Ljava/lang/Object;

    .line 401
    .line 402
    goto :goto_7

    .line 403
    :cond_1b
    move-object v0, v4

    .line 404
    :goto_7
    check-cast v0, Lr0/y0;

    .line 405
    .line 406
    if-eqz v0, :cond_1f

    .line 407
    .line 408
    iget-object v2, v0, Lr0/y0;->c:Ljava/lang/Object;

    .line 409
    .line 410
    monitor-enter v2

    .line 411
    :try_start_0
    iget-boolean v3, v0, Lr0/y0;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 412
    .line 413
    if-eqz v3, :cond_1c

    .line 414
    .line 415
    monitor-exit v2

    .line 416
    goto :goto_a

    .line 417
    :cond_1c
    :try_start_1
    iget-object v3, v0, Lr0/y0;->a:Ly/y;

    .line 418
    .line 419
    invoke-virtual {v3, p1}, Ly/y;->a(Landroid/view/inputmethod/EditorInfo;)Ly/A;

    .line 420
    .line 421
    .line 422
    move-result-object p1

    .line 423
    new-instance v3, Lr0/x0;

    .line 424
    .line 425
    invoke-direct {v3, v1, v0}, Lr0/x0;-><init>(ILjava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 429
    .line 430
    const/16 v4, 0x22

    .line 431
    .line 432
    if-lt v1, v4, :cond_1d

    .line 433
    .line 434
    new-instance v1, LF0/s;

    .line 435
    .line 436
    invoke-direct {v1, p1, v3}, LF0/q;-><init>(Ly/A;Lr0/x0;)V

    .line 437
    .line 438
    .line 439
    :goto_8
    move-object v4, v1

    .line 440
    goto :goto_9

    .line 441
    :cond_1d
    const/16 v4, 0x19

    .line 442
    .line 443
    if-lt v1, v4, :cond_1e

    .line 444
    .line 445
    new-instance v1, LF0/r;

    .line 446
    .line 447
    invoke-direct {v1, p1, v3}, LF0/q;-><init>(Ly/A;Lr0/x0;)V

    .line 448
    .line 449
    .line 450
    goto :goto_8

    .line 451
    :cond_1e
    new-instance v1, LF0/q;

    .line 452
    .line 453
    invoke-direct {v1, p1, v3}, LF0/q;-><init>(Ly/A;Lr0/x0;)V

    .line 454
    .line 455
    .line 456
    goto :goto_8

    .line 457
    :goto_9
    iget-object p1, v0, Lr0/y0;->d:LI/d;

    .line 458
    .line 459
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 460
    .line 461
    invoke-direct {v0, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {p1, v0}, LI/d;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 465
    .line 466
    .line 467
    monitor-exit v2

    .line 468
    goto :goto_a

    .line 469
    :catchall_0
    move-exception p1

    .line 470
    monitor-exit v2

    .line 471
    throw p1

    .line 472
    :cond_1f
    :goto_a
    return-object v4
.end method

.method public final onCreateVirtualViewTranslationRequests([J[ILjava/util/function/Consumer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/w;->q:LU/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, LU/b;->a:LU/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0, p1, p2, p3}, LU/b;->b(LU/d;[J[ILjava/util/function/Consumer;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lq0/h0;->a:LQ/v;

    .line 9
    .line 10
    iget-object v1, v0, LQ/v;->g:LQ/h;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, LQ/h;->a()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, LQ/v;->b()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lr0/w;->getViewTreeOwners()Lr0/l;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, v0, Lr0/l;->a:Landroidx/lifecycle/u;

    .line 28
    .line 29
    invoke-interface {v0}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v0, v1

    .line 35
    :goto_0
    if-eqz v0, :cond_4

    .line 36
    .line 37
    iget-object v1, p0, Lr0/w;->q:LU/d;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p0}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lr0/w;->h()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lr0/w;->A:LT/a;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    sget-object v1, LT/e;->a:LT/e;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, LT/e;->b(LT/a;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v1, p0, Lr0/w;->a0:Lr0/i;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p0, Lr0/w;->b0:Lr0/j;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v1, p0, Lr0/w;->c0:Lr0/k;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnTouchModeChangeListener(Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;)V

    .line 85
    .line 86
    .line 87
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 88
    .line 89
    const/16 v1, 0x1f

    .line 90
    .line 91
    if-lt v0, v1, :cond_3

    .line 92
    .line 93
    sget-object v0, Lr0/N;->a:Lr0/N;

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Lr0/N;->a(Landroid/view/View;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    return-void

    .line 99
    :cond_4
    const-string v0, "No lifecycle owner exists"

    .line 100
    .line 101
    invoke-static {v0}, LY/h;->J(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v1
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/compose/ui/focus/b;

    .line 17
    .line 18
    iget-object p2, p1, Landroidx/compose/ui/focus/b;->h:LA/V;

    .line 19
    .line 20
    iget-boolean p3, p2, LA/V;->b:Z

    .line 21
    .line 22
    iget-object p1, p1, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    invoke-static {p1, v0, v0}, LX/d;->e(LX/t;ZZ)Z

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_0
    iput-boolean v0, p2, LA/V;->b:Z

    .line 32
    .line 33
    invoke-static {p1, v0, v0}, LX/d;->e(LX/t;ZZ)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    invoke-static {p2}, LA/V;->b(LA/V;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    invoke-static {p2}, LA/V;->b(LA/V;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    :goto_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    .line 1
    iget-object p1, p0, Lr0/w;->w0:Lr0/u;

    .line 2
    .line 3
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lq0/Q;->j(Lr0/u;)Z

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lr0/w;->H:LL0/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Lr0/w;->J()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lr0/w;->F:Lr0/g0;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sub-int/2addr p4, p2

    .line 23
    sub-int/2addr p5, p3

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p1, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    const-string v1, "AndroidOwner:onMeasure"

    .line 4
    .line 5
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lr0/w;->o(Lq0/D;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_0
    :goto_0
    invoke-static {p1}, Lr0/w;->j(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v1

    .line 29
    const/16 p1, 0x20

    .line 30
    .line 31
    ushr-long v3, v1, p1

    .line 32
    .line 33
    long-to-int v3, v3

    .line 34
    const-wide v4, 0xffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v1, v4

    .line 40
    long-to-int v1, v1

    .line 41
    invoke-static {p2}, Lr0/w;->j(I)J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    ushr-long p1, v6, p1

    .line 46
    .line 47
    long-to-int p1, p1

    .line 48
    and-long/2addr v4, v6

    .line 49
    long-to-int p2, v4

    .line 50
    const v2, 0x3fffe

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    const v4, 0x7fffffff

    .line 58
    .line 59
    .line 60
    if-ne p2, v4, :cond_1

    .line 61
    .line 62
    move p2, v4

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-static {p2, v2}, Ljava/lang/Math;->min(II)I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    :goto_1
    if-ne p2, v4, :cond_2

    .line 69
    .line 70
    move v2, p1

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move v2, p2

    .line 73
    :goto_2
    invoke-static {v2}, LF1/a;->i(I)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-ne v1, v4, :cond_3

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    :goto_3
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-static {v1, v4, p1, p2}, LF1/a;->a(IIII)J

    .line 89
    .line 90
    .line 91
    move-result-wide p1

    .line 92
    iget-object v1, p0, Lr0/w;->H:LL0/a;

    .line 93
    .line 94
    if-nez v1, :cond_4

    .line 95
    .line 96
    new-instance v1, LL0/a;

    .line 97
    .line 98
    invoke-direct {v1, p1, p2}, LL0/a;-><init>(J)V

    .line 99
    .line 100
    .line 101
    iput-object v1, p0, Lr0/w;->H:LL0/a;

    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    iput-boolean v1, p0, Lr0/w;->I:Z

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_4
    iget-wide v1, v1, LL0/a;->a:J

    .line 108
    .line 109
    invoke-static {v1, v2, p1, p2}, LL0/a;->b(JJ)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_5

    .line 114
    .line 115
    const/4 v1, 0x1

    .line 116
    iput-boolean v1, p0, Lr0/w;->I:Z

    .line 117
    .line 118
    :cond_5
    :goto_4
    invoke-virtual {v0, p1, p2}, Lq0/Q;->q(J)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Lq0/Q;->l()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object p1, p1, Lq0/D;->z:Lq0/K;

    .line 129
    .line 130
    iget-object p1, p1, Lq0/K;->r:Lq0/J;

    .line 131
    .line 132
    iget p1, p1, Lo0/M;->d:I

    .line 133
    .line 134
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    iget-object p2, p2, Lq0/D;->z:Lq0/K;

    .line 139
    .line 140
    iget-object p2, p2, Lq0/K;->r:Lq0/J;

    .line 141
    .line 142
    iget p2, p2, Lo0/M;->e:I

    .line 143
    .line 144
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lr0/w;->F:Lr0/g0;

    .line 148
    .line 149
    if-eqz p1, :cond_6

    .line 150
    .line 151
    invoke-virtual {p0}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    iget-object p2, p2, Lq0/D;->z:Lq0/K;

    .line 160
    .line 161
    iget-object p2, p2, Lq0/K;->r:Lq0/J;

    .line 162
    .line 163
    iget p2, p2, Lo0/M;->d:I

    .line 164
    .line 165
    const/high16 v0, 0x40000000    # 2.0f

    .line 166
    .line 167
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    iget-object v1, v1, Lq0/D;->z:Lq0/K;

    .line 176
    .line 177
    iget-object v1, v1, Lq0/K;->r:Lq0/J;

    .line 178
    .line 179
    iget v1, v1, Lo0/M;->e:I

    .line 180
    .line 181
    invoke-static {v1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    invoke-virtual {p1, p2, v0}, Landroid/view/View;->measure(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 186
    .line 187
    .line 188
    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :goto_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 193
    .line 194
    .line 195
    throw p1
.end method

.method public final onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
    .locals 8

    .line 1
    invoke-static {}, Lr0/w;->h()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_2

    .line 6
    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object p2, p0, Lr0/w;->A:LT/a;

    .line 10
    .line 11
    if-eqz p2, :cond_2

    .line 12
    .line 13
    sget-object v0, LT/c;->a:LT/c;

    .line 14
    .line 15
    iget-object v1, p2, LT/a;->b:LT/f;

    .line 16
    .line 17
    iget-object v2, v1, LT/f;->a:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v0, p1, v2}, LT/c;->a(Landroid/view/ViewStructure;I)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget-object v1, v1, LT/f;->a:Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/util/Map$Entry;

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Ljava/lang/Number;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-nez v3, :cond_1

    .line 64
    .line 65
    invoke-virtual {v0, p1, v2}, LT/c;->b(Landroid/view/ViewStructure;I)Landroid/view/ViewStructure;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    if-nez v6, :cond_0

    .line 70
    .line 71
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    sget-object v7, LT/d;->a:LT/d;

    .line 75
    .line 76
    invoke-virtual {v7, p1}, LT/d;->a(Landroid/view/ViewStructure;)Landroid/view/autofill/AutofillId;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v7, v6, p1, v4}, LT/d;->g(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillId;I)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p2, LT/a;->a:Lr0/w;

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const/4 p1, 0x0

    .line 97
    const/4 v5, 0x0

    .line 98
    move-object v1, v6

    .line 99
    move v2, v4

    .line 100
    move-object v4, p1

    .line 101
    invoke-virtual/range {v0 .. v5}, LT/c;->d(Landroid/view/ViewStructure;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const/4 p1, 0x1

    .line 105
    invoke-virtual {v7, v6, p1}, LT/d;->h(Landroid/view/ViewStructure;I)V

    .line 106
    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    throw p1

    .line 110
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 111
    .line 112
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 113
    .line 114
    .line 115
    throw p1

    .line 116
    :cond_2
    return-void
.end method

.method public final onRtlPropertiesChanged(I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lr0/w;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    sget-object v0, LL0/k;->d:LL0/k;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq p1, v1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p1, LL0/k;->e:LL0/k;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    move-object p1, v0

    .line 18
    :goto_0
    if-nez p1, :cond_2

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move-object v0, p1

    .line 22
    :goto_1
    invoke-direct {p0, v0}, Lr0/w;->setLayoutDirection(LL0/k;)V

    .line 23
    .line 24
    .line 25
    :cond_3
    return-void
.end method

.method public final onScrollCaptureSearch(Landroid/graphics/Rect;Landroid/graphics/Point;Ljava/util/function/Consumer;)V
    .locals 1

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 p2, 0x1f

    .line 4
    .line 5
    if-lt p1, p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lr0/w;->z0:Lw0/k;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p0}, Lr0/w;->getCoroutineContext()Lv1/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, p0, p2, v0, p3}, Lw0/k;->a(Landroid/view/View;Lx0/n;Lv1/i;Ljava/util/function/Consumer;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onVirtualViewTranslationResponses(Landroid/util/LongSparseArray;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/w;->q:LU/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, LU/b;->a:LU/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0, p1}, LU/b;->c(LU/d;Landroid/util/LongSparseArray;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lr0/w;->k:Lr0/d1;

    .line 6
    .line 7
    iget-object v1, v1, Lr0/d1;->a:LG/j0;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lr0/w;->y0:Z

    .line 14
    .line 15
    invoke-super {p0, p1}, Landroid/view/View;->onWindowFocusChanged(Z)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lr0/w0;->a()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0}, Lr0/w;->getShowLayoutBounds()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eq v0, p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lr0/w;->setShowLayoutBounds(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lr0/w;->n(Lq0/D;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public final q(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x0

    .line 10
    cmpg-float v2, v1, v0

    .line 11
    .line 12
    if-gtz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    int-to-float v2, v2

    .line 19
    cmpg-float v0, v0, v2

    .line 20
    .line 21
    if-gtz v0, :cond_0

    .line 22
    .line 23
    cmpg-float v0, v1, p1

    .line 24
    .line 25
    if-gtz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-float v0, v0

    .line 32
    cmpg-float p1, p1, v0

    .line 33
    .line 34
    if-gtz p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    return p1
.end method

.method public final r(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ne v2, v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawX()F

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    cmpg-float v2, v2, v3

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawY()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    cmpg-float p1, p1, v0

    .line 44
    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    :cond_1
    return v1
.end method

.method public final requestFocus(ILandroid/graphics/Rect;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 14
    .line 15
    iget-object v0, v0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 16
    .line 17
    invoke-virtual {v0}, LX/t;->x0()LX/s;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_5

    .line 26
    .line 27
    if-eq v0, v1, :cond_5

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    if-eq v0, v1, :cond_5

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    if-ne v0, v1, :cond_4

    .line 34
    .line 35
    invoke-static {p1}, LX/d;->K(I)LX/b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget p1, p1, LX/b;->a:I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 p1, 0x7

    .line 45
    :goto_0
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz p2, :cond_2

    .line 50
    .line 51
    new-instance v1, LY/e;

    .line 52
    .line 53
    iget v2, p2, Landroid/graphics/Rect;->left:I

    .line 54
    .line 55
    int-to-float v2, v2

    .line 56
    iget v3, p2, Landroid/graphics/Rect;->top:I

    .line 57
    .line 58
    int-to-float v3, v3

    .line 59
    iget v4, p2, Landroid/graphics/Rect;->right:I

    .line 60
    .line 61
    int-to-float v4, v4

    .line 62
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 63
    .line 64
    int-to-float p2, p2

    .line 65
    invoke-direct {v1, v2, v3, v4, p2}, LY/e;-><init>(FFFF)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const/4 v1, 0x0

    .line 70
    :goto_1
    new-instance p2, LX/j;

    .line 71
    .line 72
    const/4 v2, 0x1

    .line 73
    invoke-direct {p2, p1, v2}, LX/j;-><init>(II)V

    .line 74
    .line 75
    .line 76
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 77
    .line 78
    invoke-virtual {v0, p1, v1, p2}, Landroidx/compose/ui/focus/b;->c(ILY/e;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    const/4 p1, 0x0

    .line 90
    :goto_2
    return p1

    .line 91
    :cond_4
    new-instance p1, LM1/o;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_5
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    return p1
.end method

.method public final s(J)J
    .locals 4

    .line 1
    invoke-virtual {p0}, Lr0/w;->C()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/w;->O:[F

    .line 5
    .line 6
    invoke-static {p1, p2, v0}, LZ/D;->b(J[F)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-wide v1, p0, Lr0/w;->S:J

    .line 15
    .line 16
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-float/2addr v1, v0

    .line 21
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget-wide v2, p0, Lr0/w;->S:J

    .line 26
    .line 27
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    add-float/2addr p2, p1

    .line 32
    invoke-static {v1, p2}, LY/d;->z(FF)J

    .line 33
    .line 34
    .line 35
    move-result-wide p1

    .line 36
    return-wide p1
.end method

.method public setAccessibilityEventBatchIntervalMillis(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->p:Lr0/I;

    .line 2
    .line 3
    iput-wide p1, v0, Lr0/I;->h:J

    .line 4
    .line 5
    return-void
.end method

.method public final setConfigurationChangeObserver(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/res/Configuration;",
            "Lr1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr0/w;->z:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-void
.end method

.method public final setContentCaptureManager$ui_release(LU/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr0/w;->q:LU/d;

    .line 2
    .line 3
    return-void
.end method

.method public setCoroutineContext(Lv1/i;)V
    .locals 13

    .line 1
    iput-object p1, p0, Lr0/w;->i:Lv1/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Lr0/w;->getRoot()Lq0/D;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Lq0/D;->y:LG/t;

    .line 8
    .line 9
    iget-object p1, p1, LG/t;->f:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, LS/p;

    .line 12
    .line 13
    instance-of v0, p1, Lk0/C;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    move-object v0, p1

    .line 18
    check-cast v0, Lk0/C;

    .line 19
    .line 20
    invoke-virtual {v0}, Lk0/C;->y0()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p1, LS/p;->d:LS/p;

    .line 24
    .line 25
    iget-boolean v1, v0, LS/p;->p:Z

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_12

    .line 29
    .line 30
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 31
    .line 32
    invoke-static {p1}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/16 v1, 0x10

    .line 37
    .line 38
    new-array v3, v1, [I

    .line 39
    .line 40
    new-array v4, v1, [LI/d;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    move v6, v5

    .line 44
    :goto_0
    if-eqz p1, :cond_11

    .line 45
    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p1, Lq0/D;->y:LG/t;

    .line 49
    .line 50
    iget-object v0, v0, LG/t;->f:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, LS/p;

    .line 53
    .line 54
    :cond_1
    iget v7, v0, LS/p;->g:I

    .line 55
    .line 56
    and-int/2addr v7, v1

    .line 57
    const/4 v8, 0x1

    .line 58
    if-eqz v7, :cond_a

    .line 59
    .line 60
    :goto_1
    if-eqz v0, :cond_a

    .line 61
    .line 62
    iget v7, v0, LS/p;->f:I

    .line 63
    .line 64
    and-int/2addr v7, v1

    .line 65
    if-eqz v7, :cond_9

    .line 66
    .line 67
    move-object v7, v0

    .line 68
    move-object v9, v2

    .line 69
    :goto_2
    if-eqz v7, :cond_9

    .line 70
    .line 71
    instance-of v10, v7, Lq0/k0;

    .line 72
    .line 73
    if-eqz v10, :cond_2

    .line 74
    .line 75
    check-cast v7, Lq0/k0;

    .line 76
    .line 77
    instance-of v10, v7, Lk0/C;

    .line 78
    .line 79
    if-eqz v10, :cond_8

    .line 80
    .line 81
    check-cast v7, Lk0/C;

    .line 82
    .line 83
    invoke-virtual {v7}, Lk0/C;->y0()V

    .line 84
    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_2
    iget v10, v7, LS/p;->f:I

    .line 88
    .line 89
    and-int/2addr v10, v1

    .line 90
    if-eqz v10, :cond_8

    .line 91
    .line 92
    instance-of v10, v7, Lq0/m;

    .line 93
    .line 94
    if-eqz v10, :cond_8

    .line 95
    .line 96
    move-object v10, v7

    .line 97
    check-cast v10, Lq0/m;

    .line 98
    .line 99
    iget-object v10, v10, Lq0/m;->r:LS/p;

    .line 100
    .line 101
    move v11, v5

    .line 102
    :goto_3
    if-eqz v10, :cond_7

    .line 103
    .line 104
    iget v12, v10, LS/p;->f:I

    .line 105
    .line 106
    and-int/2addr v12, v1

    .line 107
    if-eqz v12, :cond_6

    .line 108
    .line 109
    add-int/lit8 v11, v11, 0x1

    .line 110
    .line 111
    if-ne v11, v8, :cond_3

    .line 112
    .line 113
    move-object v7, v10

    .line 114
    goto :goto_4

    .line 115
    :cond_3
    if-nez v9, :cond_4

    .line 116
    .line 117
    new-instance v9, LI/d;

    .line 118
    .line 119
    new-array v12, v1, [LS/p;

    .line 120
    .line 121
    invoke-direct {v9, v12}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    if-eqz v7, :cond_5

    .line 125
    .line 126
    invoke-virtual {v9, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    move-object v7, v2

    .line 130
    :cond_5
    invoke-virtual {v9, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_6
    :goto_4
    iget-object v10, v10, LS/p;->i:LS/p;

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_7
    if-ne v11, v8, :cond_8

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_8
    :goto_5
    invoke-static {v9}, Lq0/f;->f(LI/d;)LS/p;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    goto :goto_2

    .line 144
    :cond_9
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_a
    invoke-virtual {p1}, Lq0/D;->v()LI/d;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, LI/d;->k()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_b

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_b
    array-length v0, v3

    .line 159
    if-lt v6, v0, :cond_c

    .line 160
    .line 161
    array-length v0, v3

    .line 162
    mul-int/lit8 v0, v0, 0x2

    .line 163
    .line 164
    invoke-static {v3, v0}, Ljava/util/Arrays;->copyOf([II)[I

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    const-string v0, "copyOf(this, newSize)"

    .line 169
    .line 170
    invoke-static {v3, v0}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    array-length v7, v4

    .line 174
    mul-int/lit8 v7, v7, 0x2

    .line 175
    .line 176
    invoke-static {v4, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    invoke-static {v4, v0}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    check-cast v4, [LI/d;

    .line 184
    .line 185
    :cond_c
    iget v0, p1, LI/d;->f:I

    .line 186
    .line 187
    sub-int/2addr v0, v8

    .line 188
    aput v0, v3, v6

    .line 189
    .line 190
    aput-object p1, v4, v6

    .line 191
    .line 192
    add-int/lit8 v6, v6, 0x1

    .line 193
    .line 194
    :goto_6
    if-lez v6, :cond_10

    .line 195
    .line 196
    add-int/lit8 p1, v6, -0x1

    .line 197
    .line 198
    aget v0, v3, p1

    .line 199
    .line 200
    if-ltz v0, :cond_10

    .line 201
    .line 202
    if-lez v6, :cond_f

    .line 203
    .line 204
    aget-object v7, v4, p1

    .line 205
    .line 206
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    if-lez v0, :cond_d

    .line 210
    .line 211
    aget v8, v3, p1

    .line 212
    .line 213
    add-int/lit8 v8, v8, -0x1

    .line 214
    .line 215
    aput v8, v3, p1

    .line 216
    .line 217
    goto :goto_7

    .line 218
    :cond_d
    if-nez v0, :cond_e

    .line 219
    .line 220
    aput-object v2, v4, p1

    .line 221
    .line 222
    add-int/lit8 v6, v6, -0x1

    .line 223
    .line 224
    :cond_e
    :goto_7
    iget-object p1, v7, LI/d;->d:[Ljava/lang/Object;

    .line 225
    .line 226
    aget-object p1, p1, v0

    .line 227
    .line 228
    check-cast p1, Lq0/D;

    .line 229
    .line 230
    goto :goto_8

    .line 231
    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 232
    .line 233
    const-string v0, "Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()"

    .line 234
    .line 235
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw p1

    .line 239
    :cond_10
    move-object p1, v2

    .line 240
    :goto_8
    move-object v0, v2

    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_11
    return-void

    .line 244
    :cond_12
    const-string p1, "visitSubtree called on an unattached node"

    .line 245
    .line 246
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw v2
.end method

.method public final setLastMatrixRecalculationAnimationTime$ui_release(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lr0/w;->Q:J

    .line 2
    .line 3
    return-void
.end method

.method public final setOnViewTreeOwnersAvailable(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lr0/l;",
            "Lr1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lr0/w;->getViewTreeOwners()Lr0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iput-object p1, p0, Lr0/w;->W:Lkotlin/jvm/functions/Function1;

    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public setShowLayoutBounds(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lr0/w;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/Q;->b:Ly/s;

    .line 4
    .line 5
    invoke-virtual {v1}, Ly/s;->v()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, v0, Lq0/Q;->e:Ly/s;

    .line 12
    .line 13
    iget-object v1, v1, Ly/s;->e:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LI/d;

    .line 16
    .line 17
    invoke-virtual {v1}, LI/d;->l()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_3

    .line 22
    .line 23
    :cond_0
    const-string v1, "AndroidOwner:measureAndLayout"

    .line 24
    .line 25
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    :try_start_0
    iget-object p1, p0, Lr0/w;->w0:Lr0/u;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    :goto_0
    invoke-virtual {v0, p1}, Lq0/Q;->j(Lr0/u;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 43
    .line 44
    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    invoke-virtual {v0, p1}, Lq0/Q;->a(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    .line 51
    .line 52
    :cond_3
    return-void

    .line 53
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final u(Lq0/D;J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    const-string v1, "AndroidOwner:measureAndLayout"

    .line 4
    .line 5
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {v0, p1, p2, p3}, Lq0/Q;->k(Lq0/D;J)V

    .line 9
    .line 10
    .line 11
    iget-object p1, v0, Lq0/Q;->b:Ly/s;

    .line 12
    .line 13
    invoke-virtual {p1}, Ly/s;->v()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {v0, p1}, Lq0/Q;->a(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public final v(Lq0/e0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/w;->u:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    iget-boolean p2, p0, Lr0/w;->w:Z

    .line 6
    .line 7
    if-nez p2, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lr0/w;->v:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-eqz p2, :cond_3

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-boolean p2, p0, Lr0/w;->w:Z

    .line 21
    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object p2, p0, Lr0/w;->v:Ljava/util/ArrayList;

    .line 29
    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    new-instance p2, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lr0/w;->v:Ljava/util/ArrayList;

    .line 38
    .line 39
    :cond_2
    invoke-interface {p2, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_0
    return-void
.end method

.method public final w()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lr0/w;->B:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    invoke-virtual {p0}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Lq0/h0;->a:LQ/v;

    .line 11
    .line 12
    iget-object v2, v0, LQ/v;->f:LI/d;

    .line 13
    .line 14
    monitor-enter v2

    .line 15
    :try_start_0
    iget-object v0, v0, LQ/v;->f:LI/d;

    .line 16
    .line 17
    iget v3, v0, LI/d;->f:I

    .line 18
    .line 19
    move v4, v1

    .line 20
    move v5, v4

    .line 21
    :goto_0
    if-ge v4, v3, :cond_3

    .line 22
    .line 23
    iget-object v6, v0, LI/d;->d:[Ljava/lang/Object;

    .line 24
    .line 25
    aget-object v6, v6, v4

    .line 26
    .line 27
    check-cast v6, LQ/u;

    .line 28
    .line 29
    invoke-virtual {v6}, LQ/u;->e()V

    .line 30
    .line 31
    .line 32
    iget-object v6, v6, LQ/u;->f:Lj/z;

    .line 33
    .line 34
    iget v6, v6, Lj/z;->e:I

    .line 35
    .line 36
    if-eqz v6, :cond_0

    .line 37
    .line 38
    const/4 v6, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    move v6, v1

    .line 41
    :goto_1
    if-nez v6, :cond_1

    .line 42
    .line 43
    add-int/lit8 v5, v5, 0x1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    if-lez v5, :cond_2

    .line 47
    .line 48
    iget-object v6, v0, LI/d;->d:[Ljava/lang/Object;

    .line 49
    .line 50
    sub-int v7, v4, v5

    .line 51
    .line 52
    aget-object v8, v6, v4

    .line 53
    .line 54
    aput-object v8, v6, v7

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_3

    .line 59
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    iget-object v4, v0, LI/d;->d:[Ljava/lang/Object;

    .line 63
    .line 64
    sub-int v5, v3, v5

    .line 65
    .line 66
    invoke-static {v4, v5, v3}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 67
    .line 68
    .line 69
    iput v5, v0, LI/d;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    monitor-exit v2

    .line 72
    iput-boolean v1, p0, Lr0/w;->B:Z

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :goto_3
    monitor-exit v2

    .line 76
    throw v0

    .line 77
    :cond_4
    :goto_4
    iget-object v0, p0, Lr0/w;->F:Lr0/g0;

    .line 78
    .line 79
    if-eqz v0, :cond_5

    .line 80
    .line 81
    invoke-static {v0}, Lr0/w;->i(Landroid/view/ViewGroup;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    :goto_5
    iget-object v0, p0, Lr0/w;->s0:LI/d;

    .line 85
    .line 86
    invoke-virtual {v0}, LI/d;->l()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_8

    .line 91
    .line 92
    iget-object v0, p0, Lr0/w;->s0:LI/d;

    .line 93
    .line 94
    iget v0, v0, LI/d;->f:I

    .line 95
    .line 96
    move v2, v1

    .line 97
    :goto_6
    if-ge v2, v0, :cond_7

    .line 98
    .line 99
    iget-object v3, p0, Lr0/w;->s0:LI/d;

    .line 100
    .line 101
    iget-object v3, v3, LI/d;->d:[Ljava/lang/Object;

    .line 102
    .line 103
    aget-object v4, v3, v2

    .line 104
    .line 105
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 106
    .line 107
    const/4 v5, 0x0

    .line 108
    aput-object v5, v3, v2

    .line 109
    .line 110
    if-eqz v4, :cond_6

    .line 111
    .line 112
    invoke-interface {v4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_7
    iget-object v2, p0, Lr0/w;->s0:LI/d;

    .line 119
    .line 120
    invoke-virtual {v2, v1, v0}, LI/d;->o(II)V

    .line 121
    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_8
    return-void
.end method

.method public final x()LY/e;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lr0/w;->getFocusOwner()LX/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 13
    .line 14
    iget-object v0, v0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 15
    .line 16
    invoke-static {v0}, LX/d;->g(LX/t;)LX/t;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {v0}, LX/d;->j(LX/t;)LY/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {v0}, LX/d;->d(Landroid/view/View;)LY/e;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_1
    :goto_0
    return-object v1
.end method

.method public final y(Lq0/D;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/w;->p:Lr0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lr0/I;->y:Z

    .line 5
    .line 6
    invoke-virtual {v0}, Lr0/I;->q()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p1}, Lr0/I;->s(Lq0/D;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object v0, p0, Lr0/w;->q:LU/d;

    .line 17
    .line 18
    iput-boolean v1, v0, LU/d;->k:Z

    .line 19
    .line 20
    invoke-virtual {v0}, LU/d;->g()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v1, v0, LU/d;->l:Lj/g;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lj/g;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 35
    .line 36
    iget-object v0, v0, LU/d;->m:LO1/b;

    .line 37
    .line 38
    invoke-interface {v0, p1}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final z(Lq0/D;ZZZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lr0/w;->J:Lq0/Q;

    .line 2
    .line 3
    if-eqz p2, :cond_b

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object p2, p1, Lq0/D;->f:Lq0/D;

    .line 9
    .line 10
    if-eqz p2, :cond_a

    .line 11
    .line 12
    iget-object p2, p1, Lq0/D;->z:Lq0/K;

    .line 13
    .line 14
    iget v1, p2, Lq0/K;->c:I

    .line 15
    .line 16
    invoke-static {v1}, Lm/g;->c(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x1

    .line 21
    if-eqz v1, :cond_9

    .line 22
    .line 23
    if-eq v1, v2, :cond_c

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    if-eq v1, v3, :cond_9

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    if-eq v1, v3, :cond_9

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    if-ne v1, v3, :cond_8

    .line 33
    .line 34
    iget-boolean v1, p2, Lq0/K;->g:Z

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    if-nez p3, :cond_0

    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_0
    iput-boolean v2, p2, Lq0/K;->g:Z

    .line 43
    .line 44
    iput-boolean v2, p2, Lq0/K;->d:Z

    .line 45
    .line 46
    iget-boolean p3, p1, Lq0/D;->G:Z

    .line 47
    .line 48
    if-eqz p3, :cond_1

    .line 49
    .line 50
    goto/16 :goto_1

    .line 51
    .line 52
    :cond_1
    invoke-virtual {p1}, Lq0/D;->F()Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-static {p3, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    iget-object v1, v0, Lq0/Q;->b:Ly/s;

    .line 63
    .line 64
    if-nez p3, :cond_2

    .line 65
    .line 66
    iget-boolean p3, p2, Lq0/K;->g:Z

    .line 67
    .line 68
    if-eqz p3, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Lq0/D;->q()I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-eq p3, v2, :cond_2

    .line 75
    .line 76
    iget-object p2, p2, Lq0/K;->s:Lq0/I;

    .line 77
    .line 78
    if-eqz p2, :cond_3

    .line 79
    .line 80
    iget-object p2, p2, Lq0/I;->s:Lq0/E;

    .line 81
    .line 82
    if-eqz p2, :cond_3

    .line 83
    .line 84
    invoke-virtual {p2}, Lq0/E;->e()Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-ne p2, v2, :cond_3

    .line 89
    .line 90
    :cond_2
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    if-eqz p2, :cond_6

    .line 95
    .line 96
    iget-object p2, p2, Lq0/D;->z:Lq0/K;

    .line 97
    .line 98
    iget-boolean p2, p2, Lq0/K;->g:Z

    .line 99
    .line 100
    if-ne p2, v2, :cond_6

    .line 101
    .line 102
    :cond_3
    invoke-virtual {p1}, Lq0/D;->E()Z

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    if-nez p2, :cond_4

    .line 107
    .line 108
    invoke-static {p1}, Lq0/Q;->h(Lq0/D;)Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-eqz p2, :cond_7

    .line 113
    .line 114
    :cond_4
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    if-eqz p2, :cond_5

    .line 119
    .line 120
    iget-object p2, p2, Lq0/D;->z:Lq0/K;

    .line 121
    .line 122
    iget-boolean p2, p2, Lq0/K;->d:Z

    .line 123
    .line 124
    if-ne p2, v2, :cond_5

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_5
    const/4 p2, 0x0

    .line 128
    invoke-virtual {v1, p1, p2}, Ly/s;->o(Lq0/D;Z)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    invoke-virtual {v1, p1, v2}, Ly/s;->o(Lq0/D;Z)V

    .line 133
    .line 134
    .line 135
    :cond_7
    :goto_0
    iget-boolean p2, v0, Lq0/Q;->d:Z

    .line 136
    .line 137
    if-nez p2, :cond_c

    .line 138
    .line 139
    if-eqz p4, :cond_c

    .line 140
    .line 141
    invoke-virtual {p0, p1}, Lr0/w;->E(Lq0/D;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_8
    new-instance p1, LM1/o;

    .line 146
    .line 147
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 148
    .line 149
    .line 150
    throw p1

    .line 151
    :cond_9
    new-instance p2, Lq0/P;

    .line 152
    .line 153
    invoke-direct {p2, p1, v2, p3}, Lq0/P;-><init>(Lq0/D;ZZ)V

    .line 154
    .line 155
    .line 156
    iget-object p1, v0, Lq0/Q;->h:LI/d;

    .line 157
    .line 158
    invoke-virtual {p1, p2}, LI/d;->b(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_a
    const-string p1, "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope"

    .line 163
    .line 164
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const/4 p1, 0x0

    .line 168
    throw p1

    .line 169
    :cond_b
    invoke-virtual {v0, p1, p3}, Lq0/Q;->p(Lq0/D;Z)Z

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    if-eqz p2, :cond_c

    .line 174
    .line 175
    if-eqz p4, :cond_c

    .line 176
    .line 177
    invoke-virtual {p0, p1}, Lr0/w;->E(Lq0/D;)V

    .line 178
    .line 179
    .line 180
    :cond_c
    :goto_1
    return-void
.end method
