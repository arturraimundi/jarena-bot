
# Estratégia do Agente007
 
**Equipe:** 007
**Integrantes:** Danieli do N. Dalla Vecchia e Kaua de Liz Oliveira

## Como o agente funciona
 
- **Anda de forma aleatória:** segue em linha reta e, ao chegar na borda do mapa, escolhe outra direção. 
- **Economiza ao achar cogumelo:** quando recebe energia de um cogumelo, fica parado por 25 turnos. Ao vencer um combate, também fica parado 25 turnos.
- **Fica parado com pouca energia:** com 300 de energia ou menos, para de andar para gastar menos.
- **Foge de combate perigoso:** se o inimigo tem pouca energia e menos que a nossa, o agente continua lutando para ganhar o bônus. Caso contrário, muda de direção e foge.
- **Não se divide:** decidimos manter um agente só.
- **Comunicação:** quando um agente recebe energia de um cogumelo, ele envia aos aliados próximos a mensagem `id;x;y` (quem avisou e onde está).
- **Reação:** ao receber uma mensagem, só os aliados com energia de 600 ou menos recalculam a direção para ir até o alvo.

## Limitações conhecidas
 
- Os cogumelos se movem, então a posição avisada pode estar desatualizada. O alvo é refeito quando um aliado envia um novo aviso.
- Se o agente chegar ao alvo e não houver mais cogumelo, ele volta a andar normalmente.
