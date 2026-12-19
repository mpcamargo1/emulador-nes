package com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Impl.Load;

import com.mpcamargo.emuladornes.constants.NESConstants;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.CPU;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Flag.Flag;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.ExecutableInstruction;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Parameters;

public class LDA_INDIRECT_X implements ExecutableInstruction {
    @Override
    public void execute(CPU cpu, Parameters parameters) throws Exception {
        int programCounter = cpu.getProgramCounter();
        int baseAddress = cpu.getBusHelper().read(programCounter++);
        int valueRegisterX = cpu.getRegisterHelper().getValueRegisterX();
        int targetAddress = (baseAddress + valueRegisterX) & 0xFF;

        int addressLow = cpu.getBusHelper().read(targetAddress);
        int addressHigh = cpu.getBusHelper().read((targetAddress + 1) & 0xFF);

        int searchAddress = (addressHigh << 8) | addressLow;
        int value = cpu.getBusHelper().read(searchAddress);

        if (value == 0x00) {
            cpu.getFlagHelper().addFlag(Flag.ZERO);
        } else {
            cpu.getFlagHelper().removeFlag(Flag.ZERO);
        }

        if ((value & NESConstants.MASK_BIT_7) != 0x00) {
            cpu.getFlagHelper().addFlag(Flag.NEGATIVE);
        }
        else {
            cpu.getFlagHelper().removeFlag(Flag.NEGATIVE);
        }

        cpu.getRegisterHelper().updateA(value);
        cpu.setProgramCounter(programCounter);
    }
}
