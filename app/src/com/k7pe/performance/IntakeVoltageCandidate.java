package com.k7pe.performance;

/** Pure V039 PCAN/DH19 candidate extraction; caller gates exact profile/outer/classic record. */
public final class IntakeVoltageCandidate {
    public static final int VOLTAGE_FUNCTION=0x07,INTAKE_FUNCTION=0x23;
    public final String field,unit,formula,mappingStatus;
    public final int functionCode,rawValue,rawOffset,stateBit,invalidBit,errorBit,socRaw;
    public final Double candidate;
    /** BAT11 battery sensor current, bits 0-15 x0.01 - 327.68 A (positive = charging). Null for the intake record. */
    public final Double currentA;public final int currentRaw;
    public final boolean boundaryValue,physicalMappingVerified=false;
    public final String validity="unknown";
    private IntakeVoltageCandidate(int fn,byte[] payload) {
        functionCode=fn;
        if(fn==VOLTAGE_FUNCTION){
            field="voltage";rawOffset=3;
            rawValue=((payload[4]&0x3f)<<8)|(payload[3]&255);
            candidate=Double.valueOf((float)(rawValue*0.001d)+6.0f);
            unit="V";formula="((float)(raw14 * 0.001)) + 6.0f";
            mappingStatus="OEM_parseBAT11_formula_candidate";
            stateBit=(payload[5]>>>7)&1;invalidBit=(payload[6]>>>7)&1;errorBit=(payload[7]>>>7)&1;socRaw=payload[2]&255;
            // Selection has no explicit raw sentinel rejection; boundaries remain hypotheses.
            boundaryValue=rawValue==0||rawValue==0x3fff;
            // YG drive log: 18 A right after start tapering to 7 A while SOC rose 86->89 %.
            currentRaw=((payload[1]&255)<<8)|(payload[0]&255);
            currentA=currentRaw==0||currentRaw==0xffff?null:Double.valueOf(Math.round((currentRaw*0.01d-327.68d)*100d)/100d);
        }else{
            currentRaw=-1;currentA=null;
            field="intake";rawOffset=2;rawValue=payload[2]&255;
            boundaryValue=rawValue==0||rawValue==255;
            // YG drive log: raw 104..110 idling, 96 at 90 km/h. The 0.75/-48 scale
            // (same as coolant) gives 24..34 C; raw-40 would read 56..70 C. Unverified.
            candidate=boundaryValue?null:Double.valueOf(rawValue*0.75d-48d);unit="C";formula="raw * 0.75 - 48";
            mappingStatus="YG_drive_log_IAT_candidate_byte2_0.75_minus48_unverified";
            stateBit=invalidBit=errorBit=socRaw=-1;
        }
    }
    public static IntakeVoltageCandidate decode(int function,byte[] payload){
        if(payload==null||payload.length!=8||(function!=VOLTAGE_FUNCTION&&function!=INTAKE_FUNCTION))return null;
        return new IntakeVoltageCandidate(function,payload);
    }
}
