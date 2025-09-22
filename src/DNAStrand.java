import java.util.Scanner;

public class DNAStrand
	{
		static String givenStrand;

		public static void main(String[] args)
			{
				giveStrand();
				returnStrand();
			}

		private static void giveStrand()
			{
				System.out.println("Give me a strand of DNA that is any number of letters long");
				System.out.println("Because DNA has a matching strand, I will give you the matching strand");
				System.out.println("I will give the response in uppercase, but your part isn't case sensitive");
				Scanner userStringInput = new Scanner(System.in);
				givenStrand = userStringInput.nextLine();
			}

		private static void returnStrand()
			{
				givenStrand = givenStrand.toUpperCase();
				String[] dnaStrand = givenStrand.split("");
				if (!givenStrand.matches("[ACTG]+"))
					{
						System.out.println("Oh no, a mutation");
					}
				else
					{
						for (int i = 0; i < dnaStrand.length; i++)
							{
								if (dnaStrand[i].equals("A"))
									{
										dnaStrand[i] = "T";
										System.out.print(dnaStrand[i]);
									}
								else if (dnaStrand[i].equals("T"))
									{
										dnaStrand[i] = "A";
										System.out.print(dnaStrand[i]);
									}
								else if (dnaStrand[i].equals("C"))
									{
										dnaStrand[i] = "G";
										System.out.print(dnaStrand[i]);
									}
								else if (dnaStrand[i].equals("G"))
									{
										dnaStrand[i] = "C";
										System.out.print(dnaStrand[i]);
									}
								else
									{
										
									}
							}
					}

			}

	}
