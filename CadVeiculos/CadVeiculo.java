import java.util.ArrayList;
import java.util.List;

List<String> veiculos = new ArrayList<>();

void main(){
    IO.println("Bem vindo ao Sistema CadVeiculos");
    String menu = """
            
            ========== MENU DE OPÇÕES ==========
            1 - Cadastrar Veículo
            2 - Listar Veículos
            3 - Remover Veículo (por índice)
            4 - Remover Veículo (por nome)
            5 - Buscar Veículo
            6 - Editar Veículo
            0 - Sair
            ====================================
            """;
    int opcao;
    do {
        IO.println(menu);
        opcao = input.scanInt("Digite a opção desejada: ");
        
        switch (opcao) {
            case 1 -> {
                cadastrar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 2 -> {
                listar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 3 -> {
                removerPorIndice();
                IO.readln("Pressione Enter para Continuar");
            }
            case 4 -> {
                removerPorNome();
                IO.readln("Pressione Enter para Continuar");
            }
            case 5 -> {
                buscar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 6 -> {
                editar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 0 -> {
                IO.println("Volte sempre!!!");
            }
            default -> {
                IO.println("Opção Inválida");
                IO.readln("Pressione Enter para Continuar");
            }
        }
    } while (opcao != 0);
}

boolean existeVeiculo(String nomeBuscar) {
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nomeBuscar)) {
            return true;
        }
    }
    return false;
}

void ordenarLista() {
    for (int i = 0; i < veiculos.size() - 1; i++) {
        for (int j = 0; j < veiculos.size() - i - 1; j++) {
            if (veiculos.get(j).compareToIgnoreCase(veiculos.get(j + 1)) > 0) {
                String aux = veiculos.get(j);
                veiculos.set(j, veiculos.get(j + 1));
                veiculos.set(j + 1, aux);
            }
        }
    }
}

void cadastrar() {
    String veiculo = IO.readln("Digite o nome do novo veículo: ").trim();
    
    if (veiculo.isEmpty()) {
        IO.println("Nome do veículo inválido!");
    } else if (existeVeiculo(veiculo)) {
        IO.println("Erro: Este veículo já está cadastrado!");
    } else {
        veiculos.add(veiculo);
        IO.println("Veículo cadastrado com sucesso!");
    }
}

void listar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia.");
        return;
    }
    
    ordenarLista();
    IO.println("\n--- Lista de Veículos ---");
    IO.println("Total de veículos cadastrados: " + veiculos.size());
    
    for (int i = 0; i < veiculos.size(); i++) {
        IO.println((i + 1) + " - " + veiculos.get(i));
    }
}

void removerPorIndice() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia. Não há o que remover.");
        return;
    }
    
    listar();
    int indice = input.scanInt("Digite o número (índice) do veículo a ser removido: ");
    
    if (indice >= 1 && indice <= veiculos.size()) {
        String removido = veiculos.remove(indice - 1);
        IO.println("Veículo '" + removido + "' removido com sucesso!");
    } else {
        IO.println("Índice inválido!");
    }
}

void removerPorNome() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia. Não há o que remover.");
        return;
    }
    
    String nome = IO.readln("Digite o nome do veículo a ser removido: ").trim();
    boolean removido = false;
    
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nome)) {
            veiculos.remove(i);
            IO.println("Veículo removido com sucesso!");
            removido = true;
            break;
        }
    }
    
    if (!removido) {
        IO.println("Veículo não encontrado no cadastro.");
    }
}

void buscar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia.");
        return;
    }
    
    ordenarLista();
    IO.println("Total de veículos cadastrados: " + veiculos.size());
    
    String nomeBusca = IO.readln("Digite o nome do veículo que deseja buscar: ").trim();
    
    if (existeVeiculo(nomeBusca)) {
        IO.println("Resultado: O veículo '" + nomeBusca + "' ESTÁ na lista.");
    } else {
        IO.println("Resultado: O veículo '" + nomeBusca + "' NÃO foi encontrado.");
    }
}

void editar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia. Não há o que editar.");
        return;
    }
    
    listar();
    int indice = input.scanInt("Digite o número (índice) do veículo que deseja editar: ");
    
    if (indice >= 1 && indice <= veiculos.size()) {
        String novoNome = IO.readln("Digite o novo nome para o veículo: ").trim();
        
        if (novoNome.isEmpty()) {
            IO.println("Nome inválido! A edição foi cancelada.");
            return;
        }
        
        boolean duplicado = false;
        for (int i = 0; i < veiculos.size(); i++) {
            if (i != (indice - 1) && veiculos.get(i).equalsIgnoreCase(novoNome)) {
                duplicado = true;
                break;
            }
        }
        
        if (duplicado) {
            IO.println("Erro: Este nome já pertence a outro veículo cadastrado!");
        } else {
            veiculos.set(indice - 1, novoNome);
            IO.println("Veículo editado com sucesso!");
        }
        
    } else {
        IO.println("Índice inválido!");
    }
}