import java.util.Scanner;
import java.util.Random;
public class binaryToDecimal {
	public static void main(String[] args) {
		storyMode();
	}
	public static void storyMode() {
		Scanner input = new Scanner (System.in);
		Random rand = new Random();
		
		char [] row1 = new char [4]; 
		char list[] = {'R', 'Y', 'C'};
		int rCounter = 0;
		int yCounter = 0;
		int cCounter = 0;
		int temp = 0;
		int x;
		while (temp < 4) {
			x = rand.nextInt(3);
			row1[temp] = list[x];
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			temp ++;
		}
		System.out.println(rCounter + "," + yCounter + "," + cCounter);
		char [] row2 = new char [4];
	    temp = 0;
		while (temp < 4) {
			x = rand.nextInt(3);
			row2[temp] = list[x];
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			while (rCounter >=4 && x == 0) {
				x = rand.nextInt(3);
				row2[temp] = list[x];
			}
			while (yCounter >=4 && x == 1) {
				x = rand.nextInt(3);
				row2[temp] = list[x];
			}
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(3);
				row2[temp] = list[x];
			}
			/*
			if (rCounter >= 4 && cCounter >= 4) {
				row2[temp] = list[1];
			}
			if (rCounter >= 4 && yCounter >= 4) {
				row2[temp] = list[2];
			}
			if (yCounter >= 4 && cCounter >= 4) {
				row2[temp] = list[0];
			}
			*/
			temp ++;
			}
		System.out.println(rCounter + "," + yCounter + "," + cCounter);

