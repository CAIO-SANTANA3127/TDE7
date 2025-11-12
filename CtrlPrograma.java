// Nome: Caio Santana

package controller;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Scanner;

public class CtrlPrograma {

	public static void main(String[] args) {

		Scanner teclado = new Scanner(System.in);
		System.out.println("Entre com o nome da classe (ex: Pessoa, model.Pessoa, Estudante, Equipamento): ");
		String nomeDaClasse = teclado.nextLine().trim();

		if (!nomeDaClasse.contains(".")) {
			nomeDaClasse = "model." + nomeDaClasse;
		}

		try {
			Class<?> umaClasse = Class.forName(nomeDaClasse);
			System.out.println("Instanciando um objeto da " + umaClasse.getName());

			Constructor<?> construtorComAssinaturaVazia = umaClasse.getConstructor();

			Object novoObjeto = construtorComAssinaturaVazia.newInstance();
			System.out.println("Estado inicial do objeto: " + novoObjeto);
			System.out.println();

			for (Field atributo : umaClasse.getDeclaredFields()) {
				String nomeAtributo = atributo.getName();
				String nomeMetodoSet = "set" + Character.toUpperCase(nomeAtributo.charAt(0))
						+ nomeAtributo.substring(1);
				Class<?> tipoAtributo = atributo.getType();

				try {
					if (tipoAtributo.equals(String.class)) {
						Method metodoSet = umaClasse.getMethod(nomeMetodoSet, String.class);
						System.out.println("Entre com o valor (String) para " + nomeAtributo + ": ");
						String valor = teclado.nextLine();
						metodoSet.invoke(novoObjeto, valor);

					} else if (tipoAtributo.equals(int.class) || tipoAtributo.equals(Integer.class)) {
						Method metodoSet = umaClasse.getMethod(nomeMetodoSet, tipoAtributo);
						System.out.println("Entre com o valor (int) para " + nomeAtributo + ": ");
						int valorInt;
						while (true) {
							String linha = teclado.nextLine();
							try {
								valorInt = Integer.parseInt(linha);
								break;
							} catch (NumberFormatException e) {
								System.out.println("Valor inválido para int. Digite novamente:");
							}
						}
						metodoSet.invoke(novoObjeto, valorInt);

					} else if (tipoAtributo.equals(double.class) || tipoAtributo.equals(Double.class)) {
						Method metodoSet = umaClasse.getMethod(nomeMetodoSet, tipoAtributo);
						System.out.println("Entre com o valor (double) para " + nomeAtributo + ": ");
						double valorDouble;
						while (true) {
							String linha = teclado.nextLine();
							try {
								valorDouble = Double.parseDouble(linha);
								break;
							} catch (NumberFormatException e) {
								System.out.println("Valor inválido para double. Digite novamente:");
							}
						}
						metodoSet.invoke(novoObjeto, valorDouble);

					} else {
						System.out.println("Não foi prevista a leitura de valor para um atributo do tipo "
								+ tipoAtributo.getName());
					}
				} catch (NoSuchMethodException e) {
					System.out.println("Método set não encontrado para o atributo " + nomeAtributo + ": " + e.getMessage());
				} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
					System.out.println("Erro ao invocar método set para o atributo " + nomeAtributo + ": " + e);
				}

				System.out.println("Estado do Objeto: " + novoObjeto);
				System.out.println();
			}

		} catch (ClassNotFoundException e) {
			System.out.println("Classe " + nomeDaClasse + " não encontrada");
		} catch (NoSuchMethodException | SecurityException | InstantiationException | IllegalAccessException
				| IllegalArgumentException | InvocationTargetException e) {
			System.out.println("Erro: " + e);
		} finally {
			teclado.close();
		}
	}
}
