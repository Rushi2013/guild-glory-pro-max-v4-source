.class public final synthetic Lo1/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Z

.field public final synthetic h:Lkotlin/jvm/functions/Function0;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lf0/e;ZLS/q;Lkotlin/jvm/functions/Function0;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lo1/y;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/y;->e:Ljava/lang/Object;

    iput-object p2, p0, Lo1/y;->f:Ljava/lang/Object;

    iput-boolean p3, p0, Lo1/y;->g:Z

    iput-object p4, p0, Lo1/y;->i:Ljava/lang/Object;

    iput-object p5, p0, Lo1/y;->h:Lkotlin/jvm/functions/Function0;

    iput p6, p0, Lo1/y;->j:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lf0/e;ZLkotlin/jvm/functions/Function0;LS/q;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lo1/y;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/y;->e:Ljava/lang/Object;

    iput-object p2, p0, Lo1/y;->f:Ljava/lang/Object;

    iput-boolean p3, p0, Lo1/y;->g:Z

    iput-object p4, p0, Lo1/y;->h:Lkotlin/jvm/functions/Function0;

    iput-object p5, p0, Lo1/y;->i:Ljava/lang/Object;

    iput p6, p0, Lo1/y;->j:I

    return-void
.end method

.method public synthetic constructor <init>(Lq1/i;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V
    .locals 1

    .line 3
    const/4 v0, 0x2

    iput v0, p0, Lo1/y;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/y;->e:Ljava/lang/Object;

    iput-boolean p2, p0, Lo1/y;->g:Z

    iput-object p3, p0, Lo1/y;->h:Lkotlin/jvm/functions/Function0;

    iput-object p4, p0, Lo1/y;->f:Ljava/lang/Object;

    iput-object p5, p0, Lo1/y;->i:Ljava/lang/Object;

    iput p6, p0, Lo1/y;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lo1/y;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lo1/y;->j:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v7

    .line 22
    iget-object p1, p0, Lo1/y;->e:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v1, p1

    .line 25
    check-cast v1, Lq1/i;

    .line 26
    .line 27
    iget-boolean v2, p0, Lo1/y;->g:Z

    .line 28
    .line 29
    iget-object v3, p0, Lo1/y;->h:Lkotlin/jvm/functions/Function0;

    .line 30
    .line 31
    iget-object p1, p0, Lo1/y;->f:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v4, p1

    .line 34
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 35
    .line 36
    iget-object p1, p0, Lo1/y;->i:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v5, p1

    .line 39
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 40
    .line 41
    invoke-static/range {v1 .. v7}, LY/d;->g(Lq1/i;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;LG/p;I)V

    .line 42
    .line 43
    .line 44
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 45
    .line 46
    return-object p1

    .line 47
    :pswitch_0
    move-object v1, p1

    .line 48
    check-cast v1, LG/p;

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    iget p1, p0, Lo1/y;->j:I

    .line 56
    .line 57
    or-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    invoke-static {p1}, LG/d;->T(I)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-object p1, p0, Lo1/y;->e:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v4, p1

    .line 66
    check-cast v4, Ljava/lang/String;

    .line 67
    .line 68
    iget-object p1, p0, Lo1/y;->f:Ljava/lang/Object;

    .line 69
    .line 70
    move-object v3, p1

    .line 71
    check-cast v3, Lf0/e;

    .line 72
    .line 73
    iget-object v5, p0, Lo1/y;->h:Lkotlin/jvm/functions/Function0;

    .line 74
    .line 75
    iget-object p1, p0, Lo1/y;->i:Ljava/lang/Object;

    .line 76
    .line 77
    move-object v2, p1

    .line 78
    check-cast v2, LS/q;

    .line 79
    .line 80
    iget-boolean v6, p0, Lo1/y;->g:Z

    .line 81
    .line 82
    invoke-static/range {v0 .. v6}, LY/d;->I(ILG/p;LS/q;Lf0/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V

    .line 83
    .line 84
    .line 85
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 86
    .line 87
    return-object p1

    .line 88
    :pswitch_1
    move-object v1, p1

    .line 89
    check-cast v1, LG/p;

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    iget p1, p0, Lo1/y;->j:I

    .line 97
    .line 98
    or-int/lit8 p1, p1, 0x1

    .line 99
    .line 100
    invoke-static {p1}, LG/d;->T(I)I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    iget-object p1, p0, Lo1/y;->e:Ljava/lang/Object;

    .line 105
    .line 106
    move-object v4, p1

    .line 107
    check-cast v4, Ljava/lang/String;

    .line 108
    .line 109
    iget-object p1, p0, Lo1/y;->f:Ljava/lang/Object;

    .line 110
    .line 111
    move-object v3, p1

    .line 112
    check-cast v3, Lf0/e;

    .line 113
    .line 114
    iget-object p1, p0, Lo1/y;->i:Ljava/lang/Object;

    .line 115
    .line 116
    move-object v2, p1

    .line 117
    check-cast v2, LS/q;

    .line 118
    .line 119
    iget-object v5, p0, Lo1/y;->h:Lkotlin/jvm/functions/Function0;

    .line 120
    .line 121
    iget-boolean v6, p0, Lo1/y;->g:Z

    .line 122
    .line 123
    invoke-static/range {v0 .. v6}, LY/d;->k(ILG/p;LS/q;Lf0/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V

    .line 124
    .line 125
    .line 126
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 127
    .line 128
    return-object p1

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
