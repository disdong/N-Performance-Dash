package com.k7pe.performance;
/** Intake air candidate (MICOM 0x23 byte 2) reaches the snapshot with its own lease. */
public final class IntakeAirTest {
    static int checks;
    static void ck(boolean value,String why){checks++;if(!value)throw new AssertionError(why);}
    static long ms(long n){return n*1000000L;}
    static byte[] payload(int raw){return new byte[]{0,0,(byte)raw,0,0,0,0,0};}
    public static void main(String[] args){
        IntakeVoltageCandidate c=IntakeVoltageCandidate.decode(0x23,payload(104));
        ck(c!=null&&c.candidate!=null&&c.candidate==30.0,"raw 104 -> 30.0 C");
        ck(IntakeVoltageCandidate.decode(0x23,payload(96)).candidate==24.0,"raw 96 -> 24.0 C");
        ck(IntakeVoltageCandidate.decode(0x23,payload(0)).candidate==null,"raw 0 boundary hidden");
        ck(IntakeVoltageCandidate.decode(0x23,payload(255)).candidate==null,"raw 255 boundary hidden");
        ck(!c.physicalMappingVerified,"still marked unverified");
        LiveModel m=new LiveModel();
        ck(m.snapshot(0).intake==null&&m.snapshot(0).intakeLeaseMs==0,"no intake before data");
        m.stream(0);m.auxiliary(c,0);
        LiveModel.Snapshot s=m.snapshot(ms(500));
        ck(s.intake!=null&&s.intake==30.0&&s.intakeRaw==104,"intake shown while fresh");
        ck(s.intakeLeaseMs==1000,"intake lease follows the record age");
        ck(s.remainingMs.length==14,"v13 lease order unchanged");
        m.stream(ms(1400));
        ck(m.snapshot(ms(1600)).intake==null,"stale intake hidden");
        m.auxiliary(IntakeVoltageCandidate.decode(0x23,payload(110)),ms(1600));
        ck(m.snapshot(ms(1600)).intake==34.5,"new record replaces old");
        byte[] bat={(byte)0x89,(byte)0x82,88,(byte)0xcc,(byte)0xa0,36,100,96};
        IntakeVoltageCandidate v=IntakeVoltageCandidate.decode(0x07,bat);
        ck(Math.abs(v.currentA-6.49)<1e-9,"battery current raw 0x8289 -> 6.49 A");
        ck(Math.abs(v.candidate-14.396)<1e-4,"voltage unchanged");
        m.auxiliary(v,ms(1600));
        ck(m.snapshot(ms(1600)).batteryCurrent==6.49,"current shown with voltage");
        ck(m.snapshot(ms(1600)).batterySoc==88.0,"battery SOC byte 2 shown with voltage");
        bat[2]=(byte)0xff;m.auxiliary(IntakeVoltageCandidate.decode(0x07,bat),ms(1600));
        ck(m.snapshot(ms(1600)).batterySoc==null&&m.snapshot(ms(1600)).voltage!=null,"SOC over 100 hidden, voltage kept");
        bat[2]=88;
        bat[6]=(byte)0xe4;m.auxiliary(IntakeVoltageCandidate.decode(0x07,bat),ms(1600));
        ck(m.snapshot(ms(1600)).batteryCurrent==null,"invalid sensor hides current too");
        ck(m.snapshot(ms(1600)).batterySoc==null,"invalid sensor hides SOC too");
        m.streamClosed();
        ck(m.snapshot(ms(1600)).intake==null,"closed stream clears intake");
        System.out.println("INTAKE_AIR_CHECKS="+checks);
    }
}
