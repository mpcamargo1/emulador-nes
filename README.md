# 🎮 Emulador NES (Java)

Um emulador do **Nintendo Entertainment System (NES)** desenvolvido em Java do zero, com foco educacional para estudo de arquitetura de computadores, decodificação de instruções e emulação de hardware de baixo nível.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17+
- **Interface Gráfica:** JavaFX (Canvas / FXML)
- **Gerenciador de Dependências:** Maven
- **Testes Unitários:** JUnit 5

---

## 🏗️ Arquitetura do Sistema

- **CPU:** Ricoh 2A03 (baseado no MOS 6502, sem modo BCD)
- **PPU:** Ricoh 2C02 (Picture Processing Unit)
- **Barramento (Bus):** Mapeamento de memória, RAM interna (com espelhamento) e acesso aos periféricos
- **Mappers:** Suporte inicial planejado para NROM (Mapper 0)

---

## 📁 Estrutura do Projeto

```text
emulador-nes/
├── pom.xml                                  # Configuração Maven e dependências (JavaFX, JUnit 5)
└── src/main/
    ├── java/
    │   ├── module-info.java                 # Definição do módulo Java
    │   └── com/mpcamargo/emuladornes/
    │       ├── constants/
    │       │   └── NESConstants.java        # Constantes globais (memória, resolução 256x240, máscaras)
    │       ├── gui/app/
    │       │   ├── NESApplication.java      # Ponto de entrada JavaFX e loop principal
    │       │   └── NESController.java       # Controlador FXML e renderização no Canvas
    │       └── core/
    │           ├── Bus.java                 # Barramento de memória (64 KB, RAM e espelhamento)
    │           ├── NES/
    │           │   └── NES.java             # Orquestração entre CPU e PPU
    │           └── HWDevices/
    │               ├── Clockable/
    │               │   └── Clockable.java   # Interface para dispositivos sincronizados por clock
    │               ├── PPU/
    │               │   └── PPU.java         # Picture Processing Unit (Ricoh 2C02)
    │               └── CPU/
    │                   ├── CPU.java         # Núcleo do processador 6502/2A03 e ciclo fetch/execute
    │                   ├── Decoder/
    │                   │   └── Decoder.java # Decodificação de opcodes para instruções
    │                   ├── Flag/
    │                   │   └── Flag.java    # Flags do registrador de status (P)
    │                   ├── Registers/       # Registradores internos (Register, A, X, Y)
    │                   ├── Stack/
    │                   │   └── Stack.java   # Pilha do sistema ($0100–$01FF)
    │                   ├── Helper/          # Helpers de acesso (Bus, Flag, Register, Stack)
    │                   └── Instruction/
    │                       ├── Instruction.java           # Tabela de opcodes, modos e ciclos
    │                       ├── AddressingMode.java        # Modos de endereçamento do 6502
    │                       ├── ExtraCycleCondition.java   # Condições de ciclos extras
    │                       ├── Parameters.java            # Metadados de cada instrução
    │                       ├── ExecutableInstruction.java # Contrato de execução das instruções
    │                       └── Impl/                      # Implementações agrupadas por categoria
    │                           ├── Branch/                # Desvios condicionais (BEQ, BNE, BPL, BMI, BCC, BCS, BVC, BVS)
    │                           ├── Compare/               # Comparações (CMP)
    │                           ├── Decrement/             # Decremento (DEX, DEY)
    │                           ├── Flag/                  # Controle de flags (CLC, SEC, CLI, SEI, CLV, CLD, SED)
    │                           ├── Increment/             # Incremento (INX, INY, INC)
    │                           ├── Jump/                  # Saltos (JMP)
    │                           ├── Load/                  # Carga em registradores (LDA, LDX, LDY)
    │                           ├── Register/              # Transferências entre registradores (TAX, TXA, TAY, TYA, TSX, TXS)
    │                           ├── Store/                 # Escrita em memória (STA)
    │                           ├── BRK.java               # Interrupção por software
    │                           └── NOP.java               # Sem operação
    └── resources/com/mpcamargo/emuladornes/
        └── nes-view.fxml                    # Layout da interface gráfica JavaFX
```

---

## 🚀 Status do Projeto e Roadmap

### Fase 1: Fundação e Estrutura ✅
- [x] Estrutura do projeto Maven + JavaFX
- [x] Implementação inicial do barramento (`Bus`) com memória RAM e espelhamento

### Fase 2: Emulação da CPU (Ricoh 2A03) 🟡 (Em andamento)
- [x] Registradores (`A`, `X`, `Y`, `PC`, `SP`) e Registrador de Status (`P`)
- [x] Mecanismo de Pilha (operações de 8-bit e 16-bit)
- [x] Instruções de Flag (`CLC`, `SEC`, `CLI`, `SEI`, `CLV`, `CLD`, `SED`)
- [x] Instruções de Transferência (`TAX`, `TXA`, `TAY`, `TYA`, `TSX`, `TXS`)
- [x] Comparações (`CMP` nos modos existentes)
- [x] Saltos incondicionais (`JMP` Absoluto e Indireto com tratamento do bug histórico de virada de página)
- [x] Incremento e decremento de registradores (`INX`, `INY`, `DEX`, `DEY`)
- [x] Demais Desvios Condicionais (`BNE`, `BPL`, `BMI`, `BCC`, `BCS`, `BVC`, `BVS`)
- [ ] Instruções de Carga e Escrita (`LDA`, `STA`, `LDX`, `STX`, `LDY`, `STY`)
- [ ] Aritmética e Lógica (`ADC`, `SBC`, `AND`, `ORA`, `EOR`, `BIT`)
- [ ] Rotações e Deslocamentos (`ASL`, `LSR`, `ROL`, `ROR`)
- [ ] Sub-rotinas e Interrupções (`JSR`, `RTS`, `BRK`, `RTI`, `NMI`, `IRQ`)


### Fase 3: Carregador de ROMs (iNES) e Mappers ⏳
- [ ] Leitura e validação do cabeçalho `.nes` (iNES Header)
- [ ] Mapeador básico NROM (Mapper 0)
- [ ] Validação automatizada da CPU contra a ROM oficial `nestest.nes`

### Fase 4: PPU (Picture Processing Unit) ⏳
- [ ] Mapeamento de memória da PPU (VRAM, Paletas, OAM)
- [ ] Renderização de Pattern Tables e Nametables (Background)
- [ ] Renderização de Sprites (Foreground / OAM)
- [ ] Geração da interrupção NMI no início do VBlank

### Fase 5: Entrada e Áudio (APU) ⏳
- [ ] Mapeamento do Controle (Shift register `$4016`/`$4017`) via teclado
- [ ] Canais básicos de som da APU (Pulse, Triangle, Noise)

---

## 💻 Como Executar

### Pré-requisitos:
- JDK 17 ou superior
- Maven instalado (ou integrado à sua IDE, como IntelliJ IDEA ou Eclipse)

### Executando via terminal:
```bash
mvn clean compile javafx:run
```

---

## 📚 Referências Úteis

- [Nesdev Wiki](https://www.nesdev.org/wiki/) - A principal documentação comunitária da arquitetura do NES
- [The B Flag & 6502 Status Register](https://www.nesdev.org/wiki/Status_flags#The_B_flag) - Detalhamento das flags e pilha do 6502
- [Visual 6502](http://visual6502.org/) - Simulador a nível de transistores do 6502
