package setting;

import com.raonsecure.oms.asm.command.DeregisterIn;
import com.raonsecure.oms.asm.context.LocalFailCountContext;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Debug' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes6.dex */
public final class DeployPhase {
    private static final /* synthetic */ DeployPhase[] $VALUES;
    public static final DeployPhase Debug;
    public static final DeployPhase Release;
    public static final DeployPhase Stage;
    int value;

    static {
        int i7 = 1;
        DeployPhase deployPhase = new DeployPhase(DeregisterIn.m536L("\\\u0002z\u0012\u007f"), 0, i7);
        Debug = deployPhase;
        int i8 = 2;
        DeployPhase deployPhase2 = new DeployPhase(LocalFailCountContext.L("|\u001cN\u000fJ"), i7, i8);
        Stage = deployPhase2;
        DeployPhase deployPhase3 = new DeployPhase(DeregisterIn.m536L("J\u0002t\u0002y\u0014}"), i8, 3);
        Release = deployPhase3;
        $VALUES = new DeployPhase[]{deployPhase, deployPhase2, deployPhase3};
    }

    private /* synthetic */ DeployPhase(String str, int i7, int i8) {
        this.value = i8;
    }

    public static DeployPhase valueOf(String str) {
        return (DeployPhase) Enum.valueOf(DeployPhase.class, str);
    }

    public static DeployPhase[] values() {
        return (DeployPhase[]) $VALUES.clone();
    }
}
