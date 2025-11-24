/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author amanda
 */
public class Estudante extends Pessoa{
    // Atributos
    protected String matricula = "";
    protected String curso = "";
    protected String campos = "";
   
    public Estudante() {}
    
    // Metodos
    public Estudante(String nome, String endereco, String telefone, String email, String matricula, String curso, String campos) {
        super(nome, endereco, telefone, email);
        this.matricula = matricula;
        this.curso = curso;
        this.campos = campos;
    }

    @Override
    public String toString() {
        return super.toString()+"\n Estudante{" + "matricula=" + matricula + ", curso=" + curso + ", campos=" + campos + '}';
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getCampos() {
        return campos;
    }

    public void setCampos(String campos) {
        this.campos = campos;
    }
}
