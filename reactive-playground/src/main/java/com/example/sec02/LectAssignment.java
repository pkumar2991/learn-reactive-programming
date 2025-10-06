package com.example.sec02;

import com.example.common.Util;
import com.example.sec02.assignment.FileServiceImpl;

public class LectAssignment {

    public static void main(String[] args) {
        var fileService = new FileServiceImpl();

        fileService.write("Test.txt", "This is just a test")
            .subscribe(Util.subscriber());

        fileService.read("Test.txt")
            .subscribe(Util.subscriber());
        
        Util.sleepSeconds(5);
        
        fileService.delete("Test.txt")
            .subscribe(Util.subscriber());
    }
}
