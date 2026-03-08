/*
CanteenAppjava
M.Oliveira
07/03/2026
*/
import javax.swing.*;
public class CanteenApp{
	public static void main(String [] args){


	int menu=Integer.parseInt(JOptionPane.showInputDialog("Welcome to Canteen Support Program!\n Enter the follow options\n 1. to Start \n or\n 2. to Exit"));
	if(menu == 1){
	double grade=Double.parseDouble(JOptionPane.showInputDialog("Enter your avarage grade:"));
	int member=Integer.parseInt(JOptionPane.showInputDialog("Enter your College Club:\n\n 1. to collage member\n 2. to occasional participant\n 3. to not a member"));
	double income=Double.parseDouble(JOptionPane.showInputDialog("Enter your family income:"));


	//------full meal support-------//
		if(grade>=75.0 && member == 1 && income <= 20.000){
			JOptionPane.showMessageDialog(null,"your are entitled of the full meal support");

		}
		else if(grade>=85.0 && member == 2 && income <= 20.000){
			JOptionPane.showMessageDialog(null,"your are entitled of the full meal support");

		}
		else{
			JOptionPane.showMessageDialog(null,"You are not entitled of a full meal support");
		}

	//------ partial meal support-----//

		if(grade>=70.0 && income <= 20.000 && member == 3){

			double finalIncome=calculation(income);
			JOptionPane.showMessageDialog(null,"You are qualify to 75% discount");
		}
		else if(grade>=70.0 && income >20.000 && income <=30.000 && member == 3){

			double finalIncome=calculation(income);
			JOptionPane.showMessageDialog(null,"You are qualify to 50% discount");
		}
		else if(grade>=70.0 && income >30.000 && income <=40.000 && member == 3){

			double finalIncome=calculation(income);
			JOptionPane.showMessageDialog(null,"You are qualify to 25% discount");
		}
		else{
			JOptionPane.showMessageDialog(null,"You are not entitled of a partial meal support");
			}
	}
	else{
		JOptionPane.showMessageDialog(null,"Goodbye!");
		}

	}

	public static double calculation(double income){
		double finalIncome=0.0;

		if(income <=20.000){
			finalIncome=income*0.75;
		}
		else if(income > 20.000 && income <=30.000){
			finalIncome=income*0.50;
		}
		else if(income > 30.000 && income <=40.000){
			finalIncome=income*0.25;
		}
		return finalIncome;
	}

}