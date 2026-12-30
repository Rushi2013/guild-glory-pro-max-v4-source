.class public final Lw/V;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lw/Z;


# direct methods
.method public synthetic constructor <init>(Lw/Z;I)V
    .locals 0

    .line 1
    iput p2, p0, Lw/V;->e:I

    iput-object p1, p0, Lw/V;->f:Lw/Z;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lw/V;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw/V;->f:Lw/Z;

    .line 7
    .line 8
    invoke-interface {v0}, Lw/Z;->onCancel()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    return-object v0

    .line 14
    :pswitch_0
    iget-object v0, p0, Lw/V;->f:Lw/Z;

    .line 15
    .line 16
    invoke-interface {v0}, Lw/Z;->a()V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 20
    .line 21
    return-object v0

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
