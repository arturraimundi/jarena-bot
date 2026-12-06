/*
Integrantes: 
- Danieli do N. Dalla Vecchia
- Kaua de Liz Oliveira
 */

package br.uffs.cc.jarena;

public class Agente007 extends Agente
{
	private int passosFuga;
	private int economizando;
	private int alvoX = -1, alvoY = -1; // onde o aliado achou cogumelo

	public Agente007(Integer x, Integer y, Integer energia) {
		super(x, y, energia);
		setDirecao(geraDirecaoAleatoria());
	}
	
	public void pensa() {
		if(alvoX >= 0 && passosFuga == 0) {
			// se tem um alvo e não está fugindo, vai para esse alvo
			int dx = alvoX - getX();
			int dy = alvoY - getY();

			if(Math.abs(dx) < 15 && Math.abs(dy) < 15) {
				//limpa o alvo se chegou perto
				alvoX = -1;
				alvoY = -1;
			} else {
				//seta nova direção para ir em direção ao alvo
				if(Math.abs(dx) >= Math.abs(dy)) {
					if(dx > 0) {
						setDirecao(DIREITA);
					} else {
						setDirecao(ESQUERDA);
					}
				} else {
					if(dy > 0) {
						setDirecao(BAIXO);
					} else {
						setDirecao(CIMA);
					}
				}

				return; 
			}
		}

		if(passosFuga > 0) {
			passosFuga--;
		}else if(economizando > 0 || getEnergia() <= 300) {
			// fica parado se economizando for positivo ou se tiver pouca energia
			economizando--;
			para();
			return;
		}

		if(!podeMoverPara(getDirecao()) || isParado()) {
			int novaDirecao = geraDirecaoAleatoria();

			while(!podeMoverPara(novaDirecao)) {
				novaDirecao = geraDirecaoAleatoria();
			}

			setDirecao(novaDirecao);
		}
	}
	
	public void recebeuEnergia() {
		economizando = 25;

		// avisa aliados próximos que achou cogumelo
		String msg = getId() + ";" + getX() + ";" + getY();
		enviaMensagem(msg);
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
		// quando vence, para o turno para economizar
		economizando = 25;
		para();
	}
	
	public void recebeuMensagem(String msg) {
		// Invocado sempre que um agente aliado próximo envia uma mensagem.
		try {
			String[] p = msg.split(";");

			if(p[0].equals("" + getId()) || getEnergia() > 600) {
				return;
			}

			alvoX = Integer.parseInt(p[1]);
			alvoY = Integer.parseInt(p[2]);
		} catch (Exception e) {
			// ignora
		}
	}
	
	public String getEquipe() {
		return "007/";
	}
}