		char [] row3 = new char [4];
		row3[0] = ' ';
		row3[1] = ' ';
		row3[2] = ' ';
		row3[3] = ' ';
		char [] row4 = new char [4];
	    temp = 0;
		while (temp < 4) {
			x = rand.nextInt(3);
			row4[temp] = list[x];
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			while (rCounter >=4 && x ==0) {
				x = rand.nextInt(3);
				row4[temp] = list[x];
			}
			while (yCounter >=4 && x ==1) {
				x = rand.nextInt(3);
				row4[temp] = list[x];
			}
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(3);
				row4[temp] = list[x];
			}
			/* The problem with these are that the Counter values increase even when it is not implemented in the code making it dumb need more conditions
			if (rCounter >= 4 && cCounter >= 4) {
				row2[temp] = list[1];
			}
			if (rCounter >= 4 && yCounter >= 4) {
				row2[temp] = list[2];
			}
			if (yCounter >= 4 && cCounter >= 4) {
				row2[temp] = list[0];
			}
			*/
			temp ++;
			}
			
		System.out.println(rCounter + "," + yCounter + "," + cCounter);

		
		int counter = 3;
		
		while (counter >= 0) {
			System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + " *       *      *       *      *       *      *       *\n"
			         + " *   " + row1[counter] +"   *      *   "+ row2[counter]+"   *      *   "+row3[counter]+"   *      *   "+row4[counter]+"   *\n" 
			         + " *       *      *       *      *       *      *       *\n"
		          	 + " * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + "");
			counter --;
		}
		
		int counter2 = 3;
		while (!(row1[0] == row1[1] && row1[1] == row1[2] && row1[2] == row1[3] && row2[0] == row2[1] && row2[1] == row2[2] && row2[2] == row2[3] && row3[0] == row3[1] && row3[1] == row3[2] && row3[2] == row3[3] && row4[0] == row4[1] && row4[1] == row4[2] && row4[2] == row4[3])) {
			
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			int a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			int b = input.nextInt();

			counter = 3;
			counter2 = 3;
			if (a == 1) {
				while (row1[counter] == ' ') {
					counter --;
				}
				if (b == 2) {
					while (counter2 > 0 && row2[counter2] == ' ') {
						counter2 --;
					}
					if (row1[counter] == row2[counter2] && counter2 != 3) {
						char c = row1[counter];
						row1[counter] = ' ';
						row2[counter2 + 1] = c;
					}
					else if (row2[counter2] == ' ' && counter2 != 3) {
						char c = row1[counter];
						row1[counter] = ' ';
						row2[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
				}
				if (b == 3) {
					while (counter2 > 0 && row3[counter2] == ' ') {
						counter2 --;
					}
					if (row1[counter] == row3[counter2] && counter2 != 3) {
						char c = row1[counter];
						row1[counter] = ' ';
						row3[counter2 + 1] = c;
					}
					else if (row3[counter2] == ' ' && counter2 != 3) {
						char c = row1[counter];
						row1[counter] = ' ';
						row3[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
				if (b == 4) {
					while (counter2 > 0 && row4[counter2] == ' ') {
						counter2 --;
					}
					if (row1[counter] == row4[counter2] && counter2 != 3) {
						char c = row1[counter];
						row1[counter] = ' ';
						row4[counter2 + 1] = c;
					}
					else if (row4[counter2] == ' ' && counter2 != 3) {
						char c = row1[counter];
						row1[counter] = ' ';
						row4[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
			}
			if (a == 2) {
				while (row2[counter] == ' ') {
					counter --;
				}
				if (b == 1) {
					while (counter2 > 0 && row1[counter2] == ' ') {
						counter2 --;
					}
					if (row2[counter] == row1[counter2] && counter2 != 3) {
						char c = row2[counter];
						row2[counter] = ' ';
						row1[counter2 + 1] = c;
					}
					else if (row1[counter2] == ' ' && counter2 != 3) {
						char c = row2[counter];
						row2[counter] = ' ';
						row1[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
				}
				if (b == 3) {
					while (counter2 > 0 && row3[counter2] == ' ') {
						counter2 --;
					}
					if (row2[counter] == row3[counter2] && counter2 != 3) {
						char c = row2[counter];
						row2[counter] = ' ';
						row3[counter2 + 1] = c;
					}
					else if (row3[counter2] == ' ' && counter2 != 3) {
						char c = row2[counter];
						row2[counter] = ' ';
						row3[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
				if (b == 4) {
					while (counter2 > 0 && row4[counter2] == ' ') {
						counter2 --;
					}
					if (row2[counter] == row4[counter2] && counter2 != 3) {
						char c = row2[counter];
						row2[counter] = ' ';
						row4[counter2 + 1] = c;
					}
					else if (row4[counter2] == ' ' && counter2 != 3) {
						char c = row2[counter];
						row2[counter] = ' ';
						row4[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
			}
			
			if (a == 3) {
				while (row3[counter] == ' ') {
					counter --;
				}
				if (b == 1) {
					while (counter2 > 0 && row1[counter2] == ' ') {
						counter2 --;
					}
					if (row3[counter] == row1[counter2] && counter2 != 3) {
						char c = row3[counter];
						row3[counter] = ' ';
						row1[counter2 + 1] = c;
					}
					else if (row1[counter2] == ' ' && counter2 != 3) {
						char c = row3[counter];
						row3[counter] = ' ';
						row1[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
				}
				if (b == 2) {
					while (counter2 > 0 && row2[counter2] == ' ') {
						counter2 --;
					}
					if (row3[counter] == row2[counter2] && counter2 != 3) {
						char c = row3[counter];
						row3[counter] = ' ';
						row2[counter2 + 1] = c;
					}
					else if (row2[counter] == ' ' && counter2 != 3) {
						char c = row3[counter];
						row3[counter] = ' ';
						row2[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
				if (b == 4) {
					while (counter2 > 0 && row4[counter2] == ' ') {
						counter2 --;
					}
					if (row3[counter] == row4[counter2] && counter2 != 3) {
						char c = row3[counter];
						row3[counter] = ' ';
						row4[counter2 + 1] = c;
					}
					else if (row4[counter2] == ' ' && counter2 != 3) {
						char c = row3[counter];
						row3[counter] = ' ';
						row4[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
			}
			
			if (a == 4) {
				while (row4[counter] == ' ') {
					counter --;
				}
				if (b == 1) {
					while (counter2 > 0 && row1[counter2] == ' ') {
						counter2 --;
					}
					if (row4[counter] == row1[counter2] && counter2 != 3) {
						char c = row4[counter];
						row4[counter] = ' ';
						row1[counter2 + 1] = c;
					}
					else if (row1[counter2] == ' ' && counter2 != 3) {
						char c = row4[counter];
						row4[counter] = ' ';
						row1[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
				}
				if (b == 2) {
					while (counter2 > 0 && row2[counter2] == ' ') {
						counter2 --;
					}
					if (row4[counter] == row2[counter2] && counter2 != 3) {
						char c = row4[counter];
						row4[counter] = ' ';
						row2[counter2 + 1] = c;
					}
					else if (row2[counter] == ' ' && counter2 != 3) {
						char c = row4[counter];
						row4[counter] = ' ';
						row2[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
				if (b == 3) {
					while (counter2 > 0 && row3[counter2] == ' ') {
						counter2 --;
					}
					if (row4[counter] == row3[counter2] && counter2 != 3) {
						char c = row4[counter];
						row4[counter] = ' ';
						row3[counter2 + 1] = c;
					}
					else if (row3[counter2] == ' ' && counter2 != 3) {
						char c = row4[counter];
						row4[counter] = ' ';
						row3[counter2] = c;
					}else {
						System.out.println("Cannot move this box to that row");
					}
					
					
				}
			}
				
				
			counter = 3;
			while (counter >= 0) {
				System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + " *       *      *       *      *       *      *       *\n"
				         + " *   " + row1[counter] +"   *      *   "+ row2[counter]+"   *      *   "+row3[counter]+"   *      *   "+row4[counter]+"   *\n" 
				         + " *       *      *       *      *       *      *       *\n"
			          	 + " * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + "");
				counter --;
			}
		}
		
		System.out.println("Great Job!");


	}
}



