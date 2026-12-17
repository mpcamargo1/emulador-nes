package com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Impl.Load;

import com.mpcamargo.emuladornes.constants.NESConstants;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.CPU;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Flag.Flag;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.ExecutableInstruction;
import com.mpcamargo.emuladornes.core.HWDevices.CPU.Instruction.Parameters;

public class LDA_INDIRECT_Y implements ExecutableInstruction {
    @Override
    public void execute(CPU cpu, Parameters parameters) throws Exception {
        int programCounter = cpu.getProgramCounter();
        int pointerAddress = cpu.getBusHelper().read(programCounter++);

        int addressLow = cpu.getBusHelper().read(pointerAddress);
        int addressHigh = cpu.getBusHelper().read((pointerAddress + 1) & 0xFF);

        int baseAddress = (addressHigh << 8) | addressLow;
        int valueRegisterY = cpu.getRegisterHelper().getValueRegisterY();
        int baseAddressPlusOffset = (baseAddress + valueRegisterY) & 0xFFFF;
        int value = cpu.getBusHelper().read(baseAddressPlusOffset);

        // Page Cross
        if ((baseAddressPlusOffset >> 8) != addressHigh) {
            cpu.addExtraCycle();
        }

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
