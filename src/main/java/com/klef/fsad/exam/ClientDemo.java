package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Optional;
import java.util.Scanner;

@Component
public class ClientDemo implements CommandLineRunner 
{
    @Autowired
    private HospitalRepository repo;

    @Override
    public void run(String... args) throws Exception 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. View by ID");
        int choice = sc.nextInt();

        if(choice == 1)
        {
            Hospital h = new Hospital();

            sc.nextLine(); // clear buffer after nextInt()

            System.out.print("Enter Name: ");
            h.setName(sc.nextLine());

            System.out.print("Enter Description: ");
            h.setDescription(sc.nextLine());

            h.setDate(new Date());

            System.out.print("Enter Status: ");
            h.setStatus(sc.nextLine());

            repo.save(h);

            System.out.println("Inserted Successfully!");
        }

        else if(choice == 2)
        {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            Optional<Hospital> h = repo.findById(id);

            if(h.isPresent())
            {
                System.out.println("ID: " + h.get().getId());
                System.out.println("Name: " + h.get().getName());
                System.out.println("Description: " + h.get().getDescription());
                System.out.println("Date: " + h.get().getDate());
                System.out.println("Status: " + h.get().getStatus());
            }
            else
            {
                System.out.println("Record Not Found");
            }
        }

        sc.close();
    }
}