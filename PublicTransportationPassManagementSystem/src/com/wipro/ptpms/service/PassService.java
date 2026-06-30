package com.wipro.ptpms.service;

import java.time.LocalDate;
import java.util.ArrayList;

import com.wipro.ptpms.entity.*;
import com.wipro.ptpms.util.*;

public class PassService {

    private ArrayList<Passenger> passengers;
    private ArrayList<TravelPass> passes;
    private ArrayList<UsageLog> logs;

    public PassService(ArrayList<Passenger> passengers,
            ArrayList<TravelPass> passes,
            ArrayList<UsageLog> logs) {

        this.passengers = passengers;
        this.passes = passes;
        this.logs = logs;
    }

    public void addPassenger(Passenger p) {

        for (Passenger i : passengers) {
            if (i.getPassengerId().equals(p.getPassengerId())) {
                System.out.println("Passenger ID already exists");
            	return;
            }
        }

        passengers.add(p);
    }

    public Passenger findPassenger(String passengerId) throws PassengerNotFoundException {

        for (Passenger p : passengers) {
            if (p.getPassengerId().equals(passengerId))
                return p;
        }

        throw new PassengerNotFoundException("Passenger Not Found");
    }

    public TravelPass issuePass(String passId, String passengerId, String passType, String startDate) throws PassengerNotFoundException, InvalidPassOperationException {
        
    	findPassenger(passengerId);
    	
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end;
        double fee;

        if (passType.equalsIgnoreCase("Daily")) {
            end = start.plusDays(1);
            fee = 50;
        }
        else if (passType.equalsIgnoreCase("Monthly")) {
            end = start.plusMonths(1);
            fee = 1000;
        }
        else if (passType.equalsIgnoreCase("Annual")) {
            end = start.plusYears(1);
            fee = 10000;
        }
        else {
            throw new InvalidPassOperationException("Invalid Pass Type");
        }

        TravelPass pass = new TravelPass(passId, passengerId, passType, start.toString(), end.toString(), fee, true);

        passes.add(pass);

        return pass;
    }

    public TravelPass findPass(String passId) throws PassNotFoundException {

        for (TravelPass p : passes) {

            if (p.getPassId().equals(passId))
                return p;
        }

        throw new PassNotFoundException("Pass Not Found");
    }

    public void logUsage(String logId, String passId, String date, String route) throws PassNotFoundException, InvalidPassOperationException {

        TravelPass pass = findPass(passId);

        if (!pass.isActive())
            throw new InvalidPassOperationException("Inactive Pass");

        LocalDate use = LocalDate.parse(date);

        LocalDate start = LocalDate.parse(pass.getStartDate());

        LocalDate end = LocalDate.parse(pass.getEndDate());

        if (use.isBefore(start) || use.isAfter(end))
            throw new InvalidPassOperationException("Expired Pass");

        UsageLog log = new UsageLog();

        log.setLogId(logId);
        log.setPassId(passId);
        log.setDate(date);
        log.setRouteName(route);

        logs.add(log);    
    }

    public void renewPass(String passId,
            String newStartDate) throws PassNotFoundException {

        TravelPass pass = findPass(passId);

        LocalDate start = LocalDate.parse(newStartDate);

        LocalDate end;

        switch (pass.getPassType().toUpperCase()) {

            case "DAILY":
                end = start.plusDays(1);
                pass.setFee(50);
                break;

            case "WEEKLY":
                end = start.plusWeeks(1);
                pass.setFee(250);
                break;

            case "MONTHLY":
                end = start.plusMonths(1);
                pass.setFee(1000);
                break;

            default:
                end = start.plusYears(1);
                pass.setFee(10000);
        }

        pass.setStartDate(start.toString());
        pass.setEndDate(end.toString());
        pass.setActive(true);
    }

    public ArrayList<TravelPass> getPassesByPassenger(String passengerId) {

        ArrayList<TravelPass> result = new ArrayList<>();

        for (TravelPass p : passes)

            if (p.getPassengerId().equals(passengerId))

                result.add(p);

        return result;
    }

    public String generatePassSummary(String passId) {

        try {

            TravelPass p = findPass(passId);

            int count = 0;

            for (UsageLog log : logs)

                if (log.getPassId().equals(passId))

                    count++;

            return "PASS ID : " + p.getPassId()
                    + "\nPassenger : " + p.getPassengerId()
                    + "\nType : " + p.getPassType()
                    + "\nStart : " + p.getStartDate()
                    + "\nEnd : " + p.getEndDate()
                    + "\nFee : " + p.getFee()
                    + "\nUsage Count : " + count
                    + "\nActive : " + p.isActive();

        } catch (Exception e) {

            return e.getMessage();
        }
    }

}