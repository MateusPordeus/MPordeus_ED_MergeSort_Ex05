package view;
import controller.ClasseControllerEx5;


public class MainEx5 {

	public static void main(String[] args) {
		ClasseControllerEx5 cc5 = new ClasseControllerEx5();
		
		int Vet1[] = {74,20,74,87,81,16,25,99,44,58};
		int Vet2[] = {44,43,42,41,40,39,38};
		int Vet3[] = {101,102,103,125,124,123,104,105,106,122};
		int Vet4[] = {74,20,74,87,81,16,25,99,44,58};
		int Vet5[] = {44,43,42,41,40,39,38};
		int Vet6[] = {101,102,103,125,124,123,104,105,106,122};
		
		System.out.print("BubbleSort Vetor 1: ");
		cc5.Bubble(Vet1);
		System.out.println("");
		System.out.print("BubbleSort Vetor 2: ");
		cc5.Bubble(Vet2);
		System.out.println("");
		System.out.print("BubbleSort Vetor 3: ");
		cc5.Bubble(Vet3);
		System.out.println("");
		
		System.out.println("==================================================================");
		
		System.out.print("MergeSort Vetor 1: ");
		cc5.Merge(Vet4);
		System.out.println("");
		System.out.print("MergeSort Vetor 2: ");
		cc5.Merge(Vet5);
		System.out.println("");
		System.out.print("MergeSort Vetor 3: ");
		cc5.Merge(Vet6);
		System.out.println("");
		
	}

}
