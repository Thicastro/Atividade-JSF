package br.com.cadUser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named(value = "pessoaClass")
@RequestScoped
public class Pessoa implements Serializable {

	private static final long serialVersionUID = 1L;

	private String nome;
	private List<String> nomesCadastrados = new ArrayList<>();

	public void adicionar() {
		boolean existe = false;
		for (String n : nomesCadastrados) {
			if (n.equalsIgnoreCase(this.nome)) {
				existe = true;
				break;
			}
		}

		if (existe) {
			FacesContext.getCurrentInstance().addMessage("campoNome",
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Este nome já foi cadastrado!", null));
		} else if (nome != null && !nome.trim().isEmpty()) {
			nomesCadastrados.add(this.nome);
			this.nome = "";
		}
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<String> getNomesCadastrados() {
		return nomesCadastrados;
	}

	public void setNomesCadastrados(List<String> nomesCadastrados) {
		this.nomesCadastrados = nomesCadastrados;
	}
}