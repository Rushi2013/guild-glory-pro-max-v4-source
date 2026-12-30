.class public final synthetic Lo1/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, Lo1/C;->d:I

    iput-object p1, p0, Lo1/C;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo1/C;->g:Ljava/lang/Object;

    iput-object p3, p0, Lo1/C;->h:Ljava/lang/Object;

    iput p4, p0, Lo1/C;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lo1/C;->d:I

    .line 2
    .line 3
    check-cast p1, LG/p;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    iget p2, p0, Lo1/C;->e:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, LG/d;->T(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Lo1/C;->f:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lq1/f;

    .line 24
    .line 25
    iget-object v1, p0, Lo1/C;->g:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Landroid/content/Context;

    .line 28
    .line 29
    iget-object v2, p0, Lo1/C;->h:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 32
    .line 33
    invoke-static {v0, v1, v2, p1, p2}, LY/d;->f(Lq1/f;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LG/p;I)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget p2, p0, Lo1/C;->e:I

    .line 43
    .line 44
    or-int/lit8 p2, p2, 0x1

    .line 45
    .line 46
    invoke-static {p2}, LG/d;->T(I)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iget-object v0, p0, Lo1/C;->f:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Ljava/lang/String;

    .line 53
    .line 54
    iget-object v1, p0, Lo1/C;->g:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Ljava/lang/String;

    .line 57
    .line 58
    iget-object v2, p0, Lo1/C;->h:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, LS/q;

    .line 61
    .line 62
    invoke-static {v0, v1, v2, p1, p2}, LY/d;->c(Ljava/lang/String;Ljava/lang/String;LS/q;LG/p;I)V

    .line 63
    .line 64
    .line 65
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 66
    .line 67
    return-object p1

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
