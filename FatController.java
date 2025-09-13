package controller;

import Pilha_Matheus.Pilha;

public class FatController {

	public FatController() {
		
	}
	
	public long Fatorial(int n) {
		long v1 = 0;
		Pilha p = new Pilha();
		if (p.isEmpty()) {
			p.Push(n);
		}
		while (n > 1) {
			p.Push(n - 1);
			n--;
		}
		try {
			v1 = p.Pop();
			while (p.isEmpty() != true) {
				v1 = v1 * p.Pop();
			}
			p.Push((int) v1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return v1;
	}

}