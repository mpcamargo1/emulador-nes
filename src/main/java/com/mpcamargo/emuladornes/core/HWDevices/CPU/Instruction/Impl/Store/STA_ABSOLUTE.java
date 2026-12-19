package com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Impl.Store;

import com.mpcamargo.emuladornes.core.HWDevices.CPU.CPU;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.ExecutableInstruction;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Parameters;

public class STA_ABSOLUTE implements ExecutableInstruction {
    @Override
    public void execute(CPU cpu, Parameters parameters) throws Exception {
        int programCounter = cpu.getProgramCounter();
        int addressLow = cpu.getBusHelper().read(programCounter++);
        int addressHigh = cpu.getBusHelper().read(programCounter++);
        int finalAddress = (addressHigh << 8) | addressLow;
        int value = cpu.getRegisterHelper().getValueRegisterA();

        cpu.getBusHelper().write(finalAddress, value);
        cpu.setProgramCounter(programCounter);
    }
}
