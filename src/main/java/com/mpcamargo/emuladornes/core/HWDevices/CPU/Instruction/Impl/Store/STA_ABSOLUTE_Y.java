package com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Impl.Store;

import com.mpcamargo.emuladornes.core.HWDevices.CPU.CPU;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.ExecutableInstruction;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Parameters;

public class STA_ABSOLUTE_Y implements ExecutableInstruction {
    @Override
    public void execute(CPU cpu, Parameters parameters) throws Exception {
        int programCounter = cpu.getProgramCounter();
        int addressLow = cpu.getBusHelper().read(programCounter++);
        int addressHigh = cpu.getBusHelper().read(programCounter++);

        int baseAddress = (addressHigh << 8) | addressLow;
        int valueRegisterY = cpu.getRegisterHelper().getValueRegisterY();
        int finalAddress = (baseAddress + valueRegisterY) & 0xFFFF;
        int value = cpu.getRegisterHelper().getValueRegisterA();

        cpu.getBusHelper().write(finalAddress, value);
        cpu.setProgramCounter(programCounter);
    }
}
