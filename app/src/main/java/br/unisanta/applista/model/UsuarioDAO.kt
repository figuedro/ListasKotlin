package br.unisanta.applista.model

interface UsuarioDAO {
    fun adicionarUsuario(usuario: Usuario)
    fun obterUsuarios(): List<Usuario>
}