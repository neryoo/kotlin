// Define a classe 'Carro' com encapsulamento
class Carro(marca: String, modelo: String, ano: Int) {
    // Propriedades privadas para encapsulamento
    private var _marca: String = marca
    private var _modelo: String = modelo
    private var _ano: Int = ano
    
    // Método para acessar a marca (leitura)
    fun getMarca(): String {
        return _marca
    }
    
    // Método para acessar e modificar o ano (leitura e escrita)
    fun setAno(novoAno: Int) {
        if (novoAno > 1900 && novoAno <= 2024) { // Exemplo de validação
            _ano = novoAno
            println("O ano do carro foi atualizado para $novoAno.")
        } else {
            println("Erro: Ano inválido.")
        }
    }
    
    // Método para exibir informações do carro
    fun exibirInformacoes() {
        println("Marca: $_marca, Modelo: $_modelo, Ano: $_ano")
    }
}

// Função principal (main)
fun main() {
    // Criando a primeira instância da classe Carro
    val carro1 = Carro("Toyota", "Corolla", 2022)
    println("--- Carro 1 ---")
    carro1.exibirInformacoes()
    
    // Tentando modificar uma propriedade privada (não é possível diretamente)
    // Isso geraria um erro de compilação: _marca is a private property
    // carro1._marca = "Honda" 

    // Usando o método público para acessar a marca
    println("A marca do Carro 1 é: ${carro1.getMarca()}")
    
    // Criando a segunda instância da classe Carro
    val carro2 = Carro("Ford", "Mustang", 1969)
    println("\n--- Carro 2 ---")
    carro2.exibirInformacoes()
    
    // Usando o método para modificar o ano
    carro2.setAno(2023)
    carro2.exibirInformacoes()
    
    // Tentando definir um ano inválido
    carro2.setAno(1800)
    carro2.exibirInformacoes()
}