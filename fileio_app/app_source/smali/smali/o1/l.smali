.class public final synthetic Lo1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lq1/f;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/u;Lq1/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lo1/l;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/l;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo1/l;->e:Lq1/f;

    return-void
.end method

.method public synthetic constructor <init>(Lq1/f;LG/c0;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lo1/l;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/l;->e:Lq1/f;

    iput-object p2, p0, Lo1/l;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lo1/l;->d:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, LG/I;

    .line 11
    .line 12
    const-string v2, "$this$DisposableEffect"

    .line 13
    .line 14
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, LY0/f;

    .line 18
    .line 19
    iget-object v2, v0, Lo1/l;->e:Lq1/f;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    invoke-direct {v1, v3, v2}, LY0/f;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Lo1/l;->f:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Landroidx/lifecycle/u;

    .line 28
    .line 29
    invoke-interface {v2}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3, v1}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/t;)V

    .line 34
    .line 35
    .line 36
    new-instance v3, Lm/H;

    .line 37
    .line 38
    const/4 v4, 0x4

    .line 39
    invoke-direct {v3, v2, v4, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-object v3

    .line 43
    :pswitch_0
    move-object/from16 v1, p1

    .line 44
    .line 45
    check-cast v1, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-static {v1}, Lq1/g;->b(I)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    iget-object v2, v0, Lo1/l;->f:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v2, LG/c0;

    .line 58
    .line 59
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-interface {v2, v3}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, v0, Lo1/l;->e:Lq1/f;

    .line 67
    .line 68
    invoke-static {v1}, Lq1/g;->b(I)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    move/from16 v17, v1

    .line 73
    .line 74
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const/16 v22, 0x0

    .line 79
    .line 80
    const v25, 0x1fdfff

    .line 81
    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v6, 0x0

    .line 86
    const/4 v7, 0x0

    .line 87
    const/4 v8, 0x0

    .line 88
    const/4 v9, 0x0

    .line 89
    const/4 v10, 0x0

    .line 90
    const/4 v11, 0x0

    .line 91
    const/4 v12, 0x0

    .line 92
    const/4 v13, 0x0

    .line 93
    const/4 v14, 0x0

    .line 94
    const/4 v15, 0x0

    .line 95
    const/16 v16, 0x0

    .line 96
    .line 97
    const/16 v18, 0x0

    .line 98
    .line 99
    const/16 v19, 0x0

    .line 100
    .line 101
    const/16 v20, 0x0

    .line 102
    .line 103
    const/16 v21, 0x0

    .line 104
    .line 105
    const/16 v23, 0x0

    .line 106
    .line 107
    const/16 v24, 0x0

    .line 108
    .line 109
    invoke-static/range {v3 .. v25}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v2, v3}, Lq1/f;->l(Lq1/i;)V

    .line 114
    .line 115
    .line 116
    iget-object v2, v2, Lq1/f;->e:Landroid/content/SharedPreferences;

    .line 117
    .line 118
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    const-string v3, "selected_count"

    .line 123
    .line 124
    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 132
    .line 133
    return-object v1

    .line 134
    nop

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
