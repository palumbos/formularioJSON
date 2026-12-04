
package br.com.formulariojson;

public class RegistroFormulario {

    private String nome;
    private String email;
    private String telefone;
    private String curso;
    private String turno;
    private String observacoes;

    public RegistroFormulario() {
    }

    public RegistroFormulario(String nome, String email,
            String telefone, String curso,
            String turno, String observacoes) {

        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.curso = curso;
        this.turno = turno;
        this.observacoes = observacoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}

