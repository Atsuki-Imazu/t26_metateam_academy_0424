package jp.co.metateam.training;

import javax.smartcardio.Card;

import org.springframework.ws.transport.http.WebServiceMessageReceiverHandlerAdapter;

public class Training {
    public static void main(String[] args) {
        // 問1
int lastYearWeight = 10;
        int N = 30; 
        int weight = N - lastYearWeight;
        System.out.println(weight);


        // 問2
        int n =50 ;
        int m = 3;
        int p = 10;
        System.out.println(n - m * p);
        

        // 問3
        String[] data = {"book", "pen", "car", "computer"};
        int max = 0;
        int min = 100;
        for (String str : data) {
            int length = str.length();
            if(length > max) max = length;
            if(length < min) min = length;
        }
        System.out.println(max - min);
    }
}

