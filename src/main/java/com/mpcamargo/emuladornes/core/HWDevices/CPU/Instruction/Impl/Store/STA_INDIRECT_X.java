package com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Impl.Store;

import com.mpcamargo.emuladornes.core.HWDevices.CPU.CPU;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.ExecutableInstruction;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Parameters;

public class STA_INDIRECT_X implements ExecutableInstruction {
    @Override
    public void execute(CPU cpu, Parameters parameters) throws Exception {
        int programCounter = cpu.getProgramCounter();
        int baseAddress = cpu.getBusHelper().read(programCounter++);
        int valueRegisterX = cpu.getRegisterHelper().getValueRegisterX();
        int searchAddress = (baseAddress + valueRegisterX) & 0xFF;

        int addressLow = cpu.getBusHelper().read(searchAddress);
        int addressHigh = cpu.getBusHelper().read((searchAddress + 1) & 0xFF);
        int finalAddress = (addressHigh << 8) | addressLow;

        int value = cpu.getRegisterHelper().getValueRegisterA();

        cpu.getBusHelper().write(finalAddress, value);
        cpu.setProgramCounter(programCounter);
    }
}
