package controller;

import biblioteca.bubblesort.mpordeus.Operacoes;
import biblioteca.mergesort.mpordeus.OperacoesMerge;

public class ClasseControllerEx5 {

	public ClasseControllerEx5() {
		super();
	}

	public void Bubble(int vet[]) {
		Operacoes opb = new Operacoes();
		
		opb.FBubbleSort(vet);
		for(int i : vet) {
			System.out.print(i+" ");
		}
	}
	
	public void Merge(int vet[]) {
		OperacoesMerge opm = new OperacoesMerge();
		
		opm.FMergeSort(vet, 0, vet.length-1);
		for(int i : vet) {
			System.out.print(i+" ");
		}
	}
}
