package Prototype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void testClone() throws CloneNotSupportedException {
        Funcionario funcionario = new Funcionario(123, "João Silva", new Empresa("Tech Solutions LTDA", "12.345.678/0001-90"), "TI");

        Funcionario funcionarioClone = funcionario.clone();
        funcionarioClone.setId(456);
        funcionarioClone.setNome("Maria Santos");
        funcionarioClone.getEmpresa().setCnpj("98.765.432/0001-10");

        assertEquals("Funcionario{id=123, nome='João Silva', empresa=Empresa{razaoSocial='Tech Solutions LTDA', cnpj='12.345.678/0001-90'}, departamento='TI'}", funcionario.toString());
        assertEquals("Funcionario{id=456, nome='Maria Santos', empresa=Empresa{razaoSocial='Tech Solutions LTDA', cnpj='98.765.432/0001-10'}, departamento='TI'}", funcionarioClone.toString());
    }
}