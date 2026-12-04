/**
 * Um exemplo de agente que anda aleatoriamente na arena. Esse agente pode ser usado como base
 * para a criação de um agente mais esperto. Para mais informações sobre métodos que podem
 * ser utilizados, veja a classe Agente.java.
 * 
 * raimundo e comapany
 */

package br.uffs.cc.jarena;

public class Agente007 extends Agente
{
	private int passosFuga;

	public Agente007(Integer x, Integer y, Integer energia) {
		super(x, y, energia);
		setDirecao(geraDirecaoAleatoria());
	}
	
	public void pensa() {
		if(!podeMoverPara(getDirecao())) {
			int novaDirecao = geraDirecaoAleatoria();

			while(!podeMoverPara(novaDirecao)) {
				novaDirecao = geraDirecaoAleatoria();
			}

			setDirecao(novaDirecao);
		}

		// if(podeDividir() && getEnergia() >= 1000) {
		// 	divide();
		// }

		if(passosFuga > 0) {
			passosFuga--;
		}
	}
	
	public void recebeuEnergia() {
		setDirecao(NENHUMA_DIRECAO);
		para();
	}
	
	public void tomouDano(int energiaRestanteInimigo) {
		// Invocado quando o agente está na mesma posição que um agente inimigo
		// e eles estão batalhando (ambos tomam dano).

		if (energiaRestanteInimigo < 150 && getEnergia() > energiaRestanteInimigo) {
			// se inimigo tem pouca energia não foge
			return;
		} else {
			// se inimigo tem mais energia, foge
			setDirecao(geraDirecaoAleatoria());
			passosFuga = 5;
		}
	}
	
	public void ganhouCombate() {
		// Invocado se estamos batalhando e nosso inimigo morreu.
	}
	
	public void recebeuMensagem(String msg) {
		// Invocado sempre que um agente aliado próximo envia uma mensagem.
	}
	
	public String getEquipe() {
		return "007/";
	}
}
